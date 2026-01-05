package com.project.toyProject2.service.product;

import com.project.toyProject2.converter.ProductConverter;
import com.project.toyProject2.domain.dto.product.ProductDetailDTO;
import com.project.toyProject2.domain.dto.product.ProductListDTO;
import com.project.toyProject2.domain.dto.product.ProductListRequestDTO;
import com.project.toyProject2.domain.vo.ImageVO;
import com.project.toyProject2.domain.vo.ProductVO;
import com.project.toyProject2.domain.vo.WishListVO;
import com.project.toyProject2.repository.ImageDAO;
import com.project.toyProject2.repository.ProductDAO;
import com.project.toyProject2.repository.ReviewDAO;
import com.project.toyProject2.repository.WishListDAO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.*;

import static com.project.toyProject2.controller.ProductController.PAGE_SIZE;

@Slf4j
@Service
@RequiredArgsConstructor

public class ProductServiceImpl implements ProductService {
    private final ProductDAO productDAO;
    private final ImageDAO imageDAO;
    private final WishListDAO wishListDAO;
    private final ReviewDAO reviewDAO;

//    이미지 저장 메소드
    private void saveImages(ProductVO productVO, MultipartFile[] files) {
        if (files == null) return;

        int index = 0;
        for (MultipartFile file : files) {
            if (file.isEmpty()) {
                continue;
            }
            String fileName = file.getOriginalFilename();
            String filePath = "/Users/ChoiSungWon/Documents/Develope/spring/project/toyProject2/src/main/resources/static/images";

            File dir = new File(filePath);
            if (!dir.exists()) {
                dir.mkdirs();
            }
            File targetFile = new File(dir, fileName);
            try {
                file.transferTo(targetFile);
            } catch (IOException e) {
                throw new RuntimeException("파일 저장 실패", e);
            }

            ImageVO image = new ImageVO();
            image.setImageOriginalName(fileName);
            UUID uuid = UUID.randomUUID();
            image.setMainImage(index == 0 ? "Y" : "N");
            image.setImagePath(uuid + "_" + filePath);
            image.setImageType("PRODUCT");
            image.setReferenceId(productVO.getProductId());
            index++;
            imageDAO.insert(image);
        }
    }

    //    상품 등록
    @Override
    public void saveProduct(ProductVO productVO, MultipartFile[] files) {
        productDAO.insertProduct(productVO);
        saveImages(productVO, files);
    }
//    상품 조회
    @Override
    public ProductDetailDTO getProductDetail(Long productId,Long memberId) {

        ProductVO productVO = productDAO.selectProductById(productId);
        Double reviewRating = Optional.ofNullable(reviewDAO.selectRatingAvg(productId)).orElse(0.0);
        WishListVO findProduct = wishListDAO.selectWishProductById(memberId,productId);
        Boolean wishStatus = (findProduct!=null);

        return ProductConverter.toDetailDTO(productVO,wishStatus,reviewRating);
    }

    @Override
    public ProductVO findProductByPk(Long productId) {
        return productDAO.selectProductById(productId);
    }

    //    전체 상품 조회
    @Override
    public List<ProductListDTO> findAllProducts(ProductListRequestDTO productListRequestDTO) {
        if (productListRequestDTO.getCurrentPage()==null){
            productListRequestDTO.setCurrentPage(1);
        }
        int totalProduct = productDAO.selectProductCount(productListRequestDTO.getKeyword());
        productListRequestDTO.setTotalPage((totalProduct==0)?1:(int)Math.ceil((double)totalProduct/PAGE_SIZE));
        int pageBlockSize = 5; //한번에 보여줄 페이지 블록 수 ex)1,2,3,4,5 혹은 6,7,8,9,10
        productListRequestDTO.setStartPage(Math.max(1,productListRequestDTO.getCurrentPage()-2));
        productListRequestDTO.setEndPage(Math.min(productListRequestDTO.getTotalPage(),productListRequestDTO.getStartPage()+pageBlockSize-1));

        productListRequestDTO.setPageSize(PAGE_SIZE);
        productListRequestDTO.setStartRow((productListRequestDTO.getCurrentPage()-1)*PAGE_SIZE);
        return productDAO.selectAllProducts(productListRequestDTO);
    }
//    상품 재고 업데이트
    @Override
    public void updateProductStock(Long productId,Integer productStock) {
        productDAO.updateProduct(productId,productStock);
    }

    @Override
    public void updateReadCount(Long productId) {
        productDAO.updateProductReadCount(productId);
    }

    //    상품 삭제
    @Override
    public void deleteProduct(Long productId) {
        imageDAO.delete("PRODUCT",productId);
        productDAO.deleteProductById(productId);
    }
}
