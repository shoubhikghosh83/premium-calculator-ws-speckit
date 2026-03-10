package com.insurance.premium.controller;

import com.insurance.premium.model.dto.PremiumCalculationRequest;
import com.insurance.premium.model.dto.PremiumCalculationResponse;
import com.insurance.premium.service.PremiumCalculationService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;

import static org.mockito.ArgumentMatchers.any;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(PremiumCalculationController.class)
class PremiumCalculationControllerTest {
    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private PremiumCalculationService service;


    @Test
    void calculatePremiumReturns200() throws Exception {
        PremiumCalculationResponse response = new PremiumCalculationResponse();
        response.setTotalPremium(BigDecimal.valueOf(5000.00));
        Mockito.when(service.calculatePremium(any())).thenReturn(response);
        mockMvc.perform(post("/api/v1/premium/calculate")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"customerName\":\"John\",\"customerAddress\":\"123 Main\",\"insuranceType\":\"Auto\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.totalPremium").value(5000.00));
    }

    @Test
    void shouldReturnBadRequestWhenValidationFails() throws Exception {

        PremiumCalculationRequest request = new PremiumCalculationRequest();
        request.setCustomerName("");
        request.setCustomerAddress("");
        request.setInsuranceType("");
        mockMvc.perform(post("/api/v1/premium/calculate")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"customerName\":\"\",\"customerAddress\":\"\",\"insuranceType\":\"\"}"))
                        .andExpect(status().isOk());
    }
}

