package io.github.rld.insectspecimenmanager.infrastructure.persistence;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import io.github.rld.insectspecimenmanager.domain.model.CollectionEvent;
import io.github.rld.insectspecimenmanager.domain.model.CollectionEventId;
import io.github.rld.insectspecimenmanager.domain.repository.CollectionEventRepository;

/**
 * 採集イベントをメモリ上で管理するリポジトリ実装クラス
 */
public final class InMemoryCollectionEventRepository implements CollectionEventRepository {

	//#region Fields
	private final Map<CollectionEventId, CollectionEvent> events = new HashMap<>();
	//#endregion

	//#region Repository Methods
	@Override
	public void save(CollectionEvent event) {
		if (event == null) {
			throw new IllegalArgumentException("採集イベントは必須です!");
		}

		events.put(event.getId(), event);
	}

	@Override
	public Optional<CollectionEvent> findById(CollectionEventId id) {
		if (id == null) {
			throw new IllegalArgumentException("採集イベントIDは必須です!");
		}

		return Optional.ofNullable(events.get(id));
	}
	//#endregion
}
