-- Flyway chạy trong schema "auth" (spring.flyway.default-schema).
CREATE TABLE users (
    id            BIGSERIAL    PRIMARY KEY,
    email         VARCHAR(200) NOT NULL UNIQUE,
    password_hash VARCHAR(100) NOT NULL,
    full_name     VARCHAR(100) NOT NULL,
    phone         VARCHAR(20)  NOT NULL,
    created_at    TIMESTAMPTZ  NOT NULL
);
