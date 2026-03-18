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
//import lombok.extern.slf4j.Slf4j;
//
//@Slf4j
//@Tx
//@RequestMapping(method = Method.POST, value = "/mypage/address/register.do")
//public class AddressRegisterController implements BaseController {
//    @Inject
//    private AddressService addressService;
//
//    @Override
//    public String execute(HttpServletRequest req, HttpServletResponse resp) {
//        HttpSession session = req.getSession(false);
//        User user = (User) session.getAttribute("user");
//        String detailAddress = req.getParameter("address");
//
//        Address address = new Address(0, detailAddress, user.getUserId());
//        addressService.registerAddress(address);
//        log.info("주소등록 성공");
//
//        return "redirect:/mypage/address/list.do";
//    }
//}
