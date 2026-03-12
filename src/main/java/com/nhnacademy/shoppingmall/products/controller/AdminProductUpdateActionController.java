package com.nhnacademy.shoppingmall.products.controller;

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

import java.io.File;
import java.io.IOException;
import java.util.UUID;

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
            int categoryId = Integer.parseInt(req.getParameter("categoryId"));

            Product product = productService.getProduct(productId);

            String fileName = product.getDisplayImage();

            Part filePart = req.getPart("productImage");

            if(filePart != null && filePart.getSize() > 0){
                String originalFileName = extractFileName(filePart);
                String newFileName = UUID.randomUUID().toString() + "_" + originalFileName;

                String uploadPath = req.getServletContext().getRealPath("/resources/upload/products");
                File uploadDir = new File(uploadPath);
                if(!uploadDir.exists()) uploadDir.mkdirs();

                filePart.write(uploadPath + File.separator + newFileName);

                fileName = "/resources/upload/products/" + newFileName;
            }
            Product updatedProduct = new Product(productId, productName, price, stock, fileName, categoryId);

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
