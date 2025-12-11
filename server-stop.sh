#!/bin/bash

# 家庭管理系统停止脚本（服务器端使用）
# 使用方法: ./server-stop.sh

APP_NAME="son-0.0.1-SNAPSHOT.jar"
PID_FILE="app.pid"

echo "========================================="
echo "停止家庭管理系统..."
echo "========================================="

# 检查 PID 文件是否存在
if [ ! -f "$PID_FILE" ]; then
    echo "⚠️  未找到 PID 文件，尝试通过进程名查找..."
    PID=$(ps -ef | grep $APP_NAME | grep -v grep | awk '{print $2}')
    
    if [ -z "$PID" ]; then
        echo "❌ 应用未运行"
        exit 0
    fi
else
    PID=$(cat $PID_FILE)
fi

# 检查进程是否存在
if ! ps -p $PID > /dev/null 2>&1; then
    echo "⚠️  进程不存在 (PID: $PID)"
    rm -f $PID_FILE
    echo "✅ 清理完成"
    exit 0
fi

# 停止进程
echo "正在停止应用 (PID: $PID)..."
kill -15 $PID

# 等待进程结束
for i in {1..10}; do
    if ! ps -p $PID > /dev/null 2>&1; then
        echo "✅ 应用已停止"
        rm -f $PID_FILE
        echo "========================================="
        exit 0
    fi
    echo "等待进程结束... ($i/10)"
    sleep 1
done

# 如果进程还在运行，强制杀死
if ps -p $PID > /dev/null 2>&1; then
    echo "⚠️  进程未响应，强制停止..."
    kill -9 $PID
    sleep 1
    
    if ! ps -p $PID > /dev/null 2>&1; then
        echo "✅ 应用已强制停止"
        rm -f $PID_FILE
    else
        echo "❌ 无法停止应用，请手动处理"
        exit 1
    fi
fi

echo "========================================="

