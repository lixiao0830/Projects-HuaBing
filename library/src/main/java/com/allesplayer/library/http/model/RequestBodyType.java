package com.allesplayer.library.http.model;

import com.allesplayer.library.http.config.IRequestBodyStrategy;
import com.allesplayer.library.http.config.impl.RequestFormBodyStrategy;
import com.allesplayer.library.http.config.impl.RequestJsonBodyStrategy;

/**
 *   参数提交方式
 */
public class RequestBodyType {

    /**
     * 表单提交
     */
    public static final IRequestBodyStrategy FORM = new RequestFormBodyStrategy();

    /**
     * JSON 提交
     */
    public static final IRequestBodyStrategy JSON = new RequestJsonBodyStrategy();
}