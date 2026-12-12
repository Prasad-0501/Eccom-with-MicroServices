package com.ecom.product_service.service;

import com.ecom.product_service.Mapper.CategoryMapper;
import com.ecom.product_service.dto.CategoryDto;
import com.ecom.product_service.entity.Category;
import com.ecom.product_service.repo.CategoryRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
@RequiredArgsConstructor
public class CategoryServiceImp implements CategoryService {

    private final CategoryRepo categoryRepo;
    private final CategoryMapper categoryMapper;


    @Override
    public CategoryDto createCategory(CategoryDto dto) {

        Category category = categoryMapper.toEntity(dto);

        return categoryMapper.toDto(categoryRepo.save(category));
    }

    @Override
    public CategoryDto updateCategory(Long id, CategoryDto dto) {
        Category category = categoryRepo.findById(id).orElseThrow(() -> new RuntimeException("category does not exist"));
        category.setName(dto.getName());
        category.setDescription(dto.getDescription());
        category.setParentId(dto.getParentId());

        return categoryMapper.toDto(categoryRepo.save(category));
    }

    @Override
    public void deleteCategory(Long id) {
        categoryRepo.deleteById(id);
    }

    @Override
    public CategoryDto getCategory(Long id) {
        return categoryRepo.findById(id).map(categoryMapper::toDto).orElseThrow(() -> new RuntimeException("Category not found"));
    }

    @Override
    public List<CategoryDto> getAllCategories() {

        return categoryRepo.findAll()
                .stream().map(categoryMapper::toDto).toList();
    }



}
