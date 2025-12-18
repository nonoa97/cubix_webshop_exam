package hu.norbi.cataloge_service.mapper;

import hu.norbi.cataloge_service.api.model.ProductDto;
import hu.norbi.cataloge_service.model.Product;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ProductMapper {

    ProductDto toProductDto(Product product);
    Product toProduct(ProductDto productDto);

    List<ProductDto> toProductDtoList(List<Product> productList);
    List<Product> toProductList(List<ProductDto> productDtoList);

    List<ProductDto> toProductDtoList(Iterable<Product> productList);

}
