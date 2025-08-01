FROM eclipse-temurin:21-jdk-alpine
VOLUME /tmp
COPY target/rxhms-api-0.0.3-SNAPSHOT.jar rxhms-api-0.0.3-SNAPSHOT.jar
ENV SPRING_PROFILES_ACTIVE=dev    
EXPOSE 9999
ENTRYPOINT ["java","-jar", "-Dspring.profiles.active=${SPRING_PROFILES_ACTIVE}","/rxhms-api-0.0.3-SNAPSHOT.jar"]