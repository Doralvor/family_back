#!/bin/bash

# 家庭管理系统启动脚本（服务器端使用）
# 使用方法: ./server-start.sh

APP_NAME="son-0.0.1-SNAPSHOT.jar"
APP_LOG="app.log"
PID_FILE="app.pid"

# 检查是否已经在运行
if [ -f "$PID_FILE" ]; then
    PID=$(cat $PID_FILE)
    if ps -p $PID > /dev/null 2>&1; then
        echo "❌ 应用已经在运行中 (PID: $PID)"
        echo "如需重启，请先执行: ./server-stop.sh"
        exit 1
    else
        echo "⚠️  发现残留的 PID 文件，清理中..."
        rm -f $PID_FILE
    fi
fi

# 检查 JAR 文件是否存在
if [ ! -f "$APP_NAME" ]; then
    echo "❌ 找不到 JAR 文件: $APP_NAME"
    echo "请确保已上传 JAR 文件到当前目录"
    exit 1
fi

echo "========================================="
echo "启动家庭管理系统..."
echo "========================================="

# 启动应用
nohup java -Xms512m -Xmx1024m -XX:+UseG1GC \
    -jar $APP_NAME > $APP_LOG 2>&1 &

# 保存 PID
echo $! > $PID_FILE

echo "✅ 应用启动成功！"
echo "PID: $(cat $PID_FILE)"
echo "日志文件: $APP_LOG"
echo ""
echo "查看日志: tail -f $APP_LOG"
echo "停止应用: ./server-stop.sh"
echo "========================================="

# 等待几秒后检查是否启动成功
sleep 3

if ps -p $(cat $PID_FILE) > /dev/null 2>&1; then
    echo "✅ 应用运行正常"
else
    echo "❌ 应用启动失败，请查看日志: tail -f $APP_LOG"
    rm -f $PID_FILE
    exit 1
fi

