# Use an official OpenJDK runtime as the base image
FROM openjdk:21-jdk-slim

# Set the working directory inside the container
WORKDIR /app

# Copy the application JAR file into the container
COPY target/empayit-backend-*.jar app.jar

# Expose the port the application will run on
EXPOSE 6070

# Define the command to run the application
ENTRYPOINT ["java", "-jar", "app.jar"]
