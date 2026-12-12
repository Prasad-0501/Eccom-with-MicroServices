package com.ecom.product_service.Mapper;

import com.ecom.product_service.dto.ProductDto;
import com.ecom.product_service.entity.Category;
import com.ecom.product_service.entity.Product;
import org.springframework.stereotype.Component;

@Component
public class ProductMapper {

    public ProductDto toDto(Product product){

        return  ProductDto.builder()
                .id(product.getId())
                .name(product.getName())
                .description(product.getDescription())
                .price(product.getPrice())
                .discountPrice(product.getDiscountPrice())
                .quantity(product.getQuantity())
                .brand(product.getBrand())
                .imageUrl(product.getImageUrl())
                .categoryId(product.getCategory().getId())
                .build();
    }

    public Product toEntity(ProductDto dto, Category category){
        return Product.builder()
                .name(dto.getName())
                .description(dto.getDescription())
                .price(dto.getPrice())
                .discountPrice(dto.getDiscountPrice())
                .quantity(dto.getQuantity())
                .brand(dto.getBrand())
                .imageUrl(dto.getImageUrl())
                .category(category)
                .build();
    }
}
