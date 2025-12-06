package com.allesplayer.library.http.config;

import androidx.annotation.NonNull;

/**
 *    请求主机配置
 */
public interface IRequestHost {

    /**
     * 主机地址
     */
    @NonNull
    String getHost();
}