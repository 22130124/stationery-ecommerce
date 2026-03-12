package com.tqk.stationeryecommercebackend.scheduler;

import com.tqk.stationeryecommercebackend.model.StockReservation;
import com.tqk.stationeryecommercebackend.repository.InventoryRepository;
import com.tqk.stationeryecommercebackend.repository.StockReservationRepository;
import com.tqk.stationeryecommercebackend.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Component
@RequiredArgsConstructor
public class StockReservationScheduler {
    private final StockReservationRepository stockReservationRepository;
    private final InventoryRepository inventoryRepository;
    private final OrderService orderService;

    @Transactional
    @Scheduled(fixedDelay = 60000) // mỗi 60s
    public void releaseExpiredReservations() {
        // Lấy ra các reservations đã hết hạn
        List<StockReservation> expired =
                stockReservationRepository.findExpiredReservations(
                        StockReservation.StockReservationStatus.RESERVED,
                        LocalDateTime.now()
                );

        // Tăng lại số lượng trong kho
        for (StockReservation stockReservation : expired) {
            inventoryRepository.increaseStock(
                    stockReservation.getVariantId(),
                    stockReservation.getQuantity()
            );

            // Cập nhật lại trạng thái RELEASED cho reservation
            stockReservation.setStatus(StockReservation.StockReservationStatus.RELEASED);
            stockReservationRepository.save(stockReservation);

            // Cập nhật trạng thái hết hạn cho đơn hàng
            orderService.setExpired(stockReservation.getOrderCode());
        }
    }
}

