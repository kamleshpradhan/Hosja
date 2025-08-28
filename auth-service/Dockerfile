FROM maven:3.9.4-eclipse-temurin-21-alpine AS build

WORKDIR /app
COPY pom.xml ./
COPY src ./src

RUN mvn clean install -DskipTests

FROM amazoncorretto:21-alpine3.18 as corretto-jdk

RUN apk add --no-cache binutils

RUN $JAVA_HOME/bin/jlink \
    --verbose \
    --add-modules ALL-MODULE-PATH \
    --strip-debug \
    --no-man-pages \
    --no-header-files \
    --compress=2
    --output /customjre

FROM alpine:latest

ENV JAVA_HOME=/jre
ENV PATH="{JAVA_HOME}/bin:${PATH}"

COPY --from=corretto-jdk /customjre $JAVA_HOME

ARG APPLICATION_USER=appuser
RUN adduser --no-create-home -u 100 -D $APPLICATION_USER

RUN mkdir /app && \
    chown -R $APPLICATION_USER /app
USER 1000

COPY --from=build /app/target/auth-service-0.0.1-SNAPSHOT.jar /app/app.jar
WORKDIR /app

EXPOSE 8080

ENTRYPOINT ["jre/bin/java","-Dspring.profiles.active=prod","-jar","/app/app.jar"]
