package hu.norbi.cataloge_service.repository;

import hu.norbi.cataloge_service.model.Product;
import hu.norbi.cataloge_service.model.QProduct;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;
import org.springframework.data.querydsl.binding.QuerydslBinderCustomizer;
import org.springframework.data.querydsl.binding.QuerydslBindings;

public interface ProductRepository extends JpaRepository<Product, Integer>,
        QuerydslPredicateExecutor<Product>,
        QuerydslBinderCustomizer<QProduct>,
        QuerydslWithEntityGraphRepository<Product, Integer>
{


    @Override
    default void customize(QuerydslBindings bindings, QProduct root) {


        bindings.bind(root.name)
                .first((path, value) -> path.containsIgnoreCase(value));

        bindings.bind(root.category.name)
                .first((path, value) -> path.startsWithIgnoreCase(value));


    }







}
