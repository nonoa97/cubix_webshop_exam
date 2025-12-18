package hu.norbi.user_service;

import hu.norbi.user_service.model.Customer;
import hu.norbi.user_service.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.security.crypto.password.PasswordEncoder;
import tokenlib.JwtAuthFilter;

import java.util.Set;

@SpringBootApplication(scanBasePackageClasses = { UserServiceApplication.class, JwtAuthFilter.class})
@RequiredArgsConstructor
@EnableDiscoveryClient
public class UserServiceApplication implements CommandLineRunner {

    private final PasswordEncoder passwordEncoder;
    private final UserRepository userRepository;

    public static void main(String[] args) {
        SpringApplication.run(UserServiceApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {

        Customer customer = new Customer();
        customer.setUsername("admin");
        customer.setPassword(passwordEncoder.encode("admin"));
        customer.setEmail("admin@admin.com");
        customer.setRoles(Set.of("ADMIN","customer"));
        userRepository.save(customer);

    }
}
