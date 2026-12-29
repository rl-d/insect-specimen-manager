package io.github.rld.insectspecimenmanager.domain.model;

import java.util.UUID;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

// 分類群IDの生成条件と同値性を検証するクラス
class TaxonIdTest {

	//#region Test Data
	// テスト用のUUID
	private static final UUID UUID_VALUE =
		UUID.fromString("00000000-0000-0000-0000-000000000001");

	// 比較用の異なるUUID
	private static final UUID OTHER_UUID_VALUE =
		UUID.fromString("00000000-0000-0000-0000-000000000002");
	//#endregion

	//#region Positive Test Methods
	// 有効なUUIDによって分類群IDを生成できることを検証
	@Test
	void acceptsValidUuid() {
		TaxonId id = new TaxonId(UUID_VALUE);

		assertEquals(UUID_VALUE, id.value());
	}
	//#endregion

	//#region Negative Test Methods
	// nullが拒否されることを検証
	@Test
	void rejectsNull() {
		assertThrows(
			IllegalArgumentException.class,
			() -> new TaxonId(null)
		);
	}
	//#endregion

	//#region Equality Test Methods
	// 同じ値を持つ分類群IDの同値性とハッシュ値を検証
	@Test
	void sameValuesAreEqual() {
		TaxonId first  = new TaxonId(UUID_VALUE);
		TaxonId second = new TaxonId(
			UUID.fromString(UUID_VALUE.toString())
		);

		assertEquals(first, second);
		assertEquals(first.hashCode(), second.hashCode());
	}

	// 異なる値を持つ分類群IDが等しくないことを検証
	@Test
	void differentValuesAreNotEqual() {
		TaxonId first  = new TaxonId(UUID_VALUE);
		TaxonId second = new TaxonId(OTHER_UUID_VALUE);

		assertNotEquals(first, second);
	}
	//#endregion
}