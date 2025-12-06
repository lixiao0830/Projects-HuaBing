package com.allesplayer.library.http.config.impl;

import androidx.annotation.NonNull;

import com.allesplayer.library.http.annotation.HttpIgnore;
import com.allesplayer.library.http.config.IRequestServer;

/**
 *   服务器简单配置
 */
public final class EasyRequestServer implements IRequestServer {

    /** 主机地址 */
    @HttpIgnore
    private final String mHost;

    public EasyRequestServer(String host) {
        mHost = host;
    }

    @NonNull
    @Override
    public String getHost() {
        return mHost;
    }

    @NonNull
    @Override
    public String toString() {
        return mHost;
    }
}