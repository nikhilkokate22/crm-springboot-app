FROM openjdk:17-jdk-slim

WORKDIR /app

# Copy the built JAR from Maven target directory
COPY target/crm_backend_app-0.0.1-SNAPSHOT.jar app.jar

# Expose the port Spring Boot runs on
EXPOSE 8080

# Health check
HEALTHCHECK --interval=30s --timeout=10s --start-period=40s --retries=3 \
  CMD java -cp app.jar org.springframework.boot.loader.JarLauncher org.springframework.boot.actuate.health.HealthEndpoint || exit 1

# Run the application
ENTRYPOINT ["java", "-jar", "app.jar"]
