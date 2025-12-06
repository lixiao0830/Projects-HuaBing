package com.hypaintbrush.app;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.os.Build;
import android.webkit.WebView;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import com.allesplayer.library.http.EasyConfig;
import com.allesplayer.library.http.config.IRequestInterceptor;
import com.allesplayer.library.http.model.HttpHeaders;
import com.allesplayer.library.http.model.HttpParams;
import com.allesplayer.library.http.request.HttpRequest;
import com.allesplayer.library.language.MultiLanguages;
import com.allesplayer.library.titlebar.TitleBar;
import com.allesplayer.library.toast.ToastLogInterceptor;
import com.allesplayer.library.toast.Toaster;
import com.anythink.core.api.ATSDK;
import com.hypaintbrush.app.aop.Log;
import com.hypaintbrush.app.base.AppConfig;
import com.hypaintbrush.app.base.Constant;
import com.hypaintbrush.app.helper.ActivityManager;
import com.hypaintbrush.app.helper.AssistUtils;
import com.hypaintbrush.app.helper.CoilHelper;
import com.hypaintbrush.app.helper.DebugLoggerTree;
import com.hypaintbrush.app.helper.Logger;
import com.hypaintbrush.app.helper.MMKVUtils;
import com.hypaintbrush.app.helper.ObjectBoxHelper;
import com.hypaintbrush.app.helper.RequestHandler;
import com.hypaintbrush.app.helper.RequestServer;
import com.hypaintbrush.app.view.SmartBallPulseFooter;
import com.hypaintbrush.app.view.TitleBarStyle;
import com.hypaintbrush.app.view.ToastStyle;
import com.scwang.smart.refresh.header.MaterialHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;


public class MApplication extends Application implements LifecycleOwner {

    private final LifecycleRegistry mLifecycle = new LifecycleRegistry(this);
    private static MApplication mInstance;
    public static MApplication getInstance() {
        return mInstance;
    }

    @Override
    protected void attachBaseContext(Context base) {
        MMKVUtils.get().init(base);// MMKV 初始化
        int langType = MMKVUtils.get().getInt(Constant.CurrentLanguage, Constant.LanguageEnglish);
        Locale locale = AssistUtils.getInstance().getTargetLocale(langType);
        Context context = MultiLanguages.attachLanguages(base, locale);
        super.attachBaseContext(MultiLanguages.attach(context));
    }

    @Log("Startup time")
    @Override
    public void onCreate() {
        super.onCreate();
        MultiLanguages.init(this);
        mInstance=this;
        CoilHelper.Companion.init(this); // 只初始化一次
        //Android 9及以上必须设置
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
            String processName = getProcessName();
            if (!getPackageName().equals(processName)) {
                WebView.setDataDirectorySuffix(processName);
            }
        }
        initSdk(this);
        ATSDK.init(getApplicationContext(), "a692d469fb1ef6", "addaf9b36b4b77ab84cba9266860d25d5");//初始化SDK
        ATSDK.start();
    }

    public static void initSdk(Application application) {
        // 设置标题栏初始化器
        TitleBar.setDefaultStyle(new TitleBarStyle());
        // 设置全局的 Header 构建器
        SmartRefreshLayout.setDefaultRefreshHeaderCreator((cx, layout) ->
                new MaterialHeader(application).setColorSchemeColors(ContextCompat.getColor(application, com.allesplayer.library.R.color.C5A8DDF)));
        // 设置全局的 Footer 构建器
        SmartRefreshLayout.setDefaultRefreshFooterCreator((cx, layout) -> new SmartBallPulseFooter(application));
        // 设置全局初始化器
        SmartRefreshLayout.setDefaultRefreshInitializer((cx, layout) -> {
            // 刷新头部是否跟随内容偏移
            layout.setEnableHeaderTranslationContent(true)
                    // 刷新尾部是否跟随内容偏移
                    .setEnableFooterTranslationContent(true)
                    // 加载更多是否跟随内容偏移
                    .setEnableFooterFollowWhenNoMoreData(true)
                    // 内容不满一页时是否可以上拉加载更多
                    .setEnableLoadMoreWhenContentNotFull(false)
                    // 仿苹果越界效果开关
                    .setEnableOverScrollDrag(false);
        });
        //初始化数据库
        ObjectBoxHelper.getInstance().init(application);
        // 初始化吐司
        Toaster.init(application, new ToastStyle());
        // 设置调试模式
        Toaster.setDebugMode(AppConfig.isDebug());
        // 设置 Toast 拦截器
        Toaster.setInterceptor(new ToastLogInterceptor());
        //栈管理初始化
        ActivityManager.getInstance().init(application);
        // 网络请求框架初始化
        OkHttpClient okHttpClient = new OkHttpClient.Builder()
                .readTimeout(120, TimeUnit.SECONDS)
                .callTimeout(1200, TimeUnit.SECONDS)
//                .dns(dns)
                .build();
        EasyConfig.with(okHttpClient)
                // 是否打印日志
                .setLogEnabled(AppConfig.isLogEnable())
                // 设置服务器配置
                .setServer(new RequestServer())
                // 设置请求处理策略
                .setHandler(new RequestHandler(application))
                // 设置请求重试次数
                .setRetryCount(1)
                .setInterceptor(new IRequestInterceptor() {
                    @Override
                    public void interceptArguments(@NonNull HttpRequest<?> httpRequest, @NonNull HttpParams params, @NonNull HttpHeaders headers) {
                        // 添加全局请求头
                        //headers.put("token", "66666666666");
                        // 添加全局请求参数
                        // params.put("6666666", "6666666");
                    }

                    @NonNull
                    @Override
                    public Request interceptRequest(@NonNull HttpRequest<?> httpRequest, @NonNull Request request) {
                        return IRequestInterceptor.super.interceptRequest(httpRequest, request);
                    }

                    @NonNull
                    @Override
                    public Response interceptResponse(HttpRequest<?> httpRequest, Response response) {
                        return IRequestInterceptor.super.interceptResponse(httpRequest, response);
                    }
                })
                .into();
        // 初始化日志打印
        if (AppConfig.isLogEnable()) {
            Logger.plant(new DebugLoggerTree());
        }

        // 注册网络状态变化监听
        ConnectivityManager connectivityManager = ContextCompat.getSystemService(application, ConnectivityManager.class);
        if (connectivityManager != null) {
            connectivityManager.registerDefaultNetworkCallback(new ConnectivityManager.NetworkCallback() {
                @Override
                public void onLost(@NonNull Network network) {
                    Activity topActivity = ActivityManager.getInstance().getTopActivity();
                    if (!(topActivity instanceof LifecycleOwner)) {
                        return;
                    }
                    LifecycleOwner lifecycleOwner = ((LifecycleOwner) topActivity);
                    if (lifecycleOwner.getLifecycle().getCurrentState() != Lifecycle.State.RESUMED) {
                        return;
                    }
                    Toaster.show(R.string.not_network_hint);
                }
            });
        }
    }



    @NonNull
    @Override
    public Lifecycle getLifecycle() {
        return mLifecycle;
    }
}
