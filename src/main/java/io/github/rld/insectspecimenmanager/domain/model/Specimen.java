package io.github.rld.insectspecimenmanager.domain.model;

// 1個体の昆虫標本を表すエンティティのクラス
public final class Specimen {

    private final SpecimenId id;

    public Specimen(SpecimenId id) {
        if (id == null) {
            throw new IllegalArgumentException(
                "標本IDは必須です!"
            );
        }
        this.id = id;
    }

    public SpecimenId getId() {
        return id;
    }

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

    @Override
    public int hashCode() {
        return id.hashCode();
    }
}