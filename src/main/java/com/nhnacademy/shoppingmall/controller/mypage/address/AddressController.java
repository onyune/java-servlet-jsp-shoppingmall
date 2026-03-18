package com.nhnacademy.shoppingmall.controller.mypage.address;

import com.nhnacademy.shoppingmall.address.domain.Address;
import com.nhnacademy.shoppingmall.address.exception.ForbiddenException;
import com.nhnacademy.shoppingmall.address.service.AddressService;
import com.nhnacademy.shoppingmall.user.domain.User;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
@RequestMapping("/mypage/address")
@Slf4j
public class AddressController {
    @Autowired
    private AddressService addressService;


    @GetMapping("/list.do")
    public String addressList(Model model, HttpSession session, HttpServletRequest req){
        session = req.getSession(false);
        User user = (User) session.getAttribute("user");
        try{
            List<Address> addresses = addressService.getAddressesByUserId(user.getUserId());
            model.addAttribute("addresses", addresses);
        } catch (Exception e) {
            log.error("주소 목록 조회 실패: {}", e.getMessage() );
        }

        return "mypage/address/list";
    }

    @GetMapping("/modify.do")
    public String addressModifyForm(Model model, HttpServletRequest req,
                                    @RequestParam("addressId") Integer addressId){
        try{
            Address address = addressService.getAddressById(addressId)
                    .orElseThrow(()-> new IllegalArgumentException("존재하지 않는 주소입니다."));
            model.addAttribute("address", address);
        } catch (Exception e) {
            log.error("주소 수정 폼 조회 실패: {}", e.getMessage());
            return "redirect:/mypage/address/list.do";
        }
        return "mypage/address/modify_form";
    }

    @GetMapping("/register.do")
    public String addressRegisterForm(){
        return "mypage/address/register_form";
    }

    @PostMapping("/delete.do")
    public String addressDelete(HttpServletRequest req, HttpSession session,
                                @RequestParam("addressId") int addressId ){
        session = req.getSession(false);
        User user = (User) session.getAttribute("user");

        Address existing = addressService.getAddressById(addressId)
                .orElseThrow(() -> new IllegalArgumentException("존재하지 않는 주소입니다."));

        if (!existing.getUserId().equals(user.getUserId())) {
            log.warn("주소 소유권 불일치 - userId: {}, addressId: {}", user.getUserId(), addressId);
            throw new ForbiddenException("주소 소유권 불일치 - userId: " + user.getUserId());
        }
        addressService.removeAddress(addressId);
        log.info("주소 삭제 성공");

        return "redirect:/mypage/address/list.do";
    }

    @PostMapping("/modify.do")
    public String addressModify(HttpServletRequest req, HttpSession session,
                                @RequestParam("addressId") Integer addressId,
                                @RequestParam("address") String detailAddress){
        session = req.getSession(false);
        User user = (User) session.getAttribute("user");

        Address existing = addressService.getAddressById(addressId)
                .orElseThrow(() -> new IllegalArgumentException("존재하지 않는 주소입니다."));

        if (!existing.getUserId().equals(user.getUserId())) {
            log.warn("주소 소유권 불일치 - userId: {}, addressId: {}", user.getUserId(), addressId);
            throw new ForbiddenException("주소 소유권 불일치 - userId: " + user.getUserId());
        }
        addressService.modifyAddress(new Address(addressId, detailAddress, user.getUserId()));
        log.info("주소 수정 성공");

        return "redirect:/mypage/address/list.do";
    }

    @PostMapping("/register.do")
    public String addressRegister(HttpServletRequest req, HttpSession session,
                                  @RequestParam("address") String detailAddress){
        session = req.getSession(false);
        User user = (User) session.getAttribute("user");

        Address address = new Address(0, detailAddress, user.getUserId());
        addressService.registerAddress(address);
        log.info("주소등록 성공");

        return "redirect:/mypage/address/list.do";
    }


}
