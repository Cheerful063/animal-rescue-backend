FROM openjdk:17-jre-slim

WORKDIR /app

# 创建存放图片的文件夹
RUN mkdir -p /app/upload

COPY target/*.jar app.jar

ENTRYPOINT ["java","-jar","app.jar","--server.port=${PORT}"]
