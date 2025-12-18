package hu.norbi.shipment_service.xmlws;

import jakarta.xml.ws.Endpoint;
import lombok.RequiredArgsConstructor;
import org.apache.cxf.Bus;
import org.apache.cxf.jaxws.EndpointImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@RequiredArgsConstructor
public class XmlWebServiceConfig {


    @Autowired
    private  Bus bus;
    @Autowired
    private  DeliverOrderXmlWs deliverOrderXmlWs;

    @Bean
    Endpoint endpoint() {
        EndpointImpl endpoint = new EndpointImpl(bus, deliverOrderXmlWs);
        endpoint.publish("/deliverOrder");
        return endpoint;
    }


}
