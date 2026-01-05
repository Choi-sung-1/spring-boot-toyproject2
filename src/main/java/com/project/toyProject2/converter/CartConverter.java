package com.project.toyProject2.converter;

import com.project.toyProject2.domain.dto.cart.CartAddDTO;
import com.project.toyProject2.domain.vo.CartVO;

public class CartConverter {

    public static CartVO toVO(CartAddDTO cartDTO) {
        CartVO cartVO = new CartVO();
        cartVO.setMemberId(cartDTO.getMemberId());
        cartVO.setProductId(cartDTO.getProductId());
        cartVO.setCartQuantity(cartDTO.getQuantity());
        return cartVO;
    }
}
