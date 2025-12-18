package hu.norbi.user_service.security;

import hu.norbi.user_service.model.Customer;
import hu.norbi.user_service.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.ArrayList;
import java.util.Optional;
import java.util.Set;


@Service
@RequiredArgsConstructor
public class FacebookLoginService {


    private static final String FACEBOOK_URL = "https://graph.facebook.com/v13.0";

    private final UserRepository userRepository;

    @Value("${hu.webshop.fb-app-id}")
    private String fbAppId;

    @Getter
    @Setter
    public static class FacebookData{
        private String email;
        private long id;
    }

    @Getter
    @Setter
    public static class DebugTokenData {
        private String app_id;
    }

    @Getter
    @Setter
    public static class DebugTokenResponse {
        private DebugTokenData data;
    }


    @Transactional
    public UserDetails getUserDetailsForToken(String token) {
        FacebookData facebookData = getEmailOfFbUser(token);
        Customer user = findOrCreateUser(facebookData);
        return CustomerUserDetailService.createUserDetails(user);
    }

    private FacebookData getEmailOfFbUser(String fbToken) {
        checkAppId(fbToken);


        return WebClient.create(FACEBOOK_URL)
                .get()
                .uri(uriBuilder -> uriBuilder
                        .path("/me")
                        .queryParam("fields", "email,name")
                        .build()
                )
                .headers(headers -> headers.setBearerAuth(fbToken))
                .retrieve()
                .bodyToMono(FacebookData.class)
                .block();
    }


    private Customer findOrCreateUser(FacebookData facebookData) {
        Optional<Customer> byFacebookId = userRepository.findByFacebookId(String.valueOf(facebookData.id));

        return byFacebookId.orElse(userRepository.save(Customer.builder()
                .facebookId(String.valueOf(facebookData.id))
                .username(facebookData.email)
                .roles(Set.of("ROLE_CUSTOMER"))
                .email(facebookData.email)
                .password("dummy")
                .build()));
    }

    private void checkAppId(String fbToken) {
        String appId =
                WebClient.create(FACEBOOK_URL)
                        .get()
                        .uri(uriBuilder -> uriBuilder
                                .path("/debug_token")
                                .queryParam("input_token", fbToken)
                                .build())
                        .headers(headers -> headers.setBearerAuth(fbToken))
                        .retrieve()
                        .bodyToMono(DebugTokenResponse.class)
                        .block()
                        .getData().getApp_id();
        if(!fbAppId.equals(appId)) {
            throw new BadCredentialsException("The facebook auth token is for a different app!");
        }
    }



}
