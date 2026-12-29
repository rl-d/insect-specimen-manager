package io.github.rld.insectspecimenmanager.domain.model;

/**
 * 標本の作製進捗を表す列挙型
 */
public enum PreparationStatus {
	/** 未処理			 */	UNPREPARED,
	/** 冷凍中			 */	FROZEN,
	/** 軟化中			 */	RELAXING,
	/** 展足中			 */	POSITIONING_LEGS,
	/** 展翅中			 */	SPREADING_WINGS,
	/** その他作製作業中 */	PREPARING,
	/** 乾燥中			 */	DRYING,
	/** 作成完了		 */	COMPLETED,
	/** 不明			 */	UNKNOWN
}
