package hu.norbi.user_service.service;

import hu.norbi.user_service.dto.RegistrationDto;
import hu.norbi.user_service.model.Customer;
import hu.norbi.user_service.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.Set;

@Service
@RequiredArgsConstructor
public class RegistrationService {

    private  final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public void registerCustomer(RegistrationDto dto) {

      if( userRepository.existsByUsername(dto.getUsername()))
          throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Username is already in use");

      Customer customer = new Customer();
      customer.setUsername(dto.getUsername());
      customer.setEmail(dto.getEmail());
      customer.setPassword(passwordEncoder.encode(dto.getPassword()));
      customer.setRoles(Set.of("customer"));

      userRepository.save(customer);
    }
}
