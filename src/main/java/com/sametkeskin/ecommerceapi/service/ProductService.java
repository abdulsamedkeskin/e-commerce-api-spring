package com.sametkeskin.ecommerceapi.service;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import com.sametkeskin.ecommerceapi.dto.ProductDto;
import com.sametkeskin.ecommerceapi.dto.ProductRequest;
import com.sametkeskin.ecommerceapi.dto.ProductUpdateRequest;
import com.sametkeskin.ecommerceapi.exception.NotFoundException;
import com.sametkeskin.ecommerceapi.model.Details;
import com.sametkeskin.ecommerceapi.model.Product;
import com.sametkeskin.ecommerceapi.repository.CategoryRepository;
import com.sametkeskin.ecommerceapi.repository.ProductRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ModelMapper modelMapper;
    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;

    public List<ProductDto> getAllProducts() {
        List<Product> products = productRepository.findAll();
        return products.stream().map(product -> modelMapper.map(product, ProductDto.class)).toList();
    }

    public ProductDto getProductById(UUID productId) throws NotFoundException {
        Product product = productRepository.findByProductId(productId)
                .orElseThrow(() -> new NotFoundException("Product not found"));
        return modelMapper.map(product, ProductDto.class);
    }

    public ProductDto createProduct(ProductRequest productRequest) throws NotFoundException {
        if (!categoryRepository.existsByCategoryId(productRequest.getCategoryId())) {
            throw new NotFoundException("Category not found");
        }
        Product product = new Product();
        product.setProductName(productRequest.getProductName());
        product.setProductDescription(productRequest.getProductDescription());
        product.setProductPrice(productRequest.getProductPrice());
        product.setProductStock(productRequest.getProductStock());
        product.setCategory(categoryRepository.findByCategoryId(productRequest.getCategoryId()).get());
        product.setProductRating(BigDecimal.ZERO);
        if (productRequest.getDetails() != null) {
            List<Details> details = productRequest.getDetails().stream()
                    .map(detail -> modelMapper.map(detail, Details.class)).collect(Collectors.toList());
            product.setDetails(details);
        }
        productRepository.save(product);
        return modelMapper.map(product, ProductDto.class);
    }

    public ProductUpdateRequest updateProduct(ProductUpdateRequest productDto) throws NotFoundException {
        Product product = productRepository.findByProductId(productDto.getProductId())
                .orElseThrow(() -> new NotFoundException("Product not found"));
        modelMapper.map(productDto, product);
        productRepository.save(product);
        return productDto;
    }

    public void deleteProduct(UUID productId) throws NotFoundException {
        Product product = productRepository.findByProductId(productId)
                .orElseThrow(() -> new NotFoundException("Product not found"));
        productRepository.delete(product);
    }

}
