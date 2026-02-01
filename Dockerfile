FROM eclipse-temurin:17-alpine
WORKDIR /usr/
EXPOSE 9292
COPY target/*.jar /usr/app.jar
ENTRYPOINT ["java","-jar","app.jar"]