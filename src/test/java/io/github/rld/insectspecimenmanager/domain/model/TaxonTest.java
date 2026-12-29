package io.github.rld.insectspecimenmanager.domain.model;

import java.util.Optional;
import java.util.UUID;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

// 分類群の生成条件, 親分類群の制約および同一性を検証するクラス
public class TaxonTest {

	//#region Test Data
	private static final TaxonId TAXON_ID_1 =
		new TaxonId(
			UUID.fromString("00000000-0000-0000-0000-000000000001")
		);

	private static final TaxonId TAXON_ID_2 =
		new TaxonId(
			UUID.fromString("00000000-0000-0000-0000-000000000002")
		);

	private static final TaxonId TAXON_ID_3 =
		new TaxonId(
			UUID.fromString("00000000-0000-0000-0000-000000000003")
		);
	//#endregion

	//#region Positive Test Methods
	// すべての属性を指定して分類群を生成できることを検証
	@Test
	void acceptsCompleteTaxon() {
		Taxon taxon = createCompleteTaxon(TAXON_ID_1);

		assertEquals(TAXON_ID_1, taxon.getId());
		assertEquals(TaxonomicRank.SPECIES, taxon.getRank());
		assertEquals("Prosopocoilus inclinatus", taxon.getScientificName().value());
		assertEquals(Optional.of("Author, 1900"), taxon.getAuthorship());
		assertEquals(Optional.of("ノコギリクワガタ"), taxon.getJapaneseName());
		assertEquals(Optional.of(TAXON_ID_2), taxon.getParentTaxonId());
	}

	// 任意属性がすべてnullでも分類群を生成できることを検証
	@Test
	void acceptsMissingOptionalAttributes() {
		Taxon taxon = createMinimalTaxon(TAXON_ID_2);

		assertEquals(TAXON_ID_2, taxon.getId());
		assertEquals(TaxonomicRank.SPECIES, taxon.getRank());
		assertEquals("Prosopocoilus inclinatus", taxon.getScientificName().value());

		assertTrue(taxon.getAuthorship().isEmpty());
		assertTrue(taxon.getJapaneseName().isEmpty());
		assertTrue(taxon.getParentTaxonId().isEmpty());
	}

	// 文字列属性の前後の空白が除去されることを検証
	@Test
	void stripsSurroundingWhitespace() {
		Taxon taxon = new Taxon(
			new TaxonId(
				UUID.fromString("00000000-0000-0000-0000-000000000001")
			),
			TaxonomicRank.SPECIES,
			new ScientificName("Prosopocoilus inclinatus"),
			"  Author, 1900  ",
			"  ノコギリクワガタ  ",
			null
		);

		assertEquals(Optional.of("Author, 1900"), taxon.getAuthorship());
		assertEquals(Optional.of("ノコギリクワガタ"), taxon.getJapaneseName());
	}
	//#endregion

	//#region Negative Methods
	// 分類群IDの欠損が拒否されることを検証
	@Test
	void rejectsNullId() {
		assertThrows(
			IllegalArgumentException.class,
			() -> createCompleteTaxon(null)
		);
	}

	// 分類階級の欠損が拒否されることを検証
	@Test
	void rejectsNullRank() {
		assertThrows(
			IllegalArgumentException.class,
			() -> new Taxon(
				TAXON_ID_1,
				null,
				new ScientificName("Prosopocoilus inclinatus"),
				"Author, 1900",
				"ノコギリクワガタ",
				TAXON_ID_2
			)
		);
	}

	// 学名の欠損が拒否されることを検証
	@Test
	void rejectsNullScientificName() {
		assertThrows(
			IllegalArgumentException.class,
			() -> new Taxon(
				TAXON_ID_1,
				TaxonomicRank.SPECIES,
				null,
				"Author, 1900",
				"ノコギリクワガタ",
				TAXON_ID_2
			)
		);
	}

	// 命名者および記載年への空文字列の指定が拒否されることを検証
	@Test
	void rejectsEmptyAuthorship() {
		assertThrows(
			IllegalArgumentException.class,
			() -> new Taxon(
				TAXON_ID_1,
				TaxonomicRank.SPECIES,
				new ScientificName("Prosopocoilus inclinatus"),
				"",
				"ノコギリクワガタ",
				TAXON_ID_2
			)
		);
	}

