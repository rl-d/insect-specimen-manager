package io.github.rld.insectspecimenmanager.domain.model;

import java.util.UUID;

/**
 * 同定情報を一意に識別するIDを表すクラス
 *
 * @param value 同定情報IDのUUID値
 */
public record IdentificationId(UUID value) {

	/**
	 * 同定情報IDの値を検証して生成
	 *
	 * @param  value 同定情報IDのUUID値
	 * @throws IllegalArgumentException
	 * 				 値がnullの場合
	 */
	public IdentificationId {
		if (value == null) {
			throw new IllegalArgumentException(
				"同定情報IDは必須です!"
			);
		}
	}
}
