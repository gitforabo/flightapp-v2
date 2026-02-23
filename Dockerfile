# ЭТАП 1: СБОРКА
FROM eclipse-temurin:21-jdk AS build
WORKDIR /app

# Копируем файлы обертки Gradle (те самые, что ты только что правил)
COPY gradlew .
COPY gradle gradle
COPY build.gradle settings.gradle ./

# Даем права на выполнение скрипту сборки
RUN chmod +x gradlew

# Скачиваем Gradle 9.3.1 (Docker закеширует этот слой)
RUN ./gradlew --version

# Копируем исходный код и собираем JAR
COPY src src
RUN ./gradlew bootJar -x test

# ЭТАП 2: ЗАПУСК
FROM eclipse-temurin:21-jre
WORKDIR /app

# Копируем JAR-файл (в Gradle он лежит в build/libs)
COPY --from=build /app/build/libs/*.jar app.jar

EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]