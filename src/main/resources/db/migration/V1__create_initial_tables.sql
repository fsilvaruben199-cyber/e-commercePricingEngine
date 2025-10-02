CREATE TABLE categories(
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(70) NOT NULL
);

CREATE TABLE products(
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(70) NOT NULL ,
    base_price DECIMAL(10,2) NOT NULL ,
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP ,
    deleted_at DATETIME
);

CREATE TABLE product_categories(
    product_id BIGINT NOT NULL ,
    category_id BIGINT NOT NULL ,
    PRIMARY KEY (product_id, category_id),
    FOREIGN KEY (product_id) REFERENCES products(id),
    FOREIGN KEY (category_id) REFERENCES categories(id)
);

CREATE TABLE pricing_rules(
    id BIGINT PRIMARY KEY AUTO_INCREMENT ,
    name VARCHAR(70) NOT NULL ,
    type VARCHAR(30) NOT NULL ,
    enabled BOOLEAN NOT NULL DEFAULT TRUE ,
    priority INT NOT NULL ,
    config_json JSON NOT NULL ,
    valid_from DATETIME NULL,
    valid_to DATETIME NULL
);