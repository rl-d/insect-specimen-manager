package io.github.rld.insectspecimenmanager.domain.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class SpecimenIdTest {

    @Test
    void acceptsValidValue() {
        SpecimenId id = new SpecimenId("INS-000001");
        assertEquals("INS-000001", id.value());
    }

    @Test
    void sameValuesAreEqual() {
        SpecimenId id1 = new SpecimenId("INS-000001");
        SpecimenId id2 = new SpecimenId("INS-000001");

        assertEquals(id1, id2);
    }

    @Test
    void differentValuesAreNotEqual() {
        SpecimenId id1 = new SpecimenId("INS-000001");
        SpecimenId id2 = new SpecimenId("INS-000002");

        assertNotEquals(id1, id2);
    }

    @Test
    void rejectsNull() {
        assertThrows(IllegalArgumentException.class,
            () -> new SpecimenId(null));
    }

    @Test
    void rejectsEmptyValue() {
        assertThrows(IllegalArgumentException.class,
            () -> new SpecimenId(""));
    }

    @Test
    void rejectsBlankValue() {
        assertThrows(IllegalArgumentException.class,
            () -> new SpecimenId("   "));
    }
}