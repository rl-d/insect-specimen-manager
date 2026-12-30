package io.github.rld.insectspecimenmanager.domain.repository;

import java.util.Optional;

import io.github.rld.insectspecimenmanager.domain.model.Specimen;
import io.github.rld.insectspecimenmanager.domain.model.SpecimenId;

/**
 * 標本の保存および取得の契約を定義するインターフェース
 */
public interface SpecimenRepository {

	//#region Repository Methods
	/**
	 * 標本を保存
	 *
	 * @param specimen 保存対象の標本
	 * @throws IllegalArgumentException 標本がnullの場合
	 */
	void save(Specimen specimen);

	/**
	 * 標本IDに基づいて標本を取得
	 *
	 * @param id 検索対象の標本ID
	 * @return 取得した標本, 存在しない場合は空のOptional
	 * @throws IllegalArgumentException 標本IDがnullの場合
	 */
	Optional<Specimen> findById(SpecimenId id);
	//#endregion
}