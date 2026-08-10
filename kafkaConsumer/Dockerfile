# syntax=docker/dockerfile:1

# Comments are provided throughout this file to help you get started.
# If you need more help, visit the Dockerfile reference guide at
# https://docs.docker.com/go/dockerfile-reference/

# Want to help us make this template better? Share your feedback here: https://forms.gle/ybq9Krt8jtBL3iCk7

################################################################################

# Create a stage for resolving and downloading dependencies.
# ================================
# Stage 1: Build Application
# ================================
# ================================
# Stage 1: Build Application
# ================================
FROM eclipse-temurin:17-jdk-jammy AS build

WORKDIR /build

# Copy wrapper and pom first to cache Maven dependencies
COPY mvnw .
COPY .mvn .mvn
COPY pom.xml .

# Download dependencies (removed --mount for standard Docker compatibility)
RUN ./mvnw dependency:go-offline -B

# Copy source code and build executable jar
COPY src ./src
RUN ./mvnw clean package -DskipTests

# ================================
# Stage 2: Runtime Environment
# ================================
FROM eclipse-temurin:17-jre-jammy AS final

WORKDIR /app

# Create a non-root app user for safety
ARG UID=10001
RUN adduser \
    --disabled-password \
    --gecos "" \
    --home "/nonexistent" \
    --shell "/sbin/nologin" \
    --no-create-home \
    --uid "${UID}" \
    appuser

# Copy the built jar from the build stage
COPY --from=build /build/target/*.jar app.jar

# Copy wrapper and pom files
COPY mvnw .
COPY .mvn .mvn
COPY pom.xml .

# Grant executable permissions to mvnw
RUN chmod +x mvnw

# Download dependencies
RUN ./mvnw dependency:go-offline -B

USER appuser

EXPOSE 8042

ENTRYPOINT ["java", "-jar", "app.jar"]
