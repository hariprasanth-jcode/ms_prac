package com.example.product_service.service;

import com.example.product_service.dto.ProductRequest;
import com.example.product_service.dto.ProductResponse;
import com.example.product_service.model.Product;
import com.example.product_service.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;

    public ProductResponse createProduct(ProductRequest productRequest) {

        Product product=Product.builder()
                .skuCode(productRequest.getSkuCode())
                .name(productRequest.getName())
                .description(productRequest.getDescription())
                .price(productRequest.getPrice())
                .build();


        Product saveProduct = productRepository.save(product);

        return mapToResponse(product);
    }

    private ProductResponse mapToResponse(Product product) {
       return ProductResponse.builder()
                .id(product.getId())
                .skuCode(product.getSkuCode())
                .name(product.getName())
                .description(product.getDescription())
                .price(product.getPrice()).build();
    }


    public List<ProductResponse> getAllProducts(){

        List<Product> products = productRepository.findAll();

       return products
               .stream()
               .map(this::mapToResponse)
               .toList();
    }

    public ProductResponse getProductBySkuCode(String skuCode) {

        Product product = productRepository.findBySkuCode(skuCode)
                .orElseThrow(()->new RuntimeException("Product not found"+skuCode));
        return mapToResponse(product);
    }
}
