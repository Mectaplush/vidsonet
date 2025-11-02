package com.vidsonet_backend.service;

import com.vidsonet_backend.dto.categrory.CategoryDTO;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public interface CategoryService {
    @Transactional(readOnly = true)
    List<CategoryDTO> getAllCategories();

    @Transactional(readOnly = true)
    CategoryDTO getCategoryById(Long id);

    CategoryDTO createCategory(CategoryDTO categoryDTO);
}
