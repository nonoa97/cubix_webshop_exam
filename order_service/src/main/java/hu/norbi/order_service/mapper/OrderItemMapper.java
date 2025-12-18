package hu.norbi.order_service.mapper;


import hu.norbi.order_service.dto.OrderItemDto;
import hu.norbi.order_service.model.OrderItem;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface OrderItemMapper {

    OrderItem toOrderItem(OrderItemDto dto);
    OrderItemDto toOrderItemDto(OrderItem orderItem);

}
