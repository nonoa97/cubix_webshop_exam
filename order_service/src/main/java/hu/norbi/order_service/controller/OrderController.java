package hu.norbi.order_service.controller;

import hu.norbi.order_service.dto.OrderDto;
import hu.norbi.order_service.dto.OrderItemDto;
import hu.norbi.order_service.mapper.OrderMapper;
import hu.norbi.order_service.model.Order;
import hu.norbi.order_service.model.OrderItem;
import hu.norbi.order_service.model.Status;
import hu.norbi.order_service.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;
    private final OrderMapper orderMapper;

    @PostMapping
    public OrderDto createOrder(@RequestBody OrderDto orderDto) {
        Order order = orderMapper.toOrder(orderDto);

        return orderMapper.toOrderDto(orderService.createOrder(order));
    }

    @GetMapping("/{username}")
    public List<OrderDto> getOrders(@PathVariable String username) {

        return orderMapper.toOrderDtoList(orderService.getOrdersForUser(username));
    }

    @PutMapping("/status/{orderId}")
    public OrderDto updateOrderStatus (@PathVariable int orderId, @RequestParam Status status) {

      return orderMapper.toOrderDto(orderService.updateOrderStatus(orderId, status));
    }



}
