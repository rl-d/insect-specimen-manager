package io.github.rld.insectspecimenmanager.domain.model;

import static io.github.rld.insectspecimenmanager.domain.model.DomainValidation.validateRequired;

import java.util.UUID;

/**
 * 同定情報を一意に識別するIDを表すクラス
 */
public record IdentificationId(UUID value) {

	//#region Constructors
	/**
	 * 同定情報IDの値を検証して生成
	 *
	 * @param  value 同定情報IDのUUID値
	 * @throws IllegalArgumentException
	 * 				 値がnullの場合
	 */
	public IdentificationId {
		validateRequired(value, "同定情報ID");
	}
	//#endregion
}
