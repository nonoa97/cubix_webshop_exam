package hu.norbi.cataloge_service.mapper;

import hu.norbi.cataloge_service.api.model.CategoryDto;
import hu.norbi.cataloge_service.model.Category;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CategoryMapper {

    Category toCategory(CategoryDto categoryDto);
    CategoryDto toCategoryDto(Category category);

    List<Category> toCategoryList(List<CategoryDto> categoryDtoList);
    List<CategoryDto> toCategoryDtoList(List<Category> categoryList);
}
