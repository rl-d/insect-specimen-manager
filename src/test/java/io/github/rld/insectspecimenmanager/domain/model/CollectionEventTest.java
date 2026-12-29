package io.github.rld.insectspecimenmanager.domain.model;

import java.time.LocalDate;
import java.util.Optional;
import java.util.UUID;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import static org.junit.jupiter.api.Assertions.*;

// 採集イベントの生成条件と同一性を検証するクラス
class CollectionEventTest {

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

	//#region Positive Test Methods
	// すべての採集情報を指定して採集イベントを生成できることを検証
	@Test
	void acceptsCompleteCollectionEvent() {
		CollectionEvent event = createCompleteEvent(COLLECTION_EVENT_ID);

		assertEquals(COLLECTION_EVENT_ID, event.getId());
		assertEquals(
			Optional.of(LocalDate.of(2026, 6, 20)),
			event.getCollectionDate()
		);

		assertEquals(Optional.of("東京都八王子市高尾"), event.getLocality());
		assertEquals(Optional.of("高尾山6号路"), 		  event.getLocalityDetail());
		assertEquals(Optional.of("Test Collector"),	  event.getCollector());
		assertEquals(Optional.of(
			new GeoCoordinate(35.2, 139.25)),
			event.getCoordinate()
		);

		assertEquals(Optional.of(450.0), 		  event.getElevationMeters());
		assertEquals(Optional.of("見つけ採り"), event.getCollectionMethod());
	}

	// 採集情報が不明でも採集イベントを生成できることを検証
	@Test
	void acceptsUnknownCollectionInformation() {
		CollectionEvent event = createEmptyEvent(COLLECTION_EVENT_ID);

		assertEquals(COLLECTION_EVENT_ID, event.getId());
		assertTrue(event.getCollectionDate().isEmpty());
		assertTrue(event.getLocality().isEmpty());
		assertTrue(event.getLocalityDetail().isEmpty());
		assertTrue(event.getCollector().isEmpty());
		assertTrue(event.getCoordinate().isEmpty());
		assertTrue(event.getElevationMeters().isEmpty());
		assertTrue(event.getCollectionMethod().isEmpty());
	}

	// 文字列属性の前後の空白が除去されることを検証
	@Test
	void stripsSurroundingWhitespace() {
		CollectionEvent event = new CollectionEvent(
			new CollectionEventId(
				UUID.fromString("00000000-0000-0000-0000-000000000001")
			),
			LocalDate.of(2026, 6, 20),
			"  東京都八王子市高尾  ",
			"  高尾山6号路  ",
			"  テスト採集者  ",
			null,
			null,
			"  掬い採り  "
		);

		assertEquals(Optional.of("東京都八王子市高尾"), event.getLocality());
		assertEquals(Optional.of("高尾山6号路"), event.getLocalityDetail());
		assertEquals(Optional.of("テスト採集者"), event.getCollector());
		assertEquals(Optional.of("掬い採り"), event.getCollectionMethod());
	}
	//#endregion

	//#region Negative Test Methods
	// 採集イベントIDの欠損が拒否されることを検証
	@Test
	void rejectsNullId() {
		assertThrows(
			IllegalArgumentException.class,
			() -> createEmptyEvent(null)
		);
	}

	// 各文字列属性への空文字列および空白のみの文字列の指定が拒否されることを検証
	@ParameterizedTest
	@ValueSource(strings = {"", "   "})
	void rejectsBlankText(String value) {
		assertAll(
			() -> assertThrows(
				IllegalArgumentException.class,
				() -> new CollectionEvent(
					COLLECTION_EVENT_ID,
					null,
					value,
					null,
					null,
					null,
					null,
					null
				)
			),

			() -> assertThrows(
				IllegalArgumentException.class,
				() -> new CollectionEvent(
					COLLECTION_EVENT_ID,
					null,
					null,
					value,
					null,
					null,
					null,
					null
				)
			),

			() -> assertThrows(
				IllegalArgumentException.class,
				() -> new CollectionEvent(
					COLLECTION_EVENT_ID,
					null,
					null,
					null,
					value,
					null,
					null,
					null
				)
			),

			() -> assertThrows(
				IllegalArgumentException.class,
				() -> new CollectionEvent(
					COLLECTION_EVENT_ID,
					null,
					null,
					null,
					null,
					null,
					null,
					value
				)
			)
		);
	}

