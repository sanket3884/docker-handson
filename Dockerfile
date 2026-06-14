#stage 1 - build stage
FROM maven:3.9-eclipse-temurin-21 as builder

WORKDIR /app

COPY pom.xml .

RUN mvn dependency:go-offline

COPY src ./src

RUN mvn clean package -DskipTests

#stage 2 - runtime stage
FROM eclipse-temurin:21-jre

WORKDIR /app

#create a non root user
RUN useradd -r -u 1001 sanket

#create a writebale directories
RUN mkdir -p /app/uploads \
	/app/reports

COPY --from=builder /app/target/service-a.jar service-a.jar

#give ownership to user
RUN chown -R sanket:sanket /app

USER sanket

ENTRYPOINT [ "java", "-jar","service-a.jar"]