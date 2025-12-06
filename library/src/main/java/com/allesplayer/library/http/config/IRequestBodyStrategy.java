package com.allesplayer.library.http.config;

import com.allesplayer.library.http.model.HttpParams;
import com.allesplayer.library.http.request.HttpRequest;

import okhttp3.RequestBody;

/**
 *   请求 Body 策略接口
 */
public interface IRequestBodyStrategy {

    /**
     * 添加参数
     */
    void addParams(HttpParams params, String key, Object value);

    /**
     * 创建 RequestBody
     */
    RequestBody createRequestBody(HttpRequest<?> httpRequest, HttpParams params);
}