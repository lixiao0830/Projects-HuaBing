package com.allesplayer.library.http.config.impl;

import com.allesplayer.library.http.EasyUtils;
import com.allesplayer.library.http.body.JsonRequestBody;
import com.allesplayer.library.http.config.IRequestBodyStrategy;
import com.allesplayer.library.http.model.HttpParams;
import com.allesplayer.library.http.request.HttpRequest;

import okhttp3.RequestBody;

/**
 *    RequestBody Json 策略实现接口
 */
public class RequestJsonBodyStrategy implements IRequestBodyStrategy {

    @Override
    public void addParams(HttpParams params, String key, Object value) {
        // Json 提交
        params.put(key, EasyUtils.convertObject(value));
    }

    @Override
    public RequestBody createRequestBody(HttpRequest<?> httpRequest, HttpParams params) {
        return new JsonRequestBody(params.getMap());
    }
}