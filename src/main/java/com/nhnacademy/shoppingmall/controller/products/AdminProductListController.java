//package com.nhnacademy.shoppingmall.controller.products;
//
//import com.nhnacademy.shoppingmall.common.mvc.annotation.Inject;
//import com.nhnacademy.shoppingmall.common.mvc.annotation.RequestMapping;
//import com.nhnacademy.shoppingmall.common.mvc.annotation.Tx;
//import com.nhnacademy.shoppingmall.controller.BaseController;
//import com.nhnacademy.shoppingmall.common.page.Page;
//import com.nhnacademy.shoppingmall.products.domain.Product;
//import com.nhnacademy.shoppingmall.products.service.ProductService;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
//
//@Tx(readOnly = true)
//@RequestMapping(method = RequestMapping.Method.GET, value = "/admin/product/list.do")
//public class AdminProductListController implements BaseController {
//    @Inject
//    private ProductService productService;
//
//    @Override
//    public String execute(HttpServletRequest req, HttpServletResponse resp) {
//        String pageParam = req.getParameter("page");
//        int page = (pageParam != null && !pageParam.isBlank()) ? Integer.parseInt(pageParam) : 1;
//        int pageSize = 10;
//        Page<Product> productList = productService.getAllProducts(page, pageSize);
//
//        req.setAttribute("productList", productList.getContent());
//        req.setAttribute("currentPage", page);
//        req.setAttribute("pageSize", pageSize);
//        req.setAttribute("totalPages", (productList.getTotalCount() + pageSize - 1) / pageSize);
//
//        return "shop/products/product_list";
//    }
//}
