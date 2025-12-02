FROM openjdk:17.0.2
LABEL authors="H301 M1"

WORKDIR /app

# Copiar el JAR real (SNAPSHOT)
COPY target/test-0.0.1-SNAPSHOT.jar /app/app.jar

EXPOSE 8081

ENTRYPOINT ["java", "-jar", "app.jar"]