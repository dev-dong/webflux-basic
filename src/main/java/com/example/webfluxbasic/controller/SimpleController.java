package com.example.webfluxbasic.controller;

import com.example.webfluxbasic.model.Todo;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/simple")
public class SimpleController {

    private List<Todo> todos = new ArrayList<>();

    @GetMapping("/hello")
    public Mono<String> hello() {
        return Mono.just("안녕하세요! WebFlux에요!");
    }

    @GetMapping("/todos")
    public Flux<Todo> getTodos() {
        return Flux.fromIterable(todos);
    }

    @PostMapping("/todos")
    public Mono<Todo> addTodo(@RequestBody Todo todo) {
        todo.setId("todo-" + (todos.size() + 1));
        todos.add(todo);
        return Mono.just(todo);
    }

    // 실시간으로 현재 시간을 1초마다 보내기
    @GetMapping(value = "/live-time", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<String> liveTime() {
        return Flux.interval(Duration.ofSeconds(1))
                .take(10)
                .map(tick -> "현재 시간: " + LocalDateTime.now());
    }

    @GetMapping(value = "/no-live-time")
    public Flux<String> noLiveTime() {
        return Flux.interval(Duration.ofSeconds(1))
                .take(10)
                .map(tick -> "현재 시간: " + LocalDateTime.now());
    }
}
