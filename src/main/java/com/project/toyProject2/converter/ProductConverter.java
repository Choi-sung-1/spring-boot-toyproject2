package com.project.toyProject2.converter;

import com.project.toyProject2.domain.dto.product.ProductDetailDTO;
import com.project.toyProject2.domain.vo.ProductVO;

public class ProductConverter {

    public static ProductDetailDTO toDetailDTO(ProductVO productVO,Boolean wishStatus,double reviewRating) {

        ProductDetailDTO dto = new ProductDetailDTO();
        dto.setProductId(productVO.getProductId());
        dto.setProductName(productVO.getProductName());
        dto.setProductDescription(productVO.getProductDescription());
        dto.setProductPrice(productVO.getProductPrice());
        dto.setProductStock(productVO.getProductStock());
        dto.setReviewRatingAvg(reviewRating);
        dto.setWishStatus(wishStatus);
        return dto;
    }
}
