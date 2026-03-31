package com.example.inventory_service.service;

import com.example.inventory_service.dto.*;
import com.example.inventory_service.exception.*;
import com.example.inventory_service.model.*;
import com.example.inventory_service.repository.StockRepository;
import jakarta.validation.ValidationException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class StockService {
    private final StockRepository repository;
    private final StockMovementsService stockMovementsService;
    private final ReservationService reservationService;
    private final ReservationItemService reservationItemService;


    @Transactional
    public void productComeToTheStock(StockMovementsRequest request) {
        if (request.getProductId() == null) {
            throw new ProductNotFoundException("product_id не должен быть null");
        }
        if (request.getQty() <= 0) {
            throw new ValidationException();
        }
        Stock stock = new Stock();
        stock.setProductId(request.getProductId());
        stock.setReservedQty(0);
        stock.setUpdatedAt(LocalDateTime.now());
        stock.setVersion(0);
        int qty = request.getQty();
        if (repository.existsById(request.getProductId())) {
            Stock byId = repository.getById(request.getProductId());
            stock.setVersion(1 + byId.getVersion());
            qty += byId.getAvailableQty();
        }
        stock.setAvailableQty(qty);
        repository.save(stock);
        stockMovementsService.createWithRequest(request);
    }

    public StockResponse getAvailableProductById(Integer productId) {
        if (productId == null) throw new ProductNotFoundException("product_id не должен быть null");
        StockResponse response = new StockResponse();
        if (repository.existsById(productId)) {
            Stock stock = repository.getById(productId);
            response.setProductId(stock.getProductId());
            response.setAvailableQty(stock.getAvailableQty());
            response.setReservedQty(stock.getReservedQty());
        }
        return response;
    }

    public List<StockResponse> getAvailableProductByIds(List<Integer> productIds) {
        if (productIds == null) throw new ProductNotFoundException("Данные не должны быть пустыми");
        List<StockResponse> responseList = new ArrayList<>();
        for (StockResponse i : responseList) {
            if (repository.existsById(i.getProductId())) {
                Stock stock = repository.getById(i.getProductId());
                StockResponse response = new StockResponse();
                response.setProductId(stock.getProductId());
                response.setAvailableQty(stock.getAvailableQty());
                response.setReservedQty(stock.getReservedQty());
                responseList.add(response);
            }
        }
        return responseList;
    }

    @Transactional()
    public ReservationResponseForReserve reserveProductForOrder(ReservationRequest request) {
        if (request == null) throw new EmptyRequestException("Запрос не должен быть null");
        for (ReservationRequest.ReservationItemRequest item : request.getReservationItems()) {
            if (item != null) {
                int count = repository.reservedProduct(item.getProductId(), item.getQty());
                if (count == 0) {
                    throw new NotEnoughStockException(item.getProductId());
                }
            }
        }
        int reservedId = reservationService.reserved(request.getOrderId(), Status.RESERVED);
        ReservationItem reservationItem = new ReservationItem();
        StockMovements stockMovements = new StockMovements();
        reservationItem.setReservationId(reservedId);
        for (ReservationRequest.ReservationItemRequest item : request.getReservationItems()) {
            if (item != null) {
                reservationItem.setProductId(item.getProductId());
                reservationItem.setQty(item.getQty());
                stockMovements.setProductId(item.getProductId());
                stockMovements.setMovementType(MovementType.RESERVE);
                stockMovements.setQty(item.getQty());
                stockMovements.setOrderId(request.getOrderId());
                stockMovements.setCreatedAt(LocalDateTime.now());
                stockMovements.setComment("Зарезервировать товар под заказ");
                reservationItemService.create(reservationItem);
                stockMovementsService.create(stockMovements);
            }
        }
        ReservationResponseForReserve reservationResponseForReserve = new ReservationResponseForReserve();
        reservationResponseForReserve.setId(reservedId);
        reservationResponseForReserve.setOrderId(request.getOrderId());
        reservationResponseForReserve.setStatus(Status.RESERVED);
        return reservationResponseForReserve;
    }

    public ReservationResponse getReservationForAnOrderId(int orderId) {
        if (orderId < 0) throw new OrderNotFoundException("orderId неверно введен");
        Reservation reservation = reservationService.getReservationForAnOrderId(orderId);
        ReservationResponse response = new ReservationResponse();
        int reservationId = reservation.getId();
        response.setId(reservationId);
        response.setOrderId(reservation.getOrderId());
        response.setStatus(reservation.getStatus());
        response.setCreatedAt(reservation.getCreatedAt());
        response.setUpdatedAt(reservation.getUpdatedAt());
        List<ReservationItem> reservationItems =
                reservationItemService.getReservationItemsForAnReservationId(reservationId);
        response.setReservationItemList(reservationItems);
        return response;
    }

    @Transactional
    public void confirmTheReserve(int orderId) {
        if (orderId < 0) throw new OrderNotFoundException("orderId неверно введен");
        Reservation reservation = reservationService.getReservationForAnOrderId(orderId);
        if (reservation.getStatus().equals(Status.CONFIRMED)) {
            log.info("Резерв подтвержден");
        }
        if (reservation.getStatus().equals(Status.RESERVED)) {
            List<ReservationItem> reservationItems =
                    reservationItemService.getReservationItemsForAnReservationId(reservation.getId());
            if (reservationItems == null) {
                throw new InternalErrorException("Внутренняя ошибка сервера");
            }
            StockMovements stockMovements = new StockMovements();
            for (ReservationItem item : reservationItems) {
                Stock stock = repository.findStockByProductId(item.getProductId()).orElseThrow(
                        () -> new InternalErrorException("Запись не найдена"));
                int reservedQty = stock.getReservedQty();
                int qty = item.getQty();
                if (reservedQty >= qty) {
                    reservedQty -= qty;
                } else throw new InternalErrorException("Внутренняя ошибка сервера");
                stockMovements.setProductId(item.getProductId());
                stockMovements.setMovementType(MovementType.CONFIRM);
                stockMovements.setQty(item.getQty());
                stockMovements.setOrderId(orderId);
                stockMovements.setComment("Reservation confirmed");
                stockMovements.setCreatedAt(LocalDateTime.now());
            }
            reservationService.getReservationForAnOrderId(orderId).setStatus(Status.CONFIRMED);
            reservationService.getReservationForAnOrderId(orderId).setUpdatedAt(LocalDateTime.now());
            log.info("Резерв подтверждён");
        }
    }

    @Transactional
    public void releaseReserve(int orderId) {
        if (orderId < 0) throw new OrderNotFoundException("orderId неверно введен");
        Reservation reservation = reservationService.getReservationForAnOrderId(orderId);
        if (reservation.getStatus().equals(Status.RELEASED)) {
            log.info("Резерв освобождён");
        }
        if (reservation.getStatus().equals(Status.CONFIRMED)) {
            throw new ReservationStatusException("Резерв подтверждён.Освобождение запрещено!");
        }
        if (reservation.getStatus().equals(Status.RESERVED)) {
            List<ReservationItem> reservationItems =
                    reservationItemService.getReservationItemsForAnReservationId(reservation.getId());
            if (reservationItems == null) {
                throw new InternalErrorException("Внутренняя ошибка сервера");
            }
            StockMovements stockMovements = new StockMovements();
            for (ReservationItem item : reservationItems) {
                Stock stock = repository.findStockByProductId(item.getProductId()).orElseThrow(
                        () -> new InternalErrorException("Запись не найдена"));
                int reservedQty = stock.getReservedQty();
                int qty = item.getQty();
                int availableQty = stock.getAvailableQty();
                if (reservedQty >= qty) {
                    reservedQty -= qty;
                    availableQty += qty;
                } else throw new InternalErrorException("Внутренняя ошибка сервера");
                stockMovements.setProductId(item.getProductId());
                stockMovements.setMovementType(MovementType.RELEASE);
                stockMovements.setQty(item.getQty());
                stockMovements.setOrderId(orderId);
                stockMovements.setComment("Reservation released");
                stockMovements.setCreatedAt(LocalDateTime.now());
            }
            reservationService.getReservationForAnOrderId(orderId).setStatus(Status.RELEASED);
            reservationService.getReservationForAnOrderId(orderId).setUpdatedAt(LocalDateTime.now());
            log.info("Резерв освобождён");
        }
    }
}
