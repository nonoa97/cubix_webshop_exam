package hu.norbi.shipment_service.xmlws;


import hu.norbi.shipment_service.dto.OrderWsDto;
import jakarta.jws.WebService;
import jakarta.xml.ws.ResponseWrapper;

@WebService
public interface DeliverOrderXmlWs {

    @ResponseWrapper(localName = "deliverOrderResponse", className = "java.lang.Integer")
    public int deliverOrder(OrderWsDto order);
}
