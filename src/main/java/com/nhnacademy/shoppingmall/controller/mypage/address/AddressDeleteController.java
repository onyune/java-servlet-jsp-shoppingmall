package com.nhnacademy.shoppingmall.controller.mypage.address;

import com.nhnacademy.shoppingmall.common.mvc.annotation.RequestMapping;
import com.nhnacademy.shoppingmall.common.mvc.annotation.RequestMapping.Method;
import com.nhnacademy.shoppingmall.common.mvc.controller.BaseController;
import com.nhnacademy.shoppingmall.common.mvc.transaction.DbConnectionThreadLocal;
import com.nhnacademy.shoppingmall.address.domain.Address;
import com.nhnacademy.shoppingmall.user.domain.User;
import com.nhnacademy.shoppingmall.address.repository.impl.AddressRepositoryImpl;
import com.nhnacademy.shoppingmall.address.service.AddressService;
import com.nhnacademy.shoppingmall.address.service.impl.AddressServiceImpl;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RequestMapping(method= Method.POST, value = "/mypage/address/delete.do")
public class AddressDeleteController implements BaseController {
    private final AddressService addressService = new AddressServiceImpl(new AddressRepositoryImpl());

    @Override
    public String execute(HttpServletRequest req, HttpServletResponse resp) {
        HttpSession session = req.getSession(false);
        User user = (User) session.getAttribute("user");

        int addressId = Integer.parseInt(req.getParameter("addressId"));
        try{
            Address existing = addressService.getAddressById(addressId).orElseThrow(()-> new IllegalArgumentException("존재하지 않는 주소입니다."));

            if (!existing.getUserId().equals(user.getUserId())) {
                log.warn("주소 소유권 불일치 - userId: {}, addressId: {}", user.getUserId(), addressId);
                resp.sendError(HttpServletResponse.SC_FORBIDDEN);
                return null;
            }
            addressService.removeAddress(addressId);
            log.info("주소 삭제 성공");
        } catch (Exception e) {
            DbConnectionThreadLocal.setSqlError(true);
            log.error("주소 삭제 실패");
        }
        return "redirect:/mypage/address/list.do";
    }
}
