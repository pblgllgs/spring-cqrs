package com.pblgllgs.controller;

import com.pblgllgs.dto.ProductEvent;
import com.pblgllgs.entity.Product;
import com.pblgllgs.service.ProductCommandService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/products")
@RequiredArgsConstructor
public class ProductCommandController {

    private final ProductCommandService productCommandService;

    @PostMapping
    public ResponseEntity<Product> createProduct(@RequestBody ProductEvent productEvent) {
        return new ResponseEntity<>(productCommandService.createProduct(productEvent), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Product> updateProduct(@PathVariable("id") Long id, @RequestBody ProductEvent productEvent) {
        return new ResponseEntity<>(productCommandService.updateProduct(id, productEvent), HttpStatus.OK);
    }
}
