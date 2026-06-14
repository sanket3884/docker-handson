Date : 14-06-2026

# Docker Learning Journey - Day 1

## Objective

The goal of this repository is to learn Docker and Docker Compose through hands-on examples while building production-oriented containerized applications.

This repository will be updated regularly as new Docker concepts are explored and implemented.

---

## Topics Covered

### 1. Basic Dockerfile

Learned how a Dockerfile is used to:

* Pull a base image
* Copy application artifacts
* Expose ports
* Start an application using ENTRYPOINT

---

### 2. Multi-Stage Builds

Implemented multi-stage Docker builds to separate:

**Build Stage**

* Maven
* Source code
* Dependency download
* Jar creation

**Runtime Stage**

* Java Runtime only
* Application JAR

Benefits:

* Smaller image size
* Reduced attack surface
* Faster deployments

---

### 3. Docker Layer Caching

Learned how Docker creates image layers for each instruction.

Optimized build performance by:

```dockerfile
COPY pom.xml .
RUN mvn dependency:go-offline

COPY src ./src
RUN mvn clean package
```

Benefits:

* Faster rebuilds
* Dependency reuse
* Improved CI/CD performance

---

### 4. Non-Root User Configuration

Implemented container security best practices by:

* Creating a dedicated application user
* Assigning file ownership
* Running the application without root privileges

Benefits:

* Improved security
* Principle of least privilege
* Reduced impact of container compromise

---

### 5. .dockerignore

Added `.dockerignore` to exclude unnecessary files from the Docker build context.

Examples:

```text
target/
.git/
.idea/
.vscode/
*.log
```

Benefits:

* Faster builds
* Smaller build context
* Cleaner images

---

## Docker Compose

Created a basic multi-container setup containing:

### MySQL Service

Features:

* MySQL 8.0 container
* Database initialization
* Port mapping
* Health checks

### Spring Boot Service

Features:

* Application container
* Port mapping
* Dependency on healthy MySQL service

Example:

```yaml
depends_on:
  mysql:
    condition: service_healthy
```

This ensures the application starts only after MySQL becomes healthy.

---

## Health Checks

Implemented MySQL health checks using:

```yaml
healthcheck:
  test: ["CMD","mysqladmin","ping","-h","localhost","-ppass@123"]
```

Benefits:

* Reliable startup sequence
* Better container orchestration
* Prevents application startup failures due to unavailable databases

---

## Upcoming Topics

The following topics will be explored in upcoming sessions:

* Docker Volumes
* Bind Mounts
* Named Volumes
* Docker Networks
* Multi-Service Architectures
* Persistent Storage
* Production Docker Compose
* Container Monitoring
* Docker Security Best Practices
* Kubernetes Fundamentals


