package io.github.rld.insectspecimenmanager.domain.model;

import java.time.LocalDate;
import java.util.Optional;
import java.util.UUID;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

// 同定情報の生成条件, 現在の同定状態および同一性を検証するクラス
class IdentificationTest {

	//#region Test Data
	private static final IdentificationId IDENTIFICATION_ID =
		new IdentificationId(
			UUID.fromString("00000000-0000-0000-0000-000000000001")
		);

	private static final IdentificationId OTHER_IDENTIFICATION_ID =
		new IdentificationId(
			UUID.fromString("00000000-0000-0000-0000-000000000002")
		);

	private static final SpecimenId SPECIMEN_ID =
		new SpecimenId("INS-000001");

	private static final SpecimenId OTHER_SPECIMEN_ID =
		new SpecimenId("INS-000002");

	private static final TaxonId TAXON_ID =
		new TaxonId(
			UUID.fromString("00000000-0000-0000-0000-000000000003")
		);

	private static final TaxonId OTHER_TAXON_ID =
		new TaxonId(
			UUID.fromString("00000000-0000-0000-0000-000000000004")
		);
	//#endregion

	//#region Positive Tests
	// すべての属性を指定して同定情報を生成できることを検証
	@Test
	void acceptsCompleteIdentification() {
		Identification identification = createCompleteIdentification(IDENTIFICATION_ID);

		assertEquals(IDENTIFICATION_ID, identification.getId());
		assertEquals(SPECIMEN_ID, identification.getSpecimenId());
		assertEquals(TAXON_ID, identification.getTaxonId());
		assertEquals(Optional.ofNullable("テスト同定者"), identification.getIdentifiedBy());
		assertEquals(Optional.ofNullable(LocalDate.of(2026, 12, 28)),	identification.getIdentificationDate());
		assertEquals(Optional.ofNullable("cf."), identification.getQualifier());
		assertEquals(Optional.ofNullable("形態に基づく同定"), identification.getNotes());
		assertTrue(identification.isCurrent());
	}

	// 任意属性がすべてnullでも同定情報を生成できることを検証
	@Test
	void acceptsMissingOptionalAttributes() {
		Identification identification = createMinimalIdentification(OTHER_IDENTIFICATION_ID);

		assertEquals(OTHER_IDENTIFICATION_ID, identification.getId());
		assertEquals(OTHER_SPECIMEN_ID, identification.getSpecimenId());
		assertEquals(OTHER_TAXON_ID, identification.getTaxonId());

		assertTrue(identification.getIdentifiedBy().isEmpty());
		assertTrue(identification.getIdentificationDate().isEmpty());
		assertTrue(identification.getQualifier().isEmpty());
		assertTrue(identification.getNotes().isEmpty());
		assertFalse(identification.isCurrent());
	}

	// 文字列属性の前後の空白が除去されることを検証
	@Test
	void stripsSurroundingWhitespace() {
		Identification identification = new Identification(
			IDENTIFICATION_ID,
			SPECIMEN_ID,
			TAXON_ID,
			"  テスト同定者  ",
			LocalDate.of(2026, 12, 28),
			"  cf.  ",
			"  形態に基づく同定  ",
			true
		);

		assertEquals(Optional.of("テスト同定者"), identification.getIdentifiedBy());
		assertEquals(Optional.of("cf."), identification.getQualifier());
		assertEquals(Optional.of("形態に基づく同定"), identification.getNotes());
	}
	//#endregion

	//#region Negative Methods
	// 同定情報IDの欠損が拒否されることを検証
	@Test
	void rejectsNullId() {
		assertThrows(
			IllegalArgumentException.class,
			() -> createCompleteIdentification(null)
		);
	}

	// 標本IDの欠損が拒否されることを検証
	@Test
	void rejectsNullSpecimenId() {
		assertThrows(
			IllegalArgumentException.class,
			() -> new Identification(
				IDENTIFICATION_ID,
				null,
				TAXON_ID,
				"テスト同定者",
				LocalDate.of(2026, 12, 28),
				"cf.",
				"形態に基づく同定",
				true
			)
		);
	}

	// 分類群IDの欠損が拒否されることを検証
	@Test
	void rejectsNullTaxonId() {
		assertThrows(
			IllegalArgumentException.class,
			() -> new Identification(
				IDENTIFICATION_ID,
				SPECIMEN_ID,
				null,
				"テスト同定者",
				LocalDate.of(2026, 12, 28),
				"cf.",
				"形態に基づく同定",
				true
			)
		);
	}

	// 同定者への空文字列の指定が拒否されることを検証
	@Test
	void rejectsEmptyIdentifiedBy() {
		assertThrows(
			IllegalArgumentException.class,
			() -> new Identification(
				IDENTIFICATION_ID,
				SPECIMEN_ID,
				TAXON_ID,
				"",
				LocalDate.of(2026, 12, 28),
				"cf.",
				"形態に基づく同定",
				true
			)
		);
	}

