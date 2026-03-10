package com.insurance.premium.model.error;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class FieldErrorTest {
    @Test
    void testGettersAndSetters() {
        FieldError error = new FieldError();
        error.setField("f");
        error.setMessage("m");
        assertEquals("f", error.getField());
        assertEquals("m", error.getMessage());
    }

    @Test
    void testAllArgsConstructor() {
        FieldError error = new FieldError("f2", "m2");
        assertEquals("f2", error.getField());
        assertEquals("m2", error.getMessage());
    }
}

