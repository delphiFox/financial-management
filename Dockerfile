# ==============================================================================
# Stage 1: Build (Компиляция и сборка артефакта)
# ==============================================================================
FROM maven:3.9.6-eclipse-temurin-21-alpine AS builder

WORKDIR /build

COPY pom.xml .

RUN mvn dependency:go-offline -B

COPY src ./src

RUN mvn package -DskipTests

# ==============================================================================
# Stage 2: Runtime (Запуск приложения)
# ==============================================================================
FROM eclipse-temurin:21-jre-alpine

WORKDIR /app

# Настройка безопасности: создание non-root пользователя
RUN addgroup -S appgroup && adduser -S appuser -G appgroup

# Копирование артефакта из этапа builder с установкой прав
COPY --from=builder --chown=appuser:appgroup /build/target/financial-management*.jar app.jar

USER appuser

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]