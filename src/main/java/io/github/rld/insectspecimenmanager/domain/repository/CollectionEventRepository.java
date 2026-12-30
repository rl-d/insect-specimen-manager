package io.github.rld.insectspecimenmanager.domain.repository;

import java.util.Optional;

import io.github.rld.insectspecimenmanager.domain.model.CollectionEvent;
import io.github.rld.insectspecimenmanager.domain.model.CollectionEventId;

/**
 * 採集イベントの保存および取得の契約を定義するインターフェース
 */
public interface CollectionEventRepository {

	//#region Repository Methods
	/**
	 * 採集イベントを保存
	 *
	 * @param event 保存対象の採集イベント
	 * @throws IllegalArgumentException 採集イベントがnullの場合
	 */
	void save(CollectionEvent event);

	/**
	 * 採集イベントIDに基づいて標本を取得
	 *
	 * @param id 検索対象の採集イベントID
	 * @return 取得した採集イベント, 存在しない場合は空のOptional
	 * @throws IllegalArgumentException 採集イベントIDがnullの場合
	 */
	Optional<CollectionEvent> findById(CollectionEventId id);
	//#endregion
}
