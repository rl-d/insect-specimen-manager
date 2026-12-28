package io.github.rld.insectspecimenmanager.domain.model;

/**
 * ドメインモデルの共通検証処理を提供するクラス
 */
final class DomainValidation {

	//#region Constructors
	/**
	 * インスタンスの生成を禁止
	 */
	private DomainValidation() {}
	//#endregion

	//#region Validation Methods
	/**
	 * 必須属性がnullでないことを検証
	 *
	 * @param  value	 検証対象のオブジェクト
	 * @param  fieldName エラーメッセージに使用する属性名
	 * @throws IllegalArgumentException
	 *					 値がnullの場合
	*/
	static void validateRequired(
		Object value,
		String fieldName
	) {
		if (value == null) {
			throw new IllegalArgumentException(
				fieldName + "は必須です!"
			);
		}
	}

	/**
	 * 任意の文字列が空文字列または空白のみでないことを検証
	*
	* @param  value 	 検証対象の文字列
	* @param  fieldName エラーメッセージに使用する属性名
	* @throws IllegalArgumentException
	* 					 値が空文字列または空白のみの場合
	*/
	static void validateOptionalText(
		String value,
		String fieldName
	) {
		if (
			value != null &&
			value.isBlank()
		) {
			throw new IllegalArgumentException(
				fieldName + "は空にできません!"
			);
		}
	}
	//#endregion
}
