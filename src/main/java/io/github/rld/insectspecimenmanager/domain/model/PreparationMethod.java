package io.github.rld.insectspecimenmanager.domain.model;

/**
 * 標本の作製方式を表す列挙型
 */
public enum PreparationMethod {
	/** 乾燥標本	 */ DRY,
	/** 液浸標本	 */ FLUID,
	/** プレパラート */ SLIDE,
	/** その他		 */ OTHER,
	/** 不明		 */ UNKNOWN
}
