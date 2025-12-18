package hu.norbi.order_service.dto;

import lombok.Data;

@Data
public class OrderItemDto {

    private Integer productId;
    private String productName;
    private Double productPrice;
    private Integer quantity;


}
