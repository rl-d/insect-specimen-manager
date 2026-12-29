package io.github.rld.insectspecimenmanager.domain.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

// 学名の生成条件, 正規化および同値性を検証するクラス
class ScientificNameTest {

	//#region Test Methods
	// 有効な学名を生成できることを検証
	@Test
	void acceptsValidScientificName() {
		ScientificName scientificName = new ScientificName("Lucanidae");

		assertEquals(scientificName.value(), "Lucanidae");
	}

	// 学名内部の空白が保持されることを検証
	@Test
	void preservesInternalWhitespace() {
		ScientificName scientificName = new ScientificName("Prosopocoilus inclinatus");

		assertEquals("Prosopocoilus inclinatus", scientificName.value());
	}

	// 学名前後の空白が除去されることを検証
	@Test
	void stripsSurroundingWhitespace() {
		ScientificName scientificName = new ScientificName("  Lucanidae  ");

		assertEquals("Lucanidae", scientificName.value());
	}
	//#endregion

	//#region Negative Methods
	// nullが拒否されることを検証
	@Test
	void rejectsNull() {
		assertThrows(
			IllegalArgumentException.class,
			() -> new ScientificName(null)
		);
	}

	// 空文字列が拒否されることを検証
	@Test
	void rejectsEmptyString() {
		assertThrows(
			IllegalArgumentException.class,
			() -> new ScientificName("")
		);
	}

	// 空白のみの文字列が拒否されることを検証
	@Test
	void rejectsBlankString() {
		assertThrows(
			IllegalArgumentException.class,
			() -> new ScientificName("   ")
		);
	}
	//#endregion

	//#region Equality Methods
	// 同じ学名の同値性とハッシュ値の整合性を検証
	@Test
	void sameValuesAreEqual() {
		ScientificName scientificName	   = new ScientificName("Lucanidae");
		ScientificName otherScientificName = new ScientificName("Lucanidae");

		assertEquals(scientificName, otherScientificName);
		assertEquals(scientificName.hashCode(), otherScientificName.hashCode());
	}

	// 異なる学名が等しくないことを検証
	@Test
	void differentValuesAreNotEqual() {
		ScientificName scientificName	   = new ScientificName("Lucanidae");
		ScientificName otherScientificName = new ScientificName("Prosopocoilus inclinatus");

		assertNotEquals(scientificName, otherScientificName);
	}

	// 正規化後の学名の同値性を検証
	@Test
	void normalizedValuesAreEqual() {
		ScientificName scientificName	   = new ScientificName("Lucanidae");
		ScientificName otherScientificName = new ScientificName(" Lucanidae ");

		assertEquals(scientificName, otherScientificName);
	}
	//#endregion
}