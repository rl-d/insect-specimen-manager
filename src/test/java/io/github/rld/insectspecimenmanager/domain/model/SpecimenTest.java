package io.github.rld.insectspecimenmanager.domain.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertFalse;

// 標本クラスの生成条件と同値性を検証するクラス
class SpecimenTest {

    @Test
    void acceptsValidId() {
        SpecimenId id = new SpecimenId("INS-000001");
        Specimen specimen = new Specimen(id);

        assertEquals(id, specimen.getId());
    }

    @Test
    void rejectsNullId() {
        assertThrows(
            IllegalArgumentException.class,
            () -> new Specimen(null)
        );
    }

    @Test
    void sameIdsAreEqual() {
        Specimen specimen1 = new Specimen(
            new SpecimenId("INS-000001")
        );

        Specimen specimen2 = new Specimen(
            new SpecimenId("INS-000001"));

        assertEquals(specimen1, specimen2);
    }

    @Test
    void differentIdsAreNotEqual() {
        Specimen specimen1 = new Specimen(
            new SpecimenId("INS-000001")
        );

        Specimen specimen2 = new Specimen(
            new SpecimenId("INS-000002")
        );

        assertNotEquals(specimen1, specimen2);
    }

    @Test
    void isNotEqualToNull() {
        Specimen specimen = new Specimen(
            new SpecimenId("INS-000001")
        );

        assertFalse(specimen.equals(null));
    }

    @Test
    void isNotEqualToDifferentType() {
        Specimen specimen = new Specimen(
            new SpecimenId("INS-000001")
        );

        Object other = "INS-000001";

        assertFalse(specimen.equals(other));
    }

    @Test
    void sameIdsHaveSameHashCode() {
        Specimen specimen1 = new Specimen(
            new SpecimenId("INS-000001")
        );
        Specimen specimen2 = new Specimen(
            new SpecimenId("INS-000001")
        );

        assertEquals(
            specimen1.hashCode(),
            specimen2.hashCode()
        );
    }
}