package io.github.rld.insectspecimenmanager.domain.model;

import java.util.UUID;

/**
 * 採集イベントを識別するための不変なIDを表すクラス
 *
 * @param value 採集イベントIDのUUID値
 */
public record CollectionEventId(UUID value) {

	/**
	 * 採集イベントIDの値を検証して生成
	 *
	 * @param  value	採集イベントIDのUUID値
	 * @throws IllegalArgumentException
	 * 					値がnullの場合
	 */
	public CollectionEventId {
		if (value == null) {
			throw new IllegalArgumentException(
				"採集イベントIDは必須です!"
			);
		}
	}
}