CREATE TABLE products (

    id BIGINT NOT NULL AUTO_INCREMENT,

    sku VARCHAR(30) NOT NULL,

    name VARCHAR(150) NOT NULL,

    description VARCHAR(1000) NOT NULL,

    category VARCHAR(80) NOT NULL,

    price DECIMAL(12,2) NOT NULL,

    active BOOLEAN NOT NULL DEFAULT TRUE,

    created_at DATETIME(6) NOT NULL,

    updated_at DATETIME(6) NOT NULL,

    PRIMARY KEY (id),

    CONSTRAINT uk_products_sku UNIQUE (sku),

    INDEX idx_products_category_active (category, active),

    INDEX idx_products_active (active)

);