//package com.nhnacademy.shoppingmall.controller.mypage.address;
//
//import com.nhnacademy.shoppingmall.address.domain.Address;
//import com.nhnacademy.shoppingmall.address.service.AddressService;
//import com.nhnacademy.shoppingmall.common.mvc.annotation.Inject;
//import com.nhnacademy.shoppingmall.common.mvc.annotation.RequestMapping;
//import com.nhnacademy.shoppingmall.common.mvc.annotation.RequestMapping.Method;
//import com.nhnacademy.shoppingmall.common.mvc.annotation.Tx;
//import com.nhnacademy.shoppingmall.controller.BaseController;
//import com.nhnacademy.shoppingmall.user.domain.User;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
//import jakarta.servlet.http.HttpSession;
//import java.util.List;
//import lombok.extern.slf4j.Slf4j;
//
//@Slf4j
//@Tx(readOnly = true)
//@RequestMapping(method = Method.GET, value = "/mypage/address/list.do")
//public class AddressListController implements BaseController {
//    @Inject
//    private AddressService addressService;
//
//    @Override
//    public String execute(HttpServletRequest req, HttpServletResponse resp) {
//        HttpSession session = req.getSession(false);
//        User user = (User) session.getAttribute("user");
//        try{
//            List<Address> addresses = addressService.getAddressesByUserId(user.getUserId());
//            req.setAttribute("addresses", addresses);
//        } catch (Exception e) {
//            log.error("주소 목록 조회 실패: {}", e.getMessage() );
//        }
//
//        return "mypage/address/list";
//    }
//}
