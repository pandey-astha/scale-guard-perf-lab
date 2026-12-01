package com.scaleguard.app;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api")
public class ScaleGuardController {

    @PostMapping("/auth/login")
    public Map<String, String> login(@RequestBody(required = false) Map<String, String> body) throws InterruptedException {
        Thread.sleep(30); // Auth processing simulation
        return Map.of("token", "jwt-token-" + UUID.randomUUID(), "status", "success");
    }

    @GetMapping("/products/search")
    public Map<String, Object> search(@RequestParam(defaultValue = "laptop") String q) throws InterruptedException {
        Thread.sleep(50); // Search latency simulation
        return Map.of("query", q, "results", List.of("MacBook Pro", "Dell XPS", "ThinkPad X1"));
    }

    @PostMapping("/cart/add")
    public Map<String, String> addToCart(@RequestHeader(value = "Authorization", required = false) String auth) {
        if (auth == null || !auth.startsWith("Bearer jwt-token-")) {
            throw new RuntimeException("Unauthorized: Missing or invalid token");
        }
        return Map.of("status", "added_to_cart", "cartId", UUID.randomUUID().toString());
    }

    @PostMapping("/checkout")
    public Map<String, String> checkout(@RequestHeader(value = "Authorization", required = false) String auth) throws InterruptedException {
        if (auth == null || !auth.startsWith("Bearer jwt-token-")) {
            throw new RuntimeException("Unauthorized: Missing or invalid token");
        }
        Thread.sleep(80); // Payment gateway simulation
        return Map.of("status", "order_confirmed", "orderId", "ORD-" + System.currentTimeMillis());
    }
}
