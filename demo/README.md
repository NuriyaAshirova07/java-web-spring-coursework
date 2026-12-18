<!-- Outlook ilə müəllimə göndərilmə tarixi: 18.12.2026 -->
# Spring Boot Demo

Java 21, Spring Boot 4.2.0 və Gradle 9.9.2 ilə hazırlanmış nümunə veb tətbiqi. Layihədə MVC və Thymeleaf səhifələri, REST API, Swagger UI, JPA və Actuator istifadə olunur.

## Tələblər

- JDK 21
- İlk yığım üçün internet bağlantısı
- PostgreSQL profili üçün Docker və Docker Compose (ixtiyari)

## İşə salma

Windows PowerShell

```powershell
.\gradlew.bat bootRun
```

Linux və macOS

```bash
./gradlew bootRun
```

Tətbiq standart olaraq 8080 portunda başlayır və yaddaşda işləyən H2 bazasından istifadə edir. Tətbiq dayandırıldıqda H2 məlumatları silinir.

## Ünvanlar

| Ünvan | Nəticə |
| --- | --- |
| http://localhost:8080/home | Salamlaşma səhifəsi |
| http://localhost:8080/home?name=Leyla | Fərdi salamlaşma |
| http://localhost:8080/api/hello?name=Leyla | JSON salamlaşma |
| http://localhost:8080/api/hello/second?name=Leyla | İkinci salamlaşma |
| http://localhost:8080/students | Tələbələrin HTML cədvəli |
| http://localhost:8080/swagger-ui.html | Swagger UI |
| http://localhost:8080/v3/api-docs | OpenAPI JSON |
| http://localhost:8080/actuator/health | Tətbiqin vəziyyəti |

## Tələbə API-si

| Metod | Ünvan | Əməliyyat |
| --- | --- | --- |
| GET | /api/students | Siyahı |
| GET | /api/students/{id} | Bir tələbə |
| POST | /api/students | Yeni tələbə |
| PUT | /api/students/{id} | Tələbəni yeniləmək |
| DELETE | /api/students/{id} | Tələbəni silmək |

POST və PUT üçün nümunə JSON

```json
{"name":"Leyla","email":"leyla@example.com"}
```

Boş ad və düzgün formatda olmayan e-poçt üçün 400, tapılmayan ID üçün 404 qaytarılır. Swagger UI-də Students bölməsindən sorğuları sınamaq mümkündür.

## PostgreSQL ilə işə salma

```powershell
docker compose up -d
.\gradlew.bat bootRun --args="--spring.profiles.active=dev"
```

Linux və macOS üçün `./gradlew bootRun --args='--spring.profiles.active=dev'` əmrindən istifadə edin. Lokal nümunə üçün standart baza adı və istifadəçi `demo`, parol `demo` seçilib. Lazım olduqda `DB_URL`, `DB_USERNAME` və `DB_PASSWORD` mühit dəyişənləri ilə dəyişdirin. Bu parollar yalnız lokal nümayiş üçündür.

```powershell
docker compose down
```

## Test və paketləmə

```powershell
.\gradlew.bat test
.\gradlew.bat bootJar
java -jar build/libs/demo-0.0.1-SNAPSHOT.jar
```

Linux və macOS-da `./gradlew` istifadə edin. Testlər Spring kontekstini, REST salamlaşmasını, tələbə CRUD əməliyyatlarını, səhifələri, sağlamlıq endpoint-ini və OpenAPI sənədlərini yoxlayır.

## Struktur

- `controller/` REST və MVC nəzarətçiləri
- `student/` JPA entity, repository, service və məlumat modelləri
- `resources/templates/` Thymeleaf şablonları
- `resources/application.yaml` əsas konfiqurasiya
- `resources/application-dev.yaml` PostgreSQL profili
- `src/test/` avtomatik testlər