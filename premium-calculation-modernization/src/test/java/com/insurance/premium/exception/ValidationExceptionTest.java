package com.insurance.premium.exception;

import com.insurance.premium.model.error.FieldError;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ValidationExceptionTest {
    @Test
    void testGetErrors() {
        FieldError error1 = new FieldError("field1", "msg1");
        FieldError error2 = new FieldError("field2", "msg2");
        List<FieldError> errors = Arrays.asList(error1, error2);
        ValidationException ex = new ValidationException(errors);
        assertEquals(errors, ex.getErrors());
        assertEquals("Validation failed", ex.getMessage());
    }
}

