package com.ecommerce.BalaDog.service;

import com.ecommerce.BalaDog.dto.ProductDTO;
import com.ecommerce.BalaDog.entity.ProductEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProductService {
    //Dummy Data
    private final List<ProductEntity> productList = new ArrayList<>();

    public ProductDTO addProduct(ProductDTO dto){
        ProductEntity entity = new ProductEntity();
        entity.setId(dto.getId());
        entity.setName(dto.getName());
        entity.setPrice(dto.getPrice());
        entity.setQuality(dto.getQuality());
        productList.add(entity);
        return dto;
    }

    public List<ProductDTO> getAllProducts(){
        List<ProductDTO> dtoList = new ArrayList<>();
        for(ProductEntity entity:productList){
            ProductDTO dto = new ProductDTO();
            dto.setId(entity.getId());
            dto.setName(entity.getName());
            dto.setPrice(entity.getPrice());
            dto.setQuality(entity.getQuality());
            dtoList.add(dto);
        }
        return dtoList;
    }


    public ProductDTO getProductById(int id) {
        for (ProductEntity entity : productList) {
            if (entity.getId() == id) {
                ProductDTO dto = new ProductDTO();
                dto.setId(entity.getId());
                dto.setName(entity.getName());
                dto.setPrice(entity.getPrice());
                dto.setQuality(entity.getQuality());
                return dto;
            }
        }
        return null;
    }

    public ProductDTO updateProduct(int id, ProductDTO dto){
        for(ProductEntity entity : productList){
            if(entity.getId() == id){
                entity.setName(dto.getName());
                entity.setPrice(dto.getPrice());
                entity.setQuality(dto.getQuality());

                ProductDTO updated = new ProductDTO();
                updated.setId(entity.getId());
                updated.setName(entity.getName());
                updated.setPrice(entity.getPrice());
                updated.setQuality(entity.getQuality());

                return updated;
            }
        }
        return null;
    }

    public String deleteProduct(int id){
        for(ProductEntity entity:productList){
            if(entity.getId()==id){
                productList.remove(entity);
                return "Product deleted";
            }
        }
        return "Product deleted";
    }

}
