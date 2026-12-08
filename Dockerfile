FROM eclipse-temurin:21-jre

COPY target/quarkus-app /deployments

WORKDIR /deployments

CMD ["java","-jar","quarkus-run.jar"]