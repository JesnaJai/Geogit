package com.example.Geojit.service;


import com.example.Geojit.dto.RequestDto;
import com.example.Geojit.entity.RequestEntity;
import com.example.Geojit.queue.RequestQueue;
import com.example.Geojit.repository.RequestRepository;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

@Service
public class RequestService {
    private static final Logger log = LoggerFactory.getLogger(RequestService.class);

    @Autowired
    private RequestRepository requestRepository;
    @Autowired
    private RequestQueue queue;

    public RequestEntity createOrder(@Valid RequestDto requestDto) {
        RequestEntity order = new RequestEntity();
        order.setCustomerName(requestDto.getCustomerName());
        order.setAmount(requestDto.getAmount());
        order.setStatus("PENDING");
        RequestEntity saved = requestRepository.save(order);
//        requestRepository.save(order);
        queue.add(saved.getId());
//        return order;
        return saved;
    }

    @Cacheable(value = "requests", key = "#id")
    public RequestEntity getById(Long id) {
        log.info("Fetching from DB for id={}", id);  //  important for cache proof

        return requestRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order  not found"));
        }
}
