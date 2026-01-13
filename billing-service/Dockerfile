# ===============================
# Build stage
# ===============================
FROM maven:3.9-eclipse-temurin-20 AS builder

WORKDIR /app

# Copy pom.xml first for dependency caching
COPY pom.xml .

# Download dependencies (faster rebuilds)
RUN mvn -B dependency:go-offline

# Copy source code
COPY src ./src

# Build the application
RUN mvn -B clean package -DskipTests


# ===============================
# Runtime stage
# ===============================
FROM eclipse-temurin:20-jre

WORKDIR /app

# Copy the built JAR from builder stage
COPY --from=builder /app/target/billing-service-0.0.1-SNAPSHOT.jar app.jar

# Expose application port
EXPOSE 4001
EXPOSE 9001

# Run the application
ENTRYPOINT ["java", "-jar", "app.jar"]
