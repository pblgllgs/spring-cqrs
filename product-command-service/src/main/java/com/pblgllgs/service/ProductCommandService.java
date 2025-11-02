package com.pblgllgs.service;

import com.pblgllgs.dto.ProductEvent;
import com.pblgllgs.entity.Product;
import com.pblgllgs.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProductCommandService {

    private final KafkaTemplate<String, Object> kafkaTemplate;

    private final ProductRepository productRepository;

    public Product createProduct(ProductEvent productEventRequest) {
        Product productSaved = productRepository.save(productEventRequest.getProduct());

        ProductEvent productEvent = new ProductEvent("CreateProduct", productSaved);
        kafkaTemplate.send("product-event-topic", productEvent);

        return productSaved;
    }

    public Product updateProduct(Long id, ProductEvent productEventRequest) {
        Product productDB = productRepository.findById(id).orElseThrow(() -> new RuntimeException("product not found"));
        productDB.setName(productEventRequest.getProduct().getName());
        productDB.setDescription(productEventRequest.getProduct().getDescription());
        productDB.setPrice(productEventRequest.getProduct().getPrice());
        Product productUpdated = productRepository.save(productDB);

        ProductEvent productEvent = new ProductEvent("UpdateProduct", productUpdated);
        kafkaTemplate.send("product-event-topic", productEvent);

        return productUpdated;
    }
}
