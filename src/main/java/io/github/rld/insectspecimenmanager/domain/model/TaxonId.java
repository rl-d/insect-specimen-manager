package io.github.rld.insectspecimenmanager.domain.model;

import static io.github.rld.insectspecimenmanager.domain.model.DomainValidation.validateRequired;

import java.util.UUID;

/**
 * 分類群を識別するための不変なIDを表すクラス
 */
public record TaxonId(UUID value) {

	//#region Constructors
	/**
	 * 分類群IDの値を検証して生成
	 *
	 * @param  value 分類群IDのUUID値
	 * @throws IllegalArgumentException
	 * 				 値がnullの場合
	 */
	public TaxonId {
		validateRequired(value, "分類群ID");
	}
	//#endregion
}
