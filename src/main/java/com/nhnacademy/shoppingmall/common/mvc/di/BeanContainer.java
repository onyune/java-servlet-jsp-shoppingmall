package com.nhnacademy.shoppingmall.common.mvc.di;

import java.util.HashMap;
import java.util.Map;

public class BeanContainer {
    private static final BeanContainer INSTANCE = new BeanContainer();
    private final Map<Class<?>, Object> beanMap = new HashMap<>();

    private BeanContainer(){}

    public static BeanContainer getInstance(){
        return INSTANCE;
    }

    public <T> void register(Class<T> type, T instance){
        beanMap.put(type, instance);
    }

    public <T> T getBean(Class<T> type) {
        Object bean = beanMap.get(type);
        if (bean == null) {
            throw new IllegalStateException("등록된 빈이 없습니다: " + type.getName());
        }
        return (T) bean;
    }
}
