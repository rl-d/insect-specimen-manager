package io.github.rld.insectspecimenmanager.domain.model;

/**
 * 標本管理状態を表す列挙型
 */
public enum SpecimenStatus {
	/** 現存 */	IN_COLLECTION,
	/** 廃棄 */ DISCARDED,
	/** 紛失 */ LOST,
	/** 譲渡 */ TRANSFERRED,
	/** 不明 */ UNKNOWN
}
