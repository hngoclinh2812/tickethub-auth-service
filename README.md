# TicketHub – Auth service

Đăng ký, đăng nhập và ký JWT cho TicketHub. Một trong 4 service backend (xem `README.md` của `tickethub-service`
và `docs/ke-hoach-tach-service.md`). Trên AWS, ALB định tuyến `/api/auth/*` vào service này.

Java 21 · Spring Boot 4 · Spring Data JPA · Flyway · PostgreSQL · BCrypt · JWT HS256 (Nimbus)

## API

| Method | Path | Mô tả |
|---|---|---|
| POST | `/api/auth/register` | `{email, password (≥ 6 ký tự), fullName, phone}` → `201` kèm token; email trùng → `409` |
| POST | `/api/auth/login` | `{email, password}` → `200 {accessToken, tokenType, expiresIn, user}`; sai → `401` |
| GET | `/api/auth/whoami` | `{instanceId, az, timestamp}`, dùng cho trang Demo |
| GET | `/actuator/health` | Health check cho ALB |

Token hết hạn sau 1 giờ, claim: `sub` = user id, `email`, `name`, `phone`. Order service tự kiểm tra chữ ký bằng
cùng `JWT_SECRET`, không gọi lại service này, nên ALB không cần sticky session.

Tài khoản seed sẵn, mật khẩu đều là `demo123`:

- `demo@tickethub.local` (Flyway `V2`): tài khoản để đăng nhập thử trên web.
- `buyer01@tickethub.local` … `buyer50@tickethub.local` (Flyway `V3`): 50 người mua cho trang Demo, bắn đơn từ nhiều
  tài khoản cùng lúc để thấy nhiều người tranh nhau vài vé mà không bán vượt.

## Dữ liệu

Bảng `users` nằm trong schema `auth`, cùng database `tickethub` với order service nhưng tách schema. Trên AWS dùng
DB user riêng (`auth_svc`) chỉ có quyền trên schema `auth`.

## Chạy local

```bash
cd ../tickethub-service && docker compose up -d   # Postgres
cd ../tickethub-auth-service && ./mvnw spring-boot:run   # http://localhost:8081
```

Hoặc chạy cả bộ bằng `docker compose --profile app up -d --build` trong `tickethub-service`.

## Cấu hình

| Biến môi trường | Mặc định | Ý nghĩa |
|---|---|---|
| `SPRING_PROFILES_ACTIVE` | `local` | `local` hoặc `aws` |
| `JWT_SECRET` | secret dev (local), **bắt buộc** (aws) | Phải giống order service, tối thiểu 32 ký tự |
| `DB_HOST`, `DB_PORT`, `DB_NAME` | –, `5432`, `tickethub` | Chỉ profile `aws` |
| `DB_USER`, `DB_PASSWORD` | – | Chỉ profile `aws` |
| `INSTANCE_ID` | (trống) | Ghi đè tên instance; trống thì lấy từ EC2 metadata hoặc hostname |
