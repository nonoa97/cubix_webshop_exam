package hu.norbi.order_service.mapper;

import hu.norbi.order_service.dto.OrderDto;
import hu.norbi.order_service.model.Order;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface OrderMapper {

    Order toOrder(OrderDto orderDto);
    OrderDto toOrderDto(Order order);

    List<OrderDto> toOrderDtoList(List<Order> orders);
    List<Order> toOrderList(List<OrderDto> orderDtos);

}
