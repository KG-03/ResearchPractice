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
    2,
    'Samsung Monitor',
    'MON-002',
    'Monitor',
    2025,
    250000,
    220000,
    TRUE
);

-- 실습을 재시작할 때, 한 번만 다시 실행해야 하는 것들.
-- 현재 SQL 작업에서 사용할 데이터베이스를 지정. 따라서 연습할 때, 가장 먼제 실행해야 한다.
USE asset_management;

-- 아래로는 원할 때마다 실행 가능.
-- 테이블 구조 확인.
DESCRIBE ASSET;

-- 일부 값만 확인하기
SELECT asset_id, purchase_year, price FROM ASSET;


SELECT * FROM ASSET
WHERE purchase_year = 2025;

-- >, <, >=, <=, !=
SELECT * FROM ASSET
WHERE price > 200000;

-- AND, OR
SELECT * FROM ASSET
WHERE purchase_year = 2025
AND price > 200000;


-- 데이터 수정 (WHERE 미지정 시, 데이터 전체 변경)
UPDATE ASSET
SET price = 300000
WHERE asset_id = 1

UPDATE ASSET
SET asset_name = "LG Monitor",
    asset_type = "Display",
    price = 350000
WHERE asset_id = 1

-- 데이터 삭제 (WHERE 미지정 시, 데이터 전체 삭제)
DELETE FROM ASSET
WHERE asset_id = 2;

-- 데이터 정렬 (ASC: 오름차순(기본값, 생략 가능), DESC: 내림차순)
SELECT * FROM ASSET
ORDER BY purchase_year ASC;

SELECT * FROM ASSET
ORDER BY price DESC;

-- LIMIT: 조회 결과 개수 제한
SELECT * FROM ASSET
ORDER BY price DESC
LIMIT 1;

-- 목표: 구매연도가 2025년인 자산만 조회하되, 가격이 높은 순서로 정렬하고 결과는 최대 2개까지만 표시해보기.
SELECT * FROM ASSET
WHERE purchase_year = 2025
ORDER BY price DESC
LIMIT 2;


-- LIKE: 특정 패턴과 일치하는 데이터 검색
-- %: 임의의 문자열. 앞, 뒤에 모두 붙어서 사용. A%면 A로 시작하는 단어, %A면 A로 끝나는 단어, %A%면 A가 포함된 단어.
SELECT * FROM ASSET
WHERE asset_name LIKE "%Samsung%";

-- IN: 여러 값 중 하나와 일치하는 데이터 검색
-- WHERE asset = 'Monitor' OR asset_type = 'Display'; 와 같은 의미.
SELECT * FROM ASSET
WHERE asset_type IN ('Monitor', 'Display');

-- BETWEEN: 특정 범위에 해당하는 데이터 검색
SELECT * FROM ASSET
WHERE price BETWEEN 200000 AND 300000;

-- 목표: 1. 자산 종류가 Monitor 또는 Display / 2. 가격이 200,000원 이상 400,000원 이하 / 3. 가격이 높은 순서로 정렬
SELECT * FROM ASSET
WHERE asset_type IN ('Monitor', 'Display')
AND price BETWEEN 200000 AND 400000
ORDER BY price DESC;


-- COUNT(): 조건에 해당하는 데이터 개수 계산
SELECT COUNT(*) FROM ASSET;

-- SUM(): 특정 숫자 컬럼의 합계 계산
SELECT SUM(price) FROM ASSET;

-- AVG(): 특정 숫자 컬럼의 평균 계산
SELECT AVG(price) FROM ASSET;

-- MAX(): 특정 컬럼에서 가장 큰 값 반환
SELECT MAX(price) FROM ASSET;

-- MIN(): 특정 컬럼에서 가장 작은 값 반환
SELECT MIN(price) FROM ASSET;

-- 목표: 구매연도가 2025년인 자산들의 가격 합계를 구해보기.
SELECT SUM(price) FROM ASSET
WHERE purchase_year = 2025;


-- GROUP BY: 특정 컬럼의 값이 같은 데이터끼리 그룹으로 묶는 명령어
-- ASSET의 데이터를 확인하고 asset_type으로 그룹화. asset_type과 개수를 표기
SELECT asset_type, COUNT(*) FROM ASSET
GROUP BY asset_type;

SELECT asset_type, AVG(price) FROM ASSET
GROUP BY asset_type;

-- HAVING: GROUP BY로 그룹화한 뒤, 집계 결과를 기준으로 그룹을 필터링할 때 사용
SELECT asset_type, AVG(price) FROM ASSET
GROUP BY asset_type
HAVING AVG(price) >= 300000;

--목표: 구매연도가 2023년 이상인 자산을 대상으로, 자산 종류별 평균 가격을 구하고, 평균 가격이 300,000원 이상인 종류만 조회하되 평균 가격이 높은 순서로 정렬하기.
SELECT asset_type, AVG(price) FROM ASSET
WHERE purchase_year >= 2025
GROUP BY asset_type
HAVING AVG(price) >= 300000
ORDER BY AVG(price) DESC;



USE asset_management;
