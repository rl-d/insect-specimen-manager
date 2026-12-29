package io.github.rld.insectspecimenmanager.domain.repository;

import java.util.Optional;

import io.github.rld.insectspecimenmanager.domain.model.Specimen;
import io.github.rld.insectspecimenmanager.domain.model.SpecimenId;

/**
 * 標本の保存および取得を定義するインターフェース
 */
public interface SpecimenRepository {
	void save(Specimen specimen);
	Optional<Specimen> findById(SpecimenId id);
}
