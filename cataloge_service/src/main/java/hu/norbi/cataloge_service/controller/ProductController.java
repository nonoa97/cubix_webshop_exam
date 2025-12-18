package hu.norbi.cataloge_service.controller;

import com.querydsl.core.types.Predicate;
import hu.norbi.cataloge_service.api.ProductControllerApi;
import hu.norbi.cataloge_service.api.model.PriceHistoryDto;
import hu.norbi.cataloge_service.api.model.ProductDto;
import hu.norbi.cataloge_service.mapper.ProductMapper;
import hu.norbi.cataloge_service.model.Product;
import hu.norbi.cataloge_service.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.core.MethodParameter;
import org.springframework.data.domain.Pageable;
import org.springframework.data.querydsl.binding.QuerydslPredicate;
import org.springframework.data.web.PageableHandlerMethodArgumentResolver;
import org.springframework.data.web.SortDefault;
import org.springframework.data.web.querydsl.QuerydslPredicateArgumentResolver;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.support.WebDataBinderFactory;
import org.springframework.web.context.request.NativeWebRequest;
import org.springframework.web.method.support.ModelAndViewContainer;

import java.lang.reflect.Method;
import java.util.List;
import java.util.Optional;


@RestController
@RequiredArgsConstructor
public class ProductController implements ProductControllerApi {

    private final ProductMapper productMapper;
    private final ProductService productService;
    private final NativeWebRequest webRequest;
    private final PageableHandlerMethodArgumentResolver pageableResolver;
    private final QuerydslPredicateArgumentResolver predicateResolver;

    @Override
    public Optional<NativeWebRequest> getRequest() {
        return ProductControllerApi.super.getRequest();
    }

    @Override
    public ResponseEntity<ProductDto> createProduct(ProductDto productDto) {
      Product product = productService.createProduct(productMapper.toProduct(productDto));
      return ResponseEntity.ok(productMapper.toProductDto(product));
    }

    @Override
    public ResponseEntity<Void> deleteProduct(Integer id) {
        productService.delete(id);
        return ResponseEntity.ok().build();
    }

    @Override
    public ResponseEntity<ProductDto> updateProduct(Integer id, ProductDto productDto) {
    Product product = productService.updateProduct(id, productDto);
    return ResponseEntity.ok(productMapper.toProductDto(product));
    }

    @Override
    public ResponseEntity<List<ProductDto>> searchProduct(Double priceFrom, Double priceTo, Integer page, Integer size, String sort) {
        Predicate predicate = createPredicate("configurePredicate");
        Pageable pageable = createPageable( "configPageable");

        return ResponseEntity.ok(productMapper.toProductDtoList(productService.searchProducts(predicate,pageable, priceFrom, priceTo )));
    }

    public void configPageable(@SortDefault("id") Pageable pageable) {

    }

    public void configurePredicate(@QuerydslPredicate(root = Product.class) Predicate predicate){

    }

    private Predicate createPredicate(String configMethodName) {
        Method method;
        try {
            method = this.getClass().getMethod(configMethodName, Predicate.class);
            MethodParameter methodParameter = new MethodParameter(method, 0);
            ModelAndViewContainer mavContainer = null;
            WebDataBinderFactory binderFactory = null;
            return (Predicate) predicateResolver.resolveArgument(methodParameter, mavContainer, webRequest, binderFactory);
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }

    private Pageable createPageable(String pageableConfigurerMethodName) {
        Method method = null;
        try {
            method = this.getClass().getMethod(pageableConfigurerMethodName, Pageable.class);
        } catch (NoSuchMethodException e) {
            throw new RuntimeException(e);
        }
        MethodParameter methodParameter = new MethodParameter(method, 0);
        ModelAndViewContainer mavContainer= null;
        WebDataBinderFactory binderFactory = null;
        Pageable pageable = pageableResolver.resolveArgument(methodParameter, mavContainer, webRequest, binderFactory);
        return pageable;
    }

    @Override
    public ResponseEntity<List<PriceHistoryDto>> getPriceHistory(Integer id) {
        return ResponseEntity.ok(productService.getPriceHistory(id));
    }
}
