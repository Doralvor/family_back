#!/bin/bash

# API 测试脚本
# 域名: yaorich.xyz

BASE_URL="http://yaorich.xyz/family"

echo "========================================="
echo "开始测试 API 接口"
echo "基础地址: $BASE_URL"
echo "========================================="
echo ""

# 颜色定义
GREEN='\033[0;32m'
RED='\033[0;31m'
YELLOW='\033[1;33m'
NC='\033[0m' # No Color

# 测试函数
test_api() {
    local name=$1
    local method=$2
    local endpoint=$3
    local data=$4
    
    echo -e "${YELLOW}测试: $name${NC}"
    echo "请求: $method $BASE_URL$endpoint"
    
    if [ -z "$data" ]; then
        response=$(curl -s -w "\n%{http_code}" -X $method "$BASE_URL$endpoint")
    else
        echo "数据: $data"
        response=$(curl -s -w "\n%{http_code}" -X $method "$BASE_URL$endpoint" \
            -H "Content-Type: application/json" \
            -d "$data")
    fi
    
    http_code=$(echo "$response" | tail -n1)
    body=$(echo "$response" | sed '$d')
    
    if [ "$http_code" -eq 200 ]; then
        echo -e "${GREEN}✅ 成功 (HTTP $http_code)${NC}"
        echo "响应: $body" | jq '.' 2>/dev/null || echo "$body"
    else
        echo -e "${RED}❌ 失败 (HTTP $http_code)${NC}"
        echo "响应: $body"
    fi
    echo ""
    echo "-----------------------------------------"
    echo ""
}

# 1. 测试登录
test_api "PIN码登录" "POST" "/auth/login" '{"pinCode":"1234"}'

# 2. 获取所有购置物品
test_api "获取所有购置物品" "GET" "/purchase-items"

# 3. 获取未购买的物品
test_api "获取未购买的物品" "GET" "/purchase-items/status/0"

# 4. 获取所有待办事项
test_api "获取所有待办事项" "GET" "/todo-items"

# 5. 获取待办状态的事项
test_api "获取待办状态的事项" "GET" "/todo-items/status/0"

# 6. 创建购置物品（可选，会实际创建数据）
# test_api "创建购置物品" "POST" "/purchase-items" '{
#   "itemName": "测试物品",
#   "purchaseReason": "API测试",
#   "isContinuous": false,
#   "priority": 5,
#   "creatorId": 1
# }'

# 7. 创建待办事项（可选，会实际创建数据）
# test_api "创建待办事项" "POST" "/todo-items" '{
#   "title": "测试待办",
#   "description": "API测试",
#   "priority": 5,
#   "creatorId": 1,
#   "assigneeId": 1
# }'

echo "========================================="
echo "测试完成"
echo "========================================="
echo ""
echo "💡 提示："
echo "1. 访问 Swagger 文档: http://yaorich.xyz/family/swagger-ui.html"
echo "2. 查看 API 文档: http://yaorich.xyz/family/v3/api-docs"
echo "3. 如需创建数据，请取消注释脚本中的创建测试"
echo ""

