# Rest Assured API Test Projesi (JUnit4 + Maven)

Bu repository, **Java**, **Maven**, **JUnit4** ve **Rest Assured** kullanılarak
geliştirilmiş bir **otomatik servis (API) test projesidir**.

Proje, Yazılım Test Mühendisliği dersi kapsamında istenen tüm gereksinimleri
karşılayacak şekilde hazırlanmıştır.

---

##  Projede Karşılanan Gereksinimler

- En az bir servis çağrımı yapılmıştır
-  **Status code** kontrolleri yapılmıştır
-  **Response body** içerisindeki beklenen değerler kontrol edilmiştir
-  **Response time** belirli bir sürenin altında olacak şekilde test edilmiştir
-  **GET** ve **POST** metodları kullanılmıştır
-  En az bir istekte **JSON request body** kullanılmıştır
-  Otomatik regresyon testi yapısına uygundur

---

##  Kullanılan Teknolojiler

- Java 17 (Temurin)
- Maven
- JUnit 4.13.2
- Rest Assured 5.5.0
- Hamcrest 2.2
- Jackson Databind (JSON serileştirme için)

---

## 🌐 Test Edilen Servis

Projede, herkese açık ve stabil bir test servisi kullanılmıştır:

- **Base URL:**  
  `https://jsonplaceholder.typicode.com`

---

##  Yazılan Test Senaryoları

### 1️ GET /posts/1 Servis Testi

**Kontroller:**
- HTTP Status Code → **200**
- Response süresi → **2000 ms altı**
- Response body kontrolleri:
  - `id = 1`
  - `userId = 1`
  - `title` alanı boş değildir

---

### 2️ POST /posts Servis Testi

**Gönderilen JSON Request Body:**
```json
{
  "title": "Merve Test",
  "body": "This is a sample API test.",
  "userId": 1
}

