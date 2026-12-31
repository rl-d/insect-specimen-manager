package io.github.rld.insectspecimenmanager.infrastructure.persistence;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import io.github.rld.insectspecimenmanager.domain.model.Taxon;
import io.github.rld.insectspecimenmanager.domain.model.TaxonId;
import io.github.rld.insectspecimenmanager.domain.repository.TaxonRepository;

/**
 * 分類群をメモリ上で管理するリポジトリ実装クラス
 */
public final class InMemoryTaxonRepository implements TaxonRepository {

	//#region Fields
	private final Map<TaxonId, Taxon> taxa = new HashMap<>();
	//#endregion

	//#region Repository Methods
	@Override
	public void save(Taxon taxon) {
		if (taxon == null) {
			throw new IllegalArgumentException("分類群は必須です!");
		}

		taxa.put(taxon.getId(), taxon);
	}

	@Override
	public Optional<Taxon> findById(TaxonId id) {
		if (id == null) {
			throw new IllegalArgumentException("分類群IDは必須です!");
		}

		return Optional.ofNullable(taxa.get(id));
	}

	@Override
	public List<Taxon> findByParentTaxonId(TaxonId parentTaxonId) {
		if (parentTaxonId == null) {
			throw new IllegalArgumentException("親分類群IDは必須です!");
		}

		List<Taxon> children = new ArrayList<>();

		for (Taxon taxon : taxa.values()) {
			if (taxon.getParentTaxonId().equals(Optional.of(parentTaxonId))) {
				children.add(taxon);
			}
		}

		return children;
	}
	//#endregion
}
