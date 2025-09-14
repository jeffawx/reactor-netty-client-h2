package com.example.reactor

import io.netty.channel.ChannelOption
import io.netty.handler.timeout.ReadTimeoutHandler
import io.netty.handler.timeout.WriteTimeoutHandler
import java.time.Duration
import java.util.concurrent.TimeUnit
import org.junit.jupiter.api.Test
import org.springframework.http.client.reactive.ReactorClientHttpConnector
import org.springframework.web.reactive.function.client.WebClient
import org.springframework.web.reactive.function.client.bodyToMono
import reactor.netty.http.client.HttpClient
import reactor.netty.resources.ConnectionProvider

class TestClient {

    @Test
    fun test() {
        val connectionProvider = ConnectionProvider.builder("test")
            .maxConnections(1)
            .build()

        val client = HttpClient.create(connectionProvider)
            .option(ChannelOption.SO_KEEPALIVE, true)
            .option(ChannelOption.TCP_NODELAY, true)
            .option(ChannelOption.CONNECT_TIMEOUT_MILLIS, 30000)
            .responseTimeout(Duration.ofSeconds(2))
            .doOnConnected { conn ->
                conn.addHandlerLast(WriteTimeoutHandler(2, TimeUnit.SECONDS))
                    .addHandlerLast(ReadTimeoutHandler(2, TimeUnit.SECONDS))
            }
            .doOnResponse { resp, _ ->
                println("${resp.version()} ${resp.method()} ${resp.resourceUrl()} - ${resp.status()}")
            }
            .doOnDisconnected {
                println("!!!Disconnected!!!")
            }

         val webClient = WebClient.builder()
             .baseUrl("http://localhost:8080")
             .clientConnector(ReactorClientHttpConnector(client))
             .build()

        try {
            val ret = webClient.get().uri("/echo?message=hello").retrieve().bodyToMono<String>().block()
            println("ret = $ret")
        } catch (t: Throwable) {
            t.printStackTrace()
        }
        Thread.sleep(10000)
        connectionProvider.dispose()
    }
}
