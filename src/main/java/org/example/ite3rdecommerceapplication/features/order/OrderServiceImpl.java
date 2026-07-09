package org.example.ite3rdecommerceapplication.features.order;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.ite3rdecommerceapplication.features.order.dto.CreateOrderRequest;
import org.example.ite3rdecommerceapplication.features.order.dto.OrderResponse;
import org.example.ite3rdecommerceapplication.features.product.Product;
import org.example.ite3rdecommerceapplication.features.product.ProductRepository;
import org.example.ite3rdecommerceapplication.security.SecurityUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class OrderServiceImpl implements OrderService {

    private final OderRepository orderRepository;
    private final ProductRepository productRepository;
    private final OrderMapper orderMapper;




    public void hardDelete(UUID id){
        log.info("Hard delete order id {}", id);
        Order order = orderRepository.findById(id)
                .orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND));
        orderRepository.delete(order);
    }

    @Override
    public OrderResponse softDelete(UUID id){
        log.info("Soft delete order id {}", id);
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Order id has not been found."));
        order.setIsDeleted(true);
        return orderMapper.mapOrderToResponse(orderRepository.save(order));
    }

    @Override
    public OrderResponse findById(UUID id) {
        log.info("Find Order by ID: {}", id);
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Order id has not been found."));
        return orderMapper.mapOrderToResponse(order);
    }

    @Override
    public Page<OrderResponse> findAll(int pageNumber, int pageSize) {
        int page = Math.max(0, pageNumber);
        Sort sort = Sort.by(Sort.Direction.DESC, "id");
        PageRequest pageRequest = PageRequest.of(page, pageSize, sort);

        Page<Order> orderPage = orderRepository.findAll(pageRequest);
        return orderPage.map(orderMapper::mapOrderToResponse);
    }

    @Override
    public OrderResponse createNew(CreateOrderRequest createOrderRequest) {
        log.info("Create new order {}", createOrderRequest);
        final Order order = orderMapper.mapCreateOrderRequestToOrder(createOrderRequest);

        List<OrderLine> orderLines = createOrderRequest.oderLines().stream()
                .map(orderLineDto -> {
                    Product product = productRepository.findByCode(orderLineDto.code())
                            .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST,
                                    "Invalid product code: " + orderLineDto.code()));

                    OrderLine orderLine = new OrderLine();
                    orderLine.setProduct(product);
                    orderLine.setQty(orderLineDto.qty());
                    orderLine.setUnitPrice(orderLineDto.unitPrice());
                    orderLine.setOrder(order);
                    return orderLine;
                })
                .collect(Collectors.toList());

        order.setOrderLines(orderLines);

        // Security related
//        Authentication auth = SecurityContextHolder
//                .getContext()
//                .getAuthentication();
//        log.info("Authentication: {}", auth);
//        JwtAuthenticationToken jwtAuthToken = (JwtAuthenticationToken) auth;
//        log.info("JWT Token: {}", jwtAuthToken.getToken().getSubject());
//        log.info("JWT Token: {}", jwtAuthToken.getToken().getClaimAsInstant("name"));
//        order.setCustomer_Id(jwtAuthToken.getToken().getSubject());
//
        order.setCustomerId(SecurityUtils.extractUserId());

//        order.setCustomer_Id("ISTAD");
        order.setIsDeleted(false);
        order.setOrderedAt(LocalDateTime.now());
        order.setStatus(false);

        Order savedOrder = orderRepository.save(order);
        return orderMapper.mapOrderToResponse(savedOrder);
    }

}
