package io.github.rld.insectspecimenmanager.domain.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class SpecimenIdTest {

	//#region Positive Test Methods
	// 有効な値によって標本IDを生成できることを検証
	@Test
	void acceptsValidValue() {
		SpecimenId id = new SpecimenId("INS-000001");

		assertEquals("INS-000001", id.value());
	}
	//#endregion

	//#region Negative Test Methods
	// nullが拒否されることを検証
	@Test
	void rejectsNull() {
		assertThrows(
			IllegalArgumentException.class,
			() -> new SpecimenId(null)
		);
	}
	//#endregion

	//#region Equality Test Methods
	// 同じ値を持つ標本IDが等しいことを検証
	@Test
	void sameValuesAreEqual() {
		SpecimenId id = new SpecimenId("INS-000001");
		SpecimenId otherId = new SpecimenId("INS-000001");

		assertEquals(id, otherId);
	}

	// 前後の空白を除去した標本IDの値および同値性を検証
	@Test
	void normalizedValuesAreEqual() {
		SpecimenId id = new SpecimenId("INS-000001");
		SpecimenId otherId = new SpecimenId("  INS-000001  ");

		assertEquals("INS-000001", otherId.value());
		assertEquals(id, otherId);
		assertEquals(id.hashCode(), otherId.hashCode());
	}

	// 空文字列が拒否されることを検証
	@Test
	void rejectsEmptyValue() {
		assertThrows(
			IllegalArgumentException.class,
			() -> new SpecimenId("")
		);
	}

	// 空白のみの文字列が拒否されることを検証
	@Test
	void rejectsBlankValue() {
		assertThrows(
			IllegalArgumentException.class,
			() -> new SpecimenId("   ")
		);
	}

	// 異なる値を持つ標本IDが等しくないことを検証
	@Test
	void differentValuesAreNotEqual() {
		SpecimenId id = new SpecimenId("INS-000001");
		SpecimenId otherId = new SpecimenId("INS-000002");

		assertNotEquals(id, otherId);
	}
	//#endregion
}