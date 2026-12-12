# API Test Automation

![Java](https://img.shields.io/badge/Java-21-orange)
![Maven](https://img.shields.io/badge/Maven-Build-blue)
![JUnit](https://img.shields.io/badge/JUnit-5-green)
![REST Assured](https://img.shields.io/badge/REST_Assured-API_Testing-brightgreen)
![Tests](https://img.shields.io/badge/Tests-6%2F6_Passed-success)

## Proje Hakkında

Sektörde yazılım Test Mühendisliği dersi kapsamında geliştirilen bu proje,
REST API servislerinin otomatik olarak test edilmesini amaçlamaktadır.

JSONPlaceholder API kullanılarak HTTP metotları, durum kodları,
JSON yanıt içerikleri ve yanıt süreleri doğrulanmıştır.

Proje, pozitif ve negatif test senaryolarını içeren,
tekrarlanabilir bir API test otomasyonu sunmaktadır.

## Kullanılan Teknolojiler

| Teknoloji | Kullanım Amacı |
|---|---|
| Java 21 | Programlama dili |
| Maven | Bağımlılık ve proje yönetimi |
| JUnit 5 | Test senaryolarının çalıştırılması |
| REST Assured | REST API test otomasyonu |
| Hamcrest | Beklenen değerlerin doğrulanması |
| Java HTTP Client | Negatif API testi |
| Maven Surefire | Test raporlarının oluşturulması |
| IntelliJ IDEA | Geliştirme ortamı |

## Test Senaryoları

| ID | Metot | Endpoint | Beklenen Durum | Sonuç |
|---|---|---|---|---|
| TC01 | GET | /posts/1 | 200 OK | PASS |
| TC02 | POST | /posts | 201 Created | PASS |
| TC03 | PUT | /posts/1 | 200 OK | PASS |
| TC04 | DELETE | /posts/1 | 200 OK | PASS |
| TC05 | PATCH | /posts/1 | 200 OK | PASS |
| TC06 | GET | /posts/99999 | 404 Not Found | PASS |

## Test Kapsamı

- Mevcut kayıtların sorgulanması
- Yeni kayıt oluşturma
- Kayıtların tamamen güncellenmesi
- Kayıtların kısmen güncellenmesi
- Kayıt silme işlemleri
- Geçersiz kayıt sorgulama
- HTTP durum kodu doğrulama
- JSON yanıt içeriği doğrulama
- Yanıt süresi kontrolü

Tüm testlerde maksimum yanıt süresi sınırı
5000 milisaniye olarak belirlenmiştir.

## Proje Yapısı

```text
software-testing-maven/
│
├── src/
│   ├── main/
│   │   └── java/
│   └── test/
│       └── java/
│           └── ApiTest.java
│
├── target/
│   └── surefire-reports/
│
├── pom.xml
├── .gitignore
└── README.md
```

## Kurulum ve Çalıştırma

### Gereksinimler

- Java JDK 21
- Apache Maven
- IntelliJ IDEA
- İnternet bağlantısı

### IntelliJ IDEA

1. Projeyi IntelliJ IDEA ile açın.
2. Maven bağımlılıklarının yüklenmesini bekleyin.
3. Maven > Lifecycle > test seçeneğini çalıştırın.
4. Test sonuçlarını Run panelinden inceleyin.

### Terminal

Maven sistemde kurulu ve PATH'e eklenmiş ise:

```bash
mvn clean test
```

## Test Sonuçları

Son başarılı test çalıştırması: 13.12.2026

```text
Tests run: 6
Failures: 0
Errors: 0
Skipped: 0

BUILD SUCCESS
```

| Metrik | Değer |
|---|---:|
| Toplam test | 6 |
| Başarılı test | 6 |
| Başarısız test | 0 |
| Başarı oranı | %100 |
| Test çalışma süresi | 4.393 s |
| Toplam Maven süresi | 7.002 s |

Test raporlarına `target/surefire-reports/`
dizini üzerinden erişilebilir.

## API Bilgileri

**Base URL:** https://jsonplaceholder.typicode.com

JSONPlaceholder bir test API servisidir.
Oluşturma, güncelleme ve silme işlemleri simüle edilir;
veriler sunucuda kalıcı olarak değiştirilmez.

## Geliştirici

**Şeymanur Uzan**

Kapadokya Üniversitesi  
Yazılım Geliştirme  
