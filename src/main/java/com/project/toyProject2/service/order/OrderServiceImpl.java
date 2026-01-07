package com.project.toyProject2.service.order;

import com.project.toyProject2.converter.OrderConverter;
import com.project.toyProject2.domain.dto.cart.CartListDTO;
import com.project.toyProject2.domain.dto.order.OrderPaymentDTO;
import com.project.toyProject2.domain.dto.order.OrderRequestDTO;
import com.project.toyProject2.domain.vo.MemberVO;
import com.project.toyProject2.domain.vo.OrderItemVO;
import com.project.toyProject2.domain.vo.OrderVO;
import com.project.toyProject2.domain.vo.ProductVO;
import com.project.toyProject2.repository.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.*;

@Slf4j
@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {
    private final CartDAO cartDAO;
    private final MemberDAO memberDAO;
    private final OrderDAO orderDAO;
    private final OrderItemDAO orderItemDAO;
    private final ProductDAO productDAO;

    @Override
    public OrderPaymentDTO orderPaymentPage(MemberVO member) {
        OrderPaymentDTO orderPaymentDTO = OrderConverter.toOrderPaymentDTO(member,cartDAO.selectCartList(member.getMemberId()));
        orderPaymentDTO.calcTotalPrice();
        return orderPaymentDTO;
    }

    @Transactional
    @Override
    public void saveOrder(OrderRequestDTO orderRequestDTO) {
        MemberVO member = memberDAO.selectMemberById(orderRequestDTO.getMemberLoginId()).get();
        List<CartListDTO> cartList = cartDAO.selectCartList(member.getMemberId());

        OrderVO orderVO = OrderConverter.toOrderVO(orderRequestDTO,member,cartList);

        orderDAO.insertOrder(orderVO);

        for (CartListDTO cartListDTO : cartList) {
            OrderItemVO orderItemVO = OrderConverter.toOrderItemVO(orderVO,cartListDTO);
            orderItemDAO.insertOrderItem(orderItemVO);
            ProductVO product = productDAO.selectProductById(cartListDTO.getProductId());
            productDAO.decreaseStock(product.getProductId(), product.getProductStock()-cartListDTO.getCartQuantity());
        }
        cartDAO.deleteAll(member.getMemberId());
    }

    @Override
    public List<OrderVO> orderList(Long memberId) {
        return orderDAO.selectOrderList(memberId);
    }

    @Override
    public OrderVO findOrder(Long orderId) {
        return orderDAO.selectOrderById(orderId);
    }
}
