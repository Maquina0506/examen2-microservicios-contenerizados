FROM maven:3.9.8-eclipse-temurin-17 AS build
WORKDIR /app

COPY pom.xml .
COPY dominio/pom.xml dominio/pom.xml
COPY core/pom.xml core/pom.xml
COPY aplicacion/pom.xml aplicacion/pom.xml
COPY infraestructura/pom.xml infraestructura/pom.xml
COPY presentacion/pom.xml presentacion/pom.xml

COPY dominio/src dominio/src
COPY core/src core/src
COPY aplicacion/src aplicacion/src
COPY infraestructura/src infraestructura/src
COPY presentacion/src presentacion/src

RUN mvn -q clean package -DskipTests

FROM eclipse-temurin:17-jre
WORKDIR /app
COPY --from=build /app/presentacion/target/presentacion-1.0.0.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "/app/app.jar"]
