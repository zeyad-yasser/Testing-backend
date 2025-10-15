# -------- Stage 1: Prepare Dependencies --------
FROM maven:3.9.6-eclipse-temurin-17 AS builder

WORKDIR /app


# Copy pom.xml to validate offline deps
COPY . .

# Validate dependencies in offline mode
RUN mvn validate -o


# -------- Stage 2: Runtime --------
FROM maven:3.9.6-eclipse-temurin-17

WORKDIR /app



# Copy everything (tests, pom, resources, certs, etc.)
COPY . .

# Run tests offline (no internet access)
CMD ["mvn", "test", "-o"]
