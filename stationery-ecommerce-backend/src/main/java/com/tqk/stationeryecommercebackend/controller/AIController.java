package com.tqk.stationeryecommercebackend.controller;

import com.tqk.stationeryecommercebackend.dto.request.ChatRequest;
import com.tqk.stationeryecommercebackend.service.AIService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;

@RestController
@RequestMapping("/ai")
@RequiredArgsConstructor
public class AIController {
    private final AIService aiService;

    @PostMapping("/analyze")
    public ResponseEntity<?> analyzeProduct(@RequestBody ChatRequest request) throws IOException {
        return ResponseEntity.ok(aiService.analyzeRequest(request));
    }

    @PostMapping
    public ResponseEntity<?> searchProducts(@RequestBody ChatRequest request) throws Exception {
        return ResponseEntity.ok(aiService.searchProductsWithContext(request));
    }
}
