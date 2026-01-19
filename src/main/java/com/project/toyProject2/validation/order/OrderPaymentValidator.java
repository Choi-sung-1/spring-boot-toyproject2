package com.project.toyProject2.validation.order;

import com.project.toyProject2.domain.dto.order.OrderRequestDTO;
import org.springframework.stereotype.Service;
import org.springframework.validation.Errors;
import org.springframework.validation.Validator;

@Service
public class OrderPaymentValidator implements Validator {
    @Override
    public boolean supports(Class<?> clazz) {
        return false;
    }

    @Override
    public void validate(Object target, Errors errors) {
        OrderRequestDTO dto = (OrderRequestDTO) target;

        if (dto.getOrderAddress() ==null || dto.getOrderAddress().isEmpty()) {
            errors.rejectValue("orderAddress", "OrderRequestDTO.address.notBlank");
        }
        if (dto.getOrderDetailAddress()==null){
            errors.rejectValue("orderDetailAddress", "OrderRequestDTO.detailAddress.notBlank");
        }else if(dto.getOrderDetailAddress().length()<2){
            errors.rejectValue("orderDetailAddress", "OrderRequestDTO.detailAddress.length");
        }
    }
}
