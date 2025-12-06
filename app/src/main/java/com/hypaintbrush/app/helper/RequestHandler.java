package com.hypaintbrush.app.helper;

import android.app.Application;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;

import androidx.annotation.NonNull;

import com.allesplayer.library.http.EasyLog;
import com.allesplayer.library.http.config.IRequestHandler;
import com.allesplayer.library.http.exception.CancelException;
import com.allesplayer.library.http.exception.HttpException;
import com.allesplayer.library.http.exception.NetworkException;
import com.allesplayer.library.http.exception.ServerException;
import com.allesplayer.library.http.exception.TimeoutException;
import com.allesplayer.library.http.request.HttpRequest;
import com.hypaintbrush.app.R;

import java.io.IOException;
import java.lang.reflect.Type;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;

import okhttp3.Response;
import okhttp3.ResponseBody;

/**
 *   请求处理类
 */
public final class RequestHandler implements IRequestHandler {

    private final Application mApplication;

    public RequestHandler(Application application) {
        mApplication = application;
    }

    @Override
    public Object requestSuccess(@NonNull HttpRequest<?> httpRequest, @NonNull Response response, @NonNull Type type) throws Throwable {
        ResponseBody body = response.body();
        if (body == null) {
            return null;
        }

        String resultStr;
        try {
            resultStr = body.string();
            // 打印这个 Json 或者文本
            EasyLog.printJson(httpRequest,resultStr);
        } catch (IOException e) {
            // 返回结果读取异常
            return new HttpException(e.getMessage(), e);
            //throw new DataException(mApplication.getString(R.string.http_data_explain_error), e);
        }
        return resultStr;
    }

    @Override
    public Throwable requestFail(@NonNull HttpRequest<?> httpRequest, @NonNull Throwable e) {
        // 判断这个异常是不是自己抛的
//        if (e instanceof HttpException) {
//            return new HttpException(mApplication.getString(R.string.http_server_error),e);
//        }

        if (e instanceof SocketTimeoutException) {
            return new TimeoutException(mApplication.getString(R.string.http_server_out_time), e);
        }

        if (e instanceof UnknownHostException) {
            NetworkInfo info = ((ConnectivityManager) mApplication.getSystemService(Context.CONNECTIVITY_SERVICE)).getActiveNetworkInfo();
            // 判断网络是否连接
            if (info == null || !info.isConnected()) {
                // 没有连接就是网络异常
                return new NetworkException(mApplication.getString(R.string.http_network_error), e);
            }

            // 有连接就是服务器的问题
            return new ServerException(mApplication.getString(R.string.http_server_error), e);
        }

        if (e instanceof IOException) {
            //e = new CancelException(context.getString(R.string.http_request_cancel), e);
            return new CancelException("", e);
        }

        return new HttpException(e.getMessage(), e);
    }


}