package com.nhnacademy.shoppingmall.common.mvc.transaction;

import com.nhnacademy.shoppingmall.common.mvc.controller.BaseController;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class TransactionProxy implements BaseController {
    private final BaseController baseController;
    private final boolean readOnly;

    public TransactionProxy(BaseController baseController, boolean readOnly) {
        this.baseController = baseController;
        this.readOnly = readOnly;
    }

    @Override
    public String execute(HttpServletRequest req, HttpServletResponse resp) {
        DbConnectionThreadLocal.initialize(readOnly);
        try{
            return baseController.execute(req, resp);
        }catch (Throwable e){
            DbConnectionThreadLocal.setSqlError(true);
            throw new RuntimeException(e);
        }finally {
            DbConnectionThreadLocal.reset();
        }
    }
}
