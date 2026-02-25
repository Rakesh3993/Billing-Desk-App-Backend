package com.rakesh.billing_desk_app.io.category;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class CategoryRequest {
    private String name;
    private String description;
    private String bgColor;
}
