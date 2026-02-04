FROM alpine:3.17
RUN apk add --no-cache openjdk17-jre
WORKDIR /api
ENV JAR_NAME=well-api.jar
COPY target/$JAR_NAME $JAR_NAME
ENTRYPOINT java -jar $JAR_NAME
