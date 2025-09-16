FROM eclipse-temurin:17
COPY target/devopsAuto.jar devopsAuto.jar
CMD ["java","-jar","devopsAuto.jar"]