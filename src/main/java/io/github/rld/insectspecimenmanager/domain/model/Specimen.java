package io.github.rld.insectspecimenmanager.domain.model;

/**
 * 1個体の昆虫標本を表すクラス
 */
public final class Specimen {

	//#region Fields
	private final SpecimenId id;
	private final CollectionEventId collectionEventId;
	private final Sex sex;
	//#endregion

	//#region Constructors
	/**
	 * 標本ID, 採集イベントIDおよび性別を指定して標本を生成
	 *
	 * @param  id 	標本ID
	 * @param  collectionEventId
	 * 				採集イベントID
	 * @param  sex	性別
	 * @throws IllegalArgumentException
	 * 				いずれかの値がnullの場合
	 */
	public Specimen(
		SpecimenId id,
		CollectionEventId collectionEventId,
		Sex sex
	) {
		DomainValidation.validateRequired(id, "標本ID");
		DomainValidation.validateRequired(collectionEventId, "採集イベントID");
		DomainValidation.validateRequired(sex, "性別");

		this.id = id;
		this.collectionEventId = collectionEventId;
		this.sex = sex;
	}
	//#endregion

	//#region Getters
	public SpecimenId getId() { return id; }
	public CollectionEventId getCollectionEventId() { return collectionEventId; }
	public Sex getSex() { return sex; }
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