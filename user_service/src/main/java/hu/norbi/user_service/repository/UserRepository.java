package hu.norbi.user_service.repository;


import hu.norbi.user_service.model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<Customer, Integer> {
    Optional<Customer> findByUsername(String username);
    Optional<Customer> findByFacebookId(String s);

    boolean existsByUsername(String username);
}
