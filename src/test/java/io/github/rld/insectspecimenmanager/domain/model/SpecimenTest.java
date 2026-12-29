package io.github.rld.insectspecimenmanager.domain.model;

import java.util.Optional;
import java.util.UUID;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

// 昆虫標本の生成条件と同一性を検証するクラス
class SpecimenTest {

	//#region Test Data
	private static final SpecimenId SPECIMEN_ID = new SpecimenId("INS-000001");
	private static final SpecimenId OTHER_SPECIMEN_ID = new SpecimenId("INS-000002");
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
	// すべての属性を指定して標本を生成できることを検証
	@Test
	void acceptsCompleteSpecimen() {
		Specimen specimen = createCompleteSpecimen(SPECIMEN_ID);

		assertEquals(SPECIMEN_ID, specimen.getId());
		assertEquals(COLLECTION_EVENT_ID, specimen.getCollectionEventId());
		assertEquals(Sex.MALE, specimen.getSex());
		assertEquals(SpecimenStatus.IN_COLLECTION, specimen.getStatus());
		assertEquals(PreparationStatus.COMPLETED, specimen.getPreparationStatus());
		assertEquals(PreparationMethod.DRY, specimen.getPreparationMethod());
		assertEquals(Optional.of("右触角欠損"), specimen.getCondition());
		assertEquals(Optional.of("撮影に使用予定"), specimen.getNotes());
	}

	// 任意属性がすべてnullでも標本を生成できることを検証
	@Test
	void acceptsMissingOptionalAttributes() {
		Specimen specimen = createMinimalSpecimen(SPECIMEN_ID);

		assertEquals(SPECIMEN_ID, specimen.getId());
		assertEquals(OTHER_COLLECTION_EVENT_ID, specimen.getCollectionEventId());
		assertEquals(Sex.UNKNOWN, specimen.getSex());
		assertEquals(SpecimenStatus.UNKNOWN, specimen.getStatus());
		assertEquals(PreparationStatus.UNKNOWN, specimen.getPreparationStatus());
		assertEquals(PreparationMethod.UNKNOWN, specimen.getPreparationMethod());

		assertTrue(specimen.getCondition().isEmpty());
		assertTrue(specimen.getNotes().isEmpty());
	}

	// 文字列属性の前後の空白が除去されることを検証
	@Test
	void stripsSurroundingWhitespace() {
		Specimen specimen = new Specimen(
			SPECIMEN_ID,
			COLLECTION_EVENT_ID,
			Sex.MALE,
			SpecimenStatus.IN_COLLECTION,
			PreparationStatus.COMPLETED,
			PreparationMethod.DRY,
			"  右触角欠損  ",
			"  撮影に使用予定  "
		);

		assertEquals(Optional.of("右触角欠損"), specimen.getCondition());
		assertEquals(Optional.of("撮影に使用予定"), specimen.getNotes());
	}
	//#endregion

	//#region Negative Test Methods
	// 標本IDの欠損が拒否されることを検証
	@Test
	void rejectsNullId() {
		assertThrows(
			IllegalArgumentException.class,
			() -> createCompleteSpecimen(null)
		);
	}

	// 採集イベントIDの欠損が拒否されることを検証
	@Test
	void rejectsNullCollectionEventId() {
		assertThrows(
			IllegalArgumentException.class,
			() -> new Specimen(
				SPECIMEN_ID,
				null,
				Sex.MALE,
				SpecimenStatus.IN_COLLECTION,
				PreparationStatus.COMPLETED,
				PreparationMethod.DRY,
				"右触角欠損",
				"撮影に使用予定"
			)
		);
	}

	// 性別へのnullの指定が拒否されることを検証
	@Test
	void rejectsNullSex() {
		assertThrows(
			IllegalArgumentException.class,
			() -> new Specimen(
				SPECIMEN_ID,
				COLLECTION_EVENT_ID,
				null,
				SpecimenStatus.IN_COLLECTION,
				PreparationStatus.COMPLETED,
				PreparationMethod.DRY,
				"右触角欠損",
				"撮影に使用予定"
			)
		);
	}

	// 標本管理状態の欠損が拒否されることを検証
	@Test
	void rejectsNullStatus() {
		assertThrows(
			IllegalArgumentException.class,
			() -> new Specimen(
				SPECIMEN_ID,
				COLLECTION_EVENT_ID,
				Sex.MALE,
				null,
				PreparationStatus.COMPLETED,
				PreparationMethod.DRY,
				"右触角欠損",
				"撮影に使用予定"
			)
		);
	}

	// 作製進捗の欠損が拒否されることを検証
	@Test
	void rejectsNullPreparationStatus() {
		assertThrows(
			IllegalArgumentException.class,
			() -> new Specimen(
				SPECIMEN_ID,
				COLLECTION_EVENT_ID,
				Sex.MALE,
				SpecimenStatus.IN_COLLECTION,
				null,
				PreparationMethod.DRY,
				"右触角欠損",
				"撮影に使用予定"
			)
		);
	}

