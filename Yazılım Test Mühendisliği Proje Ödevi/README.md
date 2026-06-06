# ReqRes API Otomatik Regresyon Testi

Java + Maven + JUnit + Rest Assured kullanılarak hazırlanmış servis regresyon testi projesi.

---

## 🛠️ Kullanılan Teknolojiler

| Teknoloji | Versiyon | Açıklama |
|-----------|----------|----------|
| Java | 11+ | Programlama dili |
| Maven | 3.6+ | Proje yönetimi |
| JUnit | 4.13.2 | Test çerçevesi |
| Rest Assured | 5.4.0 | API test kütüphanesi |
| Jackson | 2.16.1 | JSON işleme |
| Hamcrest | 2.2 | Assertion kütüphanesi |

---

## 📁 Proje Yapısı

```
reqres-api-tests/
├── pom.xml
└── src/
    └── test/
        └── java/
            └── com/apitest/
                ├── BaseTest.java        # Ortak yapılandırma (base URL, timeout)
                ├── GetUserTest.java     # GET endpoint testleri (5 test)
                ├── PostUserTest.java    # POST endpoint testleri (6 test)
                └── UpdateUserTest.java  # PUT, PATCH, DELETE testleri (3 test)
```

---

## ✅ Test Kapsamı

### GET Testleri (`GetUserTest.java`)
| Test | Endpoint | Kontrol |
|------|----------|---------|
| Kullanıcı listesi getirilir | `GET /users?page=2` | 200, sayfa no, boş olmayan data |
| Tek kullanıcı getirilir | `GET /users/2` | 200, id, first_name, last_name |
| Olmayan kullanıcı 404 döner | `GET /users/9999` | 404, boş body |
| Toplam kayıt sayısı pozitif | `GET /users?page=1` | total > 0, per_page > 0 |
| per_page parametresi çalışır | `GET /users?per_page=3` | 200, data.size() == 3 |

### POST Testleri (`PostUserTest.java`)
| Test | Endpoint | Kontrol |
|------|----------|---------|
| Kullanıcı oluşturma | `POST /users` | 201, name, job, id, createdAt |
| Sadece isimle oluşturma | `POST /users` | 201, id var |
| Başarılı login | `POST /login` | 200, token var |
| Şifresiz login | `POST /login` | 400, error mesajı |
| Başarılı kayıt | `POST /register` | 200, id > 0, token var |
| Tanımsız e-posta ile kayıt | `POST /register` | 400, error mesajı |

### PUT / PATCH / DELETE Testleri (`UpdateUserTest.java`)
| Test | Endpoint | Kontrol |
|------|----------|---------|
| PUT ile güncelleme | `PUT /users/2` | 200, name, job, updatedAt |
| PATCH ile kısmi güncelleme | `PATCH /users/2` | 200, job, updatedAt |
| DELETE ile silme | `DELETE /users/2` | 204, boş body |

---

## 🚀 Kurulum ve Çalıştırma

### Gereksinimler
- Java 11 veya üzeri
- Maven 3.6 veya üzeri
- İnternet bağlantısı (reqres.in erişimi)

### Testleri Çalıştırma

```bash
# Tüm testleri çalıştır
mvn test

# Belirli bir test sınıfını çalıştır
mvn test -Dtest=GetUserTest
mvn test -Dtest=PostUserTest
mvn test -Dtest=UpdateUserTest

# Belirli bir testi çalıştır
mvn test -Dtest=GetUserTest#testGetSingleUser_Returns200AndCorrectData
```

---

## 📋 Her Test İçin Yapılan Kontroller

Her testte aşağıdaki **3 zorunlu kontrol** yapılmaktadır:

1. ✅ **Status Code Kontrolü** — HTTP yanıt kodu beklenen değere eşit mi?
2. ✅ **Response Body Kontrolü** — JSON alanları beklenen değerleri içeriyor mu?
3. ✅ **Yanıt Süresi Kontrolü** — Yanıt 3000ms (3 saniye) altında mı geldi?

---

## 🌐 Test Edilen API

**ReqRes** — https://reqres.in  
Gerçekçi HTTP yanıtları sunan ücretsiz, herkese açık bir REST API servisidir.
Kayıt gerektirmez ve üretim ortamına zarar vermeden test yazılmasını sağlar.
