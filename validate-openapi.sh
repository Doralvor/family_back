#!/bin/bash

# OpenAPI 文档验证脚本
# 用于验证 openapi.yaml 文件是否符合 OpenAPI 3.0 规范

echo "=========================================="
echo "OpenAPI 文档验证工具"
echo "=========================================="
echo ""

# 检查文件是否存在
if [ ! -f "openapi.yaml" ]; then
    echo "❌ 错误: openapi.yaml 文件不存在"
    exit 1
fi

echo "✅ 找到 openapi.yaml 文件"
echo ""

# 方法1: 使用在线验证器（需要curl）
echo "方法1: 使用在线验证器"
echo "-------------------------------------------"
if command -v curl &> /dev/null; then
    echo "正在上传到 Swagger Validator..."
    response=$(curl -s -X POST "https://validator.swagger.io/validator/debug" \
        -H "Content-Type: application/yaml" \
        --data-binary @openapi.yaml)
    
    if [ -z "$response" ] || [ "$response" == "{}" ]; then
        echo "✅ 文档验证通过！"
    else
        echo "⚠️  验证结果:"
        echo "$response"
    fi
else
    echo "⚠️  curl 未安装，跳过在线验证"
fi

echo ""

# 方法2: 使用 swagger-cli（需要 npm 安装）
echo "方法2: 使用 swagger-cli"
echo "-------------------------------------------"
if command -v swagger-cli &> /dev/null; then
    echo "正在验证文档..."
    if swagger-cli validate openapi.yaml; then
        echo "✅ swagger-cli 验证通过！"
    else
        echo "❌ swagger-cli 验证失败"
        exit 1
    fi
else
    echo "⚠️  swagger-cli 未安装"
    echo "   安装方法: npm install -g @apidevtools/swagger-cli"
fi

echo ""

# 方法3: 使用 openapi-generator-cli（需要 Java）
echo "方法3: 使用 openapi-generator-cli"
echo "-------------------------------------------"
if command -v openapi-generator-cli &> /dev/null; then
    echo "正在验证文档..."
    if openapi-generator-cli validate -i openapi.yaml; then
        echo "✅ openapi-generator-cli 验证通过！"
    else
        echo "❌ openapi-generator-cli 验证失败"
        exit 1
    fi
else
    echo "⚠️  openapi-generator-cli 未安装"
    echo "   安装方法: npm install -g @openapitools/openapi-generator-cli"
fi

echo ""
echo "=========================================="
echo "验证完成"
echo "=========================================="
echo ""
echo "📝 提示:"
echo "  - 可以访问 https://editor.swagger.io/ 在线查看和测试"
echo "  - 可以使用 Postman 或 Insomnia 导入此文档"
echo "  - 详细使用说明请查看 OPENAPI_README.md"
echo ""

