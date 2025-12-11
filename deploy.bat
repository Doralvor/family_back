@echo off
chcp 65001 >nul
REM 家庭管理系统部署脚本 (Windows)
REM 使用方法: deploy.bat

echo =========================================
echo 开始构建家庭管理系统...
echo =========================================

REM 清理并打包
echo 1. 清理旧的构建文件...
call mvn clean

echo 2. 开始打包...
call mvn package -DskipTests

REM 检查打包是否成功
if %ERRORLEVEL% EQU 0 (
    echo =========================================
    echo ✅ 打包成功！
    echo =========================================
    echo JAR 文件位置: target\son-0.0.1-SNAPSHOT.jar
    echo.
    echo 请将 JAR 文件上传到服务器，然后使用以下命令启动：
    echo.
    echo nohup java -jar son-0.0.1-SNAPSHOT.jar ^> app.log 2^>^&1 ^&
    echo.
    echo 查看日志：
    echo tail -f app.log
    echo.
    echo 停止应用：
    echo ps -ef ^| grep son-0.0.1-SNAPSHOT.jar
    echo kill -9 ^<PID^>
    echo =========================================
) else (
    echo =========================================
    echo ❌ 打包失败，请检查错误信息
    echo =========================================
    exit /b 1
)

pause

