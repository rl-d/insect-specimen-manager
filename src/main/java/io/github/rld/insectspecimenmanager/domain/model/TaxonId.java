package io.github.rld.insectspecimenmanager.domain.model;

import java.util.UUID;

/**
 * 分類群を識別するための不変なIDを表すクラス
 *
 * @param value 分類群IDのUUID値
 */
public record TaxonId(UUID value) {

	/**
	 * 分類群IDの値を検証して生成
	 *
	 * @param  value 分類群IDのUUID値
	 * @throws IllegalArgumentException
	 * 				 値がnullの場合
	 */
	public TaxonId {
		if (value == null) {
			throw new IllegalArgumentException(
				"分類群IDは必須です!"
			);
		}
	}
}
