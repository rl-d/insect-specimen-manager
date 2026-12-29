package io.github.rld.insectspecimenmanager.domain.model;

import static io.github.rld.insectspecimenmanager.domain.model.DomainValidation.validateRequired;

import java.util.UUID;

/**
 * 採集イベントを識別するための不変なIDを表すクラス
 */
public record CollectionEventId(UUID value) {

	//#region Constructors
	/**
	 * 採集イベントIDの値を検証して生成
	 *
	 * @param  value	採集イベントIDのUUID値
	 * @throws IllegalArgumentException
	 * 					値がnullの場合
	 */
	public CollectionEventId {
		validateRequired(value, "採集イベントID");
	}
	//#endregion
}