	// 命名者および記載年への空白のみの文字列の指定が拒否されることを検証
	@Test
	void rejectsBlankAuthorship() {
		assertThrows(
			IllegalArgumentException.class,
			() -> new Taxon(
				TAXON_ID_1,
				TaxonomicRank.SPECIES,
				new ScientificName("Prosopocoilus inclinatus"),
				"    ",
				"ノコギリクワガタ",
				TAXON_ID_2
			)
		);
	}

	// 和名への空文字列の指定が拒否されることを検証
	@Test
	void rejectsEmptyJapaneseName() {
		assertThrows(
			IllegalArgumentException.class,
			() -> new Taxon(
				TAXON_ID_1,
				TaxonomicRank.SPECIES,
				new ScientificName("Prosopocoilus inclinatus"),
				"Author, 1900",
				"",
				TAXON_ID_2
			)
		);
	}

	// 和名への空白のみの文字列の指定が拒否されることを検証
	@Test
	void rejectsBlankJapaneseName() {
		assertThrows(
			IllegalArgumentException.class,
			() -> new Taxon(
				TAXON_ID_1,
				TaxonomicRank.SPECIES,
				new ScientificName("Prosopocoilus inclinatus"),
				"Author, 1900",
				"    ",
				TAXON_ID_2
			)
		);
	}

	// 自身を親分類群として指定することが拒否されることを検証
	@Test
	void rejectsSelfParent() {
		assertThrows(
			IllegalArgumentException.class,
			() -> new Taxon(
				TAXON_ID_1,
				TaxonomicRank.SPECIES,
				new ScientificName("Prosopocoilus inclinatus"),
				"Author, 1900",
				null,
				new TaxonId(TAXON_ID_1.value())
			)
		);
	}
	//#endregion

	//#region Equality Methods
	// 属性が異なっていても分類群IDが同じなら等しいことを検証
	@Test
	void sameIdWithDifferentInformationIsEqual() {
		Taxon taxon 	 = createCompleteTaxon(TAXON_ID_1);
		Taxon otherTaxon = createMinimalTaxon(new TaxonId(TAXON_ID_1.value()));

		assertEquals(taxon, otherTaxon);
		assertEquals(taxon.hashCode(), otherTaxon.hashCode());
	}

	// 属性が同じでも分類群IDが異なれば等しくないことを検証
	@Test
	void differentIdsWithSameInformationAreNotEqual() {
		Taxon taxon 	 = createCompleteTaxon(TAXON_ID_1);
		Taxon otherTaxon = createCompleteTaxon(TAXON_ID_3);

		assertNotEquals(taxon, otherTaxon);
	}

	// 同一インスタンスとの比較で等しいことを検証
	@Test
	void isEqualToItself() {
		Taxon taxon = createCompleteTaxon(TAXON_ID_1);

		assertTrue(taxon.equals(taxon));
	}

	// 異なる型のオブジェクトと等しくないことを検証
	@Test
	void isNotEqualToDifferentType() {
		Taxon  taxon = createCompleteTaxon(TAXON_ID_1);
		Object other = TAXON_ID_1;

		assertFalse(taxon.equals(other));
	}

	// nullと等しくないことを検証
	@Test
	void isNotEqualToNull() {
		Taxon taxon = createCompleteTaxon(TAXON_ID_1);

		assertFalse(taxon.equals(null));
	}
	//#endregion

	//#region Helper Methods
	// 全属性が設定された分類群を生成
	private static Taxon createCompleteTaxon(
		TaxonId id
	) {
		return new Taxon(
			id,
			TaxonomicRank.SPECIES,
			new ScientificName("Prosopocoilus inclinatus"),
			"Author, 1900",
			"ノコギリクワガタ",
			TAXON_ID_2
		);
	}

	// 必須属性のみが設定された分類群を生成
	private static Taxon createMinimalTaxon(
		TaxonId id
	) {
		return new Taxon(
			id,
			TaxonomicRank.SPECIES,
			new ScientificName("Prosopocoilus inclinatus"),
			null,
			null,
			null
		);
	}
	//#endregion
}
