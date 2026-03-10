package com.insurance.premium.model.error;

import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ErrorResponseTest {
    @Test
    void testGettersAndSetters() {
        FieldError fieldError = new FieldError("field", "msg");
        List<FieldError> errors = Arrays.asList(fieldError);
        ErrorResponse resp = new ErrorResponse();
        resp.setErrorCode("E1");
        resp.setMessage("msg");
        resp.setErrors(errors);
        assertEquals("E1", resp.getErrorCode());
        assertEquals("msg", resp.getMessage());
        assertEquals(errors, resp.getErrors());
    }

    @Test
    void testAllArgsConstructor() {
        FieldError fieldError = new FieldError("field", "msg");
        List<FieldError> errors = Arrays.asList(fieldError);
        ErrorResponse resp = new ErrorResponse("E2", "msg2", errors);
        assertEquals("E2", resp.getErrorCode());
        assertEquals("msg2", resp.getMessage());
        assertEquals(errors, resp.getErrors());
    }
}

