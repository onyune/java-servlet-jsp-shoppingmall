package com.nhnacademy.shoppingmall.common.mvc.controller;

import com.nhnacademy.shoppingmall.common.mvc.annotation.Inject;
import com.nhnacademy.shoppingmall.common.mvc.annotation.RequestMapping;
import com.nhnacademy.shoppingmall.common.mvc.annotation.Tx;
import com.nhnacademy.shoppingmall.common.mvc.di.BeanContainer;
import com.nhnacademy.shoppingmall.common.mvc.exception.ControllerNotFoundException;
import com.nhnacademy.shoppingmall.common.mvc.transaction.TransactionProxy;
import jakarta.servlet.ServletContext;
import jakarta.servlet.http.HttpServletRequest;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class ControllerFactory {
    public static final String CONTEXT_CONTROLLER_FACTORY_NAME="CONTEXT_CONTROLLER_FACTORY";
    private final ConcurrentMap<String, Object> beanMap = new ConcurrentHashMap<>();
    public void initialize(Set<Class<?>> c, ServletContext ctx){

        if(Objects.isNull(c)){
            log.info("Controller not found");
            return;
        }

        for(Class<?> clazz : c){
            try{
                if(clazz.isAnnotationPresent(RequestMapping.class)){
                    RequestMapping requestMapping = clazz.getAnnotation(RequestMapping.class);

                    if(requestMapping != null){
                        String method = requestMapping.method().name();

                        String[] paths = requestMapping.value();

                        Object rawInstance = clazz.getDeclaredConstructor().newInstance();

                        injectFields(rawInstance);

                        Object instance;
                        if(clazz.isAnnotationPresent(Tx.class)){
                            boolean readOnly = clazz.getAnnotation(Tx.class).readOnly();
                            instance = new TransactionProxy((BaseController) rawInstance, readOnly);
                        }else{
                            instance = rawInstance;
                        }

                        for(String path : paths){
                            String key = method + "-" + path;
                   
                            beanMap.put(key, instance);
                            log.info("컨트롤러 등록됨 - Key: [{}] -> Class: {}", key, clazz.getSimpleName());

                        }
                    }
                }
            } catch (InvocationTargetException e) {
                throw new RuntimeException(e);
            } catch (InstantiationException e) {
                throw new RuntimeException(e);
            } catch (IllegalAccessException e) {
                throw new RuntimeException(e);
            } catch (NoSuchMethodException e) {
                throw new RuntimeException(e);
            }
        }


        //#todo5-2 ctx(ServletContext)에  attribute를 추가합니다. -> key : CONTEXT_CONTROLLER_FACTORY_NAME, value : ControllerFactory
        ctx.setAttribute(CONTEXT_CONTROLLER_FACTORY_NAME, this);
    }

    private Object getBean(String key){
        //todo#5-3 beanMap에서 controller 객체를 반환 합니다.
        Object controller = beanMap.get(key);
        if(controller == null){
            throw new ControllerNotFoundException("해당 컨트롤러를 찾을 수 없습니다: " + key);
        }
        return controller;
    }

    public Object getController(HttpServletRequest request){
        //todo#5-4 request의 method, servletPath를 이용해서 Controller 객체를 반환합니다.
        return getController(request.getMethod(), request.getServletPath());
    }

    public Object getController(String method, String path){
        //todo#5-5 method, path를 이용해서 Controller 객체를 반환 합니다.
        String key = getKey(method, path);
        return getBean(key);
    }

    private String getKey(String method, String path){
        //todo#5-6  {method}-{key}  형식으로 Key를 반환 합니다.
        //ex GET-/index.do
        //ex POST-/loginAction.do

        return method + "-" + path;
    }

    private void injectFields(Object instance){
        Field[] fields = instance.getClass().getDeclaredFields();

        for(Field field : fields){
            if(field.isAnnotationPresent(Inject.class)){
                field.setAccessible(true);
                Object bean = BeanContainer.getInstance().getBean(field.getType());

                try{
                    field.set(instance, bean);
                } catch (IllegalAccessException e) {
                    throw new RuntimeException("DI 주입 실패: "+ field.getName(), e);
                }
            }
        }
    }
}
