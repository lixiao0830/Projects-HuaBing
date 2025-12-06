package com.allesplayer.library.http.config;

import androidx.annotation.NonNull;

/**
 *  请求接口配置
 */
public interface IRequestType {

    /**
     * 获取参数的提交类型
     */
    @NonNull
    IRequestBodyStrategy getBodyType();
}