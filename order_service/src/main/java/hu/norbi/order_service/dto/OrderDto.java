package hu.norbi.order_service.dto;

import lombok.Data;

import java.util.List;

@Data
public class OrderDto {

    private Integer id;
    private Integer shipmentId;
    private String username;
    private String deliveryAddress;
    private String status;
    private List<OrderItemDto> items;

}
