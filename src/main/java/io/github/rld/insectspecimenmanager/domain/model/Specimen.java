package io.github.rld.insectspecimenmanager.domain.model;

// 1個体の昆虫標本を表すエンティティのクラス
public final class Specimen {

    private final SpecimenId id;
    private final CollectionEventId collectionEventId;


    // コンストラクタ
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

    // 標本IDを取得
    public SpecimenId getId() {
        return id;
    }

    // 関連する採集イベントIDを取得
    public CollectionEventId getCollectionEventId() {
        return collectionEventId;
    }

    // 標本IDに基づいて標本の同一性を判定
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

    // 標本IDに基づいてハッシュコードを生成
    @Override
    public int hashCode() {
        return id.hashCode();
    }
}