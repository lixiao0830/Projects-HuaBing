package com.allesplayer.library.http.config;

import androidx.annotation.NonNull;

import com.allesplayer.library.http.EasyConfig;

import okhttp3.OkHttpClient;

/**
 *     OkHttpClient 配置
 */
public interface IRequestClient {

    /**
     * 获取 OkHttpClient
     */
    @NonNull
    default OkHttpClient getOkHttpClient() {
        return EasyConfig.getInstance().getClient();
    }
}