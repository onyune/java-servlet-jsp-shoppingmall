package com.nhnacademy.shoppingmall.common.mvc.exception;

import com.nhnacademy.shoppingmall.address.exception.ForbiddenException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import java.io.IOException;

@Slf4j
public class ExceptionHandler {

    public void handle(Exception e, HttpServletRequest req, HttpServletResponse resp) throws IOException {
        if (e instanceof ControllerNotFoundException) {
            log.warn("컨트롤러 없음: {}", e.getMessage());
            resp.sendError(HttpServletResponse.SC_NOT_FOUND, e.getMessage());

        } else if (e instanceof BusinessException) {
            log.warn("비즈니스 예외: {}", e.getMessage());
            req.setAttribute("errorMessage", e.getMessage());
            try {
                req.getRequestDispatcher("/error/business.jsp").forward(req, resp);
            } catch (Exception ex) {
                resp.sendError(HttpServletResponse.SC_BAD_REQUEST, e.getMessage());
            }

        } else if (e instanceof ForbiddenException) {
            resp.sendError(HttpServletResponse.SC_FORBIDDEN, e.getMessage());
        } else {
            log.error("서버 오류", e);
            resp.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, e.getMessage());
        }
    }
}