package com.rakesh.billing_desk_app.controller;

import com.rakesh.billing_desk_app.io.category.CategoryRequest;
import com.rakesh.billing_desk_app.io.category.CategoryResponse;
import com.rakesh.billing_desk_app.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;
import tools.jackson.databind.ObjectMapper;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/categories")
public class CategoryController {

    private final CategoryService categoryService;

    @GetMapping("/greet")
    public String greet() {
        return "Hello World";
    }

    @PostMapping("/add")
    @ResponseStatus(HttpStatus.CREATED)
    public CategoryResponse add(@RequestPart String request, @RequestPart MultipartFile file)  {
        ObjectMapper objectMapper = new ObjectMapper();
        CategoryRequest categoryRequest = null;
        try {
            categoryRequest = objectMapper.readValue(request, CategoryRequest.class);
            return categoryService.add(categoryRequest, file);
        } catch (RuntimeException e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    @GetMapping
    public List<CategoryResponse> getAll() {
        return categoryService.getAll();
    }

    @DeleteMapping("/{categoryId}")
    public void delete(@PathVariable("categoryId") String categoryId) {
        categoryService.delete(categoryId);
    }
}
