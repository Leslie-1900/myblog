# Dockerfile
# 使用多阶段构建减少镜像大小
FROM maven:3.8-openjdk-17 AS build
WORKDIR /app
COPY . .
RUN mvn clean package -DskipTests

# 运行阶段
FROM openjdk:17-jdk-slim
WORKDIR /app

# 复制JAR文件
COPY --from=build /app/target/*.jar app.jar

# 暴露端口（Railway会自动设置PORT环境变量）
EXPOSE 8080

# 启动应用
ENTRYPOINT ["java", "-jar", "app.jar"]