package com.example.Geojit.scheduler;

import com.example.Geojit.entity.RequestEntity;
import com.example.Geojit.queue.RequestQueue;
import com.example.Geojit.repository.RequestRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@EnableAsync
@EnableScheduling
@Component
public class QueueSchecduler {
    private static final Logger log = LoggerFactory.getLogger(QueueSchecduler.class);

    @Autowired
    RequestQueue requestQueue;
    @Autowired
    private RequestRepository repo;
    @Async
    @Scheduled(fixedRate = 10000)
    public void processQueue() {
        log.info("Scheduler triggered at {}", LocalDateTime.now());

        Long orderId;

        while ((orderId = requestQueue.poll()) != null) {

            System.out.println("Processing order: " + orderId);

            RequestEntity order = repo.findById(orderId).orElse(null);

            if (order != null) {
                try {
                    Thread.sleep(2000); // simulate processing

                    order.setStatus("COMPLETED");
                    repo.save(order);

                } catch (Exception e) {
                    order.setStatus("FAILED");
                    repo.save(order);
                }
            }
        }
    }
    }
