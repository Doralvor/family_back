package com.example.son.service.push;

import com.example.son.entity.UserDevice;

/**
 * 推送适配器接口
 * 各厂商推送SDK需要实现此接口
 */
public interface PushAdapter {
    
    /**
     * 发送推送消息
     * 
     * @param device 设备信息
     * @param title 推送标题
     * @param content 推送内容
     * @param extraData 额外数据（JSON格式）
     * @return 推送结果
     */
    PushResult sendPush(UserDevice device, String title, String content, String extraData);
    
    /**
     * 获取推送通道名称
     */
    String getChannelName();
    
    /**
     * 推送结果类
     */
    class PushResult {
        private boolean success;
        private String responseCode;
        private String responseMessage;
        private String errorMessage;
        
        public PushResult(boolean success, String responseCode, String responseMessage) {
            this.success = success;
            this.responseCode = responseCode;
            this.responseMessage = responseMessage;
        }
        
        public PushResult(boolean success, String errorMessage) {
            this.success = success;
            this.errorMessage = errorMessage;
        }
        
        public boolean isSuccess() {
            return success;
        }
        
        public String getResponseCode() {
            return responseCode;
        }
        
        public String getResponseMessage() {
            return responseMessage;
        }
        
        public String getErrorMessage() {
            return errorMessage;
        }
    }
}

