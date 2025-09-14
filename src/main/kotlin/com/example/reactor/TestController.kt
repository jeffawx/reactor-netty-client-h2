package com.example.reactor

import java.time.Duration
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController
import reactor.core.publisher.Mono

@RestController
class TestController {

    @GetMapping("/echo")
    fun echo(@RequestParam(name = "message") message: String): Mono<String> {
        return Mono.just("Echo: $message").delayElement(Duration.ofSeconds(3))
    }
}
