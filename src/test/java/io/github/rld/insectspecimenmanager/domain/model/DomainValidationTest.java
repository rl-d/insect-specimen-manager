package io.github.rld.insectspecimenmanager.domain.model;

import static io.github.rld.insectspecimenmanager.domain.model.DomainValidation.validateRequired;
import static io.github.rld.insectspecimenmanager.domain.model.DomainValidation.validateOptionalText;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

// ドメインモデルの共通検証処理を検証するクラス
class DomainValidationTest {

	//#region Positive Test Methods
	// nullでない必須属性が許容されることを検証
	@Test
	void acceptsNonNullRequiredValue() {
		assertDoesNotThrow(
			() -> validateRequired(new Object(), "標本ID")
		);
	}
	//#endregion

	//#region Negative Test Methods
	// 必須属性へのnullの指定が拒否されることを検証
	@Test
	void rejectsNullRequiredValue() {
		IllegalArgumentException exception = assertThrows(
			IllegalArgumentException.class,
			() -> validateRequired(null, "標本ID")
		);

		assertEquals("標本IDは必須です!", exception.getMessage());
	}

	// 必須属性のnull検証で空文字列が許容されることを検証
	@Test
	void acceptsEmptyRequiredValue() {
		assertDoesNotThrow(
			() -> validateRequired("", "標本ID")
		);
	}

	// 必須属性のnull検証で空白のみの文字列が許容されることを検証
	@Test
	void acceptsBlankRequiredValue() {
		assertDoesNotThrow(
			() -> validateRequired("    ", "標本ID")
		);
	}

	// 任意文字列へのnullの指定が許容されることを検証
	@Test
	void acceptsNullOptionalText() {
		assertDoesNotThrow(
			() -> validateOptionalText(null, "採集地")
		);
	}

	// 空白のみではない任意文字列が許容されることを検証
	@Test
	void acceptsNonBlankOptionalText() {
		assertDoesNotThrow(
			() -> validateOptionalText(
				"東京都八王子市高尾",
				"採集地"
			)
		);
	}

	// 任意文字列への空文字列の指定が拒否されることを検証
	@Test
	void rejectsEmptyOptionalText() {
		IllegalArgumentException exception = assertThrows(
			IllegalArgumentException.class,
			() -> validateOptionalText("", "採集地")
		);

		assertEquals("採集地は空にできません!", exception.getMessage());
	}

	// 任意文字列への空白のみの文字列の指定が拒否されることを検証
	@Test
	void rejectsBlankOptionalText() {
		IllegalArgumentException exception = assertThrows(
			IllegalArgumentException.class,
			() -> validateOptionalText("    ", "採集地")
		);

		assertEquals("採集地は空にできません!", exception.getMessage());
	}
	//#endregion
}