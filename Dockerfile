# Imagen base con Java 17
FROM eclipse-temurin:17-jre-alpine

# Argumento que representa el jar generado por Maven
ARG JAR_FILE=target/*.jar

# Carpeta de trabajo dentro del contenedor
WORKDIR /app

# Copiar el jar del proyecto al contenedor
COPY ${JAR_FILE} app.jar

# Exponer el puerto que usa la aplicación
EXPOSE 8080

# Comando que ejecuta el microservicio
ENTRYPOINT ["java", "-jar", "/app/app.jar"]