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
) VALUES (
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
) VALUES (
    2,
    'Samsung Monitor',
    'MON-002',
    'Monitor',
    2025,
    250000,
    220000,
    TRUE
);


CREATE TABLE USERS (
    user_id INT PRIMARY KEY,
    username VARCHAR(50) NOT NULL,
    department VARCHAR(50)
);

INSERT INTO USERS (
    user_id,
    username,
    department
) VALUES (
    1,
    'Kim',
    'IT'
);

INSERT INTO USERS (
    user_id,
    username,
    department
) VALUES (
    2,
    'Lee',
    'HR'
);


-- 실습을 재시작할 때, 한 번만 다시 실행해야 하는 것들.
-- 현재 SQL 작업에서 사용할 데이터베이스를 지정. 따라서 연습할 때, 가장 먼제 실행해야 한다.
USE asset_management;

-- 아래로는 원할 때마다 실행 가능.
-- 테이블 구조 확인.
DESCRIBE ASSET;
DESCRIBE USERS;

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


-- ALTER TALBE ... ADD: 컬럼 추가
ALTER TABLE ASSET
ADD assigned_user_id INT;

-- ADD CONSTRAINT: 제약조건 추가
-- fk_asset_user: 외래키 제약조건 이름
-- FOREIGN KEY (assigned_user_id): 외래키로 사용할 컬럼
-- REFERENCES USERS(user_id): 참조할 테이블과 기본키
ALTER TABLE ASSET
ADD CONSTRAINT fk_asset_user
FOREIGN KEY (assigned_user_id)
REFERENCES USERS(user_id);

-- 외래키 확인용
SHOW CREATE TABLE ASSET;

-- asset_id가 1인 장비를 Kim에게 배정.
UPDATE ASSET
SET assigned_user_id = 1
WHERE asset_id = 1;

    -- 위의 코드 실행 확인용
    SELECT asset_id, asset_name, assigned_user_id FROM ASSET;

-- FROM ASSET: 기준 테이블 지정
-- INNER JOIN USERS: USERS 테이블 연결
-- ON: 두 테이블을 연결할 조건 지정
-- ASSET.assigned_user_id = USERS.user_id: 외래키와 기본키 연결
SELECT ASSET.asset_id, ASSET.asset_name, USERS.username FROM ASSET INNER JOIN USERS
ON ASSET.assigned_user_id = USERS.user_id;


-- LEFT JOIN: 왼쪽에 지정한 테이블의 데이터를 전체 유지, 오른쪽 테이블에서 일치하는 데이터만 가져오기
SELECT ASSET.asset_id, ASSET.asset_name, USERS.username FROM ASSET LEFT JOIN USERS
ON ASSET.assigned_user_id = USERS.user_id;

-- IS NULL: 값이 비어 있는지 확인
-- IS NOT NULL : 값이 비어 있지 않은지 확인
-- = NULL: NULL 확인에 사용되지 않음!
SELECT ASSET.asset_id, ASSET.asset_name, USERS.username FROM ASSET LEFT JOIN USERS
ON ASSET.assigned_user_id = USERS.user_id
WHERE ASSET.assigned_user_id IS NULL;

SELECT ASSET.asset_id, ASSET.asset_name, USERS.department FROM ASSET INNER JOIN USERS
ON ASSET.assigned_user_id = USERS.user_id
WHERE USERS.department = 'IT';

SELECT ASSET.asset_id, ASSET.asset_name, USERS.username, USERS.department FROM ASSET LEFT JOIN USERS
ON ASSET.assigned_user_id = USERS.user_id;


-- 목표: IT 부서 직원에게 배정된 장비의 이름과 가격, 담당자 이름을 조회하기
SELECT ASSET.asset_name, ASSET.price, USERS.username FROM ASSET INNER JOIN USERS
ON ASSET.assigned_user_id = USERS.user_id
WHERE USERS.department = 'IT';

-- 목표: asset_id가 2인 Samsung Monitor의 담당자를 Lee(user_id = 2)로 지정하기
UPDATE ASSET
SET assigned_user_id =2
WHERE asset_id = 2;

-- 목표: 모든 장비의 이름과 담당자 이름, 부서 조회하기
SELECT ASSET.asset_name, USERS.username, USERS.department FROM ASSET INNER JOIN USERS
ON ASSET.assigned_user_id = USERS.user_id;

-- 실습을 재시작할 때, 한 번 실행할 것.
USE asset_management;
