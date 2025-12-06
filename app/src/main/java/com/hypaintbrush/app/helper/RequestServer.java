package com.hypaintbrush.app.helper;


import com.allesplayer.library.http.config.IRequestBodyStrategy;
import com.allesplayer.library.http.config.IRequestServer;
import com.allesplayer.library.http.model.RequestBodyType;
import com.hypaintbrush.app.base.AppConfig;

/**
 *   服务器配置
 */
public class RequestServer implements IRequestServer {

    @Override
    public String getHost() {
        return AppConfig.getHostUrl();
    }


    @Override
    public IRequestBodyStrategy getBodyType() {
        // 默认以表单的方式提交
        return RequestBodyType.FORM;
    }
}