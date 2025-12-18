package hu.norbi.order_service.service;


import hu.norbi.order_service.model.Order;
import hu.norbi.order_service.model.Status;
import hu.norbi.order_service.repository.OrderRepository;
import hu.norbi.order_service.wsclient.*;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;


@Transactional
    public Order createOrder(Order order) {
        order.setStatus(Status.PENDING);
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        order.setUsername(authentication.getName());

       return orderRepository.save(order);
    }

    @PreAuthorize("hasAnyAuthority('ADMIN') or #username == authentication.name")
    public List<Order> getOrdersForUser(String username) {
            return orderRepository.findByUsername(username);
    }


    @Transactional
    public Order updateOrderStatus(int orderId, Status status) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Order not found"));
        order.setStatus(status);

        if (order.getStatus() == Status.CONFIRMED){

         order.setShipmentId(deliverOrder(order));   ;

        }

        return orderRepository.save(order);

    }



    private int deliverOrder(Order order){

    OrderWsDto orderWsDto = new OrderWsDto();
    orderWsDto.setId(order.getId());
    orderWsDto.setPickupAddress("Wepshop Address");
    orderWsDto.setDeliveryAddress(order.getDeliveryAddress());


    order.getItems().forEach(item -> {
        OrderItemWsDto orderItemWsDto = new OrderItemWsDto();
        orderItemWsDto.setProductId(item.getProductId());
        orderItemWsDto.setQuantity(item.getQuantity());
        orderItemWsDto.setProductName(item.getProductName());
        orderItemWsDto.setProductPrice(item.getProductPrice());
        orderWsDto.getItems().add(orderItemWsDto);
    });

    DeliverOrderXmlWs port = new DeliverOrderXmlWsImplService().getDeliverOrderXmlWsImplPort();
        DeliverOrder deliverOrder = new DeliverOrder();
        deliverOrder.setArg0(orderWsDto);
    int shipmentId = port.deliverOrder(deliverOrder);
        System.out.println(shipmentId);

return shipmentId;



    }

}
