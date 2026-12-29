package io.github.rld.insectspecimenmanager.domain.model;

import static io.github.rld.insectspecimenmanager.domain.model.DomainNormalization.normalizeText;
import static io.github.rld.insectspecimenmanager.domain.model.DomainValidation.validateOptionalText;
import static io.github.rld.insectspecimenmanager.domain.model.DomainValidation.validateRequired;

import java.util.Optional;

/**
 * 生物の分類群を表すクラス
 */
public final class Taxon {

	//#region Fields
	private final TaxonId 		 id;
	private final TaxonomicRank	 rank;
	private final ScientificName scientificName;
	private final String		 authorship;
	private final String 		 japaneseName;
	private final TaxonId		 parentTaxonId;
	//#endregion

	//#region Constructors
	/**
	 * 分類群の属性を検証して生成
	 *
	 * @param  id 分類群ID
	 * @param  rank 分類階級
	 * @param  scientificName 学名
	 * @param  authorship 命名者および記載年
	 * @param  japaneseName 和名
	 * @param  parentTaxonId 親分類群ID
	 * @throws IllegalArgumentException
	 *			必須属性がnullの場合,
	 *			文字列属性が空文字列または空白のみの場合,
	 *			自身を親分類群として指定した場合
	 */
	public Taxon(
		TaxonId	id,
		TaxonomicRank rank,
		ScientificName scientificName,
		String authorship,
		String japaneseName,
		TaxonId parentTaxonId
	) {
		validateRequired(id, "分類群ID");
		validateRequired(rank, "分類階級");
		validateRequired(scientificName, "学名");

		validateOptionalText(authorship, "学名の命名者および記載年");
		validateOptionalText(japaneseName, "和名");

		if (id.equals(parentTaxonId)) {
			throw new IllegalArgumentException(
				"自身を親分類群として指定することはできません!"
			);
		}

		this.id = id;
		this.rank = rank;
		this.scientificName = scientificName;
		this.authorship	= normalizeText(authorship);
		this.japaneseName = normalizeText(japaneseName);
		this.parentTaxonId = parentTaxonId;
	}
	//#endregion

	//#region Getters
	public TaxonId getId() { return id;	}
	public TaxonomicRank getRank() { return rank; }
	public ScientificName getScientificName() {	return scientificName; }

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
	//#endregion

	//#region Object Methods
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
	//#endregion
}
