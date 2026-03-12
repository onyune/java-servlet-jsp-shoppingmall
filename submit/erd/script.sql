DROP TABLE IF EXISTS Order_Details;
DROP TABLE IF EXISTS Point_Histories;
DROP TABLE IF EXISTS Orders;
DROP TABLE IF EXISTS products_category;
DROP TABLE IF EXISTS Addresses;
DROP TABLE IF EXISTS Products;
DROP TABLE IF EXISTS Categories;
DROP TABLE IF EXISTS Users;

CREATE TABLE Users (
                       user_id VARCHAR(50) NOT NULL,
                       user_name VARCHAR(50) NOT NULL,
                       user_password VARCHAR(200) NOT NULL,
                       user_birth VARCHAR(8) NOT NULL,
                       user_auth VARCHAR(10) NOT NULL DEFAULT 'ROLE_USER',
                       created_at DATETIME NOT NULL,
                       latest_login_at DATETIME NULL,
                       user_point INT NOT NULL,
                       CONSTRAINT PK_USERS PRIMARY KEY (user_id)
);

CREATE TABLE Categories (
                            category_id INT NOT NULL AUTO_INCREMENT,
                            category_name VARCHAR(50) NULL,
                            CONSTRAINT PK_CATEGORIES PRIMARY KEY (category_id)
);

CREATE TABLE Products (
                          products_id INT NOT NULL AUTO_INCREMENT,
                          product_name VARCHAR(50) NULL,
                          product_price INT NULL,
                          product_stock INT NULL,
                          product_image VARCHAR(100) NULL,
                          CONSTRAINT PK_PRODUCTS PRIMARY KEY (products_id)
);

CREATE TABLE Addresses (
                           address_id INT NOT NULL AUTO_INCREMENT,
                           address VARCHAR(100) NOT NULL,
                           user_id VARCHAR(50) NOT NULL,
                           CONSTRAINT PK_ADDRESSES PRIMARY KEY (address_id),
                           CONSTRAINT FK_Users_TO_Addresses FOREIGN KEY (user_id) REFERENCES Users (user_id) ON DELETE CASCADE
);

CREATE TABLE products_category (
                                   products_id INT NOT NULL,
                                   category_id INT NOT NULL,
                                   CONSTRAINT PK_PRODUCTS_CATEGORY PRIMARY KEY (products_id, category_id),
                                   CONSTRAINT FK_Products_TO_products_category FOREIGN KEY (products_id) REFERENCES Products (products_id),
                                   CONSTRAINT FK_Categories_TO_products_category FOREIGN KEY (category_id) REFERENCES Categories (category_id)
);

CREATE TABLE Orders (
                        order_id INT NOT NULL AUTO_INCREMENT,
                        order_date DATETIME NULL,
                        total_amount INT NULL,
                        used_point INT NULL,
                        saved_point INT NULL,
                        status VARCHAR(20) NULL,
                        user_id VARCHAR(50) NOT NULL,
                        CONSTRAINT PK_ORDERS PRIMARY KEY (order_id),
                        CONSTRAINT FK_Users_TO_Orders FOREIGN KEY (user_id) REFERENCES Users (user_id)
);

CREATE TABLE Point_Histories (
                                 point_id INT NOT NULL AUTO_INCREMENT,
                                 amount INT NULL,
                                 point_type VARCHAR(10) NULL,
                                 created_at DATETIME NULL,
                                 user_id VARCHAR(50) NOT NULL,
                                 order_id INT NULL,
                                 comment TEXT null,
                                 CONSTRAINT PK_POINT_HISTORIES PRIMARY KEY (point_id),
                                 CONSTRAINT FK_Users_TO_Point_Histories FOREIGN KEY (user_id) REFERENCES Users (user_id)
);

CREATE TABLE Order_Details (
                               order_detail_id INT NOT NULL AUTO_INCREMENT,
                               quantity INT NULL,
                               unit_price INT NULL,
                               item_total_amount INT NULL,
                               order_id INT NOT NULL,
                               products_id INT NOT NULL,
                               CONSTRAINT PK_ORDER_DETAILS PRIMARY KEY (order_detail_id),
                               CONSTRAINT FK_Orders_TO_Order_Details FOREIGN KEY (order_id) REFERENCES Orders (order_id),
                               CONSTRAINT FK_Products_TO_Order_Details FOREIGN KEY (products_id) REFERENCES Products (products_id)
);