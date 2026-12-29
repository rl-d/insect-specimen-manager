package io.github.rld.insectspecimenmanager.domain.model;

import java.util.UUID;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

// 同定情報IDの生成条件および同値性を検証するクラス
class IdentificationIdTest {

	//#region Test Data
	private static final UUID UUID0
		= UUID.fromString("00000000-0000-0000-0000-000000000001");

	private static final UUID UUID1
		= UUID.fromString("00000000-0000-0000-0000-000000000002");
	//#endregion

	//#region Positive Test Methods
	// 有効なUUIDによって同定情報IDを生成できることを検証
	@Test
	void acceptsValidUuid() {
		IdentificationId id = new IdentificationId(UUID0);

		assertEquals(UUID0, id.value());
	}
	//#endregion

	//#region Negative Test Methods
	// nullが拒否されることを検証
	@Test
	void rejectsNull() {
		assertThrows(
			IllegalArgumentException.class,
			() -> new IdentificationId(null)
		);
	}
	//#endregion

	//#region Eqaulity Methods
	// 同じUUIDを持つIDの同値性とハッシュ値の整合性を検証
	@Test
	void sameValuesAreEqual() {
		IdentificationId id		 = new IdentificationId(UUID0);
		IdentificationId otherId = new IdentificationId(UUID0);

		assertEquals(id, otherId);
		assertEquals(id.hashCode(), otherId.hashCode());
	}

	// 異なるUUIDを持つIDが等しくないことを検証
	@Test
	void differentValuesAreNotEqual() {
		IdentificationId id		 = new IdentificationId(UUID0);
		IdentificationId otherId = new IdentificationId(UUID1);

		assertNotEquals(id, otherId);
	}
	//#endregion
}