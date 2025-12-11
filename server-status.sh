#!/bin/bash

# 家庭管理系统状态查看脚本（服务器端使用）
# 使用方法: ./server-status.sh

APP_NAME="son-0.0.1-SNAPSHOT.jar"
PID_FILE="app.pid"
APP_LOG="app.log"

echo "========================================="
echo "家庭管理系统运行状态"
echo "========================================="

# 检查 PID 文件
if [ -f "$PID_FILE" ]; then
    PID=$(cat $PID_FILE)
    echo "PID 文件: $PID_FILE (PID: $PID)"
    
    # 检查进程是否运行
    if ps -p $PID > /dev/null 2>&1; then
        echo "状态: ✅ 运行中"
        echo ""
        echo "进程信息:"
        ps -fp $PID
        echo ""
        echo "端口监听:"
        netstat -tunlp 2>/dev/null | grep $PID || ss -tunlp 2>/dev/null | grep $PID
        echo ""
        echo "内存使用:"
        ps -o pid,vsz,rss,pmem,comm -p $PID
    else
        echo "状态: ❌ 未运行 (PID 文件存在但进程不存在)"
        echo "建议: 执行 ./server-start.sh 启动应用"
    fi
else
    echo "PID 文件: 不存在"
    
    # 尝试通过进程名查找
    PID=$(ps -ef | grep $APP_NAME | grep -v grep | awk '{print $2}')
    
    if [ -n "$PID" ]; then
        echo "状态: ⚠️  运行中但无 PID 文件 (PID: $PID)"
        echo ""
        echo "进程信息:"
        ps -fp $PID
    else
        echo "状态: ❌ 未运行"
        echo "建议: 执行 ./server-start.sh 启动应用"
    fi
fi

echo ""
echo "========================================="
echo "最近日志 (最后 20 行):"
echo "========================================="

if [ -f "$APP_LOG" ]; then
    tail -n 20 $APP_LOG
    echo ""
    echo "查看完整日志: tail -f $APP_LOG"
else
    echo "日志文件不存在: $APP_LOG"
fi

echo "========================================="