	// 標高にゼロおよび負の値を指定できることを検証
	@ParameterizedTest
	@ValueSource(doubles = {0.0, -10.0})
	void acceptsZeroAndNegativeElevation(double elevation) {
		CollectionEvent event = new CollectionEvent(
			COLLECTION_EVENT_ID,
			null,
			null,
			null,
			null,
			null,
			elevation,
			null
		);

		assertEquals(Optional.of(elevation), event.getElevationMeters());
	}

	// 標高へのNaNおよび無限大の指定が拒否されることを検証
	@ParameterizedTest
	@ValueSource(doubles = {
		Double.NaN,
		Double.NEGATIVE_INFINITY,
		Double.POSITIVE_INFINITY
	})
	void rejectsInvalidElevation(double elevation) {
		assertThrows(
			IllegalArgumentException.class,
			() -> new CollectionEvent(
				COLLECTION_EVENT_ID,
				null,
				null,
				null,
				null,
				null,
				elevation,
				null
			)
		);
	}
	//#endregion

	//#region Equality Test Methods
	// 採集情報が異なっていても採集イベントIDが同じなら等しいことを検証
	@Test
	void sameIdWithDifferentInformationIsEqual() {
		CollectionEvent first = createCompleteEvent(COLLECTION_EVENT_ID);
		CollectionEvent second = createEmptyEvent(COLLECTION_EVENT_ID);

		assertEquals(first, second);
		assertEquals(first.hashCode(), second.hashCode());
	}

	// 採集情報が同じでも採集イベントIDが異なれば等しくないことを検証
	@Test
	void differentIdsWithSameInformationAreNotEqual() {
		CollectionEvent first = createCompleteEvent(COLLECTION_EVENT_ID);
		CollectionEvent second = createCompleteEvent(OTHER_COLLECTION_EVENT_ID);

		assertNotEquals(first, second);
	}

	// 同一インスタンスとの比較で等しいことを検証
	@Test
	void isEqualToItself() {
		CollectionEvent event = createEmptyEvent(COLLECTION_EVENT_ID);

		assertTrue(event.equals(event));
	}

	// 異なる型のオブジェクトと等しくないことを検証
	@Test
	void isNotEqualToDifferentType() {
		CollectionEvent event = createEmptyEvent(COLLECTION_EVENT_ID);
		Object other = COLLECTION_EVENT_ID;

		assertFalse(event.equals(other));
	}

	// 	nullと等しくないことを検証
	@Test
	void isNotEqualToNull() {
		CollectionEvent event = createEmptyEvent(COLLECTION_EVENT_ID);

		assertFalse(event.equals(null));
	}
	//#endregion

	//#region Helper Methods
	// テスト用のすべての採集情報を持つ採集イベントを生成
	private static CollectionEvent createCompleteEvent(
		CollectionEventId id
	) {
		return new CollectionEvent(
			id,
			LocalDate.of(2026, 6, 20),
			"東京都八王子市高尾",
			"高尾山6号路",
			"Test Collector",
			new GeoCoordinate(35.2, 139.25),
			450.0,
			"見つけ採り"
		);
	}

	// テスト用の採集情報がすべて不明な採集イベントを生成
	private static CollectionEvent createEmptyEvent(
		CollectionEventId id
	) {
		return new CollectionEvent(
			id,
			null,
			null,
			null,
			null,
			null,
			null,
			null
		);
	}
	//#endregion
}