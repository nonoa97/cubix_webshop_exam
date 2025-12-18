package hu.norbi.cataloge_service.controller;

import hu.norbi.cataloge_service.api.CategoryControllerApi;
import hu.norbi.cataloge_service.api.model.CategoryDto;
import hu.norbi.cataloge_service.mapper.CategoryMapper;
import hu.norbi.cataloge_service.model.Category;
import hu.norbi.cataloge_service.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.context.request.NativeWebRequest;

import java.util.Optional;

@RestController
@RequiredArgsConstructor
public class CategoryController implements CategoryControllerApi {

    private final CategoryMapper categoryMapper;
    private final CategoryService categoryService;


    @Override
    public Optional<NativeWebRequest> getRequest() {
        return CategoryControllerApi.super.getRequest();
    }

    @Override
    public ResponseEntity<CategoryDto> createCategory(CategoryDto categoryDto) {
        Category createdCategory = categoryService.createCategory(categoryMapper.toCategory(categoryDto));
        return ResponseEntity.ok(categoryMapper.toCategoryDto(createdCategory));
    }
}
