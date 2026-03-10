DROP TABLE IF EXISTS Categories;

CREATE TABLE Categories (
                            category_id INT NOT NULL,
                            category_name VARCHAR(50) NULL
);

DROP TABLE IF EXISTS Addresses;

CREATE TABLE Addresses (
                           address_id INT NOT NULL COMMENT 'AUTO INCREAMENT',
                           address VARCHAR(100) NOT NULL,
                           user_id VARCHAR(50) NOT NULL
);

DROP TABLE IF EXISTS products_category;

CREATE TABLE products_category (
                                   products_id INT NOT NULL,
                                   category_id INT NOT NULL
);

DROP TABLE IF EXISTS Point_Histories;

CREATE TABLE Point_Histories (
                                 point_id INT NOT NULL COMMENT '내역 번호',
                                 amount INT NULL COMMENT '변동 포인트',
                                 point_type VARCHAR(10) NULL COMMENT '내역 유형',
                                 created_at DATETIME NULL COMMENT '발생 일시',
                                 user_id VARCHAR(50) NOT NULL COMMENT '아이디',
                                 order_id INT NOT NULL COMMENT '주문 번호'
);

DROP TABLE IF EXISTS Users;

CREATE TABLE Users (
                       user_id VARCHAR(50) NOT NULL,
                       user_name VARCHAR(50) NOT NULL,
                       user_password VARCHAR(200) NOT NULL,
                       user_birth VARCHAR(8) NOT NULL,
                       user_auth VARCHAR(10) NOT NULL DEFAULT ROLE_USER,
                       created_at DATETIME NOT NULL,
                       latest_login_at DATETIME NULL,
                       user_point INT NOT NULL DEFAULT 1000000
);

DROP TABLE IF EXISTS Order_Details;

CREATE TABLE Order_Details (
                               order_detail_id INT NOT NULL COMMENT '주문 상세 번호',
                               quantity INT NULL COMMENT '주문 수량',
                               unit_price INT NULL COMMENT '주문 당시 단가',
                               item_total_amount INT NULL COMMENT '상품 총 가격',
                               order_id INT NOT NULL COMMENT '주문 번호',
                               products_id INT NOT NULL COMMENT '상품 번호'
);

DROP TABLE IF EXISTS Products;

CREATE TABLE Products (
                          products_id INT NOT NULL,
                          product_name VARCHAR(50) NULL,
                          product_price INT NULL,
                          product_stock INT NULL,
                          product_image VARCHAR(100) NULL
);

DROP TABLE IF EXISTS Orders;

CREATE TABLE Orders (
                        order_id INT NOT NULL COMMENT '주문 번호',
                        order_date DATETIME NULL COMMENT '주문 날짜',
                        total_amount INT NULL COMMENT '총 결제 금액',
                        used_point INT NULL COMMENT '사용된  포인트',
                        saved_point INT NULL COMMENT '적립된 포인트',
                        status VARCHAR(20) NULL COMMENT '주문 상태',
                        user_id VARCHAR(50) NOT NULL COMMENT '아이디'
);

ALTER TABLE Categories ADD CONSTRAINT PK_CATEGORIES PRIMARY KEY (
                                                                 category_id
    );

ALTER TABLE Addresses ADD CONSTRAINT PK_ADDRESSES PRIMARY KEY (
                                                               address_id
    );

ALTER TABLE products_category ADD CONSTRAINT PK_PRODUCTS_CATEGORY PRIMARY KEY (
                                                                               products_id,
                                                                               category_id
    );

ALTER TABLE Point_Histories ADD CONSTRAINT PK_POINT_HISTORIES PRIMARY KEY (
                                                                           point_id
    );

ALTER TABLE Users ADD CONSTRAINT PK_USERS PRIMARY KEY (
                                                       user_id
    );

ALTER TABLE Order_Details ADD CONSTRAINT PK_ORDER_DETAILS PRIMARY KEY (
                                                                       order_detail_id
    );

ALTER TABLE Products ADD CONSTRAINT PK_PRODUCTS PRIMARY KEY (
                                                             products_id
    );

ALTER TABLE Orders ADD CONSTRAINT PK_ORDERS PRIMARY KEY (
                                                         order_id
    );

ALTER TABLE products_category ADD CONSTRAINT FK_Products_TO_products_category_1 FOREIGN KEY (
                                                                                             products_id
    )
    REFERENCES Products (
                         products_id
        );

ALTER TABLE products_category ADD CONSTRAINT FK_Categories_TO_products_category_1 FOREIGN KEY (
                                                                                               category_id
    )
    REFERENCES Categories (
                           category_id
        );