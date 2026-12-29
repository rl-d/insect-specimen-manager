package io.github.rld.insectspecimenmanager.domain.model;

import java.util.UUID;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

// 昆虫標本の生成条件と同一性を検証するクラス
class SpecimenTest {

	//#region Constants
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
	// 標本IDが有効な場合に標本を生成できることを検証
	@Test
	void acceptsValidIds() {
		SpecimenId id = new SpecimenId("INS-000001");
		Specimen specimen = new Specimen(id, COLLECTION_EVENT_ID, Sex.MALE);

		assertEquals(id, specimen.getId());
		assertEquals(COLLECTION_EVENT_ID, specimen.getCollectionEventId());
		assertEquals(Sex.MALE, specimen.getSex());
	}

	// 雌の標本を生成して性別を取得できることを検証
	@Test
	void acceptsFemale() {
		SpecimenId id = new SpecimenId("INS-000001");
		Specimen specimen = new Specimen(id, COLLECTION_EVENT_ID, Sex.FEMALE);

		assertEquals(Sex.FEMALE, specimen.getSex());
	}

	// 性別不明の標本を生成して性別を取得できることを検証
	@Test
	void acceptsUnknownSex() {
		SpecimenId id = new SpecimenId("INS-000001");
		Specimen specimen = new Specimen(id, COLLECTION_EVENT_ID, Sex.UNKNOWN);

		assertEquals(Sex.UNKNOWN, specimen.getSex());
	}
	//#endregion

	//#region Negative Test Methods
	// 標本IDの欠損が拒否されることを検証
	@Test
	void rejectsNullId() {
		assertThrows(
			IllegalArgumentException.class,
			() -> new Specimen(null, COLLECTION_EVENT_ID, Sex.MALE)
		);
	}

	// 採集イベントIDの欠損が拒否されることを検証
	@Test
	void rejectsNullCollectionEventId() {
		assertThrows(
			IllegalArgumentException.class,
			() -> new Specimen(
				new SpecimenId("INS-000001"), null, Sex.MALE
			)
		);
	}

	// 性別へのnullの指定が拒否されることを検証
	@Test
	void rejectsNullSex() {
		assertThrows(
			IllegalArgumentException.class,
			() -> new Specimen(
				new SpecimenId("INS-000001"), COLLECTION_EVENT_ID, null
			)
		);
	}
	//#endregion

	//#region Equality Test Methods
	// 採集イベントIDが異なっていても標本IDが同じなら等しいことを検証
	@Test
	void sameIdWithDifferentCollectionEventIdsIsEqual() {
		Specimen specimen = new Specimen(
			new SpecimenId("INS-000001"), COLLECTION_EVENT_ID, Sex.MALE
		);

		Specimen otherSpecimen = new Specimen(
			new SpecimenId("INS-000001"), OTHER_COLLECTION_EVENT_ID, Sex.MALE
		);

		assertEquals(specimen, otherSpecimen);
		assertEquals(specimen.hashCode(), otherSpecimen.hashCode());
	}

	// 採集イベントIDが同じでも標本IDが異なれば等しくないことを検証
	@Test
	void differentIdsWithSameCollectionEventIdAreNotEqual() {
		Specimen specimen = new Specimen(
			new SpecimenId("INS-000001"), COLLECTION_EVENT_ID, Sex.MALE
		);

		Specimen otherSpecimen = new Specimen(
			new SpecimenId("INS-000002"), COLLECTION_EVENT_ID, Sex.MALE
		);

		assertNotEquals(specimen, otherSpecimen);
	}

	// 性別が異なっていても標本IDが同じなら等しいことを検証
	@Test
	void sameIdWithDifferentSexIsEqual() {
		Specimen specimen = new Specimen(
			new SpecimenId("INS-000001"), COLLECTION_EVENT_ID, Sex.MALE
		);

		Specimen otherSpecimen = new Specimen(
			new SpecimenId("INS-000001"), COLLECTION_EVENT_ID, Sex.FEMALE
		);

		assertEquals(specimen, otherSpecimen);
		assertEquals(specimen.hashCode(), otherSpecimen.hashCode());
	}

	// 同一インスタンスとの比較で等しいことを検証
	@Test
	void isEqualToItself() {
		Specimen specimen = new Specimen(
			new SpecimenId("INS-000001"), COLLECTION_EVENT_ID, Sex.MALE
		);

		assertTrue(specimen.equals(specimen));
	}

	// 異なる型のオブジェクトと等しくないことを検証
	@Test
	void isNotEqualToDifferentType() {
		Specimen specimen = new Specimen(
			new SpecimenId("INS-000001"), COLLECTION_EVENT_ID, Sex.MALE
		);

		Object other = "INS-000001";

		assertFalse(specimen.equals(other));
	}

	// nullと等しくないことを検証
	@Test
	void isNotEqualToNull() {
		Specimen specimen = new Specimen(
			new SpecimenId("INS-000001"), COLLECTION_EVENT_ID, Sex.MALE
		);

		assertFalse(specimen.equals(null));
	}
	//#endregion
}