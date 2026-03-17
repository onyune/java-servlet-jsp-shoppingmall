package com.nhnacademy.shoppingmall.common.initialize;

import com.nhnacademy.shoppingmall.address.repository.AddressRepository;
import com.nhnacademy.shoppingmall.address.repository.impl.AddressRepositoryImpl;
import com.nhnacademy.shoppingmall.address.service.AddressService;
import com.nhnacademy.shoppingmall.address.service.impl.AddressServiceImpl;
import com.nhnacademy.shoppingmall.categories.repository.CategoryRepository;
import com.nhnacademy.shoppingmall.categories.repository.impl.CategoryRepositoryImpl;
import com.nhnacademy.shoppingmall.categories.service.CategoryService;
import com.nhnacademy.shoppingmall.categories.service.impl.CategoryServiceImpl;
import com.nhnacademy.shoppingmall.common.mvc.controller.BaseController;
import com.nhnacademy.shoppingmall.common.mvc.controller.ControllerFactory;
import com.nhnacademy.shoppingmall.common.mvc.di.BeanContainer;
import com.nhnacademy.shoppingmall.order.repository_order.OrderRepository;
import com.nhnacademy.shoppingmall.order.repository_order.impl.OrderRepositoryImpl;
import com.nhnacademy.shoppingmall.order.repository_orderDetail.OrderDetailRepository;
import com.nhnacademy.shoppingmall.order.repository_orderDetail.impl.OrderDetailRepositoryImpl;
import com.nhnacademy.shoppingmall.order.service.order_detail_service.OrderDetailService;
import com.nhnacademy.shoppingmall.order.service.order_detail_service.impl.OrderDetailServiceImpl;
import com.nhnacademy.shoppingmall.order.service.order_service.OrderService;
import com.nhnacademy.shoppingmall.order.service.order_service.impl.OrderServiceImpl;
import com.nhnacademy.shoppingmall.point.repository.PointHistoryRepository;
import com.nhnacademy.shoppingmall.point.repository.impl.PointHistoryRepositoryImpl;
import com.nhnacademy.shoppingmall.point.service.PointHistoryService;
import com.nhnacademy.shoppingmall.point.service.impl.PointHistoryServiceImpl;
import com.nhnacademy.shoppingmall.products.repository.ProductRepository;
import com.nhnacademy.shoppingmall.products.repository.impl.ProductRepositoryImpl;
import com.nhnacademy.shoppingmall.products.service.ProductService;
import com.nhnacademy.shoppingmall.products.service.impl.ProductServiceImpl;
import com.nhnacademy.shoppingmall.user.repository.UserRepository;
import com.nhnacademy.shoppingmall.user.repository.impl.UserRepositoryImpl;
import com.nhnacademy.shoppingmall.user.service.UserService;
import com.nhnacademy.shoppingmall.user.service.impl.UserServiceImpl;
import jakarta.servlet.ServletContainerInitializer;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.HandlesTypes;
import java.util.Set;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@HandlesTypes(
        value = {
                BaseController.class
        }
)
public class WebAppInitializer implements ServletContainerInitializer {
    @Override
    public void onStartup(Set<Class<?>> c, ServletContext ctx) throws ServletException {
        BeanContainer container = BeanContainer.getInstance();
        ///userService
        container.register(UserRepository.class, new UserRepositoryImpl());
        container.register(UserService.class, new UserServiceImpl(
                container.getBean(UserRepository.class)
        ));
        /// addressService
        container.register(AddressRepository.class, new AddressRepositoryImpl());
        container.register(AddressService.class, new AddressServiceImpl(
                container.getBean(AddressRepository.class)
        ));
        /// categories
        container.register(CategoryRepository.class, new CategoryRepositoryImpl());
        container.register(CategoryService.class, new CategoryServiceImpl(
                container.getBean(CategoryRepository.class)
        ));
        ///  point
        container.register(PointHistoryRepository.class, new PointHistoryRepositoryImpl());
        container.register(PointHistoryService.class, new PointHistoryServiceImpl(
                container.getBean(PointHistoryRepository.class)
        ));
        /// products
        container.register(ProductRepository.class, new ProductRepositoryImpl());
        container.register(ProductService.class, new ProductServiceImpl(
                container.getBean(ProductRepository.class)
        ));
        /// orderDetail
        container.register(OrderDetailRepository.class, new OrderDetailRepositoryImpl());
        container.register(OrderDetailService.class, new OrderDetailServiceImpl(
                container.getBean(OrderDetailRepository.class)
        ));
        /// order
        container.register(OrderRepository.class, new OrderRepositoryImpl());
        container.register(OrderService.class, new OrderServiceImpl(
                container.getBean(OrderRepository.class),
                container.getBean(OrderDetailRepository.class),
                container.getBean(UserService.class),
                container.getBean(ProductService.class),
                container.getBean(PointHistoryRepository.class)
        ));

        ControllerFactory controllerFactory = new ControllerFactory();
        controllerFactory.initialize(c,ctx);
    }
}