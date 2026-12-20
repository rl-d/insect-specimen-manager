package io.github.rld.insectspecimenmanager.domain.model;

import java.util.UUID;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

// 昆虫標本の生成条件と同一性を検証するクラス
class SpecimenTest {

    private static final CollectionEventId COLLECTION_EVENT_ID =
        new CollectionEventId(
            UUID.fromString("00000000-0000-0000-0000-000000000001")
        );

    private static final CollectionEventId OTHER_COLLECTION_EVENT_ID =
        new CollectionEventId(
            UUID.fromString("00000000-0000-0000-0000-000000000002")
        );

    // 標本IDが有効な場合に標本を生成できることを検証
    @Test
    void acceptsValidIds() {
        SpecimenId id = new SpecimenId("INS-000001");

        Specimen specimen = new Specimen(
            id,
            COLLECTION_EVENT_ID
        );

        assertEquals(id, specimen.getId());
        assertEquals(
            COLLECTION_EVENT_ID,
            specimen.getCollectionEventId()
        );
    }

    // 標本IDの欠損が拒否されることを検証
    @Test
    void rejectsNullId() {
        assertThrows(
            IllegalArgumentException.class,
            () -> new Specimen(
                null,
                COLLECTION_EVENT_ID
            )
        );
    }

    // 採集イベントIDの欠損が拒否されることを検証
    @Test
    void rejectsNullCollectionEventId() {
        assertThrows(
            IllegalArgumentException.class,
            () -> new Specimen(
                new SpecimenId("INS-000001"),
                null
            )
        );
    }

    // 採集イベントIDが異なっていても標本IDが同じなら等しいことを検証
    @Test
    void sameIdWithDifferentCollectionEventIdsIsEqual() {
        Specimen first = new Specimen(
            new SpecimenId("INS-000001"),
            COLLECTION_EVENT_ID
        );

        Specimen second = new Specimen(
            new SpecimenId("INS-000001"),
            OTHER_COLLECTION_EVENT_ID
        );

        assertEquals(first, second);
        assertEquals(first.hashCode(), second.hashCode());
    }

    // 採集イベントIDが異なっていても標本IDが同じなら等しいことを検証
    @Test
    void differentIdsWithSameCollectionEventIdAreNotEqual() {
        Specimen first = new Specimen(
            new SpecimenId("INS-000001"),
            COLLECTION_EVENT_ID
        );

        Specimen second = new Specimen(
            new SpecimenId("INS-000002"),
            COLLECTION_EVENT_ID
        );

        assertNotEquals(first, second);
    }

    // 同一インスタンスとの比較で等しいことを検証
    @Test
    void isEqualToItself() {
        Specimen specimen = new Specimen(
            new SpecimenId("INS-000001"),
            COLLECTION_EVENT_ID
        );

        assertTrue(specimen.equals(specimen));
    }

    // 異なる型のオブジェクトと等しくないことを検証
    @Test
    void isNotEqualToDifferentType() {
        Specimen specimen = new Specimen(
            new SpecimenId("INS-000001"),
            COLLECTION_EVENT_ID
        );

        Object other = "INS-000001";

        assertFalse(specimen.equals(other));
    }

    // nullと等しくないことを検証
    @Test
    void isNotEqualToNull() {
        Specimen specimen = new Specimen(
            new SpecimenId("INS-000001"),
            COLLECTION_EVENT_ID
        );

        assertFalse(specimen.equals(null));
    }
}