package io.github.rld.insectspecimenmanager.domain.model;

import java.util.Optional;

/**
 * 生物の分類群を表すクラス
 */
public final class Taxon {

	/** 分類群を一意に識別するID */
	private final TaxonId 		 id;

	/** 分類階級 */
	private final TaxonomicRank	 rank;

	/** 分類群の学名 */
	private final ScientificName scientificName;

	/** 学名の命名者および記載年 */
	private final String		 authorship;

	/** 分類群の和名 */
	private final String 		 japaneseName;

	/** 親分類群のID */
	private final TaxonId		 parentTaxonId;

	/**
	 * 分類群の属性を検証して生成
	 *
	 * @param  id			  分類群ID
	 * @param  rank			  分類階級
	 * @param  scientificName 学名
	 * @param  authorship	  命名者および記載年
	 * @param  japaneseName	  和名
	 * @param  parentTaxonId  親分類群ID
	 * @throws IllegalArgumentException
	 *						  必須属性がnullの場合,
	 *						  文字列属性が空文字列または空白のみの場合,
	 *						  自身を親分類群として指定した場合
	 */
	public Taxon(
		TaxonId			id,
		TaxonomicRank	rank,
		ScientificName	scientificName,
		String			authorship,
		String			japaneseName,
		TaxonId			parentTaxonId
	) {
		if (id == null) {
			throw new IllegalArgumentException(
				"分類群IDは必須です!"
			);
		}

		if (rank == null) {
			throw new IllegalArgumentException(
				"分類階級は必須です!"
			);
		}

		if (scientificName == null) {
			throw new IllegalArgumentException(
				"学名は必須です!"
			);
		}

		validateOptionalText(authorship,   "学名の命名者および記載年");
		validateOptionalText(japaneseName, "和名");

		if (id.equals(parentTaxonId)) {
			throw new IllegalArgumentException(
				"自身を親分類群として指定することはできません!"
			);
		}

		this.id				= id;
		this.rank			= rank;
		this.scientificName = scientificName;
		this.authorship		= authorship;
		this.japaneseName	= japaneseName;
		this.parentTaxonId	= parentTaxonId;
	}

	/**
	 * 任意の文字列属性が空文字列または空白のみでないことを検証
	 *
	 * @param value 検証対象の文字列
	 * @param fieldName エラーメッセージに使用する属性名
	 * @throws IllegalArgumentException 値が空文字列または空白のみの場合
	 */
	private static void validateOptionalText(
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

	/**
	 * 分類群IDを取得
	 *
	 * @return 分類群ID
	 */
	public TaxonId getId() {
		return id;
	}

	/**
	 * 分類階級を取得
	 *
	 * @return 分類階級
	 */
	public TaxonomicRank getRank() {
		return rank;
	}

	/**
	 * 学名を取得
	 *
	 * @return 学名
	 */
	public ScientificName getScientificName() {
		return scientificName;
	}

	/**
	 * 命名者および記載年を取得
	 *
	 * @return 命名者および記載年, 不明の場合は空のOptional
	 */
	public Optional<String> getAuthorship() {
		return Optional.ofNullable(authorship);
	}

	/**
	 * 和名を取得
	 *
	 * @return 和名, 未設定の場合は空のOptional
	 */
	public Optional<String> getJapaneseName() {
		return Optional.ofNullable(japaneseName);
	}

	/**
	 * 親分類群IDを取得
	 *
	 * @return 親分類群ID, 未設定の場合は空のOptional
	 */
	public Optional<TaxonId> getParentTaxonId() {
		return Optional.ofNullable(parentTaxonId);
	}

	/**
	 * 分類群IDに基づいて分類群の同一性を判定
	 *
	 * @param obj 比較対象のオブジェクト
	 * @return	  同じ分類群IDを持つ分類群の場合はtrue, それ以外はfalse
	 */
	@Override
	public boolean equals(Object obj) {
		if (this == obj) {
			return true;
		}

		if (!(obj instanceof Taxon other)) {
			return false;
		}

		return id.equals(other.id);
	}

	/**
	 * 分類群IDに基づいてハッシュ値を算出
	 *
	 * @return 分類群のハッシュ値
	 */
	@Override
	public int hashCode() {
		return id.hashCode();
	}
}
