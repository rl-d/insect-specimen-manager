package io.github.rld.insectspecimenmanager.domain.model;

import static io.github.rld.insectspecimenmanager.domain.model.DomainNormalization.normalizeText;
/**
 * 昆虫標本を識別するための不変なIDを表すクラス
 */
public record SpecimenId(String value) {

	//#region Constructors
	/**
	 * 標本IDの値を検証して生成
	 *
	 * @param  value 標本IDの文字列値
	 * @throws IllegalArgumentException
	 * 				 値がnull，空文字列，または空白のみの場合
	 */
	public SpecimenId {
		if (
			value == null ||
			value.isBlank()
		) {
			throw new IllegalArgumentException(
				"標本IDは必須です!"
			);
		}
		value = normalizeText(value);
	}
	//#endregion
}