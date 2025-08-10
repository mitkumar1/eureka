package com.kumar.mithlesh.eureka;

import java.time.LocalDateTime;

import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
@EnableScheduling
public class VirtualThreadScheduler {

    @Scheduled(fixedRate = 5000)
    public void runScheduledTask() {
        Thread.ofVirtual().start(() -> {
            System.out.println("[" + LocalDateTime.now() + "] Running scheduled task on virtual thread: " + Thread.currentThread());
        });
    }
}
