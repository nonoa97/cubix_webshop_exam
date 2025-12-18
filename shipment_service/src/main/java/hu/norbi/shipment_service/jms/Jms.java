package hu.norbi.shipment_service.jms;

import message.DeliveryStatusMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jms.core.JmsTemplate;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import java.util.Random;
import java.util.concurrent.CompletableFuture;

@Service
public class Jms {

    @Autowired
    private JmsTemplate jmsTemplate;

    @Async
    public CompletableFuture<?> deliver(int orderId) {
        try {
            Thread.sleep(10000);
        }catch(InterruptedException e){
            e.printStackTrace();
        }

        DeliveryStatusMessage message = new DeliveryStatusMessage();
        message.setOrder_id(orderId);
        message.setStatus("DELIVERED");
        Random random = new Random();
        int result = random.nextInt(4) + 1;
        if(result == 1) {
        message.setStatus("SHIPMENT_FAILED");
        }

        jmsTemplate.convertAndSend("shippingstatus",  message);

        return CompletableFuture.completedFuture(null);
    }

}
