package com.example.orderservice.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import java.io.Serializable;
import java.util.Map;

@RestController
@RequestMapping("/order")
@RefreshScope
public class MainController {


    private final RestTemplate restTemplate;

    public MainController(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    @Value("${inventory.min-stock}")
    private int minStock;

    @Value("${inventory.max-stock}")
    private int maxStock;

    @Value("${spring.application.name}")
    private String applicationName;

    @GetMapping("/config")
    public Map<String, Serializable> getConfig() {
        return Map.of(
                "minStock", minStock,
                "maxStock", maxStock,
                "application-name", applicationName
        );
    }

    @GetMapping("/place")
    public String placeOrder() {
        String inventoryResponse = restTemplate.getForObject("http://localhost:1010/inventory/check", String.class);

        return "Order placed. Inventory says: " + inventoryResponse;
    }
}
