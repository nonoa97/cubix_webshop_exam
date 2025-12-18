package hu.norbi.order_service.jms;

import hu.norbi.order_service.model.Order;
import hu.norbi.order_service.model.Status;
import hu.norbi.order_service.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import message.DeliveryStatusMessage;
import org.springframework.jms.annotation.JmsListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DeliveryMessageConsumer {

    private final OrderRepository orderRepository;

    @JmsListener(destination = "shippingstatus")
    public void onDeliveryMessage(DeliveryStatusMessage message) {

        System.out.println("Received DeliveryStatusMessage"+ message.getStatus()+ " from " + message.getOrder_id());

        Order order = orderRepository.findById(message.getOrder_id()).orElse(null);
       if (message.getStatus().equals("DELIVERED") ) {
           order.setStatus(Status.DELIVERED);
       }else {
           order.setStatus(Status.SHIPMENT_FAILED);
       }

       orderRepository.save(order);



    }

}
