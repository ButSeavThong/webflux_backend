package micro.springreactive.controller;


import org.springframework.http.MediaType;
import org.springframework.http.codec.ServerSentEvent;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Sinks;
import java.time.Duration;
import java.time.Instant;

@RestController
@RequestMapping("/sse")
@CrossOrigin(origins = "http://localhost:3000")
public class SSEController {

    // Create a sink for real-time notifications
    private final Sinks.Many<String> notificationSink = Sinks.many().multicast().onBackpressureBuffer();

    // Create a sink for live stock prices
    private final Sinks.Many<String> stockSink = Sinks.many().multicast().onBackpressureBuffer();

    // SSE Endpoint 1: Real-time notifications
    @GetMapping(value = "/notifications", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<ServerSentEvent<String>> streamNotifications() {
        return notificationSink.asFlux()
                .map(message -> ServerSentEvent.builder(message).build())
                .doOnSubscribe(subscription ->
                        System.out.println("📱 Client subscribed to notifications")
                )
                .doOnCancel(() ->
                        System.out.println("📵 Client unsubscribed from notifications")
                );
    }

    // SSE Endpoint 2: Live stock prices (simulated)
    @GetMapping(value = "/stock-prices", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<ServerSentEvent<String>> streamStockPrices() {
        return Flux.interval(Duration.ofSeconds(2))
                .map(sequence -> {
                    String stockData = String.format(
                            "{\"symbol\": \"AAPL\", \"price\": %.2f, \"time\": \"%s\"}",
                            150.0 + (Math.random() * 10 - 5), // Random price around $150
                            Instant.now().toString()
                    );
                    return ServerSentEvent.builder(stockData).build();
                })
                .doOnSubscribe(subscription ->
                        System.out.println("📈 Client subscribed to stock prices")
                );
    }

    // API to trigger notifications
    @PostMapping("/notify")
    public String sendNotification(@RequestBody String message) {
        String fullMessage = "🔔 " + message + " at " + Instant.now();
        notificationSink.tryEmitNext(fullMessage);
        System.out.println("Notification sent: " + fullMessage);
        return "Notification sent to all connected clients!";
    }

    // API to simulate stock update
    @PostMapping("/update-stock")
    public String updateStock() {
        String stockUpdate = String.format(
                "🚨 STOCK ALERT: AAPL $%.2f at %s",
                145.0 + (Math.random() * 20),
                Instant.now().toString()
        );
        stockSink.tryEmitNext(stockUpdate);
        return "Stock alert sent!";
    }
}
