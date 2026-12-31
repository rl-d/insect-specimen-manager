package io.github.rld.insectspecimenmanager.infrastructure.persistence;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

import io.github.rld.insectspecimenmanager.domain.model.Identification;
import io.github.rld.insectspecimenmanager.domain.model.IdentificationId;
import io.github.rld.insectspecimenmanager.domain.model.SpecimenId;
import io.github.rld.insectspecimenmanager.domain.model.TaxonId;
import io.github.rld.insectspecimenmanager.domain.repository.IdentificationRepository;

// メモリ上での同定情報の保存および取得を検証するクラス
class InMemoryIdentificationRepositoryTest {

	//#region Test Data
	private static final IdentificationId IDENTIFICATION_ID_1 =
		new IdentificationId(UUID.fromString("00000000-0000-0000-0000-000000000001"));

	private static final IdentificationId IDENTIFICATION_ID_2 =
		new IdentificationId(UUID.fromString("00000000-0000-0000-0000-000000000002"));

	private static final IdentificationId IDENTIFICATION_ID_3 =
		new IdentificationId(UUID.fromString("00000000-0000-0000-0000-000000000003"));

	private static final SpecimenId SPECIMEN_ID_1 = new SpecimenId("INS-000001");
	private static final SpecimenId SPECIMEN_ID_2 = new SpecimenId("INS-000002");

	private static final TaxonId TAXON_ID =
		new TaxonId(UUID.fromString("00000000-0000-0000-0000-000000000004"));

	private static final TaxonId OTHER_TAXON_ID =
		new TaxonId(UUID.fromString("00000000-0000-0000-0000-000000000005"));

	private static final Identification IDENTIFICATION_1 =
		createIdentification(
			IDENTIFICATION_ID_1,
			SPECIMEN_ID_1,
			TAXON_ID,
			true
		);

	private static final Identification IDENTIFICATION_2 =
		createIdentification(
			IDENTIFICATION_ID_2,
			SPECIMEN_ID_1,
			OTHER_TAXON_ID,
			false
		);

	private static final Identification IDENTIFICATION_3 =
		createIdentification(
			IDENTIFICATION_ID_3,
			SPECIMEN_ID_2,
			TAXON_ID,
			true
		);

	//#endregion

	//#region Fields
	private IdentificationRepository repository;
	//#endregion

	//#region Setup Methods
	// 各テストの実行前にリポジトリを初期化
	@BeforeEach
	void setUp() {
		repository = new InMemoryIdentificationRepository();
	}
	//#endregion

	//#region Positive Test Methods
	// 保存した同定情報をIDに基づいて取得できることを検証
	@Test
	void savesAndFindsIdentification() {
		repository.save(IDENTIFICATION_1);
		IdentificationId searchId =
			new IdentificationId(IDENTIFICATION_ID_1.value());

		assertEquals(Optional.of(IDENTIFICATION_1), repository.findById(searchId));
	}

	// 存在しない同定情報の検索結果が空であることを検証
	@Test
	void returnsEmptyWhenNotFound() {
		repository.save(IDENTIFICATION_1);

		assertEquals(Optional.empty(), repository.findById(IDENTIFICATION_ID_2));
	}

	// 異なるIDを持つ複数の同定情報を保存および取得できることを検証
	@Test
	void storesMultipleIdentifications() {
		repository.save(IDENTIFICATION_1);
		repository.save(IDENTIFICATION_2);

		assertEquals(Optional.of(IDENTIFICATION_1), repository.findById(IDENTIFICATION_ID_1));
		assertEquals(Optional.of(IDENTIFICATION_2), repository.findById(IDENTIFICATION_ID_2));
	}

	// 保存済みのIDを持つ同定情報の更新が反映されることを検証
	@Test
	void updatesExistingIdentification() {
		repository.save(IDENTIFICATION_1);

		Identification updatedIdentification =
			createIdentification(
				new IdentificationId(IDENTIFICATION_ID_1.value()),
				SPECIMEN_ID_1,
				TAXON_ID,
				false
			);

		repository.save(updatedIdentification);
		Identification retrievedIdentification =
			repository.findById(IDENTIFICATION_ID_1).orElseThrow();

		assertEquals(updatedIdentification, retrievedIdentification);
		assertFalse(retrievedIdentification.isCurrent());
	}

	// 指定された標本に関連する現在および過去の同定情報を取得できることを検証
	@Test
	void findsIdentificationsBySpecimenId() {
		repository.save(IDENTIFICATION_1);
		repository.save(IDENTIFICATION_2);
		repository.save(IDENTIFICATION_3);

		SpecimenId searchId = new SpecimenId(SPECIMEN_ID_1.value());
		List<Identification> matchingIdentifications =
			repository.findBySpecimenId(searchId);

		assertEquals(2, matchingIdentifications.size());
		assertTrue(matchingIdentifications.contains(IDENTIFICATION_1));
		assertTrue(matchingIdentifications.contains(IDENTIFICATION_2));
	}

	// 該当する同定情報が存在しない場合に空のListが返されることを検証
	@Test
	void returnsEmptyWhenNoIdentifications() {
		repository.save(IDENTIFICATION_1);

		List<Identification> matchingIdentifications =
			repository.findBySpecimenId(SPECIMEN_ID_2);

		assertTrue(matchingIdentifications.isEmpty());
	}
	//#endregion

	//#region Negative Test Methods
	// nullの同定情報の保存が拒否されることを検証
	@Test
	void rejectsNullIdentification() {
		assertThrows(IllegalArgumentException.class,
			() -> repository.save(null)
		);
	}

	// nullの同定情報IDによる検索が拒否されることを検証
	@Test
	void rejectsNullId() {
		repository.save(IDENTIFICATION_1);

		assertThrows(IllegalArgumentException.class,
			() -> repository.findById(null)
		);
	}

	// nullの標本IDによる検索が拒否されることを検証
	@Test
	void rejectsNullSpecimenId() {
		repository.save(IDENTIFICATION_1);

		assertThrows(IllegalArgumentException.class,
			() -> repository.findBySpecimenId(null)
		);
	}
	//#endregion

	//#region Helper Methods
	// 指定された属性を持つ同定情報を生成
	private static Identification createIdentification(
		IdentificationId id,
		SpecimenId specimenId,
		TaxonId taxonId,
		boolean current
	) {
		return new Identification(
			id,
			specimenId,
			taxonId,
			null,
			null,
			null,
			null,
			current
		);
	}
	//#endregion
}