	// 作製方式の欠損が拒否されることを検証
	@Test
	void rejectsNullPreparationMethod() {
		assertThrows(
			IllegalArgumentException.class,
			() -> new Specimen(
				SPECIMEN_ID,
				COLLECTION_EVENT_ID,
				Sex.MALE,
				SpecimenStatus.IN_COLLECTION,
				PreparationStatus.COMPLETED,
				null,
				"右触角欠損",
				"撮影に使用予定"
			)
		);
	}

	// 標本状態への空文字列の指定が拒否されることを検証
	@Test
	void rejectsEmptyCondition() {
		assertThrows(
			IllegalArgumentException.class,
			() -> new Specimen(
				SPECIMEN_ID,
				COLLECTION_EVENT_ID,
				Sex.MALE,
				SpecimenStatus.IN_COLLECTION,
				PreparationStatus.COMPLETED,
				PreparationMethod.DRY,
				"",
				"撮影に使用予定"
			)
		);
	}

	// 標本状態への空白のみの文字列の指定が拒否されることを検証
	@Test
	void rejectsBlankCondition() {
		assertThrows(
			IllegalArgumentException.class,
			() -> new Specimen(
				SPECIMEN_ID,
				COLLECTION_EVENT_ID,
				Sex.MALE,
				SpecimenStatus.IN_COLLECTION,
				PreparationStatus.COMPLETED,
				PreparationMethod.DRY,
				"    ",
				"撮影に使用予定"
			)
		);
	}

	// 備考への空文字列の指定が拒否されることを検証
	@Test
	void rejectsEmptyNotes() {
		assertThrows(
			IllegalArgumentException.class,
			() -> new Specimen(
				SPECIMEN_ID,
				COLLECTION_EVENT_ID,
				Sex.MALE,
				SpecimenStatus.IN_COLLECTION,
				PreparationStatus.COMPLETED,
				PreparationMethod.DRY,
				"右触角欠損",
				""
			)
		);
	}

	// 備考への空白のみの文字列の指定が拒否されることを検証
	@Test
	void rejectsBlankNotes() {
		assertThrows(
			IllegalArgumentException.class,
			() -> new Specimen(
				SPECIMEN_ID,
				COLLECTION_EVENT_ID,
				Sex.MALE,
				SpecimenStatus.IN_COLLECTION,
				PreparationStatus.COMPLETED,
				PreparationMethod.DRY,
				"右触角欠損",
				"    "
			)
		);
	}
	//#endregion

	//#region Equality Test Methods
	// 属性が異なっていても標本IDが同じなら等しいことを検証
	@Test
	void sameIdWithDifferentInformationIsEqual() {
		Specimen specimen = createCompleteSpecimen(SPECIMEN_ID);
		Specimen otherSpecimen = createMinimalSpecimen(
			new SpecimenId(SPECIMEN_ID.value())
		);

		assertEquals(specimen, otherSpecimen);
		assertEquals(specimen.hashCode(), otherSpecimen.hashCode());
	}

	// 属性が同じでも標本IDが異なれば等しくないことを検証
	@Test
	void differentIdsWithSameInformationAreNotEqual() {
		Specimen specimen = createCompleteSpecimen(SPECIMEN_ID);
		Specimen otherSpecimen = createCompleteSpecimen(OTHER_SPECIMEN_ID);

		assertNotEquals(specimen, otherSpecimen);
	}

	// 同一インスタンスとの比較で等しいことを検証
	@Test
	void isEqualToItself() {
		Specimen specimen = createCompleteSpecimen(SPECIMEN_ID);

		assertTrue(specimen.equals(specimen));
	}

	// 異なる型のオブジェクトと等しくないことを検証
	@Test
	void isNotEqualToDifferentType() {
		Specimen specimen = createCompleteSpecimen(SPECIMEN_ID);
		Object other = "INS-000001";

		assertFalse(specimen.equals(other));
	}

	// nullと等しくないことを検証
	@Test
	void isNotEqualToNull() {
		Specimen specimen = createCompleteSpecimen(SPECIMEN_ID);

		assertFalse(specimen.equals(null));
	}
	//#endregion

	//#region Helper Methods
	// 全属性が設定された標本を生成
	private static Specimen createCompleteSpecimen(SpecimenId id) {
		return new Specimen(
			id,
			COLLECTION_EVENT_ID,
			Sex.MALE,
			SpecimenStatus.IN_COLLECTION,
			PreparationStatus.COMPLETED,
			PreparationMethod.DRY,
			"右触角欠損",
			"撮影に使用予定"
		);
	}

	// 必須属性のみが設定された標本を生成
	private static Specimen createMinimalSpecimen(SpecimenId id) {
		return new Specimen(
			id,
			OTHER_COLLECTION_EVENT_ID,
			Sex.UNKNOWN,
			SpecimenStatus.UNKNOWN,
			PreparationStatus.UNKNOWN,
			PreparationMethod.UNKNOWN,
			null,
			null
		);
	}
	//#endregion
}