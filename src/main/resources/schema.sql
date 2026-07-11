-- ============================================
-- 数据库: H2 (兼容MySQL模式)
-- 表: residents (居民信息表)
-- ============================================

CREATE TABLE IF NOT EXISTS residents (
    id      BIGINT AUTO_INCREMENT PRIMARY KEY,
    name    VARCHAR(100) NOT NULL,
    age     INT,
    gender  VARCHAR(10),
    phone   VARCHAR(20),
    address VARCHAR(255)
);
