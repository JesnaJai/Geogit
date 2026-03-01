package com.example.Geojit.service;

import com.example.Geojit.dto.RequestDto;
import com.example.Geojit.entity.RequestEntity;
import com.example.Geojit.queue.RequestQueue;
import com.example.Geojit.repository.RequestRepository;
import jakarta.validation.Valid;
import org.hibernate.boot.internal.Abstract;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class RequestService {
    private static final Logger log = LoggerFactory.getLogger(RequestService.class);

    @Autowired
    private RequestRepository requestRepository;
    @Autowired
    private RequestQueue queue;

    public RequestEntity submit(@Valid RequestDto requestDto) {
        RequestEntity requestEntity = new RequestEntity();
        requestEntity.setName(requestDto.getName());
        requestEntity.setStatus("NEW");
        requestEntity.setCreatedAt(LocalDateTime.now());
        requestRepository.save(requestEntity);
        queue.addRequest(requestEntity);
        return requestEntity;
    }

    @Cacheable(value = "requests", key = "#id")
    public RequestEntity getById(Long id) {
        log.info("Fetching from DB for id={}", id);  // 👈 important for cache proof

        return requestRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Not found"));
        }
}
