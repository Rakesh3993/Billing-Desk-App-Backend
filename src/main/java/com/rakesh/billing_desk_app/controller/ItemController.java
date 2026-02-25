package com.rakesh.billing_desk_app.controller;

import com.rakesh.billing_desk_app.io.item.ItemRequest;
import com.rakesh.billing_desk_app.io.item.ItemResponse;
import com.rakesh.billing_desk_app.service.ItemService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import tools.jackson.databind.ObjectMapper;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/items")
public class ItemController {

    private final ItemService itemService;

    @GetMapping("/greet")
    public String greet() {
        return "Hello";
    }

    @PostMapping("/add")
    public ItemResponse add(@RequestPart String request, MultipartFile file) {
        ObjectMapper objectMapper = new ObjectMapper();
        ItemRequest itemRequest = null;
        try {
            itemRequest = objectMapper.readValue(request, ItemRequest.class);
            return itemService.add(itemRequest, file);
        } catch (RuntimeException e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    @GetMapping
    public List<ItemResponse> getAll() {
        return itemService.getAll();
    }

    @DeleteMapping("/{itemId}")
    public void delete(@PathVariable("itemId") String itemId) {
         itemService.delete(itemId);
    }
}
