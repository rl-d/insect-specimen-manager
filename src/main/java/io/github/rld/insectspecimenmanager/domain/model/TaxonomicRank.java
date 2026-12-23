package io.github.rld.insectspecimenmanager.domain.model;

/**
 * 分類階級を表す列挙型
 */
public enum TaxonomicRank {

	/** ドメイン	*/	DOMAIN,
	/** 界			*/	KINGDOM,
	/** 門			*/	PHYLUM,
	/** 亜門		*/	SUBPHYLUM,
	/** 上綱		*/	SUPERCLASS,
	/** 綱			*/	CLASS,
	/** 亜綱		*/	SUBCLASS,
	/** 下綱		*/	INFRACLASS,
	/** 上目		*/	SUPERORDER,
	/** 目			*/	ORDER,
	/** 亜目		*/	SUBORDER,
	/** 下目		*/	INFRAORDER,
	/** 上科		*/	SUPERFAMILY,
	/** 科			*/	FAMILY,
	/** 亜科		*/	SUBFAMILY,
	/** 族			*/	TRIBE,
	/** 亜族		*/	SUBTRIBE,
	/** 属			*/	GENUS,
	/** 亜属		*/	SUBGENUS,
	/** 種			*/	SPECIES,
	/** 亜種		*/	SUBSPECIES;
}
