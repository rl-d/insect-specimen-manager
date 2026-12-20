package io.github.rld.insectspecimenmanager.domain.model;

import java.time.LocalDate;
import java.util.Optional;
import java.util.UUID;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

// 採集イベントの生成条件と同一性を検証するクラス
class CollectionEventTest {

    private static final CollectionEventId ID =
        new CollectionEventId(
            UUID.fromString("00000000-0000-0000-0000-000000000001")
        );

    private static final CollectionEventId OTHER_ID =
        new CollectionEventId(
            UUID.fromString("00000000-0000-0000-0000-000000000002")
        );

    @Test
    void acceptsCompleteCollectionEvent() {
        CollectionEvent event = createCompleteEvent(ID);

        assertEquals(ID, event.getId());
        assertEquals(
            Optional.of(LocalDate.of(2026, 6, 20)),
            event.getCollectionDate()
        );

        assertEquals(
            Optional.of("東京都八王子市高尾"),
            event.getLocality()
        );

        assertEquals(
            Optional.of("高尾山6号路"),
            event.getLocalityDetail()
        );

        assertEquals(
            Optional.of("Test Collector"),
            event.getCollector()
        );

        assertEquals(
            Optional.of(new GeoCoordinate(35.2, 139.25)),
            event.getCoordinate()
        );

        assertEquals(
            Optional.of(450.0),
            event.getElevationMeters()
        );

        assertEquals(
            Optional.of("見つけ採り"),
            event.getCollectionMethod()
        );
    }

    @Test
    void acceptsUnknownCollectionInformation() {
        CollectionEvent event = createEmptyEvent(ID);

        assertEquals(ID, event.getId());
        assertTrue(event.getCollectionDate().isEmpty());
        assertTrue(event.getLocality().isEmpty());
        assertTrue(event.getLocalityDetail().isEmpty());
        assertTrue(event.getCollector().isEmpty());
        assertTrue(event.getCoordinate().isEmpty());
        assertTrue(event.getElevationMeters().isEmpty());
        assertTrue(event.getCollectionMethod().isEmpty());
    }

    @Test
    void rejectsNullId() {
        assertThrows(
            IllegalArgumentException.class,
            () -> createEmptyEvent(null)
        );
    }

    @ParameterizedTest
    @ValueSource(strings = {"", "   "})
    void rejectsBlankText(String value) {
        assertAll(
            () -> assertThrows(
                IllegalArgumentException.class,
                () -> new CollectionEvent(
                    ID, null, value, null,
                    null, null, null, null
                )
            ),

            () -> assertThrows(
                IllegalArgumentException.class,
                () -> new CollectionEvent(
                    ID, null, null, value,
                    null, null, null, null
                )
            ),

            () -> assertThrows(
                IllegalArgumentException.class,
                () -> new CollectionEvent(
                    ID, null, null, null,
                    value, null, null, null
                )
            ),

            () -> assertThrows(
                IllegalArgumentException.class,
                () -> new CollectionEvent(
                    ID, null, null, null,
                    null, null, null, value
                )
            )
        );
    }

    @ParameterizedTest
    @ValueSource(doubles = {0.0, -10.0})
    void acceptsZeroAndNegativeElevation(double elevation) {
        CollectionEvent event = new CollectionEvent(
            ID, null, null, null,
            null, null, elevation, null
        );

        assertEquals(
            Optional.of(elevation),
            event.getElevationMeters()
        );
    }

    @ParameterizedTest
    @ValueSource(doubles = {
        Double.NaN,
        Double.NEGATIVE_INFINITY,
        Double.POSITIVE_INFINITY
    })
    void rejectsInvalidElevation(double elevation) {
        assertThrows(
            IllegalArgumentException.class,
            () -> new CollectionEvent(
                ID, null, null, null,
                null, null, elevation, null
            )
        );
    }

    @Test
    void sameIdWithDifferentInformationIsEqual() {
        CollectionEvent first = createCompleteEvent(ID);
        CollectionEvent second = createEmptyEvent(ID);

        assertEquals(first, second);
        assertEquals(first.hashCode(), second.hashCode());
    }

    @Test
    void differentIdsWithSameInformationAreNotEqual() {
        CollectionEvent first = createCompleteEvent(ID);
        CollectionEvent second = createCompleteEvent(OTHER_ID);

        assertNotEquals(first, second);
    }

    @Test
    void isEqualToItself() {
        CollectionEvent event = createEmptyEvent(ID);

        assertTrue(event.equals(event));
    }

    @Test
    void isNotEqualToDifferentType() {
        CollectionEvent event = createEmptyEvent(ID);
        Object other = ID;

        assertFalse(event.equals(other));
    }

    @Test
    void isNotEqualToNull() {
        CollectionEvent event = createEmptyEvent(ID);

        assertFalse(event.equals(null));
    }

    private static CollectionEvent createCompleteEvent(
        CollectionEventId id
    ) {
        return new CollectionEvent(
            id,
            LocalDate.of(2026, 6, 20),
            "東京都八王子市高尾",
            "高尾山6号路",
            "Test Collector",
            new GeoCoordinate(35.2, 139.25),
            450.0,
            "見つけ採り"
        );
    }

    private static CollectionEvent createEmptyEvent(
        CollectionEventId id
    ) {
        return new CollectionEvent(
            id, null, null, null,
            null, null, null, null
        );
    }
}