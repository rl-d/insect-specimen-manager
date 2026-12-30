package io.github.rld.insectspecimenmanager.infrastructure.persistence;

import java.util.Optional;
import java.util.UUID;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

import io.github.rld.insectspecimenmanager.domain.model.CollectionEvent;
import io.github.rld.insectspecimenmanager.domain.model.CollectionEventId;
import io.github.rld.insectspecimenmanager.domain.repository.CollectionEventRepository;

// メモリ上での採集イベントの保存および取得を検証するクラス
class InMemoryCollectionEventRepositoryTest {

	//#region Test Data
	private static final CollectionEventId COLLECTION_EVENT_ID =
		new CollectionEventId(
			UUID.fromString("00000000-0000-0000-0000-000000000001")
		);

	private static final CollectionEventId OTHER_COLLECTION_EVENT_ID =
		new CollectionEventId(
			UUID.fromString("00000000-0000-0000-0000-000000000002")
		);
	//#endregion

	//#region Fields
	private CollectionEventRepository repository;
	//#endregion

	//#region Setup Methods
	// 各テストの実行前にリポジトリを初期化
	@BeforeEach
	void setUp() {
		repository = new InMemoryCollectionEventRepository();
	}
	//#endregion

	//#region Positive Test Methods
	// 保存した採集イベントをIDに基づいて取得できることを検証
	@Test
	void savesAndFindsCollectionEvent() {
		CollectionEvent event =
			createCollectionEvent(COLLECTION_EVENT_ID, "東京都八王子市高尾");
		repository.save(event);

		CollectionEventId searchId = new CollectionEventId(COLLECTION_EVENT_ID.value());

		assertEquals(Optional.of(event), repository.findById(searchId));
	}

	// 存在しない採集イベントの検索結果が空であることを検証
	@Test
	void returnsEmptyWhenNotFound() {
		CollectionEvent event
			= createCollectionEvent(COLLECTION_EVENT_ID, "東京都八王子市高尾");
		repository.save(event);

		assertEquals(Optional.empty(), repository.findById(OTHER_COLLECTION_EVENT_ID));
	}

	// 異なるIDを持つ複数の採集イベントを保存および取得できることを検証
	@Test
	void storesMultipleCollectionEvents() {
		CollectionEvent event =
			createCollectionEvent(COLLECTION_EVENT_ID, "東京都八王子市高尾");
		repository.save(event);

		CollectionEvent otherEvent =
			createCollectionEvent(OTHER_COLLECTION_EVENT_ID, "東京都八王子市裏高尾町");
		repository.save(otherEvent);

		assertEquals(Optional.of(event), repository.findById(COLLECTION_EVENT_ID));
		assertEquals(Optional.of(otherEvent), repository.findById(OTHER_COLLECTION_EVENT_ID));
	}

	// 保存済みのIDを持つ採集イベントの情報が更新されることを検証
	@Test
	void updatesExistingCollectionEvent() {
		CollectionEvent event =
			createCollectionEvent(COLLECTION_EVENT_ID, "東京都八王子市高尾");
		repository.save(event);

		CollectionEvent updatedEvent =
			createCollectionEvent(COLLECTION_EVENT_ID, "東京都八王子市裏高尾町");
		repository.save(updatedEvent);

		CollectionEvent retrievedEvent =
			repository.findById(COLLECTION_EVENT_ID).orElseThrow();

		assertEquals(updatedEvent, retrievedEvent);
		assertEquals(Optional.of("東京都八王子市裏高尾町"), retrievedEvent.getLocality());
	}
	//#endregion

	//#region Negative Test Methods
	// nullの採集イベントの保存が拒否されることを検証
	@Test
	void rejectsNullCollectionEvent() {
		assertThrows(IllegalArgumentException.class,
			() -> repository.save(null)
		);
	}

	// nullの採集イベントIDによる検索が拒否されることを検証
	@Test
	void rejectsNullId() {
		CollectionEvent event =
			createCollectionEvent(COLLECTION_EVENT_ID, "東京都八王子市高尾");
		repository.save(event);

		assertThrows(IllegalArgumentException.class,
			() -> repository.findById(null)
		);
	}
	//#endregion

	//#region Helper Methods
	// 指定された採集イベントIDおよび採集地を持つ採集イベントを生成
	private static CollectionEvent createCollectionEvent(
		CollectionEventId id,
		String locality
	) {
		return new CollectionEvent(
			id,
			null,
			locality,
			null,
			null,
			null,
			null,
			null
		);
	}
	//#endregion
}