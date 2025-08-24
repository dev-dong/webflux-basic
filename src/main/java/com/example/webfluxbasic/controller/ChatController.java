package com.example.webfluxbasic.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Sinks;

@RestController
@RequestMapping("/api/chat")
public class ChatController {

    // 채팅을 위한 Sink 추가
    private final Sinks.Many<String> sink = Sinks.many().multicast().onBackpressureBuffer();

}
