@echo off
chcp 65001 >nul
setlocal enabledelayedexpansion

REM 测试API改进脚本 (Windows版本)
REM 用于验证所有改进是否生效

set BASE_URL=http://localhost:8079

echo ==========================================
echo   API 改进测试脚本
echo ==========================================
echo.

REM 检查curl是否可用
where curl >nul 2>&1
if %errorlevel% neq 0 (
    echo ❌ 错误: 未找到 curl 命令
    echo 请安装 curl 或使用 Git Bash 运行 test-improvements.sh
    pause
    exit /b 1
)

echo === 第一部分: 测试新增的系统接口 ===
echo.

echo [测试] 根路径欢迎页面
curl -s -X GET "%BASE_URL%/" | jq . 2>nul || curl -s -X GET "%BASE_URL%/"
echo.
echo -----------------------------------------
echo.

echo [测试] 健康检查接口
curl -s -X GET "%BASE_URL%/health" | jq . 2>nul || curl -s -X GET "%BASE_URL%/health"
echo.
echo -----------------------------------------
echo.

echo [测试] API信息接口
curl -s -X GET "%BASE_URL%/info" | jq . 2>nul || curl -s -X GET "%BASE_URL%/info"
echo.
echo -----------------------------------------
echo.

echo === 第二部分: 测试错误处理改进 ===
echo.

echo [测试] 用GET访问登录接口（应返回405错误）
curl -s -X GET "%BASE_URL%/auth/login" | jq . 2>nul || curl -s -X GET "%BASE_URL%/auth/login"
echo.
echo -----------------------------------------
echo.

echo [测试] 用GET访问标记购买接口（应返回405错误）
curl -s -X GET "%BASE_URL%/purchase-items/mark-purchase" | jq . 2>nul || curl -s -X GET "%BASE_URL%/purchase-items/mark-purchase"
echo.
echo -----------------------------------------
echo.

echo [测试] 用GET访问添加评论接口（应返回405错误）
curl -s -X GET "%BASE_URL%/comments" | jq . 2>nul || curl -s -X GET "%BASE_URL%/comments"
echo.
echo -----------------------------------------
echo.

echo === 第三部分: 测试正常接口 ===
echo.

echo [测试] 正确的登录接口（POST）
curl -s -X POST "%BASE_URL%/auth/login" ^
    -H "Content-Type: application/json" ^
    -d "{\"pinCode\":\"1234\"}" | jq . 2>nul || curl -s -X POST "%BASE_URL%/auth/login" -H "Content-Type: application/json" -d "{\"pinCode\":\"1234\"}"
echo.
echo -----------------------------------------
echo.

echo [测试] 获取所有购置物品（GET）
curl -s -X GET "%BASE_URL%/purchase-items" | jq . 2>nul || curl -s -X GET "%BASE_URL%/purchase-items"
echo.
echo -----------------------------------------
echo.

echo [测试] 获取所有待办事项（GET）
curl -s -X GET "%BASE_URL%/todo-items" | jq . 2>nul || curl -s -X GET "%BASE_URL%/todo-items"
echo.
echo -----------------------------------------
echo.

echo [测试] 根据状态获取购置物品（GET）
curl -s -X GET "%BASE_URL%/purchase-items/status/0" | jq . 2>nul || curl -s -X GET "%BASE_URL%/purchase-items/status/0"
echo.
echo -----------------------------------------
echo.

echo [测试] 根据状态获取待办事项（GET）
curl -s -X GET "%BASE_URL%/todo-items/status/0" | jq . 2>nul || curl -s -X GET "%BASE_URL%/todo-items/status/0"
echo.
echo -----------------------------------------
echo.

echo === 第四部分: 测试参数校验 ===
echo.

echo [测试] 登录时缺少PIN码（应返回400错误）
curl -s -X POST "%BASE_URL%/auth/login" ^
    -H "Content-Type: application/json" ^
    -d "{}" | jq . 2>nul || curl -s -X POST "%BASE_URL%/auth/login" -H "Content-Type: application/json" -d "{}"
echo.
echo -----------------------------------------
echo.

echo [测试] 创建购置物品时缺少必填参数（应返回400错误）
curl -s -X POST "%BASE_URL%/purchase-items" ^
    -H "Content-Type: application/json" ^
    -d "{}" | jq . 2>nul || curl -s -X POST "%BASE_URL%/purchase-items" -H "Content-Type: application/json" -d "{}"
echo.
echo -----------------------------------------
echo.

echo.
echo ==========================================
echo   测试完成
echo ==========================================
echo.
echo 📝 说明:
echo   - 查看上面的响应，检查是否符合预期
echo   - 405 错误表示方法不支持（这是正常的）
echo   - 400 错误表示参数校验失败（这是正常的）
echo   - 200 成功表示接口正常工作
echo.
echo 🔍 如何查看详细日志:
echo   type nohup.out
echo.
echo 📚 相关文档:
echo   - API_IMPROVEMENTS.md - 改进说明
echo   - API_TROUBLESHOOTING.md - 故障排查指南
echo   - openapi.yaml - OpenAPI 文档
echo.

pause

