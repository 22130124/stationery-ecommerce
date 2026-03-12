package com.tqk.stationeryecommercebackend.controller;

import com.tqk.stationeryecommercebackend.dto.request.AddCartItemRequest;
import com.tqk.stationeryecommercebackend.dto.response.CartResponse;
import com.tqk.stationeryecommercebackend.service.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/cart")
public class CartController {
    @Autowired
    private CartService cartService;

    // Lấy giỏ hàng hiện tại
    @GetMapping
    public ResponseEntity<?> getCart(Authentication authentication) {
        Integer accountId = (Integer) authentication.getPrincipal();
        CartResponse cart = cartService.getCartByAccountId(accountId);
        return ResponseEntity.ok(cart);
    }

    @PostMapping
    public ResponseEntity<?> addOrUpdateCartItem(Authentication authentication, @RequestBody AddCartItemRequest request) {
        Integer accountId = (Integer) authentication.getPrincipal();
        CartResponse response = cartService.addCartItem(accountId, request);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{variantId}")
    public ResponseEntity<?> updateCartItem(
            Authentication authentication,
            @PathVariable Integer variantId,
            @RequestBody Map<String, Integer> body) {
        Integer accountId = (Integer) authentication.getPrincipal();
        Integer newQuantity = body.get("quantity");
        if (newQuantity == null) {
            return ResponseEntity.badRequest().body(Map.of("error", "Không có giá trị nào để cập nhật giỏ hàng"));
        }

        CartResponse cart = cartService.updateCartItem(accountId, variantId, newQuantity);
        return ResponseEntity.ok(Map.of("cart", cart));
    }

    // Xóa một item trong giỏ hàng
    @DeleteMapping("/{variantId}")
    public ResponseEntity<?> removeCartItem(
            Authentication authentication, @PathVariable Integer variantId) {

        Integer accountId = (Integer) authentication.getPrincipal();
        CartResponse cart = cartService.removeCartItem(accountId, variantId);
        return ResponseEntity.ok(cart);
    }

    // Xóa toàn bộ items trong giỏ hàng
    @DeleteMapping("/reset-cart")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void resetCart(Authentication authentication, @RequestBody List<Integer> variantIds) {
        Integer accountId = (Integer) authentication.getPrincipal();
        cartService.resetCart(accountId, variantIds);
    }
}
