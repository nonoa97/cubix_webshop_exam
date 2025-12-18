package hu.norbi.shipment_service.xmlws;


import hu.norbi.shipment_service.dto.OrderWsDto;
import hu.norbi.shipment_service.jms.Jms;
import jakarta.xml.ws.AsyncHandler;
import org.apache.cxf.annotations.UseAsyncMethod;
import org.apache.cxf.jaxws.ServerAsyncResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.util.Random;
import java.util.concurrent.Future;


@Service
public class DeliverOrderXmlWsImpl implements DeliverOrderXmlWs {

    @Autowired
    private Jms jms;


    @UseAsyncMethod
    @Override
    public int deliverOrder(OrderWsDto order) {
        return 0;
    }


    public Future<Integer> deliverOrderAsync(OrderWsDto order, AsyncHandler<Integer> asyncHandler) {
        ServerAsyncResponse<Integer> response = new ServerAsyncResponse<>();
        int shipmentId = new Random().nextInt(10000);


        response.set(shipmentId);
        asyncHandler.handleResponse(response);

        jms.deliver(order.getId());

        return response;
    }




}
