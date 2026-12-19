package io.github.rld.insectspecimenmanager.domain.model;

import java.util.UUID;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

// 採集イベントIDの生成条件と同値性を検証するクラス
class CollectionEventIdTest {

    @Test
    void acceptsValidValue() {
        UUID uuid = UUID.fromString(
            "550e8400-e29b-41d4-a716-446655440000"
        );

        CollectionEventId id = new CollectionEventId(uuid);

        assertEquals(uuid, id.value());
    }

    @Test
    void sameValuesAreEqual() {

        CollectionEventId id1 = new CollectionEventId(
            UUID.fromString(
                "550e8400-e29b-41d4-a716-446655440000"
            ));

        CollectionEventId id2 = new CollectionEventId(
            UUID.fromString(
                "550e8400-e29b-41d4-a716-446655440000"
            ));

        assertEquals(id1, id2);
    }

    @Test
    void differentValuesAreNotEqual() {
        CollectionEventId id1 = new CollectionEventId(
            UUID.fromString(
                "550e8400-e29b-41d4-a716-446655440000"
            ));

        CollectionEventId id2 = new CollectionEventId(
            UUID.fromString(
                "550e8400-e29b-41d4-a716-446655440001"
            ));

        assertNotEquals(id1, id2);
    }

    @Test
    void rejectsNull() {
        assertThrows(
            IllegalArgumentException.class,
            () -> new CollectionEventId(null)
        );
    }
}