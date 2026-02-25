package com.rakesh.billing_desk_app.io.item;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class ItemRequest {
    private String name;
    private String description;
    private String categoryId;
}
