package com.allesplayer.library.http.config;

import androidx.annotation.NonNull;

import com.allesplayer.library.http.model.CacheMode;
import com.allesplayer.library.http.model.RequestBodyType;

/**
 *   请求服务配置
 */
public interface IRequestServer extends
        IRequestHost, IRequestClient,
        IRequestType, IRequestCache {

    @NonNull
    @Override
    default IRequestBodyStrategy getBodyType() {
        // 默认以表单的方式提交
        return RequestBodyType.FORM;
    }

    @NonNull
    @Override
    default CacheMode getCacheMode() {
        // 默认的缓存方式
        return CacheMode.DEFAULT;
    }

    @Override
    default long getCacheTime() {
        return Long.MAX_VALUE;
    }
}