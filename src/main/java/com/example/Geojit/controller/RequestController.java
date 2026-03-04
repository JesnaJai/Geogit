package com.example.Geojit.controller;

import com.example.Geojit.dto.RequestDto;
import com.example.Geojit.entity.RequestEntity;
import com.example.Geojit.service.RequestService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(value = "/requestapi")
public class RequestController {

    @Autowired
    private RequestService requestService;

    @PostMapping(value = "/submit",
            consumes = "application/json",
            produces = "application/json")
    public ResponseEntity<RequestEntity> submitRequest(@Valid @RequestBody RequestDto requestDto) {
        return  ResponseEntity.ok(requestService.createOrder(requestDto));
    }
    @GetMapping("/request/{id}")
    public ResponseEntity<RequestEntity> get(@PathVariable Long id) {
        return ResponseEntity.ok(requestService.getById(id));
    }
}
