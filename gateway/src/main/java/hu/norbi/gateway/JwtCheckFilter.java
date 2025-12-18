package hu.norbi.gateway;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.cloud.gateway.support.ServerWebExchangeUtils;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.server.reactive.ServerHttpResponse;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;
import org.springframework.util.ObjectUtils;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;
import tokenlib.JwtService;
import java.net.URI;
import java.util.List;
import java.util.Set;

@Component
public class JwtCheckFilter implements GlobalFilter{

    @Autowired
    private JwtService jwtService;


    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {

        Set<URI> origUris = exchange.getAttribute(ServerWebExchangeUtils.GATEWAY_ORIGINAL_REQUEST_URL_ATTR);
        URI origUri = origUris.iterator().next();

        String path = origUri.getPath();
        HttpMethod method = exchange.getRequest().getMethod();


        boolean isUserPath = path.startsWith("/users");
        boolean isPublicCatalogGet = path.startsWith("/catalog") && method == HttpMethod.GET;

        if (isUserPath || isPublicCatalogGet) {
            return chain.filter(exchange);
        }


        List<String> authHeaders = exchange.getRequest().getHeaders().get("Authorization");
        if (ObjectUtils.isEmpty(authHeaders)) {
            return send401Response(exchange);
        }

        try {
            String jwtToken = authHeaders.get(0).substring(7);
            UserDetails userDetails = jwtService.parseJwt(jwtToken);

        } catch (Exception e) {
            e.printStackTrace();
            return send401Response(exchange);
        }

        return chain.filter(exchange);
    }

    private Mono<Void> send401Response(ServerWebExchange exchange) {
        ServerHttpResponse response = exchange.getResponse();
        response.setStatusCode(HttpStatus.UNAUTHORIZED);
        return response.setComplete();
    }
}
