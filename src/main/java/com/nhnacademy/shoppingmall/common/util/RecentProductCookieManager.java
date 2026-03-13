package com.nhnacademy.shoppingmall.common.util;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class RecentProductCookieManager {
    public RecentProductCookieManager() {
        throw new IllegalStateException("Utility class");
    }

    //Cookie에서 최근 본 상품 ID 목록 조회
    public static List<Integer> getRecentProductIds(HttpServletRequest req){
        Cookie[] cookies = req.getCookies();
        if(cookies == null) return Collections.emptyList();
        return Arrays.stream(cookies)
                .filter(c -> "recentProducts".equals(c.getName()))
                .findFirst()
                .map(c -> Arrays.stream(c.getValue().trim().split("_"))
                        .map(Integer::parseInt)
                        .toList())
                .orElse(Collections.emptyList());
    }

    public static Cookie addRecentProduct(HttpServletRequest req, int productId){
        List<Integer> ids = new ArrayList<>(getRecentProductIds(req));
        ids.remove(Integer.valueOf(productId));
        ids.add(0, productId);

        if(ids.size()>5){
            ids = ids.subList(0,5);
        }
        String value = ids.stream()
                .map(String::valueOf)
                .collect(Collectors.joining("_"));

        Cookie cookie = new Cookie("recentProducts", value);
        cookie.setPath("/");
        cookie.setMaxAge(60 *60 * 24 * 7); //7일 유지
        return cookie;
    }
}
