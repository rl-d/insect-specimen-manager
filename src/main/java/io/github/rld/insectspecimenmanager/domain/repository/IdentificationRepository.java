package io.github.rld.insectspecimenmanager.domain.repository;

import java.util.List;
import java.util.Optional;

import io.github.rld.insectspecimenmanager.domain.model.Identification;
import io.github.rld.insectspecimenmanager.domain.model.IdentificationId;
import io.github.rld.insectspecimenmanager.domain.model.SpecimenId;

/**
 * 同定情報の保存および取得の契約を定義するインターフェース
 */
public interface IdentificationRepository {

	//#region Repository Methods
	/**
	 * 同定情報を保存
	 *
	 * @param identification 保存対象の同定情報
	 * @throws IllegalArgumentException 同定情報がnullの場合
	 */
	void save(Identification identification);

	/**
	 * 同定情報IDに基づいて同定情報を取得
	 *
	 * @param id 検索対象の同定情報ID
	 * @return 取得した同定情報, 存在しない場合は空のOptional
	 * @throws IllegalArgumentException 同定情報IDがnullの場合
	 */
	Optional<Identification> findById(IdentificationId id);

	/**
	 * 指定された標本IDに関連する同定情報をすべて取得
	 *
	 * <p>現在有効な同定情報および過去の同定情報を含む
	 * <p>取得結果の並び順は保証しない
	 *
	 * @param specimenId 検索対象の標本ID
	 * @return 同定情報のリスト, 存在しない場合は空のリスト
	 * @throws IllegalArgumentException 標本IDがnullの場合
	 */
	List<Identification> findBySpecimenId(SpecimenId specimenId);
	//#endregion
}