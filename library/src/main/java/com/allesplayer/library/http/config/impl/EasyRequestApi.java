package com.allesplayer.library.http.config.impl;

import androidx.annotation.NonNull;

import com.allesplayer.library.http.annotation.HttpIgnore;
import com.allesplayer.library.http.config.IRequestApi;

/**
 *   请求接口简单配置类
 */
public class EasyRequestApi implements IRequestApi {

    /** 接口地址 */
    @HttpIgnore
    private final String mApi;

    public EasyRequestApi(String api) {
        mApi = api;
    }

    @NonNull
    @Override
    public String getApi() {
        return mApi;
    }

    @NonNull
    @Override
    public String toString() {
        return mApi;
    }
}