package com.project.toyProject2.converter;

import com.project.toyProject2.domain.dto.cart.CartListDTO;
import com.project.toyProject2.domain.dto.order.OrderPaymentDTO;
import com.project.toyProject2.domain.dto.order.OrderRequestDTO;
import com.project.toyProject2.domain.vo.MemberVO;
import com.project.toyProject2.domain.vo.OrderItemVO;
import com.project.toyProject2.domain.vo.OrderVO;

import java.time.LocalDateTime;
import java.util.List;

public class OrderConverter {


    public static OrderPaymentDTO toOrderPaymentDTO(MemberVO member, List<CartListDTO> cartListDTO) {
        OrderPaymentDTO orderPaymentDTO = new OrderPaymentDTO();
        orderPaymentDTO.setMemberName(member.getMemberName());
        orderPaymentDTO.setMemberLoginId(member.getMemberLoginId());
        orderPaymentDTO.setMemberPhone(member.getMemberPhone());
        orderPaymentDTO.setCartLists(cartListDTO);
        return orderPaymentDTO;
    }

    public static OrderVO toOrderVO(OrderRequestDTO orderRequestDTO,MemberVO member,List<CartListDTO>cartList) {
        OrderVO orderVO = new OrderVO();

        if (!cartList.isEmpty()) {
            if (cartList.size() != 1) {
                int cartSize = cartList.size() - 1;
                orderVO.setOrderSummary(cartList.get(0).getProductName() + " 외 " + cartSize + "건");
            }else{
                orderVO.setOrderSummary(cartList.get(0).getProductName());
            }
        }

        orderVO.setMemberId(member.getMemberId());
        orderVO.setOrderDate(LocalDateTime.now());

//      직접 결제 api를 사용하지않기때문에 정적으로 넣어줌
        orderVO.setOrderStatus("배송 준비중");
        orderVO.setOrderTotalProductPrice(orderRequestDTO.getTotalProductPrice());
        orderVO.setOrderDeliveryPrice(orderRequestDTO.getDeliveryPrice());
        orderVO.setOrderTotalPayment(orderRequestDTO.getTotalPayment());

//      직접 결제 api를 사용하지않기때문에 정적으로 넣어줌
        orderVO.setOrderPaymentMethod("계좌이체");
        orderVO.setOrderAddress(orderRequestDTO.getOrderAddress());
        orderVO.setOrderDetailAddress(orderRequestDTO.getOrderDetailAddress());
        orderVO.setOrderMemo(orderRequestDTO.getOrderMemo());
        return orderVO;
    }

    public static OrderItemVO toOrderItemVO (OrderVO orderVO,CartListDTO cartListDTO){
        OrderItemVO orderItemVO = new OrderItemVO();
        orderItemVO.setOrderId(orderVO.getOrderId());
        orderItemVO.setOrderProductId(cartListDTO.getProductId());
        orderItemVO.setOrderItemQuantity(cartListDTO.getCartQuantity());
        return orderItemVO;
    }
}
