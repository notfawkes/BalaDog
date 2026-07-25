package com.ecommerce.BalaDog.service;

import com.ecommerce.BalaDog.dto.ProductDTO;
import com.ecommerce.BalaDog.entity.ProductEntity;
import com.ecommerce.BalaDog.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {
    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public ProductDTO addProduct(ProductDTO dto){
        return toDto(productRepository.save(toEntity(dto)));
    }

    public List<ProductDTO> getAllProducts(){
        return productRepository.findAll().stream().map(this::toDto).toList();
    }


    public ProductDTO getProductById(int id) {
        return productRepository.findById(id).map(this::toDto).orElse(null);
    }

    public ProductDTO updateProduct(int id, ProductDTO dto){
        Optional<ProductEntity> product = productRepository.findById(id);
        if (product.isEmpty()) {
            return null;
        }

        ProductEntity entity = product.get();
        entity.setName(dto.getName());
        entity.setPrice(dto.getPrice());
        entity.setQuality(dto.getQuality());
        return toDto(productRepository.save(entity));
    }

    public boolean deleteProduct(int id){
        if (!productRepository.existsById(id)) {
            return false;
        }
        productRepository.deleteById(id);
        return true;
    }

    private ProductEntity toEntity(ProductDTO dto) {
        return new ProductEntity(dto.getId(), dto.getName(), dto.getPrice(), dto.getQuality());
    }

    private ProductDTO toDto(ProductEntity entity) {
        ProductDTO dto = new ProductDTO();
        dto.setId(entity.getId());
        dto.setName(entity.getName());
        dto.setPrice(entity.getPrice());
        dto.setQuality(entity.getQuality());
        return dto;
    }
}
