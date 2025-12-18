package hu.norbi.user_service.controller;

import hu.norbi.user_service.dto.RegistrationDto;
import hu.norbi.user_service.service.RegistrationService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class RegistrationController {

    private final RegistrationService registrationService;

    @PostMapping("/api/register")
    public void registerCustomer(@RequestBody RegistrationDto dto) {

         registrationService.registerCustomer(dto);
    }
}
