-- Tài khoản demo cho trang Demo Load Balancing (bắn đơn hàng loạt).
-- Mật khẩu: demo123 (BCrypt cost 10). Chỉ dùng cho đồ án.
INSERT INTO users (email, password_hash, full_name, phone, created_at) VALUES
    ('demo@tickethub.local', '$2a$10$8fHRC/PmT6Tg2zT2VGLNLOvsv/5ix28F.qdb6lQ626KhDzmJBBptS',
     'Người dùng Demo', '0900000000', now());
