package com.pblgllgs.controller;

import com.pblgllgs.entity.Product;
import com.pblgllgs.service.ProductQueryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/products")
@RequiredArgsConstructor
public class ProductQueryController {
    private final ProductQueryService productQueryService;

    @GetMapping
    public ResponseEntity<List<Product>> fetchAllProducts(){
        return new ResponseEntity<>(productQueryService.getProducts(), HttpStatus.OK);
    }
}
