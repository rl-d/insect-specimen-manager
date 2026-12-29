package io.github.rld.insectspecimenmanager.domain.model;

import static io.github.rld.insectspecimenmanager.domain.model.DomainNormalization.normalizeText;
import static io.github.rld.insectspecimenmanager.domain.model.DomainValidation.validateOptionalText;
import static io.github.rld.insectspecimenmanager.domain.model.DomainValidation.validateRequired;

import java.util.Optional;

/**
 * 1個体の昆虫標本を表すクラス
 */
public final class Specimen {

	//#region Fields
	private final SpecimenId id;
	private final CollectionEventId collectionEventId;
	private final Sex sex;
	private final SpecimenStatus status;
	private final PreparationStatus preparationStatus;
	private final PreparationMethod preparationMethod;
	private final String condition;
	private final String notes;

	//#endregion

	//#region Constructors
	/**
	 * 標本の属性を検証して生成
	 *
	 * @param id 標本ID
	 * @param collectionEventId 採集イベントID
	 * @param sex 性別
	 * @param status 標本管理状態
	 * @param preparationStatus 作製進捗
	 * @param preparationMethod 作製方式
	 * @param condition 標本状態
	 * @param notes 備考
	 *
	 * @throws IllegalArgumentException
	 *		必須属性がnullの場合,
	*		文字列属性が空文字列または空白のみの場合
	*/
	public Specimen(
		SpecimenId id,
		CollectionEventId collectionEventId,
		Sex sex,
		SpecimenStatus status,
		PreparationStatus preparationStatus,
		PreparationMethod preparationMethod,
		String condition,
		String notes
	) {
		validateRequired(id, "標本ID");
		validateRequired(collectionEventId, "採集イベントID");
		validateRequired(sex, "性別");
		validateRequired(status, "標本管理状態");
		validateRequired(preparationStatus, "作製進捗");
		validateRequired(preparationMethod, "作製方式");
		validateOptionalText(condition, "標本状態");
		validateOptionalText(notes, "備考");

		this.id = id;
		this.collectionEventId = collectionEventId;
		this.sex = sex;
		this.status = status;
		this.preparationStatus = preparationStatus;
		this.preparationMethod = preparationMethod;
		this.condition = normalizeText(condition);
		this.notes = normalizeText(notes);
	}
	//#endregion

	//#region Getters
	public SpecimenId getId() { return id; }
	public CollectionEventId getCollectionEventId() { return collectionEventId; }
	public Sex getSex() { return sex; }
	public SpecimenStatus getStatus() { return status; }
	public PreparationStatus getPreparationStatus() { return preparationStatus; }
	public PreparationMethod getPreparationMethod() { return preparationMethod; }
	public Optional<String> getCondition() { return Optional.ofNullable(condition); }
	public Optional<String> getNotes() { return Optional.ofNullable(notes); }

	//#endregion

	//#region Object Methods
	/**
	 * 標本IDに基づいて標本の同一性を判定
	 *
	 * @param obj	比較対象のオブジェクト
	 * @return		同一性がある場合true，そうでない場合false
	 */
	@Override
	public boolean equals(Object obj) {
		if (this == obj) {
			return true;
		}

		if (!(obj instanceof Specimen other)) {
			return false;
		}

		return id.equals(other.id);
	}

	/**
	 * 標本IDに基づいてハッシュ値を算出
	 *
	 * @return 標本のハッシュ値
	 */
	@Override
	public int hashCode() {
		return id.hashCode();
	}
	//#endregion
}