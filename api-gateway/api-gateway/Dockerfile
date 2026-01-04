FROM eclipse-temurin:21-jre

WORKDIR /app

COPY target/api-gateway-*.jar app.jar

EXPOSE 8089

ENTRYPOINT ["java","-jar","app.jar"]
