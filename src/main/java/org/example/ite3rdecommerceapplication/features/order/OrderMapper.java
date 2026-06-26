package org.example.ite3rdecommerceapplication.features.order;

import org.example.ite3rdecommerceapplication.features.order.dto.CreateOrderRequest;
import org.example.ite3rdecommerceapplication.features.order.dto.OrderResponse;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface OrderMapper {

    Order mapCreateOrderRequestToOrder(CreateOrderRequest createOrderRequest);
    OrderResponse mapOrderToResponse(Order order);

}
