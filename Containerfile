FROM docker.io/library/eclipse-temurin:27-jre

WORKDIR /app
COPY build/libs/jvm-template.jar LICENSE ./
USER 65532:65532
ENTRYPOINT ["java", "-jar", "jvm-template.jar"]
