@echo off
chcp 65001 >nul
REM OpenAPI 文档验证脚本 (Windows版本)
REM 用于验证 openapi.yaml 文件是否符合 OpenAPI 3.0 规范

echo ==========================================
echo OpenAPI 文档验证工具
echo ==========================================
echo.

REM 检查文件是否存在
if not exist "openapi.yaml" (
    echo ❌ 错误: openapi.yaml 文件不存在
    exit /b 1
)

echo ✅ 找到 openapi.yaml 文件
echo.

REM 方法1: 使用 swagger-cli（需要 npm 安装）
echo 方法1: 使用 swagger-cli
echo -------------------------------------------
where swagger-cli >nul 2>nul
if %ERRORLEVEL% EQU 0 (
    echo 正在验证文档...
    call swagger-cli validate openapi.yaml
    if %ERRORLEVEL% EQU 0 (
        echo ✅ swagger-cli 验证通过！
    ) else (
        echo ❌ swagger-cli 验证失败
        exit /b 1
    )
) else (
    echo ⚠️  swagger-cli 未安装
    echo    安装方法: npm install -g @apidevtools/swagger-cli
)

echo.

REM 方法2: 使用 openapi-generator-cli（需要 Java）
echo 方法2: 使用 openapi-generator-cli
echo -------------------------------------------
where openapi-generator-cli >nul 2>nul
if %ERRORLEVEL% EQU 0 (
    echo 正在验证文档...
    call openapi-generator-cli validate -i openapi.yaml
    if %ERRORLEVEL% EQU 0 (
        echo ✅ openapi-generator-cli 验证通过！
    ) else (
        echo ❌ openapi-generator-cli 验证失败
        exit /b 1
    )
) else (
    echo ⚠️  openapi-generator-cli 未安装
    echo    安装方法: npm install -g @openapitools/openapi-generator-cli
)

echo.
echo ==========================================
echo 验证完成
echo ==========================================
echo.
echo 📝 提示:
echo   - 可以访问 https://editor.swagger.io/ 在线查看和测试
echo   - 可以使用 Postman 或 Insomnia 导入此文档
echo   - 详细使用说明请查看 OPENAPI_README.md
echo.

pause