	// 同定者への空白のみの文字列の指定が拒否されることを検証
	@Test
	void rejectsBlankIdentifiedBy() {
		assertThrows(
			IllegalArgumentException.class,
			() -> new Identification(
				IDENTIFICATION_ID,
				SPECIMEN_ID,
				TAXON_ID,
				"    ",
				LocalDate.of(2026, 12, 28),
				"cf.",
				"形態に基づく同定",
				true
			)
		);
	}

	// 同定限定詞への空文字列の指定が拒否されることを検証
	@Test
	void rejectsEmptyQualifier() {
		assertThrows(
			IllegalArgumentException.class,
			() -> new Identification(
				IDENTIFICATION_ID,
				SPECIMEN_ID,
				TAXON_ID,
				"テスト同定者",
				LocalDate.of(2026, 12, 28),
				"",
				"形態に基づく同定",
				true
			)
		);
	}

	// 同定限定詞への空白のみの文字列の指定が拒否されることを検証
	@Test
	void rejectsBlankQualifier() {
		assertThrows(
			IllegalArgumentException.class,
			() -> new Identification(
				IDENTIFICATION_ID,
				SPECIMEN_ID,
				TAXON_ID,
				"テスト同定者",
				LocalDate.of(2026, 12, 28),
				"    ",
				"形態に基づく同定",
				true
			)
		);
	}

	// 備考への空文字列の指定が拒否されることを検証
	@Test
	void rejectsEmptyNotes() {
		assertThrows(
			IllegalArgumentException.class,
			() -> new Identification(
				IDENTIFICATION_ID,
				SPECIMEN_ID,
				TAXON_ID,
				"テスト同定者",
				LocalDate.of(2026, 12, 28),
				"cf.",
				"",
				true
			)
		);
	}

	// 備考への空白のみの文字列の指定が拒否されることを検証
	@Test
	void rejectsBlankNotes() {
		assertThrows(
			IllegalArgumentException.class,
			() -> new Identification(
				IDENTIFICATION_ID,
				SPECIMEN_ID,
				TAXON_ID,
				"テスト同定者",
				LocalDate.of(2026, 12, 28),
				"cf.",
				"    ",
				true
			)
		);
	}
	//#endregion

	//#region Equality Tests
	// 属性が異なっていても同定情報IDが同じなら等しいことを検証
	@Test
	void sameIdWithDifferentInformationIsEqual() {
		Identification identification	   = createCompleteIdentification(IDENTIFICATION_ID);
		Identification otherIdentification = createMinimalIdentification(
			new IdentificationId(IDENTIFICATION_ID.value())
		);

		assertTrue(identification.equals(otherIdentification));
		assertEquals(identification.hashCode(), otherIdentification.hashCode());
	}

	// 属性が同じでも同定情報IDが異なれば等しくないことを検証
	@Test
	void differentIdsWithSameInformationAreNotEqual() {
		Identification identification	   = createCompleteIdentification(IDENTIFICATION_ID);
		Identification otherIdentification = createCompleteIdentification(OTHER_IDENTIFICATION_ID);

		assertFalse(identification.equals(otherIdentification));
	}

	// 同一インスタンスとの比較で等しいことを検証
	@Test
	void isEqualToItself() {
		Identification identification = createCompleteIdentification(IDENTIFICATION_ID);

		assertTrue(identification.equals(identification));
	}

	// 異なる型のオブジェクトと等しくないことを検証
	@Test
	void isNotEqualToDifferentType() {
		Identification identification = createCompleteIdentification(IDENTIFICATION_ID);
		Object other = IDENTIFICATION_ID;

		assertFalse(identification.equals(other));
	}

	// nullと等しくないことを検証
	@Test
	void isNotEqualToNull() {
		Identification identification = createCompleteIdentification(IDENTIFICATION_ID);

		assertFalse(identification.equals(null));
	}
	//#endregion

	//#region Helper Method
	// 全属性が設定された同定情報を生成
	private static Identification createCompleteIdentification(
		IdentificationId id
	) {
		return new Identification(
			id,
			SPECIMEN_ID,
			TAXON_ID,
			"テスト同定者",
			LocalDate.of(2026, 12, 28),
			"cf.",
			"形態に基づく同定",
			true
		);
	}

	// 必須属性のみが設定された同定情報を生成
	private static Identification createMinimalIdentification(
		IdentificationId id
	) {
		return new Identification(
			id,
			OTHER_SPECIMEN_ID,
			OTHER_TAXON_ID,
			null,
			null,
			null,
			null,
			false
		);
	}
	//#endregion
}