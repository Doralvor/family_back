#!/bin/bash

# 测试API改进脚本
# 用于验证所有改进是否生效

# 颜色定义
RED='\033[0;31m'
GREEN='\033[0;32m'
YELLOW='\033[1;33m'
BLUE='\033[0;34m'
NC='\033[0m' # No Color

# 基础URL
BASE_URL="http://localhost:8079"

echo "=========================================="
echo "  API 改进测试脚本"
echo "=========================================="
echo ""

# 测试函数
test_endpoint() {
    local name=$1
    local method=$2
    local endpoint=$3
    local expected_code=$4
    local data=$5
    
    echo -e "${BLUE}测试: $name${NC}"
    echo "请求: $method $BASE_URL$endpoint"
    
    if [ -z "$data" ]; then
        response=$(curl -s -w "\n%{http_code}" -X $method "$BASE_URL$endpoint" 2>/dev/null)
    else
        response=$(curl -s -w "\n%{http_code}" -X $method "$BASE_URL$endpoint" \
            -H "Content-Type: application/json" \
            -d "$data" 2>/dev/null)
    fi
    
    http_code=$(echo "$response" | tail -n1)
    body=$(echo "$response" | sed '$d')
    
    if [ "$http_code" -eq "$expected_code" ]; then
        echo -e "${GREEN}✅ 通过 (HTTP $http_code)${NC}"
        echo "响应: $body" | jq '.' 2>/dev/null || echo "$body"
    else
        echo -e "${RED}❌ 失败 (期望 $expected_code, 实际 $http_code)${NC}"
        echo "响应: $body"
    fi
    echo ""
    echo "-----------------------------------------"
    echo ""
}

# 1. 测试新增的系统接口
echo -e "${YELLOW}=== 第一部分: 测试新增的系统接口 ===${NC}"
echo ""

test_endpoint "根路径欢迎页面" "GET" "/" 200

test_endpoint "健康检查接口" "GET" "/health" 200

test_endpoint "API信息接口" "GET" "/info" 200

# 2. 测试错误处理改进
echo -e "${YELLOW}=== 第二部分: 测试错误处理改进 ===${NC}"
echo ""

test_endpoint "用GET访问登录接口（应返回405）" "GET" "/auth/login" 405

test_endpoint "用GET访问创建购置物品接口（应返回405）" "GET" "/purchase-items" 200

test_endpoint "用GET访问标记购买接口（应返回405）" "GET" "/purchase-items/mark-purchase" 405

test_endpoint "用GET访问添加评论接口（应返回405）" "GET" "/comments" 405

# 3. 测试正常接口（确保没有破坏原有功能）
echo -e "${YELLOW}=== 第三部分: 测试正常接口 ===${NC}"
echo ""

test_endpoint "正确的登录接口（POST）" "POST" "/auth/login" 200 '{"pinCode":"1234"}'

test_endpoint "获取所有购置物品（GET）" "GET" "/purchase-items" 200

test_endpoint "获取所有待办事项（GET）" "GET" "/todo-items" 200

test_endpoint "根据状态获取购置物品（GET）" "GET" "/purchase-items/status/0" 200

test_endpoint "根据状态获取待办事项（GET）" "GET" "/todo-items/status/0" 200

# 4. 测试参数校验
echo -e "${YELLOW}=== 第四部分: 测试参数校验 ===${NC}"
echo ""

test_endpoint "登录时缺少PIN码（应返回400）" "POST" "/auth/login" 400 '{}'

test_endpoint "创建购置物品时缺少必填参数（应返回400）" "POST" "/purchase-items" 400 '{}'

# 总结
echo ""
echo "=========================================="
echo "  测试完成"
echo "=========================================="
echo ""
echo -e "${YELLOW}📝 说明:${NC}"
echo "  - ✅ 绿色表示测试通过"
echo "  - ❌ 红色表示测试失败"
echo "  - 如果所有测试都通过，说明改进已生效"
echo ""
echo -e "${YELLOW}🔍 如何查看详细日志:${NC}"
echo "  tail -f nohup.out"
echo ""
echo -e "${YELLOW}📚 相关文档:${NC}"
echo "  - API_IMPROVEMENTS.md - 改进说明"
echo "  - API_TROUBLESHOOTING.md - 故障排查指南"
echo "  - openapi.yaml - OpenAPI 文档"
echo ""

