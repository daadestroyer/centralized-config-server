package com.example.inventoryservice.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.Serializable;
import java.util.Map;

@RestController
@RequestMapping("/inventory")
@RefreshScope
public class MainController {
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
                "application-name",applicationName
        );
    }
    @GetMapping("/check")
    public String checkStock() {
        return "Stock available";
    }
}
