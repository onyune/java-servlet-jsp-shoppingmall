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
@RequestMapping(method = Method.POST, value = "/mypage/address/modify.do")
public class AddressModifyController implements BaseController {
    private final AddressService addressService = new AddressServiceImpl(new AddressRepositoryImpl());

    @Override
    public String execute(HttpServletRequest req, HttpServletResponse resp) {
        HttpSession session = req.getSession(false);
        User user = (User) session.getAttribute("user");

        int addressId = Integer.parseInt(req.getParameter("addressId"));
        String detailAddress = req.getParameter("address");

        try{
             Address existing = addressService.getAddressById(addressId).orElseThrow(()-> new IllegalArgumentException("존재하지 않는 주소입니다."));

            if (!existing.getUserId().equals(user.getUserId())) {
                log.warn("주소 소유권 불일치 - userId: {}, addressId: {}", user.getUserId(), addressId);
                resp.sendError(HttpServletResponse.SC_FORBIDDEN);
                return null;
            }
            addressService.modifyAddress(new Address(addressId, detailAddress, user.getUserId()));
            log.info("주소 수정 성공");
        } catch (Exception e) {
            DbConnectionThreadLocal.setSqlError(true);
            log.error("주소 수정 실패: {}", e.getMessage());
            req.setAttribute("errorMessage", "주소 수정에 실패했습니다.");
            return "mypage/address/modify_form";
        }
        return "redirect:/mypage/address/list.do";
    }
}
