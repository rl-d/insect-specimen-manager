package io.github.rld.insectspecimenmanager.domain.model;

/**
 * 学名の値を表すクラス
 */
public record ScientificName(String value) {

	//#region Constructors
	/**
	 * 学名の値を検証して生成
	 *
	 * @param  value 学名を表す文字列
	 * @throws IllegalArgumentException
	 * 				 値がnull，空文字列，または空白のみの場合
	 */
	public ScientificName{
		if (
			value == null ||
			value.isBlank()
		) {
			throw new IllegalArgumentException(
				"学名は必須です!"
			);
		}
		value = value.strip();
	}
	//#endregion
}