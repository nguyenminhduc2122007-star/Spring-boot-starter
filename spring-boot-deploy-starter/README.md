# Spring Boot Layered Architecture & Deploy Starter

Dự án mẫu chuẩn cấu trúc phân tầng (Controller -> Service -> Repository -> Database) kèm cấu hình Docker sẵn sàng deploy.

## Yêu cầu runtime
- Java 25 (LTS)
- Maven 3.9+ hoặc Docker

## 1. Cấu trúc thư mục
- `config/`: Cấu hình CORS, Bean, Security.
- `controller/`: Tiếp nhận HTTP Request, kiểm tra validation đầu vào (`@Valid`).
- `dto/`: Request/Response object tách biệt khỏi Entity.
- `entity/`: Ánh xạ bảng Database (`@Entity`).
- `exception/`: Xử lý lỗi tập trung (`@RestControllerAdvice`).
- `repository/`: Giao tiếp Database qua Spring Data JPA.
- `service/`: Chứa toàn bộ logic nghiệp vụ (`@Service`, `@Transactional`).

## 2. Chạy thử trên máy cá nhân (Dev Mode - dùng H2 Database)
Không cần cài PostgreSQL, chạy trực tiếp bằng Maven:
```bash
./mvnw spring-boot:run
```
Hoặc:
```bash
mvn spring-boot:run
```
Kiểm tra:
- Health Check: `GET http://localhost:8080/actuator/health`
- Tạo sản phẩm: `POST http://localhost:8080/api/products` với JSON `{"name": "Laptop", "price": 1500}`
- Danh sách sản phẩm: `GET http://localhost:8080/api/products`

## 3. Chạy giả lập môi trường Production bằng Docker Compose
```bash
docker compose up --build -d
```
Lệnh này sẽ khởi tạo PostgreSQL 16 + build image Spring Boot và tự kết nối với nhau.

## 4. Deploy lên Cloud (Render / Railway / Fly.io) hoặc VPS
1. Đẩy thư mục này lên GitHub.
2. Tạo PostgreSQL Database trên nền tảng bạn chọn.
3. Khai báo các biến môi trường (Environment Variables):
   - `SPRING_PROFILES_ACTIVE=prod`
   - `DB_URL=jdbc:postgresql://<host>:<port>/<db_name>`
   - `DB_USERNAME=<user>`
   - `DB_PASSWORD=<password>`
4. Chọn deploy từ `Dockerfile` và kiểm tra `/actuator/health` trả về `{"status":"UP"}`.
