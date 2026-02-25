package com.rakesh.billing_desk_app.service.impl;

import com.rakesh.billing_desk_app.entity.CategoryEntity;
import com.rakesh.billing_desk_app.entity.ItemEntity;
import com.rakesh.billing_desk_app.io.item.ItemRequest;
import com.rakesh.billing_desk_app.io.item.ItemResponse;
import com.rakesh.billing_desk_app.repository.CategoryRepository;
import com.rakesh.billing_desk_app.repository.ItemRepository;
import com.rakesh.billing_desk_app.service.ItemService;
import com.rakesh.billing_desk_app.transformer.Transformer;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import java.util.List;

@RequiredArgsConstructor
@Service
public class ItemServiceImpl implements ItemService {

    private final ItemRepository itemRepository;
    private final CategoryRepository categoryRepository;
    private final UploadFileService uploadFileService;

    @Override
    public ItemResponse add(ItemRequest request, MultipartFile file) {
        String imgUrl = uploadFileService.uploadFile(file);
        CategoryEntity categoryEntity = categoryRepository.findByCategoryId(request.getCategoryId())
                .orElseThrow(() -> new RuntimeException("category id not fount"));
        ItemEntity newEntity = Transformer.itemRequestToItemEntity(request);
        newEntity.setCategory(categoryEntity);
        newEntity.setImgUrl(imgUrl);
        newEntity = itemRepository.save(newEntity);
        return Transformer.itemEntityToItemResponse(newEntity);
    }

    @Override
    public List<ItemResponse> getAll() {
        return itemRepository
                .findAll()
                .stream()
                .map(item -> Transformer.itemEntityToItemResponse(item))
                .toList();
    }

    @Override
    public void delete(String itemId) {
        ItemEntity itemEntity = itemRepository.findByItemId(itemId)
                .orElseThrow(() -> new RuntimeException("this item id not find"));
        uploadFileService.deleteFile(itemEntity.getImgUrl());
        itemRepository.delete(itemEntity);
    }
}
