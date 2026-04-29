package com.codewithmosh.store.services;

import com.codewithmosh.store.dtos.OrderDto;
import com.codewithmosh.store.exceptions.OrderNotFoundException;
import com.codewithmosh.store.exceptions.OrdersNotFoundException;
import com.codewithmosh.store.mappers.OrderMapper;
import com.codewithmosh.store.repositories.OrderRepository;
import lombok.AllArgsConstructor;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class OrderService {
    private final OrderRepository orderRepository;
    private final AuthService authService;
    private final OrderMapper mapper;

    public List<OrderDto> getAllOrders() {
        var user = authService.getCurrentUser();

        var orders = orderRepository.getOrdersByCustomer(user)
                .stream()
                .map(mapper::toDto)
                .toList();

        if (orders.isEmpty()) {
            throw new OrdersNotFoundException();
        }

        return orders;
    };

    public OrderDto getOrder(Long orderId) {
        var order = orderRepository.getOrderWithItems(orderId).orElseThrow(
                OrderNotFoundException::new);

        if (!order.isPlacedBy(authService.getCurrentUser())) {
            throw new AccessDeniedException("You do not have permission to access this resource");
        }
        return mapper.toDto(order);

    }

}

