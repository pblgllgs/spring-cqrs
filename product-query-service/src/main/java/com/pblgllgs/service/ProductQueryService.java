package com.pblgllgs.service;

import com.pblgllgs.dto.ProductEvent;
import com.pblgllgs.entity.Product;
import com.pblgllgs.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class ProductQueryService {
    private final ProductRepository productRepository;

    public List<Product> getProducts() {
        return productRepository.findAll();
    }

    @KafkaListener(topics = "product-event-topic", groupId = "product-event-group")
    public void processProductEvents(ProductEvent productEvent) {
        Product product = productEvent.getProduct();

        if (productEvent.getEventType().equals("CreateProduct")) {
            productRepository.save(product);
        }

        if (productEvent.getEventType().equals("UpdateProduct")) {
            if (productRepository.findById(product.getId()).isEmpty()) {
                log.info("Product not exist");
            }
            Product productDB = productRepository.findById(product.getId()).get();
            productDB.setName(product.getName());
            productDB.setDescription(product.getDescription());
            productDB.setPrice(product.getPrice());
            productRepository.save(productDB);
        }
    }
}
