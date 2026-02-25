package com.rakesh.billing_desk_app.service;


import com.rakesh.billing_desk_app.io.item.ItemRequest;
import com.rakesh.billing_desk_app.io.item.ItemResponse;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface ItemService {
    ItemResponse add(ItemRequest request, MultipartFile file);
    List<ItemResponse> getAll();
    void delete(String itemId);
}
