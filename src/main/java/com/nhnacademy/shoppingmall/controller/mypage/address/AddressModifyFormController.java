package com.nhnacademy.shoppingmall.controller.mypage.address;

import com.nhnacademy.shoppingmall.common.mvc.annotation.RequestMapping;
import com.nhnacademy.shoppingmall.common.mvc.annotation.RequestMapping.Method;
import com.nhnacademy.shoppingmall.common.mvc.controller.BaseController;
import com.nhnacademy.shoppingmall.address.domain.Address;
import com.nhnacademy.shoppingmall.address.repository.impl.AddressRepositoryImpl;
import com.nhnacademy.shoppingmall.address.service.AddressService;
import com.nhnacademy.shoppingmall.address.service.impl.AddressServiceImpl;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RequestMapping(method= Method.GET, value = "/mypage/address/modify.do")
public class AddressModifyFormController implements BaseController {
    private final AddressService addressService = new AddressServiceImpl(new AddressRepositoryImpl());

    @Override
    public String execute(HttpServletRequest req, HttpServletResponse resp) {
        int addressId = Integer.parseInt(req.getParameter("addressId"));
        try{
            Address address = addressService.getAddressById(addressId)
                    .orElseThrow(()-> new IllegalArgumentException("존재하지 않는 주소입니다."));
            req.setAttribute("address", address);
        } catch (Exception e) {
            log.error("주소 수정 폼 조회 실패: {}", e.getMessage());
            return "redirect:/mypage/address/list.do";
        }
        return "mypage/address/modify_form";
    }
}
