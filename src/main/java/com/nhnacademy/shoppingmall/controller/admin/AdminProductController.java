package com.nhnacademy.shoppingmall.controller.admin;

import com.nhnacademy.shoppingmall.categories.domain.Category;
import com.nhnacademy.shoppingmall.categories.service.CategoryService;
import com.nhnacademy.shoppingmall.common.page.Page;
import com.nhnacademy.shoppingmall.products.domain.Product;
import com.nhnacademy.shoppingmall.products.service.ProductService;
import jakarta.servlet.http.HttpServletRequest;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.multipart.MultipartFile;

@Controller
@RequestMapping("/admin/product")
@RequiredArgsConstructor
public class AdminProductController {
    private final ProductService productService;
    private final CategoryService categoryService;

    @GetMapping("/register.do")
    public String productRegisterForm(Model model){
        List<Category> categories = categoryService.getCategoriesList();
        model.addAttribute("categories", categories);

        return "shop/products/product_form";
    }

    @PostMapping("/register.do")
    public String productRegister(HttpServletRequest req,
                                  @RequestParam("productName")String name,
                                  @RequestParam("productPrice") int price,
                                  @RequestParam("productStock") int stock,
                                  @RequestParam(value = "categoryIds",required = false) String[] categoryIdsStr,
                                  @RequestPart(value = "productImage",required = false) MultipartFile productImage)throws  IOException {
        List<Integer> categoryIds = new ArrayList<>();
        if (categoryIdsStr != null) {
            for (String id : categoryIdsStr) {
                categoryIds.add(Integer.parseInt(id));
            }
        }
        String fileName = "";
        if (productImage != null && !productImage.isEmpty()) {
            byte[] bytes = productImage.getBytes();
            String base64 = Base64.getEncoder().encodeToString(bytes);
            String mimeType = productImage.getContentType();
            fileName = "data:" + mimeType + ";base64," + base64;
        }

        List<Category> categories = new ArrayList<>();

        for (Integer id : categoryIds) {
            categories.add(new Category(id, null));
        }

        Product product = new Product(0, name, price, stock, fileName, categories);
        productService.createProduct(product);

        return "redirect:/admin/product/list.do";
    }

    @GetMapping("/list.do")
    public String productList(HttpServletRequest req, Model model){
        String pageParam = req.getParameter("page");
        int page = (pageParam != null && !pageParam.isBlank()) ? Integer.parseInt(pageParam) : 1;
        int pageSize = 10;
        Page<Product> productList = productService.getAllProducts(page, pageSize);

        model.addAttribute("productList", productList.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("pageSize", pageSize);
        model.addAttribute("totalPages", (productList.getTotalCount() + pageSize - 1) / pageSize);

        return "shop/products/product_list";
    }

    @GetMapping("/update.do")
    public String productUpdateForm(Model model,
                                    @RequestParam(required = false) Integer productId){
        List<Category> categories = categoryService.getCategoriesList();
        model.addAttribute("categories", categories);

        Product product = productService.getProduct(productId);
        model.addAttribute("product", product);

        return "shop/products/product_form";
    }

    @PostMapping("/updateAction.do")
    public String productUpdate(HttpServletRequest req,
                                @RequestParam("productId") int productId,
                                @RequestParam("productName")String productName,
                                @RequestParam("productPrice")int price,
                                @RequestParam("productStock")int stock,
                                @RequestParam(value = "categoryIds", required = false)String[] categoryIdsStr,
                                @RequestPart(value = "productImage",required = false) MultipartFile productImage) throws IOException {

        List<Category> categories = new ArrayList<>();
        if (categoryIdsStr != null) {
            for (String id : categoryIdsStr) {
                categories.add(new Category(Integer.parseInt(id), null));
            }
        }
        Product product = productService.getProduct(productId);

        String fileName = product.getProductImage();

        if (productImage != null && !productImage.isEmpty()) {
            byte[] bytes = productImage.getBytes();
            String base64 = Base64.getEncoder().encodeToString(bytes);
            String mimeType = productImage.getContentType();
            fileName = "data:" + mimeType + ";base64," + base64;
        }

        Product updatedProduct = new Product(productId, productName, price, stock, fileName, categories);

        productService.updateProduct(updatedProduct);

        return "redirect:/admin/product/list.do";
    }

    @PostMapping("delete.do")
    public String productDelete(HttpServletRequest req){
        try{
            int productId = Integer.parseInt(req.getParameter("productId"));

            productService.deleteProduct(productId);

            return "redirect:/admin/product/list.do";
        }catch (Exception e){
            return "redirect:/admin/product/list.do?error=delete_failed";
        }
    }
}
