package io.github.rld.insectspecimenmanager.infrastructure.persistence;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import io.github.rld.insectspecimenmanager.domain.model.Specimen;
import io.github.rld.insectspecimenmanager.domain.model.SpecimenId;
import io.github.rld.insectspecimenmanager.domain.repository.SpecimenRepository;

/**
 * 標本をメモリ上で管理するリポジトリ実装クラス
 */
public final class InMemorySpecimenRepository implements SpecimenRepository {

	//#region Fields
	private final Map<SpecimenId, Specimen> specimens = new HashMap<>();
	//#endregion

	//#region Repository Methods
	@Override
	public void save(Specimen specimen) {
		if (specimen == null) {
			throw new IllegalArgumentException("標本は必須です!");
		}

		specimens.put(specimen.getId(), specimen);
	}

	@Override
	public Optional<Specimen> findById(SpecimenId id) {
		if (id == null) {
			throw new IllegalArgumentException("標本IDは必須です!");
		}
		return Optional.ofNullable(specimens.get(id));
	}
	//#endregion
}
