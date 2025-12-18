package hu.norbi.cataloge_service.service;

import hu.norbi.cataloge_service.model.Category;
import hu.norbi.cataloge_service.repository.CategoryRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
@RequiredArgsConstructor
public class CategoryService {

    private final CategoryRepository categoryRepository;

    @Transactional
    public Category createCategory(Category category) {
        if(categoryRepository.countByName(category.getName()) > 0){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Category name already exists");
        }
        return categoryRepository.save(category);
    }
}
