# =====================================
# Stage 1: Build the Spring Boot app
# =====================================
FROM maven:3.9-eclipse-temurin-21 AS build

WORKDIR /app

# Copy dependencies first for Docker layer caching
COPY pom.xml .

RUN mvn dependency:go-offline -B

# Copy the application source code
COPY src ./src

# Compile and package the application
RUN mvn clean package -DskipTests -B


# =====================================
# Stage 2: Run the Spring Boot app
# =====================================
FROM eclipse-temurin:21-jre

WORKDIR /app

# Copy only the executable JAR
COPY --from=build /app/target/*.jar app.jar

# Run as a non-root user
USER 10001

# Document the application port
EXPOSE 8081

# Start the application
ENTRYPOINT ["java", "-jar", "app.jar"]