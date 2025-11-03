# 📚 Library Management System (Kütüphane Yönetim Sistemi)

Bu proje, **Spring Boot**, **JPA/Hibernate** ve **PostgreSQL** kullanılarak geliştirilmiş bir **Kütüphane Yönetim Sistemi (Library Management System)** uygulamasıdır.  
Uygulama, kitaplar, yazarlar, kategoriler, yayınevleri ve kitap ödünç alma işlemlerini yönetmek için RESTful API servisleri sunar.

---

## 🚀 Özellikler

- 📘 **Kitap Yönetimi (Book):** Ekleme, güncelleme, listeleme ve silme işlemleri
- ✍️ **Yazar Yönetimi (Author):** Ekleme, güncelleme, listeleme ve silme işlemleri
- 🏷️ **Kategori Yönetimi (Category):** Kitap kategorilerini yönetme
- 🏢 **Yayınevi Yönetimi (Publisher):** Yayınevi bilgilerini yönetme
- 📖 **Kitap Ödünç Alma (Book Borrowing):** Kitap ödünç alma ve iade süreçleri
- ⚙️ **İş Mantığı:**
    - Kategori silinirken, eğer o kategoriye bağlı kitap varsa silme engellenir
    - Kitap iade işlemi için özel `/return` endpoint’i ile `returnDate` güncellenir

---

## 🧱 Proje Mimarisi

Proje katmanlı bir yapıda geliştirilmiştir:

com.example.library
│
├── controller/ → REST API endpoint'leri
├── entity/ → Veritabanı tablolarını temsil eden sınıflar
├── repository/ → Spring Data JPA repository arayüzleri
├── service/ → İş mantığı arayüzleri
├── service/impl/ → Servislerin implementasyonları
└── LibraryManagementApplication.java → Ana uygulama sınıfı

yaml
Kodu kopyala

---

## 🧩 Kullanılan Teknolojiler

| Teknoloji | Açıklama |
|------------|-----------|
| **Java 17** | Programlama dili |
| **Spring Boot 3.3.1** | Framework |
| **Spring Data JPA (Hibernate)** | ORM aracı |
| **PostgreSQL** | Veritabanı |
| **Lombok** | Kod sadeleştirme (Getter, Setter, Builder) |
| **Maven** | Proje yönetim aracı |
| **REST API** | HTTP tabanlı veri alışverişi |

---

## ⚙️ Kurulum

### 1️⃣ PostgreSQL Veritabanı Oluştur
```sql
CREATE DATABASE library_db;
2️⃣ application.properties Dosyası
src/main/resources/application.properties içinde bağlantı bilgilerini ayarla:

properties
Kodu kopyala
spring.datasource.url=jdbc:postgresql://localhost:5432/library_db
spring.datasource.username=postgres
spring.datasource.password=postgres
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
3️⃣ Maven Bağımlılıklarını Yükle
bash
Kodu kopyala
mvn clean install
4️⃣ Uygulamayı Çalıştır
bash
Kodu kopyala
mvn spring-boot:run
veya IntelliJ IDEA'da LibraryManagementApplication.java dosyasını çalıştır.