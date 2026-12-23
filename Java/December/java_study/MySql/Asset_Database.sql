-- 한 번 만들었으면 재시작해도 추가로 실행할 필요 X
CREATE DATABASE asset_management;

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

-- 실습을 재시작할 때, 한 번만 다시 실행해야 하는 것들.
-- 현재 SQL 작업에서 사용할 데이터베이스를 지정. 따라서 연습할 때, 가장 먼제 실행해야 한다.
USE asset_management;

INSERT INTO ASSET (
    asset_id,
    asset_name,
    asset_code,
    asset_type,
    purchase_year,
    price,
    discount_price,
    is_available
)
VALUES (
    1,
    'Samsung Monitor',
    'MON-001',
    'Monitor',
    2025,
    250000,
    220000,
    TRUE
);

-- 아래로는 원할 때마다 실행 가능.
-- 테이블 구조 확인.
DESCRIBE ASSET;

SELECT * FROM ASSET
WHERE purchase_year = 2025;

-- >, <, >=, <=, !=
SELECT * FROM ASSET
WHERE price > 200000;

-- AND, OR
SELECT * FROM ASSET
WHERE purchase_year = 2025
AND price > 200000;
