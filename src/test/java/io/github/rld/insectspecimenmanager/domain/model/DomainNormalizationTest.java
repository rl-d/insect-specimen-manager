package io.github.rld.insectspecimenmanager.domain.model;

import static io.github.rld.insectspecimenmanager.domain.model.DomainNormalization.normalizeText;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

// ドメインモデルの共通正規化処理を検証するクラス
class DomainNormalizationTest {

	//#region Positive Test Methods
	// nullが保持されることを検証
	@Test
	void preservesNull() {
		assertNull(normalizeText(null));
	}

	// 前後に空白を含まない文字列が保持されることを検証
	@Test
	void preservesUnpaddedText() {
		assertEquals("ノコギリクワガタ", normalizeText("ノコギリクワガタ"));
	}

	// 文字列の前後の空白が除去されることを検証
	@Test
	void stripsSurroundingWhitespace() {
		assertEquals("採集地", normalizeText(" \t　採集地　\n "));
	}

	// 文字列内部の空白および改行が保持されることを検証
	@Test
	void preservesInternalWhitespace() {
		assertEquals(
			"採集情報 1\n採集情報 2",
			normalizeText("  採集情報 1\n採集情報 2  ")
		);
	}
	//#endregion
}