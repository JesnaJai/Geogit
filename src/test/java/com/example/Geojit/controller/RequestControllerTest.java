package com.example.Geojit.controller;


import com.example.Geojit.dto.RequestDto;
import com.example.Geojit.entity.RequestEntity;
import com.example.Geojit.service.RequestService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import com.fasterxml.jackson.databind.ObjectMapper;
import static org.mockito.ArgumentMatchers.any;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;

@WebMvcTest(RequestController.class)
@AutoConfigureMockMvc(addFilters = false)

public class RequestControllerTest {

        @Autowired
        private MockMvc mockMvc;

        @MockBean
        private RequestService requestService;

        @Autowired
        private ObjectMapper objectMapper;

        // Test POST API
        @Test
        void testSubmitRequest() throws Exception {

            RequestDto requestDto = new RequestDto();
            requestDto.setCustomerName("Jesna");
            requestDto.setAmount(1000.0);

            RequestEntity responseEntity = new RequestEntity();
            responseEntity.setId(1L);
            responseEntity.setCustomerName("Jesna");
            responseEntity.setAmount(1000.0);

            Mockito.when(requestService.createOrder(any(RequestDto.class)))
                    .thenReturn(responseEntity);

            mockMvc.perform(post("/requestapi/submit")
                            .contentType(MediaType.APPLICATION_JSON)
                            .content(objectMapper.writeValueAsString(requestDto)))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$.id").value(1L))
                    .andExpect(jsonPath("$.customerName").value("Jesna"))
                    .andExpect(jsonPath("$.amount").value(1000.0));
        }

        // Test GET API
        @Test
        void testGetById() throws Exception {

            RequestEntity responseEntity = new RequestEntity();
            responseEntity.setId(1L);
            responseEntity.setCustomerName("Jesna");
            responseEntity.setAmount(1000.0);

            Mockito.when(requestService.getById(1L))
                    .thenReturn(responseEntity);

            mockMvc.perform(get("/requestapi/request/1"))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$.id").value(1L))
                    .andExpect(jsonPath("$.customerName").value("Jesna"));
        }

        // Validation test (if fields are required)
        @Test
        void testSubmitRequestValidationFailure() throws Exception {

            RequestDto invalidDto = new RequestDto(); // empty object

            mockMvc.perform(post("/requestapi/submit")
                            .contentType(MediaType.APPLICATION_JSON)
                            .content(objectMapper.writeValueAsString(invalidDto)))
                    .andExpect(status().isBadRequest());
        }
    }
