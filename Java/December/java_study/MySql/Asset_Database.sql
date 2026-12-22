
CREATE TABLE ASSET (
    asset_id INT PRIMARY KEY,
    asset_name VARCHAR(100) NOT NULL,
    asset_code VARCHAR(50) UNIQUE NOT NULL,
    asset_type VARCHAR(50) NOT NULL,
    purchase_year INT,
    price DECIMAL(15,2),
    discount_price DECIMAL(15,2),
    is_available BOOLEAN
);

DESCRIBE ASSET;
