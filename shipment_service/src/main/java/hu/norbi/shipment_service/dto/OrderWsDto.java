package hu.norbi.shipment_service.dto;


import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlRootElement;
import lombok.Data;

import java.util.List;

@XmlRootElement(name = "order")
@XmlAccessorType(XmlAccessType.FIELD)
@Data
public class OrderWsDto {

    private int id;
    private String pickupAddress;
    private String deliveryAddress;
    private List<OrderItemWsDto> items;

    public OrderWsDto() {
    }

    public OrderWsDto(int id, String pickupAddress, String deliveryAddress, List<OrderItemWsDto> items) {
        this.id = id;
        this.pickupAddress = pickupAddress;
        this.deliveryAddress = deliveryAddress;
        this.items = items;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getPickupAddress() {
        return pickupAddress;
    }

    public void setPickupAddress(String pickupAddress) {
        this.pickupAddress = pickupAddress;
    }

    public String getDeliveryAddress() {
        return deliveryAddress;
    }

    public void setDeliveryAddress(String deliveryAddress) {
        this.deliveryAddress = deliveryAddress;
    }

    public List<OrderItemWsDto> getItems() {
        return items;
    }

    public void setItems(List<OrderItemWsDto> items) {
        this.items = items;
    }
}
