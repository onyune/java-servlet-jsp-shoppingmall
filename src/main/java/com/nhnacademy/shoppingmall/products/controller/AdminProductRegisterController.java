package com.nhnacademy.shoppingmall.products.controller;

import com.nhnacademy.shoppingmall.common.mvc.annotation.RequestMapping;
import com.nhnacademy.shoppingmall.common.mvc.controller.BaseController;
import com.nhnacademy.shoppingmall.products.domain.Product;
import com.nhnacademy.shoppingmall.products.repository.impl.ProductRepositoryImpl;
import com.nhnacademy.shoppingmall.products.service.ProductService;
import com.nhnacademy.shoppingmall.products.service.impl.ProductServiceImpl;
import jakarta.servlet.Filter;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;
import lombok.extern.slf4j.Slf4j;

import java.io.File;
import java.io.IOException;
import java.util.Locale;
import java.util.UUID;

@Slf4j
@RequestMapping(method = RequestMapping.Method.POST, value = "/admin/product/register.do")
public class AdminProductRegisterController implements BaseController {
    private final ProductService productService;

    public AdminProductRegisterController() {
        this.productService = new ProductServiceImpl(new ProductRepositoryImpl());
    }

    @Override
    public String execute(HttpServletRequest req, HttpServletResponse resp) {
        try{
            String name = req.getParameter("productName");
            int price = Integer.parseInt(req.getParameter("productPrice"));
            int stock = Integer.parseInt(req.getParameter("productStock"));
            int categoryId = Integer.parseInt(req.getParameter("categoryId"));

            Part filePart = req.getPart("productImage");
            String fileName= "";

            if(filePart != null && filePart.getSize() > 0){
                String originalFileName = extractFileName(filePart);

                fileName = UUID.randomUUID().toString() + "_" + originalFileName;

                String uploadPath = req.getServletContext().getRealPath("/resources/upload/products");
                File uploadDir = new File(uploadPath);
                if(!uploadDir.exists()){

                    if(uploadDir.mkdirs()) {
                        log.info("폴더 생성 SUCCESS : {}", uploadPath);
                    }else{
                        log.error("폴더 생성 FAIL");
                    }
                }

                filePart.write(uploadPath + File.separator + fileName);

                fileName = "/resources/upload/products/" + fileName;
            }

            Product product = new Product(0, name, price, stock, fileName, categoryId);
            productService.createProduct(product);


        } catch (ServletException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }catch (Exception e){
            log.error("등록 실패", e);
        }
        return "redirect:/admin/product/list.do";
    }
    private String extractFileName(Part part){
        String contentDisp = part.getHeader("content-disposition");
        for(String token : contentDisp.split(";")){
            if(token.trim().startsWith("filename")){
                return token.substring(token.indexOf("=") + 2, token.length() -1);
            }
        }
        return "";
    }
}
