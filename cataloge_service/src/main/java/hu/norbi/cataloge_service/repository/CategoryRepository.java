package hu.norbi.cataloge_service.repository;

import hu.norbi.cataloge_service.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CategoryRepository extends JpaRepository<Category, Integer> {
    Long countByName(String name);

    Optional<Category> findByNameIgnoreCase(String name);

}
