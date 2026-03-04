package com.example.Geojit.queue;

import org.springframework.http.RequestEntity;
import org.springframework.stereotype.Component;

import java.util.Queue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.LinkedBlockingQueue;

@Component
public class RequestQueue {
    private BlockingQueue<RequestEntity> requestQueue = new LinkedBlockingQueue<>();

    private final Queue<Long> queue = new ConcurrentLinkedQueue<>();

    public void add(Long orderId) {
        queue.add(orderId);
    }

    public Long poll() {
        return queue.poll();
    }
}
