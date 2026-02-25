package com.rakesh.billing_desk_app.service;

import com.rakesh.billing_desk_app.io.category.CategoryRequest;
import com.rakesh.billing_desk_app.io.category.CategoryResponse;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface CategoryService {
    public CategoryResponse add(CategoryRequest request, MultipartFile file);
    public List<CategoryResponse> getAll();
    public void delete(String categoryId);
}
