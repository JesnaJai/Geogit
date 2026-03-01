package com.example.Geojit.scheduler;

import com.example.Geojit.entity.RequestEntity;
import com.example.Geojit.queue.RequestQueue;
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

    @Async
    @Scheduled(fixedRate = 10000)
    public void processQueue() {
        log.info("Scheduler triggered at {}", LocalDateTime.now());

        RequestEntity requestEntity;
        while((requestEntity = requestQueue.poll()) != null ){
            // simulate https call
            log.info("Processing queue item id={} name={}", requestEntity.getId(), requestEntity.getName());

            System.out.println("Posting to HTTPS endpoint: " + requestEntity.getName());
        }

    }

}
