package org.example.ite3rdecommerceapplication.features.order;

import org.example.ite3rdecommerceapplication.features.category.dto.CategoryResponse;
import org.example.ite3rdecommerceapplication.features.order.dto.CreateOrderRequest;
import org.example.ite3rdecommerceapplication.features.order.dto.OrderResponse;
import org.springframework.data.domain.Page;

import java.util.UUID;

public interface OrderService {
//Assignment: ASS03
// ーーーーーーーー
// 1. Create new order '/api/v1/orders' [POST]
// 2. Find all orders '/api/v1/orders' [GET] with pagination and sort DESC
// 3. Find order by ID '/api/v1/orders/{id}' [GET]
// 4. Soft delete order by ID '/api/v1/orders/{id}/soft-delete' [PUT]
// 5. Hard delete order by ID '/api/v1/orders/{id}' [DELETE]
// 6. Set payment status by ID '/api/v1/orders/{id}/status' [PUT]

    void hardDelete(UUID id);
    OrderResponse softDelete(UUID id);
    OrderResponse findById(UUID id);
    Page<OrderResponse> findAll(int pageNumber, int pageSize);
    OrderResponse createNew( CreateOrderRequest createOrderRequest);


}

