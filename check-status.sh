#!/bin/bash

# 服务状态检查脚本
# 用于检查应用是否成功启动

echo "========================================="
echo "检查应用启动状态"
echo "========================================="
echo ""

# 颜色定义
GREEN='\033[0;32m'
RED='\033[0;31m'
YELLOW='\033[1;33m'
NC='\033[0m' # No Color

# 1. 检查进程
echo -e "${YELLOW}1. 检查进程状态${NC}"
PROCESS=$(ps -ef | grep son-0.0.1-SNAPSHOT.jar | grep -v grep)
if [ -n "$PROCESS" ]; then
    echo -e "${GREEN}✅ 进程运行中${NC}"
    echo "$PROCESS"
else
    echo -e "${RED}❌ 进程未运行${NC}"
    echo "请使用以下命令启动："
    echo "nohup java -jar son-0.0.1-SNAPSHOT.jar &"
    exit 1
fi
echo ""

# 2. 检查端口
echo -e "${YELLOW}2. 检查端口监听 (8079)${NC}"
PORT_CHECK=$(netstat -tunlp 2>/dev/null | grep 8079 || ss -tunlp 2>/dev/null | grep 8079)
if [ -n "$PORT_CHECK" ]; then
    echo -e "${GREEN}✅ 端口 8079 正在监听${NC}"
    echo "$PORT_CHECK"
else
    echo -e "${RED}❌ 端口 8079 未监听${NC}"
    echo "应用可能正在启动中，请稍等..."
fi
echo ""

# 3. 检查日志中的启动成功标志
echo -e "${YELLOW}3. 检查启动日志${NC}"
if [ -f "nohup.out" ]; then
    STARTED=$(grep -i "Started SonApplication" nohup.out | tail -n 1)
    if [ -n "$STARTED" ]; then
        echo -e "${GREEN}✅ 应用启动成功${NC}"
        echo "$STARTED"
    else
        echo -e "${YELLOW}⚠️  未找到启动成功标志，可能正在启动中...${NC}"
        echo "最近的日志："
        tail -n 10 nohup.out
    fi
else
    echo -e "${RED}❌ 未找到日志文件 nohup.out${NC}"
fi
echo ""

# 4. 检查是否有错误
echo -e "${YELLOW}4. 检查错误日志${NC}"
if [ -f "nohup.out" ]; then
    ERRORS=$(grep -i "error\|exception\|failed" nohup.out | tail -n 5)
    if [ -n "$ERRORS" ]; then
        echo -e "${RED}⚠️  发现错误信息：${NC}"
        echo "$ERRORS"
    else
        echo -e "${GREEN}✅ 未发现明显错误${NC}"
    fi
else
    echo -e "${YELLOW}⚠️  无法检查错误（日志文件不存在）${NC}"
fi
echo ""

# 5. 测试 API 接口
echo -e "${YELLOW}5. 测试 API 接口${NC}"
echo "测试本地接口: http://localhost:8079/auth/login"
RESPONSE=$(curl -s -w "\n%{http_code}" -X POST http://localhost:8079/auth/login \
    -H "Content-Type: application/json" \
    -d '{"pinCode":"1234"}' 2>/dev/null)

HTTP_CODE=$(echo "$RESPONSE" | tail -n1)
BODY=$(echo "$RESPONSE" | sed '$d')

if [ "$HTTP_CODE" = "200" ]; then
    echo -e "${GREEN}✅ API 接口正常${NC}"
    echo "响应: $BODY" | jq '.' 2>/dev/null || echo "$BODY"
else
    echo -e "${RED}❌ API 接口异常 (HTTP $HTTP_CODE)${NC}"
    echo "响应: $BODY"
fi
echo ""

# 6. 测试外网访问
echo -e "${YELLOW}6. 测试外网访问${NC}"
echo "测试外网接口: http://yaorich.xyz/family/auth/login"
RESPONSE=$(curl -s -w "\n%{http_code}" -X POST http://yaorich.xyz/family/auth/login \
    -H "Content-Type: application/json" \
    -d '{"pinCode":"1234"}' 2>/dev/null)

HTTP_CODE=$(echo "$RESPONSE" | tail -n1)
BODY=$(echo "$RESPONSE" | sed '$d')

if [ "$HTTP_CODE" = "200" ]; then
    echo -e "${GREEN}✅ 外网访问正常${NC}"
    echo "响应: $BODY" | jq '.' 2>/dev/null || echo "$BODY"
else
    echo -e "${RED}❌ 外网访问异常 (HTTP $HTTP_CODE)${NC}"
    echo "响应: $BODY"
    echo "请检查 Nginx 配置"
fi
echo ""

# 7. 显示内存使用
echo -e "${YELLOW}7. 内存使用情况${NC}"
PID=$(ps -ef | grep son-0.0.1-SNAPSHOT.jar | grep -v grep | awk '{print $2}')
if [ -n "$PID" ]; then
    MEM=$(ps aux | grep $PID | grep -v grep | awk '{print $4"%  RSS: "$6/1024"MB"}')
    echo -e "${GREEN}内存使用: $MEM${NC}"
else
    echo -e "${RED}无法获取内存信息${NC}"
fi
echo ""

# 总结
echo "========================================="
echo "检查完成"
echo "========================================="
echo ""
echo "📋 快速命令："
echo "  查看实时日志: tail -f nohup.out"
echo "  查看最近日志: tail -n 50 nohup.out"
echo "  查看错误日志: grep -i error nohup.out"
echo "  停止应用: kill -15 $PID"
echo "  访问 Swagger: http://yaorich.xyz/family/swagger-ui.html"
echo ""

