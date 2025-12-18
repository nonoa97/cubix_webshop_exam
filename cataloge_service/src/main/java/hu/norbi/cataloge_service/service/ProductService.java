package hu.norbi.cataloge_service.service;


import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.BooleanExpression;
import hu.norbi.cataloge_service.api.model.PriceHistoryDto;
import hu.norbi.cataloge_service.api.model.ProductDto;
import hu.norbi.cataloge_service.model.Category;
import hu.norbi.cataloge_service.model.Product;
import hu.norbi.cataloge_service.model.QProduct;
import hu.norbi.cataloge_service.repository.CategoryRepository;
import hu.norbi.cataloge_service.repository.ProductRepository;
import org.springframework.cache.annotation.Cacheable;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.hibernate.envers.AuditReaderFactory;
import org.hibernate.envers.DefaultRevisionEntity;
import org.hibernate.envers.query.AuditEntity;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.List;
import java.util.stream.Collectors;


@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;

    @PersistenceContext
    private EntityManager entityManager;

    @Transactional
    public Product createProduct(Product product) {

        if (product.getCategory() != null) {
            Category category = categoryRepository.findByNameIgnoreCase(product.getCategory().getName()).orElseThrow(
                    () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Category not found")
            );
            product.setCategory(category);
        }

        return productRepository.save(product);
    }

    @Transactional
    public Product updateProduct(int id, ProductDto dto) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Product not found"));

        if (dto.getName() != null) {
            product.setName(dto.getName());
        }

        if (dto.getPrice() != null) {
            product.setPrice(dto.getPrice());
        }

        if (dto.getCategory() != null && dto.getCategory().getName() != null) {
            Category category = categoryRepository
                    .findByNameIgnoreCase(dto.getCategory().getName())
                    .orElseThrow(() ->
                            new ResponseStatusException(HttpStatus.NOT_FOUND, "Category not found"));
            product.setCategory(category);
        }

        return productRepository.save(product);
    }

    @Transactional
    public void delete(int id) {
       productRepository.deleteById(id);
    }

    @Transactional
    public Iterable<Product> searchProducts(Predicate predicate, Pageable pageable, Double priceFrom, Double priceTo) {
        BooleanBuilder builder = new BooleanBuilder(predicate);
        QProduct root = QProduct.product;

        if (priceFrom != null) {
            builder.and(root.price.goe(priceFrom));
        }
        if (priceTo != null) {
            builder.and(root.price.loe(priceTo));
        }

       return productRepository.findAll(builder, "Product.category", pageable);

    }


    @Transactional
    @Cacheable("priceHistory")
    public List<PriceHistoryDto> getPriceHistory(int productId) {

        List<PriceHistoryDto> resultList =
                (List<PriceHistoryDto>) AuditReaderFactory.get(entityManager)
                        .createQuery()
                        .forRevisionsOfEntity(Product.class, false, true)
                        .add(AuditEntity.id().eq(productId))
                        .addOrder(AuditEntity.revisionNumber().asc())
                        .getResultList()
                        .stream()
                        .map(o -> {
                            Object[] ob = (Object[]) o;
                            DefaultRevisionEntity defaultRevisionEntity = (DefaultRevisionEntity) ob[1];
                            Product product = (Product) ob[0];

                            LocalDate revisionDate =
                                    defaultRevisionEntity.getRevisionDate()
                                            .toInstant()
                                            .atZone(ZoneId.systemDefault())
                                            .toLocalDate();

                            PriceHistoryDto dto = new PriceHistoryDto();
                            dto.setPrice(product.getPrice());
                            dto.setDateFrom(revisionDate);

                            return dto;
                        })
                        .collect(Collectors.toList());

        return resultList;
    }




}
