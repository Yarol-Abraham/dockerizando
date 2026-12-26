# ---------- Etapa 1: compilar ----------
FROM maven:3.9-eclipse-temurin-21 AS build
WORKDIR /app

# Primero solo el pom.xml, para cachear las dependencias
COPY pom.xml .
RUN mvn dependency:go-offline -B

# Luego el código fuente
COPY src ./src
RUN mvn package -DskipTests -B

# ---------- Etapa 2: ejecutar ----------
FROM eclipse-temurin:21-jre
WORKDIR /app

# Usuario sin privilegios (buena práctica de seguridad)
RUN useradd --system --uid 1001 spring

COPY --from=build /app/target/*.war app.war

USER spring
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.war"]