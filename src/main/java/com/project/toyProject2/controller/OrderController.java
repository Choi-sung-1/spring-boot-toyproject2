package com.project.toyProject2.controller;

import com.project.toyProject2.domain.dto.order.OrderItemDetailDTO;
import com.project.toyProject2.domain.dto.order.OrderPaymentDTO;
import com.project.toyProject2.domain.dto.order.OrderRequestDTO;
import com.project.toyProject2.domain.vo.MemberVO;
import com.project.toyProject2.domain.vo.OrderVO;
import com.project.toyProject2.service.member.MemberServiceImpl;
import com.project.toyProject2.service.orderItem.OrderItemServiceImpl;
import com.project.toyProject2.service.order.OrderServiceImpl;
import com.project.toyProject2.util.LoginUtils;
import com.project.toyProject2.validation.order.OrderPaymentValidator;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/order/*")
@RequiredArgsConstructor
@Slf4j
public class OrderController {

    private final MemberServiceImpl memberService;
    private final OrderServiceImpl orderService;
    private final OrderItemServiceImpl orderItemService;
    private final LoginUtils loginUtils;
    private final OrderPaymentValidator orderPaymentValidator;

    @GetMapping("/orderPayment")
    public String orderPayment(Model model, HttpSession session) {
            Optional<MemberVO> loginMember = loginUtils.getLoginMember(session);
            loginMember.ifPresent(member->{
                OrderPaymentDTO orderPaymentDTO =orderService.orderPaymentPage(member);
                model.addAttribute("orderPaymentDTO", orderPaymentDTO);
                model.addAttribute("orderRequestDTO", new OrderRequestDTO());
            });
        return "/order/orderPayment";
    }
    @PostMapping("/orderPayment")
    public String orderPayment(@Validated @ModelAttribute OrderRequestDTO orderRequestDTO, BindingResult bindingResult,Model model, HttpSession session) {
        orderPaymentValidator.validate(orderRequestDTO, bindingResult);
        if (bindingResult.hasErrors()) {
            Optional<MemberVO> loginMember = loginUtils.getLoginMember(session);
            loginMember.ifPresent(member->{
                OrderPaymentDTO orderPaymentDTO =orderService.orderPaymentPage(member);
                model.addAttribute("orderPaymentDTO", orderPaymentDTO);
            });
            return "/order/orderPayment";
        }
        orderService.saveOrder(orderRequestDTO);
        return "redirect:/order/orderList";
    }
    @GetMapping("/orderList")
    public String orderList(Model model, HttpSession session) {
            Optional<MemberVO> loginMember = loginUtils.getLoginMember(session);
            loginMember.ifPresent(member->{
                List<OrderVO> orderList = orderService.orderList(member.getMemberId());
                model.addAttribute("orderList", orderList);
            });
        return "/order/orderList";
    }
    @GetMapping("/orderDetail/{orderId}")
    public String orderDetail(Model model, @PathVariable Long orderId) {
        OrderVO order = orderService.findOrder(orderId);
        MemberVO member = memberService.findMemberByPk(order.getMemberId());
        List<OrderItemDetailDTO> orderItems = orderItemService.findOrderItemById(orderId);
        model.addAttribute("order", order);
        model.addAttribute("member", member);
        model.addAttribute("orderItems", orderItems);
        return "/order/orderDetail";
    }
}
