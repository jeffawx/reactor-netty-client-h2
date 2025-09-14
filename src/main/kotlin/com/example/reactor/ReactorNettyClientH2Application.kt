package com.example.reactor

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class ReactorNettyClientH2Application

fun main(args: Array<String>) {
    runApplication<ReactorNettyClientH2Application>(*args)
}
