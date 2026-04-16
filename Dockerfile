# Stage 1: Build
FROM gradle:8.7-jdk21 AS builder

WORKDIR /app

# Cache dependencies separately from source
COPY build.gradle settings.gradle ./
COPY gradle ./gradle
COPY gradlew ./
RUN chmod +x gradlew && ./gradlew dependencies --no-daemon --quiet

# Copy source and build fat jar
COPY src ./src
RUN ./gradlew installDist --no-daemon --quiet

# Stage 2: Run
FROM eclipse-temurin:21-jre-alpine

WORKDIR /app

COPY --from=builder /app/build/install/Heroes ./

ENTRYPOINT ["./bin/Heroes"]
