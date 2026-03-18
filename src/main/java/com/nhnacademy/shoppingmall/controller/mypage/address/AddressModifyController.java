//package com.nhnacademy.shoppingmall.controller.mypage.address;
//
//import com.nhnacademy.shoppingmall.address.domain.Address;
//import com.nhnacademy.shoppingmall.address.exception.ForbiddenException;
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
//@RequestMapping(method = Method.POST, value = "/mypage/address/modify.do")
//public class AddressModifyController implements BaseController {
//    @Inject
//    private AddressService addressService;
//
//    @Override
//    public String execute(HttpServletRequest req, HttpServletResponse resp) {
//        HttpSession session = req.getSession(false);
//        User user = (User) session.getAttribute("user");
//
//        int addressId = Integer.parseInt(req.getParameter("addressId"));
//        String detailAddress = req.getParameter("address");
//
//        Address existing = addressService.getAddressById(addressId)
//                .orElseThrow(() -> new IllegalArgumentException("존재하지 않는 주소입니다."));
//
//        if (!existing.getUserId().equals(user.getUserId())) {
//            log.warn("주소 소유권 불일치 - userId: {}, addressId: {}", user.getUserId(), addressId);
//            throw new ForbiddenException("주소 소유권 불일치 - userId: " + user.getUserId());
//        }
//        addressService.modifyAddress(new Address(addressId, detailAddress, user.getUserId()));
//        log.info("주소 수정 성공");
//
//        return "redirect:/mypage/address/list.do";
//    }
//}
