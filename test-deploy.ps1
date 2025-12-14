#!/usr/bin/env powershell
Write-Host "=== 部署前测试 ===" -ForegroundColor Cyan

# 1. 测试打包
Write-Host "1. 测试Maven打包..." -ForegroundColor Yellow
try {
    mvn clean package -DskipTests -q
    Write-Host "✅ 打包成功" -ForegroundColor Green
} catch {
    Write-Host "❌ 打包失败" -ForegroundColor Red
    exit 1
}

# 2. 测试Docker构建
Write-Host "2. 测试Docker构建..." -ForegroundColor Yellow
try {
    docker build -t blog-test . > docker-build.log 2>&1
    Write-Host "✅ Docker构建成功" -ForegroundColor Green
} catch {
    Write-Host "❌ Docker构建失败，查看docker-build.log" -ForegroundColor Red
    exit 1
}

# 3. 测试Docker运行
Write-Host "3. 测试Docker运行（10秒）..." -ForegroundColor Yellow
try {
    docker run -d -p 9090:8080 --name blog-test-container blog-test
    Start-Sleep -Seconds 10

    # 检查容器状态
    $containerStatus = docker ps | Select-String "blog-test-container"
    if ($containerStatus) {
        Write-Host "✅ 容器运行正常" -ForegroundColor Green
        # 清理测试容器
        docker stop blog-test-container > $null 2>&1
        docker rm blog-test-container > $null 2>&1
    } else {
        Write-Host "❌ 容器启动失败" -ForegroundColor Red
        docker logs blog-test-container
        exit 1
    }
} catch {
    Write-Host "❌ 容器运行测试失败" -ForegroundColor Red
    exit 1
}

Write-Host "=== 所有测试通过，可以部署！ ===" -ForegroundColor Cyan