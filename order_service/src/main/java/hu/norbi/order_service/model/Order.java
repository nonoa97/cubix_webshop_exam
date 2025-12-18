package hu.norbi.order_service.model;

import jakarta.persistence.*;
import lombok.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table(name = "orders")

public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private Integer shipmentId;
    private String username;
    private Status status;
    private String deliveryAddress;
    @ElementCollection
    private List<OrderItem> items = new ArrayList<>();



}
