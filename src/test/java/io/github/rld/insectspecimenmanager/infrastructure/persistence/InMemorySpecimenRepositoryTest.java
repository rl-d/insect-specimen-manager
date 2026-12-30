package io.github.rld.insectspecimenmanager.infrastructure.persistence;

import java.util.Optional;
import java.util.UUID;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

import io.github.rld.insectspecimenmanager.domain.model.*;
import io.github.rld.insectspecimenmanager.domain.repository.SpecimenRepository;

// メモリ上での標本の保存および取得を検証するクラス
class InMemorySpecimenRepositoryTest {

	//#region Test Data
	private static final SpecimenId SPECIMEN_ID =
		new SpecimenId("INS-000001");

	private static final SpecimenId OTHER_SPECIMEN_ID =
		new SpecimenId("INS-000002");

	private static final CollectionEventId COLLECTION_EVENT_ID =
		new CollectionEventId(
			UUID.fromString("00000000-0000-0000-0000-000000000001")
		);
	//#endregion

	//#region Fields
	private SpecimenRepository repository;
	//#endregion

	//#region Setup Methods
	// 各テストの実行前にリポジトリを初期化
	@BeforeEach
	void setUp() {
		repository = new InMemorySpecimenRepository();
	}
	//#endregion

	//#region Positive Test Methods
	// 保存した標本を標本IDに基づいて取得できることを検証
	@Test
	void savesAndFindsSpecimen() {
		Specimen specimen = createSpecimen(SPECIMEN_ID, Sex.MALE);
		repository.save(specimen);

		SpecimenId searchId = new SpecimenId(SPECIMEN_ID.value());

		assertEquals(Optional.of(specimen), repository.findById(searchId));
	}

	// 存在しない標本の検索結果が空であることを検証
	@Test
	void returnsEmptyWhenNotFound() {
		Specimen specimen = createSpecimen(SPECIMEN_ID, Sex.MALE);
		repository.save(specimen);

		assertEquals(Optional.empty(), repository.findById(OTHER_SPECIMEN_ID));
	}

	// 異なる標本IDを持つ複数の標本を保存および取得できることを検証
	@Test
	void storesMultipleSpecimens() {
		Specimen specimen = createSpecimen(SPECIMEN_ID, Sex.MALE);
		repository.save(specimen);

		Specimen otherSpecimen = createSpecimen(OTHER_SPECIMEN_ID, Sex.FEMALE);
		repository.save(otherSpecimen);

		assertEquals(Optional.of(specimen), repository.findById(SPECIMEN_ID));
		assertEquals(Optional.of(otherSpecimen), repository.findById(OTHER_SPECIMEN_ID));
	}

	// 保存済みの標本IDを持つ標本の情報が更新されることを検証
	@Test
	void updatesExistingSpecimen() {
		Specimen specimen = createSpecimen(SPECIMEN_ID, Sex.MALE);
		repository.save(specimen);

		Specimen updatedSpecimen = createSpecimen(SPECIMEN_ID, Sex.FEMALE);
		repository.save(updatedSpecimen);

		Specimen retrievedSpecimen =
			repository.findById(SPECIMEN_ID).orElseThrow();

		assertEquals(updatedSpecimen, retrievedSpecimen);
		assertEquals(Sex.FEMALE, retrievedSpecimen.getSex());
	}
	//#endregion

	//#region Negative Test Methods
	// nullの標本の保存が拒否されることを検証
	@Test
	void rejectsNullSpecimen() {
		assertThrows(IllegalArgumentException.class,
			() -> repository.save(null)
		);
	}

	// nullの標本IDによる検索が拒否されることを検証
	@Test
	void rejectsNullId() {
		Specimen specimen = createSpecimen(SPECIMEN_ID, Sex.MALE);
		repository.save(specimen);

		assertThrows(IllegalArgumentException.class,
			() -> repository.findById(null)
		);
	}
	//#endregion

	//#region Helper Methods
	// 指定された標本IDおよび性別を持つ標本を生成
	private static Specimen createSpecimen(
		SpecimenId id,
		Sex sex
	) {
		return new Specimen(
			id,
			COLLECTION_EVENT_ID,
			sex,
			SpecimenStatus.IN_COLLECTION,
			PreparationStatus.COMPLETED,
			PreparationMethod.DRY,
			null,
			null
		);
	}
	//#endregion
}