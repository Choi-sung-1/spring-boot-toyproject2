package com.project.toyProject2.controller;

import com.project.toyProject2.domain.dto.product.ProductListDTO;
import com.project.toyProject2.domain.dto.product.ProductListRequestDTO;
import com.project.toyProject2.domain.vo.MemberVO;
import com.project.toyProject2.domain.vo.ProductVO;
import com.project.toyProject2.domain.vo.WishListVO;
import com.project.toyProject2.service.image.ImageService;
import com.project.toyProject2.service.member.MemberService;
import com.project.toyProject2.service.product.ProductService;
import com.project.toyProject2.service.wishLIst.WishListService;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/product/*")
@RequiredArgsConstructor
@Slf4j
public class ProductController {

    private final ImageService imageService;
    private final ProductService productService;
    private final MemberService memberService;
    private final WishListService wishListService;
//    한 페이지당 제품 수
    public final static Integer PAGE_SIZE = 10;
//  로그인여부 확인 메소드
    private Optional<MemberVO> getLoginMember(HttpSession session) {
        SecurityContext context = (SecurityContext) session.getAttribute("SPRING_SECURITY_CONTEXT");
        if (context == null) return Optional.empty();
        return memberService.findMember(context.getAuthentication().getName());
    }
    @GetMapping("/list")
    public String list(Model model, HttpSession session,
                       ProductListRequestDTO productListRequestDTO) {

        Optional<MemberVO> loginMember = getLoginMember(session);
        loginMember.ifPresent(member->model.addAttribute("loginMember", member));

        List<ProductListDTO> productList = productService.findAllProducts(productListRequestDTO);

        loginMember.ifPresent(member->{
            for (ProductListDTO productListDTO : productList) {
                WishListVO wish = wishListService.findWishProductById(member.getMemberId(),productListDTO.getProductId());
                productListDTO.setWishStatus(wish!=null);
            }
        });
        model.addAttribute("productList", productList);
        model.addAttribute("productListRequestDTO", productListRequestDTO);
        return "product/productList";
    }
    @GetMapping("/form")
    public String form(Model model) {
        model.addAttribute("product", new ProductVO());
        return "product/productForm";
    }
    @PostMapping("/form")
    public String form(@ModelAttribute ProductVO productVO,@RequestParam("imageFile") MultipartFile[] files) {
        productService.saveProduct(productVO,files);
        return "redirect:/product/list";
    }
    @GetMapping("/detail/{productId}")
    public String detail(@PathVariable("productId")Long productId, Model model,HttpSession session) {
        Optional<MemberVO> loginMember = getLoginMember(session);
        loginMember.ifPresent(member->model.addAttribute("loginMember", member));

            model.addAttribute("imagePaths", imageService.findImagePaths("PRODUCT",productId));
            productService.updateReadCount(productId);

            Long memberId = loginMember.map(MemberVO::getMemberId).orElse(null);

            model.addAttribute("product", productService.getProductDetail(productId, memberId));
            return "product/productDetail";
    }
    @GetMapping("/delete/{productId}")
    public String delete(@PathVariable Long productId) {
        productService.deleteProduct(productId);
        return "redirect:/product/list";
    }



}
