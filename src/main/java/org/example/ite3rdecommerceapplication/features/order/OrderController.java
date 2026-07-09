package org.example.ite3rdecommerceapplication.features.order;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.ite3rdecommerceapplication.features.order.dto.CreateOrderRequest;
import org.example.ite3rdecommerceapplication.features.order.dto.OrderResponse;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("api/v1/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @ResponseStatus(HttpStatus.NO_CONTENT)
    @DeleteMapping("/{id}")
    public void hardDelete(@PathVariable UUID id) {
        orderService.hardDelete(id);
    }

    @ResponseStatus(HttpStatus.OK)
    @PutMapping("/{id}/soft-delete")
    public OrderResponse softDelete(@PathVariable UUID id) {
        return orderService.softDelete(id);
    }

    @ResponseStatus(HttpStatus.OK)
    @GetMapping("/{id}")
    public OrderResponse findById(@PathVariable UUID id) {
        return orderService.findById(id);
    }

    @ResponseStatus(HttpStatus.OK)
    @GetMapping
    public Page<OrderResponse> findAll(
           @RequestParam(required = false, defaultValue = "0") int pageNumber,
           @RequestParam(required = false, defaultValue = "25") int pageSize){
        return orderService.findAll(pageNumber, pageSize);
    }

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping
    public OrderResponse createNew(@Valid @RequestBody CreateOrderRequest createOrderRequest){
        return orderService.createNew(createOrderRequest);
    }

}
