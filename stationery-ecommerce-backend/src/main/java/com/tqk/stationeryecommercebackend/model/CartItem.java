package com.tqk.stationeryecommercebackend.model;


import com.tqk.stationeryecommercebackend.dto.response.CartItemResponse;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;

@Entity
@Table(name = "cart_items")
@Getter
@Setter
@EntityListeners(AuditingEntityListener.class)
public class CartItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id")
    private Product product;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "variant_id")
    private ProductVariant variant;

    @Column(name = "quantity")
    private int quantity;

    @Column(name = "added_at")
    @LastModifiedDate
    private LocalDateTime addedAt;

    @ManyToOne
    @JoinColumn(name = "cart_id")
    private Cart cart;

    public CartItemResponse convertToDto() {
        CartItemResponse dto = new CartItemResponse();
        dto.setId(this.id);
        dto.setProductId(this.product.getId());
        dto.setVariantId(this.variant.getId());
        dto.setQuantity(this.quantity);
        return dto;
    }
}

