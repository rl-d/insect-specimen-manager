package io.github.rld.insectspecimenmanager.domain.model;

/**
 * ドメインモデルの共通正規化処理を提供するクラス
 */
final class DomainNormalization {

	//#region Constructors
	/**
	 * インスタンスの生成を禁止
	 */
	private DomainNormalization() {}
	//#endregion

	//#region Normalization Methods
	/**
	 * 文字列の前後の空白を除去
	 *
	 * @param value 正規化対象の文字列
	 * @return 正規化後の文字列, nullの場合はnull
	 */
	static String normalizeText(String value) {
		return value == null ? null : value.strip();
	}
	//#endregion
}