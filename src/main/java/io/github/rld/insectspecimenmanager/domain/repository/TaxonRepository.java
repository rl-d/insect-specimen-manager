package io.github.rld.insectspecimenmanager.domain.repository;

import java.util.List;
import java.util.Optional;

import io.github.rld.insectspecimenmanager.domain.model.Taxon;
import io.github.rld.insectspecimenmanager.domain.model.TaxonId;

/**
 * 分類群の保存および取得の契約を定義するインターフェース
 */
public interface TaxonRepository {

	//#region Repository Methods
	/**
	 * 分類群を保存
	 *
	 * @param taxon 保存対象の分類群
	 * @throws IllegalArgumentException 分類群がnullの場合
	 */
	void save(Taxon taxon);

	/**
	 * 分類群IDに基づいて分類群を取得
	 *
	 * @param id 検索対象の分類群ID
	 * @return 取得した分類群, 存在しない場合は空のOptional
	 * @throws IllegalArgumentException 分類群IDがnullの場合
	 */
	Optional<Taxon> findById(TaxonId id);

	/**
	 * 指定された親分類群IDを持つ直接の子分類群を取得
	 *
	 * <p>孫以下の分類群は検索対象に含めない
	 * <p>取得結果の並び順は保証しない
	 *
	 * @param parentTaxonId 検索対象の親分類群ID
	 * @return 子分類群のリスト, 該当する分類群が存在しない場合は空のリスト
	 * @throws IllegalArgumentException 親分類群IDがnullの場合
	 */
	List<Taxon> findByParentTaxonId(TaxonId parentTaxonId);
	//#endregion
}

