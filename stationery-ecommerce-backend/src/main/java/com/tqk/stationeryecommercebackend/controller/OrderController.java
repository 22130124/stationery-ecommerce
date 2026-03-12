package com.tqk.stationeryecommercebackend.controller;

import com.tqk.stationeryecommercebackend.dto.request.AddOrderRequest;
import com.tqk.stationeryecommercebackend.dto.request.UpdateOrderRequest;
import com.tqk.stationeryecommercebackend.dto.response.OrderDetailResponse;
import com.tqk.stationeryecommercebackend.dto.response.OrderResponse;
import com.tqk.stationeryecommercebackend.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
@RequiredArgsConstructor
public class OrderController {
    private final OrderService orderService;

    @GetMapping("/admin")
    public ResponseEntity<?> getAllOrders() {
        return ResponseEntity.ok(orderService.getOrders(null));
    }

    @GetMapping
    public ResponseEntity<?> getOrders(Authentication authentication) {
        Integer accountId = (Integer) authentication.getPrincipal();
        List<OrderDetailResponse> orders = orderService.getOrders(accountId);
        return ResponseEntity.ok(orders);
    }

    @GetMapping("/{orderCode}")
    public ResponseEntity<?> getOrderDetail(@PathVariable String orderCode) {
        OrderDetailResponse detail = orderService.getOrderDetail(orderCode);
        return ResponseEntity.ok(detail);
    }

    @PostMapping
    public ResponseEntity<?> createOrder(Authentication authentication, @RequestBody AddOrderRequest orderRequest) {
        Integer accountId = (Integer) authentication.getPrincipal();
        OrderResponse order = orderService.createOrder(accountId, orderRequest);
        return ResponseEntity.ok(order);
    }

    @PutMapping("/admin/{orderCode}")
    public ResponseEntity<?> updateOrderStatus(@PathVariable String orderCode, @RequestBody UpdateOrderRequest request) {

        OrderResponse order = orderService.updateShippingStatus(orderCode, request);
        return ResponseEntity.ok(order);
    }

    @PutMapping("/cancel/{orderCode}")
    public ResponseEntity<?> cancelOrder(Authentication authentication, @PathVariable String orderCode) {

        Integer accountId = (Integer) authentication.getPrincipal();
        OrderResponse order = orderService.cancelOrder(accountId, orderCode);
        return ResponseEntity.ok(order);
    }

    @PutMapping("/set-expired/{orderCode}")
    public ResponseEntity<?> setExpired(@PathVariable String orderCode) {
        orderService.setExpired(orderCode);
        return ResponseEntity.ok().build();
    }
}