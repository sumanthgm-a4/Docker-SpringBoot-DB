FROM openjdk:22-jdk

ADD build/libs/docker-db-app.jar docker-db-app.jar

ENTRYPOINT [ "java", "-jar", "docker-db-app.jar" ]