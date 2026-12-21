package io.github.rld.insectspecimenmanager.domain.model;

/**
 * 1個体の昆虫標本を表すクラス
 *
 * <p>標本の同一性は{@link SpecimenId}に基づいて判定
 */
public final class Specimen {

	/** 標本を一意に識別するID */
	private final SpecimenId id;

	/** 関連する採集イベントのID */
	private final CollectionEventId collectionEventId;

	/**
	 * 標本IDと採集イベントIDを指定して標本を生成
	 *
	 * @param id				標本ID
	 * @param collectionEventId	採集イベントID
	 * @throws IllegalArgumentException
	 * 							いずれかのIDがnullの場合
	 */
	public Specimen(
		SpecimenId id,
		CollectionEventId collectionEventId
	) {
		if (id == null) {
			throw new IllegalArgumentException(
				"標本IDは必須です!"
			);
		}

		if (collectionEventId == null) {
			throw new IllegalArgumentException(
				"採集イベントIDは必須です!"
			);
		}
		this.id = id;
		this.collectionEventId = collectionEventId;
	}

	/**
	 * 標本IDを取得
	 *
	 * @return 標本ID
	 */
	public SpecimenId getId() {
		return id;
	}

	/**
	 * 関連する採集イベントIDを取得
	 *
	 * @return 採集イベントID
	 */
	public CollectionEventId getCollectionEventId() {
		return collectionEventId;
	}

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
}