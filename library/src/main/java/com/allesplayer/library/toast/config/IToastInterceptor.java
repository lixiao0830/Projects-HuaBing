package com.allesplayer.library.toast.config;

import com.allesplayer.library.toast.ToastParams;

/**
 *  Toast 拦截器接口
 */
public interface IToastInterceptor {

    /**
     * 根据显示的文本决定是否拦截该 Toast
     */
    boolean intercept(ToastParams params);
}