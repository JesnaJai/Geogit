package com.example.Geojit.queue;

import com.example.Geojit.entity.RequestEntity;
import org.springframework.stereotype.Component;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

@Component
public class RequestQueue {
    private BlockingQueue<RequestEntity> requestQueue = new LinkedBlockingQueue<>();

    public void addRequest(RequestEntity requestEntity){
        requestQueue.add(requestEntity);
    }
    public RequestEntity poll(){
        return requestQueue.poll();
    }
}
