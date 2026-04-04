# Stage 1: Build the application
FROM maven:3.9.6-eclipse-temurin-17-alpine AS builder

WORKDIR /app

# Install security updates
RUN apk update && apk upgrade && rm -rf /var/cache/apk/*

# Copy pom.xml and download dependencies
COPY pom.xml .
RUN mvn dependency:go-offline

# Copy source code and build
COPY src ./src
RUN mvn clean package -DskipTests

# Stage 2: Run the application
FROM eclipse-temurin:17.0.11_9-jre-alpine

WORKDIR /app

# Install security updates and curl for health checks
RUN apk update && apk upgrade && apk add --no-cache curl && rm -rf /var/cache/apk/*

# Create non-root user
RUN addgroup -g 9999 -S app && adduser -S -D -H -u 9999 -h /var/cache/app -s /sbin/nologin -G app -g app appuser

# Copy the JAR from builder stage
COPY --from=builder /app/target/fitnessmonolith-*.jar app.jar
RUN chown appuser:app app.jar

USER appuser

# Expose the port
EXPOSE 8080

# Health check
HEALTHCHECK --interval=30s --timeout=3s --start-period=40s --retries=3 \
  CMD curl -f http://localhost:8080/ || exit 1

# Run the application
ENTRYPOINT ["java", "-jar", "app.jar"]
