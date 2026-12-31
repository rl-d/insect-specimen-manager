package io.github.rld.insectspecimenmanager.infrastructure.persistence;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

import io.github.rld.insectspecimenmanager.domain.model.*;
import io.github.rld.insectspecimenmanager.domain.repository.TaxonRepository;

// メモリ上での分類群の保存および取得を検証するクラス
class InMemoryTaxonRepositoryTest {

	//#region Test Data
	private static final TaxonId FAMILY_ID =
		new TaxonId(UUID.fromString("00000000-0000-0000-0000-000000000001"));

	private static final TaxonId GENUS_ID =
		new TaxonId(UUID.fromString("00000000-0000-0000-0000-000000000002"));

	private static final TaxonId OTHER_GENUS_ID =
		new TaxonId(UUID.fromString("00000000-0000-0000-0000-000000000003"));

	private static final TaxonId SPECIES_ID =
		new TaxonId(UUID.fromString("00000000-0000-0000-0000-000000000004"));

	private static final Taxon PROSOPOCOILUS =
		createTaxon(
			GENUS_ID,
			TaxonomicRank.GENUS,
			"Prosopocoilus",
			FAMILY_ID
		);

	private static final Taxon LUCANUS =
		createTaxon(
			OTHER_GENUS_ID,
			TaxonomicRank.GENUS,
			"Lucanus",
			FAMILY_ID
		);

	private static final Taxon LUCANIDAE =
		createTaxon(
			FAMILY_ID,
			TaxonomicRank.FAMILY,
			"Lucanidae",
			null
		);

	private static final Taxon PROSOPOCOILUS_INCLINATUS =
		createTaxon(
			SPECIES_ID,
			TaxonomicRank.SPECIES,
			"Prosopocoilus inclinatus",
			GENUS_ID
		);
	//#endregion

	//#region Fields
	private TaxonRepository repository;
	//#endregion

	//#region Setup Methods
	// 各テストの実行前にリポジトリを初期化
	@BeforeEach
	void setUp() {
		repository = new InMemoryTaxonRepository();
	}
	//#endregion

	//#region Positive Test Methods
	// 保存した分類群をIDに基づいて取得できることを検証
	@Test
	void savesAndFindsTaxon() {
		repository.save(PROSOPOCOILUS);
		TaxonId searchId = new TaxonId(GENUS_ID.value());

		assertEquals(Optional.of(PROSOPOCOILUS), repository.findById(searchId));
	}

	// 存在しない分類群の検索結果が空であることを検証
	@Test
	void returnsEmptyWhenNotFound() {
		repository.save(PROSOPOCOILUS);

		assertEquals(Optional.empty(), repository.findById(OTHER_GENUS_ID));
	}

	// 異なるIDを持つ複数の分類群を保存および取得できることを検証
	@Test
	void storesMultipleTaxa() {
		repository.save(PROSOPOCOILUS);
		repository.save(LUCANUS);

		assertEquals(Optional.of(PROSOPOCOILUS), repository.findById(GENUS_ID));
		assertEquals(Optional.of(LUCANUS), repository.findById(OTHER_GENUS_ID));
	}

	// 保存済みのIDを持つ分類群の情報が更新されることを検証
	@Test
	void updatesExistingTaxon() {
		repository.save(PROSOPOCOILUS);
		Taxon updatedTaxon = createTaxon(
			new TaxonId(GENUS_ID.value()),
			TaxonomicRank.GENUS,
			"Lucanus",
			FAMILY_ID
		);

		repository.save(updatedTaxon);
		Taxon retrievedTaxon =
			repository.findById(GENUS_ID).orElseThrow();

		assertEquals(updatedTaxon, retrievedTaxon);
		assertEquals(
			updatedTaxon.getScientificName(),
			retrievedTaxon.getScientificName()
		);
	}

	// 指定された親分類群の直接の子分類群のみを取得できることを検証
	@Test
	void findsDirectChildren() {
		repository.save(LUCANIDAE);
		repository.save(PROSOPOCOILUS);
		repository.save(LUCANUS);
		repository.save(PROSOPOCOILUS_INCLINATUS);
		List<Taxon> children = repository.findByParentTaxonId(FAMILY_ID);

		assertEquals(2, children.size());
		assertTrue(children.contains(PROSOPOCOILUS));
		assertTrue(children.contains(LUCANUS));
	}

	// 子分類群が存在しない場合に空のListが返されることを検証
	@Test
	void returnsEmptyWhenNoChildren() {
		repository.save(LUCANIDAE);
		repository.save(PROSOPOCOILUS);
		repository.save(PROSOPOCOILUS_INCLINATUS);

		List<Taxon> children =
			repository.findByParentTaxonId(SPECIES_ID);

		assertTrue(children.isEmpty());
	}
	//#endregion

	//#region Negative Test Methods
	// nullの分類群の保存が拒否されることを検証
	@Test
	void rejectsNullTaxon() {
		assertThrows(IllegalArgumentException.class,
			() -> repository.save(null)
		);
	}

	// nullの分類群IDによる検索が拒否されることを検証
	@Test
	void rejectsNullId() {
		repository.save(PROSOPOCOILUS);

		assertThrows(IllegalArgumentException.class,
			() -> repository.findById(null)
		);
	}

	// nullの親分類群IDによる検索が拒否されることを検証
	@Test
	void rejectsNullParentTaxonId() {
		assertThrows(
			IllegalArgumentException.class,
			() -> repository.findByParentTaxonId(null)
		);
	}
	//#endregion

	//#region Helper Methods
	// 指定された属性を持つ分類群を生成
	private static Taxon createTaxon(
		TaxonId id,
		TaxonomicRank rank,
		String scientificName,
		TaxonId parentTaxonId
	) {
		return new Taxon(
			id,
			rank,
			new ScientificName(scientificName),
			null,
			null,
			parentTaxonId
		);
	}
	//#endregion
}