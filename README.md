# ✈️ Airline Ticketing System

Bu proje, bir havayolu biletleme sisteminin temel işlevlerini gerçekleştiren **Spring Boot tabanlı REST API** uygulamasıdır.

Sistem; havayolu, havalimanı, rota, uçuş ve bilet yönetimini gerçekleştirmenin yanı sıra dinamik fiyatlandırma, koltuk kontrolü, TCKN doğrulama ve kredi kartı maskeleme gibi iş kurallarını da uygulamaktadır.

---

# 🚀 Kullanılan Teknolojiler

* Java 21
* Spring Boot 4.1.0
* Spring Data JPA
* Hibernate
* H2 Database
* Maven
* Docker
* Docker Compose
* Swagger / OpenAPI
* JUnit 5
* Mockito
* MockMvc

---

# 📌 Proje Özellikleri

* ✈️ Havayolu oluşturma ve listeleme
* 🛫 Havalimanı oluşturma ve listeleme
* 🌍 Rota oluşturma ve listeleme
* 🛩️ Uçuş oluşturma ve listeleme
* 🎫 Bilet satın alma
* ❌ Bilet iptal etme
* 🔍 Bilet numarası ile sorgulama
* 💺 Otomatik koltuk atama
* 💰 Dinamik bilet fiyatlandırma
* 🪪 TCKN doğrulama
* 💳 Kredi kartı doğrulama
* 🔒 Kredi kartı maskeleme
* ⚠️ Global Exception Handling
* ✅ Bean Validation
* 📄 Swagger API Dokümantasyonu
* 🐳 Docker desteği
* 🧪 Unit & Integration Testleri

---

# 📂 Proje Yapısı

## Ana Kaynak Kodları

```text
src
└── main
    └── java
        ├── controller     → REST API endpoint'leri
        ├── service        → İş kurallarının bulunduğu servis katmanı
        ├── repository     → Veritabanı erişim katmanı (JPA Repository)
        ├── entity         → Veritabanı tablolarını temsil eden sınıflar
        ├── dto            → İstek ve cevap (Request/Response) nesneleri
        ├── exception      → Özel exception sınıfları
        ├── handler        → Global Exception Handler (@ControllerAdvice)
        ├── config         → Uygulama yapılandırmaları
        └── starter        → Spring Boot uygulamasını başlatan ana sınıf
```

## Test Yapısı

```text
src
└── test
    └── java
        ├── controller     → Controller Integration Testleri
        ├── service        → Unit Testleri ve Business Rule Testleri
        └── starter        → Spring Boot test konfigürasyonu
```

---

# 📖 İş Kuralları

## 🎫 Bilet Satın Alma

* Aynı koltuk iki kez satılamaz.
* Her bilet benzersiz bir bilet numarasına sahiptir.
* Koltuk numarası sistem tarafından otomatik atanır.
* Satın alma tarihi sistem tarafından otomatik oluşturulur.

---

## 💰 Dinamik Fiyatlandırma

Uçaktaki doluluk oranı her **%10 arttığında**, bilet fiyatı mevcut fiyat üzerinden **%10 artırılır.**

### Örnek

| Doluluk Oranı | Bilet Fiyatı |
| ------------: | -----------: |
|            %0 |      1000 TL |
|           %10 |      1100 TL |
|           %20 |      1210 TL |
|           %30 |      1331 TL |

---

## 🪪 TCKN Doğrulama

Bilet satın alma işlemi sırasında girilen Türkiye Cumhuriyeti Kimlik Numarası resmi TCKN algoritmasına göre doğrulanmaktadır.

Geçersiz TCKN ile bilet satın alma işlemi gerçekleştirilemez.

---

## 💳 Kredi Kartı İşlemleri

Sistem aşağıdaki formatları kabul etmektedir:

```text
4221161122330005
4221 1611 2233 0005
4221-1611-2233-0005
```

Veritabanında güvenlik amacıyla aşağıdaki şekilde saklanmaktadır:

```text
422116******0005
```

---

# 📚 API Dokümantasyonu

Uygulama çalıştırıldıktan sonra:

### Swagger UI

```text
http://localhost:8085/swagger-ui/index.html
```

### H2 Console

```text
http://localhost:8085/h2-console
```

Docker üzerinden H2 Console'a bağlanırken:

```text
JDBC URL : jdbc:h2:file:/app/data/airlinedb
Username : sa
Password : (boş)
```

---

# 🐳 Docker ile Çalıştırma

Projeyi çalıştırmak için:

```bash
docker compose up --build
```

Uygulamayı durdurmak için:

```bash
docker compose down
```

---

# ▶️ Local Olarak Çalıştırma

```bash
mvn clean install

mvn spring-boot:run
```

---

# 🧪 Testler

Projede aşağıdaki testler bulunmaktadır:

* ✅ Service Unit Testleri
* ✅ Controller Integration Testleri
* ✅ İş kurallarının (Business Rules) testleri
* ✅ Mockito kullanılarak bağımlılıkların mock'lanması
* ✅ MockMvc ile REST API testleri

Tüm testleri çalıştırmak için:

```bash
mvn test
```

---

# 👨‍💻 Geliştirici

**Bekir Tuğra Karabulut**

GitHub: **https://github.com/BekirTugraKarabulut**
