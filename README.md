# ☕ CoffeeHub – Order & Product Analytics (Microservices Demo)

Mini project by **Hilal Akbar**.  
Menunjukkan implementasi:

- **Spring IoC** → Layered architecture (`Controller`, `Service`, `Repository`) + bean config (`Clock`) + constructor injection.
- **Java Stream** → RFM scoring sederhana di `AnalyticsService`.
- **Intermediate Native SQL Query** → Window function + CTE + `DENSE_RANK` + cross-schema join.
- **Containerization & Microservices** → 2 service (`catalog-service`, `order-service`) + 1 Postgres via Docker Compose.

---

## ⚙️ Tech Stack
- Java 21
- Spring Boot 3.5.6
- PostgreSQL 16
- Flyway migration
- Docker & Docker Compose
- Maven

---

## 🚀 Cara Menjalankan (Local Tanpa Docker)

1. Buat database:
   ```sql
   CREATE DATABASE db_coffeehub;
   CREATE USER coffehub WITH PASSWORD 'coffehub';
   GRANT ALL PRIVILEGES ON DATABASE db_coffeehub TO coffehub;
   ```

2. Jalankan service catalog:
   ```bash
   cd catalog-service
   mvn -q -DskipTests spring-boot:run
   ```

3. Jalankan service order:
   ```bash
   cd order-service
   mvn -q -DskipTests spring-boot:run
   ```

---

## 🐳 Cara Menjalankan (Docker Compose)

Build jar:
```bash
- cd catalog-service && mvn -q -DskipTests package
- cd ../order-service && mvn -q -DskipTests package
```

Run:
```bash
docker compose up --build
```

- catalog-service: [http://localhost:8081](http://localhost:8081)  
- order-service: [http://localhost:8082](http://localhost:8082)
- database: [http://localhost:5433](http://localhost:5433)

---

## 🔑 Endpoint Penting

### Catalog Service
- `POST /api/categories` → Menambahkan data kategori  
- `POST /api/products` → Menambahkan data produk  

### Order Service
- `POST /api/customers` → Menambahkan data customer  
- `POST /api/orders` → Membuat data order 
- `GET /api/analytics/revenue-monthly?year=2025` → Menampilkan total pendapatan (revenue) per bulan untuk satu tahun tertentu 
- `GET /api/analytics/top-products?month=2025-09&limit=5` → Menampilkan produk dengan penjualan terbanyak di bulan tertentu.
- `GET /api/analytics/rfm` → Menghitung RFM Score (Recency, Frequency, Monetary) tiap customer menggunakan Java Stream

---

## 🧪 Testing API (Contoh curl)

### 1. Tambah kategori
```bash
curl -X POST localhost:8081/api/categories -H "Content-Type: application/json" -d '{"name":"Espresso"}'
```
👉 **Output:**
```json
{"id":"<UUID>","name":"Espresso"}
```

---

### 2. Tambah produk
```bash
curl -X POST localhost:8081/api/products -H "Content-Type: application/json" -d '{"name":"Americano","priceCents":25000,"active":true,"categoryId":"<CATEGORY_ID>"}'
```
👉 **Output:**
```json
{"id":"<UUID>","name":"Americano","priceCents":25000,"isActive":true,"category":{"id":"<CATEGORY_ID>","name":"Espresso"}}
```

---

### 3. Tambah customer
```bash
curl -X POST localhost:8082/api/customers -H "Content-Type: application/json" -d '{"name":"Ali","email":"ali@example.com"}'
```
👉 **Output:**
```json
{"id":"<UUID>","name":"Ali","email":"ali@example.com","joinedAt":"2025-09-27"}
```

---

### 4. Buat order
```bash
curl -X POST localhost:8082/api/orders -H "Content-Type: application/json" -d '{"customerId":"<CUSTOMER_ID>","items":[{"productId":"<PRODUCT_ID>","qty":2,"priceCents":25000}]}'
```
👉 **Output:**
```json
{"id":"<UUID>","customer":{"id":"<CUSTOMER_ID>","name":"Ali"},"orderDate":"2025-09-27","status":"NEW","totalCents":50000}
```

---

### 5. Analytics – Monthly Revenue
```bash
curl "localhost:8082/api/analytics/revenue-monthly?year=2025"
```
👉 **Output:**
```json
[{"month":9,"revenue_cents":50000,"running_revenue_cents":50000}]
```

---

### 6. Analytics – Top Products
```bash
curl "localhost:8082/api/analytics/top-products?month=2025-09&limit=5"
```
👉 **Output:**
```json
[{"month":"2025-09","product_name":"Americano","qty":2}]
```

---

### 7. Analytics – RFM (Java Stream)
```bash
curl "localhost:8082/api/analytics/rfm"
```
👉 **Output:**
```json
[{"customerId":"<CUSTOMER_ID>","r":5,"f":1,"m":3,"totalScore":9}]
```

---

## 📌 Catatan
- Semua komponen (`@Entity`, `@Repository`, `@Service`, `@RestController`) dikelola oleh Spring IoC.
- **RFM** dihitung via **Java Stream**, bukan SQL.
- **Native SQL** dipakai di repository untuk monthly revenue & top products.
- **Docker Compose** mengatur Postgres + 2 microservices.
- **Flyway** memastikan schema dan migration otomatis dijalankan.

---
