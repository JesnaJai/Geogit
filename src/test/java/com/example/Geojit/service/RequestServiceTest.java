package com.example.Geojit.service;

import com.example.Geojit.dto.RequestDto;
import com.example.Geojit.entity.RequestEntity;
import com.example.Geojit.queue.RequestQueue;
import com.example.Geojit.repository.RequestRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class RequestServiceTest {

        @Mock
        private RequestRepository requestRepository;

        @Mock
        private RequestQueue queue;

        @InjectMocks
        private RequestService requestService;

        // Test createOrder()
        @Test
        void testCreateOrder() {

            RequestDto dto = new RequestDto();
            dto.setCustomerName("Jesna");
            dto.setAmount(1000.0);

            RequestEntity savedEntity = new RequestEntity();
            savedEntity.setId(1L);
            savedEntity.setCustomerName("Jesna");
            savedEntity.setAmount(1000.0);
            savedEntity.setStatus("PENDING");

            when(requestRepository.save(any(RequestEntity.class)))
                    .thenReturn(savedEntity);

            RequestEntity result = requestService.createOrder(dto);

            assertNotNull(result);
            assertEquals("Jesna", result.getCustomerName());
            assertEquals(1000.0, result.getAmount());

            verify(requestRepository, times(1)).save(any(RequestEntity.class));
//            verify(queue).add(1L);
//            verify(queue, times(1)).add(anyLong());
//            verify(requestRepository, times(1)).findById(1L);

        }

        // Test getById()
        @Test
        void testGetById() {

            RequestEntity entity = new RequestEntity();
            entity.setId(1L);
            entity.setCustomerName("Jesna");
            entity.setAmount(1000.0);

            when(requestRepository.findById(1L))
                    .thenReturn(Optional.of(entity));

            RequestEntity result = requestService.getById(1L);

            assertNotNull(result);
            assertEquals("Jesna", result.getCustomerName());
            assertEquals(1000.0, result.getAmount());

            verify(requestRepository, times(1)).findById(1L);
        }

        // Test getById() when order not found
        @Test
        void testGetById_NotFound() {

            when(requestRepository.findById(1L))
                    .thenReturn(Optional.empty());

            RuntimeException exception = assertThrows(RuntimeException.class, () -> {
                requestService.getById(1L);
            });

            assertEquals("Order  not found", exception.getMessage());

            verify(requestRepository, times(1)).findById(1L);
        }
        @Test
    void testGetById_cacheable() {

        Long id = 1L;

        RequestEntity entity = new RequestEntity();
        entity.setId(1L);
        entity.setCustomerName("Test Order");

        when(requestRepository.findById(id))
                .thenReturn(Optional.of(entity));

        // First call -> DB should be called
        RequestEntity result1 = requestService.getById(id);

        // Second call -> Should come from cache
        RequestEntity result2 = requestService.getById(id);

        assertEquals("Test Order", result1.getCustomerName());
        assertEquals("Test Order", result2.getCustomerName());

        // Repository should be called ONLY ONCE
        verify(requestRepository, times(1)).findById(id);

        }
    }

