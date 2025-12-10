# Usamos la imagen base de OpenJDK 17
FROM eclipse-temurin:17-jdk-jammy

# Creamos un directorio en el contenedor
WORKDIR /app

# Copiamos el JAR generado al contenedor
COPY springboot-fullstack-0.0.1-SNAPSHOT.jar app.jar

# Exponemos el puerto donde corre Spring Boot
EXPOSE 8080

# Comando para arrancar la app
ENTRYPOINT ["java", "-jar", "app.jar"]
