package io.github.rld.insectspecimenmanager.infrastructure.persistence;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import io.github.rld.insectspecimenmanager.domain.model.Identification;
import io.github.rld.insectspecimenmanager.domain.model.IdentificationId;
import io.github.rld.insectspecimenmanager.domain.model.SpecimenId;
import io.github.rld.insectspecimenmanager.domain.repository.IdentificationRepository;

/**
 * 同定情報をメモリ上で管理するリポジトリ実装クラス
 */
public final class InMemoryIdentificationRepository implements IdentificationRepository {

	//#region Fields
	private final Map<IdentificationId, Identification> identifications =
		new HashMap<>();
	//#endregion

	//#region Repository Methods
	@Override
	public void save(Identification identification) {
		if (identification == null) {
			throw new IllegalArgumentException("同定情報は必須です!");
		}

		identifications.put(identification.getId(), identification);
	}

	@Override
	public Optional<Identification> findById(IdentificationId id) {
		if (id == null) {
			throw new IllegalArgumentException("同定情報IDは必須です!");
		}

		return Optional.ofNullable(identifications.get(id));
	}

	@Override
	public List<Identification> findBySpecimenId(SpecimenId specimenId) {
		if (specimenId == null) {
			throw new IllegalArgumentException("標本IDは必須です!");
		}

		List<Identification> matchingIdentifications = new ArrayList<>();

		for (Identification identification : identifications.values()) {
			if (identification.getSpecimenId().equals(specimenId)) {
				matchingIdentifications.add(identification);
			}
		}

		return matchingIdentifications;
	}
	//#endregion
}
