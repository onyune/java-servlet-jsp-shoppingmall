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

@RequestMapping(method = RequestMapping.Method.POST, value = "/admin/product/updateAction.do")
public class AdminProductUpdateActionController implements BaseController {
    private final ProductService productService;

    public AdminProductUpdateActionController () {
        this.productService = new ProductServiceImpl(new ProductRepositoryImpl());
    }

    @Override
    public String execute(HttpServletRequest req, HttpServletResponse resp) {
        try{
            int productId = Integer.parseInt(req.getParameter("productId"));
            String productName = req.getParameter("productName");
            int price = Integer.parseInt(req.getParameter("productPrice"));
            int stock = Integer.parseInt(req.getParameter("productStock"));
            String[] categoryIdsStr = req.getParameterValues("categoryIds");
            List<Category> categories = new ArrayList<>();
            if (categoryIdsStr != null) {
                for (String id : categoryIdsStr) {
                    categories.add(new Category(Integer.parseInt(id), null));
                }
            }
            Product product = productService.getProduct(productId);

            String fileName = product.getProductImage();

            Part filePart = req.getPart("productImage");

            if (filePart != null && filePart.getSize() > 0) {
                byte[] bytes = filePart.getInputStream().readAllBytes();
                String base64 = Base64.getEncoder().encodeToString(bytes);
                String mimeType = filePart.getContentType();
                fileName = "data:" + mimeType + ";base64," + base64;
            }

            Product updatedProduct = new Product(productId, productName, price, stock, fileName, categories);

            productService.updateProduct(updatedProduct);

            return "redirect:/admin/product/list.do";

        } catch (ServletException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }catch (Exception e){
            e.printStackTrace();
            String errorId = req.getParameter("productId");
            return "redirect:/admin/product/update.do?productId=" + errorId;
        }
    }
    private String extractFileName(Part part){
        String contentDisp = part.getHeader("content-disposition");
        for(String token : contentDisp.split(";")){
            if(token.trim().startsWith("filename")){
                return token.substring(token.indexOf("=") + 2, token.length() - 1);
            }
        }
        return "";
    }
}
