# Flight App (Версия 2) Переписал проект flight-app, применив стиль и структуру проекта reservation-system

Учебный проект REST API на базе Spring Boot для управления рейсами (Flights) и связанными с ними данными.

## 🛠 Технологии

- **Java 21** (Используется современный синтаксис)
- **Spring Boot**
  - Spring Web (для создания RESTful контроллеров)
  - Spring Data JPA + Hibernate (для работы с базой данных)
  - Spring Boot Validation (для проверки входящих данных)
- **PostgreSQL** (в качестве основной реляционной базы данных)
- **Gradle** (система автоматизации сборки)
- **Контейнеризация**: Docker (опционально)
- **Lombok** (для генерации getter/setter, конструкторов и уменьшения шаблонного кода)

## 📋 Требования

Для успешного запуска проекта вам потребуются:
- Установленный [Java Development Kit (JDK) 21](https://jdk.java.net/21/) или выше.
- Установленный сервер базы данных [PostgreSQL](https://www.postgresql.org/download/).
- Ваша любимая IDE (например, IntelliJ IDEA, VS Code, Eclipse), поддерживающая Java.

## 🚀 Установка и настройка

1. **База данных PostgreSQL**
   Перед запуском приложения необходимо создать базу данных. В PostgreSQL (например, через pgAdmin или консоль) выполните:
   ```sql
   CREATE DATABASE "JavaLearn";
   ```
   *Параметры по умолчанию:* пользователь — `postgres`, пароль — `rootroot`. Если у вас другие данные, измените их в настройках проекта.

2. **Клонирование проекта**
   ```bash
   git clone <URL-адрес-репозитория>
   cd flightapp-v2
   ```

3. **Настройка приложения**  
   Откройте файл конфигурации `src/main/resources/application.yaml` и проверьте подключение к БД:
   ```yaml
   spring:
     datasource:
       url: jdbc:postgresql://localhost:5432/JavaLearn
       username: postgres
       password: rootroot
   ```
   *(При необходимости измените пароль на свой)*.  
   Также в конфигурации прописано свойство `ddl-auto: update`, что означает, что Hibernate сам создаст и обновит все необходимые таблицы (`@Entity`) при запуске.

## 🏃‍♂️ Запуск проекта

Вы можете запустить проект следующей командой (с использованием встроенного Gradle обертки):

**Для Mac/Linux:**
```bash
./gradlew bootRun
```

**Для Windows:**
```cmd
gradlew.bat bootRun
```

### Запуск через Docker (Опционально)

Если вы хотите запустить приложение в контейнере вместе с базой данных:

1.  Убедитесь, что у вас установлен Docker и Docker Compose.
2.  Запустите команду:

    ```bash
    docker-compose up --build
    ```

Приложение будет также доступно по адресу `http://localhost:8080`.

После успешного старта приложение будет принимать запросы по адресу: `http://localhost:8080`.

## 🗂 Архитектура и структура
- **Controllers** (`FlightController`, `ReservationController` и т.д.) — Обработка входящих HTTP-запросов и маршрутизация.
- **Entities** (`FlightEntity`, `PassengerFlight`, `Reservation` и др.) — Сущности базы данных.
- **DTOs & Mappers** (`FlightMapper` и др.) — Объекты передачи данных и их автоматический или ручной маппинг в сущности БД.
- **DataInitializer** — Компонент для начального наполнения (инициализации) базы данных тестовой информацией при старте.
