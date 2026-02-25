package com.rakesh.billing_desk_app.io.item;

import com.rakesh.billing_desk_app.io.category.CategoryResponse;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.sql.Timestamp;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class ItemResponse {
    private String itemId;
    private String name;
    private String description;
    private String imgUrl;
    private Timestamp createdAt;
    private Timestamp updatedAt;
    private CategoryResponse category;
    private String categoryId;
}
