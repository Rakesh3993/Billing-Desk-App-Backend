package com.rakesh.billing_desk_app.service.impl;

import com.rakesh.billing_desk_app.entity.CategoryEntity;
import com.rakesh.billing_desk_app.io.category.CategoryRequest;
import com.rakesh.billing_desk_app.io.category.CategoryResponse;
import com.rakesh.billing_desk_app.repository.CategoryRepository;
import com.rakesh.billing_desk_app.service.CategoryService;
import com.rakesh.billing_desk_app.transformer.Transformer;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;
    private final UploadFileService uploadFileService;

    @Override
    public CategoryResponse add(CategoryRequest request, MultipartFile file) {
        String imgUrl = uploadFileService.uploadFile(file);
        CategoryEntity newEntity = Transformer.categoryRequestToCategoryEntity(request);
        newEntity.setImgUrl(imgUrl);
        newEntity = categoryRepository.save(newEntity);
        return Transformer.categoryEntityToCategoryResponse(newEntity);
    }

    @Override
    public List<CategoryResponse> getAll() {
        return categoryRepository
                .findAll()
                .stream()
                .map(category->Transformer.categoryEntityToCategoryResponse(category))
                .toList();
    }

    @Override
    public void delete(String categoryId) {
        CategoryEntity categoryEntity = categoryRepository.findByCategoryId(categoryId)
                .orElseThrow(()->new RuntimeException("This category id is not found"));
        uploadFileService.deleteFile(categoryEntity.getImgUrl());
        categoryRepository.delete(categoryEntity);
    }
}
