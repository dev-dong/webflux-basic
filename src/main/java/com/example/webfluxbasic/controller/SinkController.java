package com.example.webfluxbasic.controller;

import com.example.webfluxbasic.request.NotificationRequest;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.core.publisher.Sinks;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/simple")
public class SinkController {

    private final Sinks.Many<String> sink = Sinks.many().multicast().onBackpressureBuffer();

    @GetMapping("/notification/test")
    public Mono<String> testNotification() {
        sink.tryEmitNext("[알림] " + LocalDateTime.now() + " - 테스트 알림");
        return Mono.just("테스트 알림을 보냈습니다!");
    }

    @PostMapping("/notification/send")
    public Mono<String> sendNotification(@RequestBody NotificationRequest request) {
        System.out.println("POST 메시지가 도착했습니다.");
        sink.tryEmitNext("[알림] " + LocalDateTime.now() + " - " + request.message());
        return Mono.just("알림을 보냈습니다!");
    }

    @GetMapping(value = "/notification/stream", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<String> getNotificationStream() {
        return sink.asFlux()
                .doOnSubscribe(sub -> System.out.println("누군가 구독하기 시작!"));
    }
}
