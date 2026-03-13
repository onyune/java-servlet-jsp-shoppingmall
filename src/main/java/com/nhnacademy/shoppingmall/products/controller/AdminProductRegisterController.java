package com.nhnacademy.shoppingmall.products.controller;

import com.nhnacademy.shoppingmall.categories.domain.Category;
import com.nhnacademy.shoppingmall.common.mvc.annotation.RequestMapping;
import com.nhnacademy.shoppingmall.common.mvc.controller.BaseController;
import com.nhnacademy.shoppingmall.products.domain.Product;
import com.nhnacademy.shoppingmall.products.repository.impl.ProductRepositoryImpl;
import com.nhnacademy.shoppingmall.products.service.ProductService;
import com.nhnacademy.shoppingmall.products.service.impl.ProductServiceImpl;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;
import lombok.extern.slf4j.Slf4j;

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
            String[] categoryIdsStr = req.getParameterValues("categoryIds");
            List<Integer> categoryIds = new ArrayList<>();
            if(categoryIdsStr != null){
                for(String id : categoryIdsStr){
                    categoryIds.add(Integer.parseInt(id));
                }
            }

            Part filePart = req.getPart("productImage");
            String fileName = "";

            if (filePart != null && filePart.getSize() > 0) {
                byte[] bytes = filePart.getInputStream().readAllBytes();
                String base64 = Base64.getEncoder().encodeToString(bytes);
                String mimeType = filePart.getContentType();
                fileName = "data:" + mimeType + ";base64," + base64;
            }
            List<Category> categories = new ArrayList<>();

            for(Integer id : categoryIds){
                categories.add(new Category(id, null));
            }

            Product product = new Product(0, name, price, stock, fileName, categories);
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

}
