package com.hypaintbrush.app.base;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.SparseArray;
import android.view.ViewGroup;
import android.view.Window;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import androidx.fragment.app.FragmentActivity;
import androidx.viewbinding.ViewBinding;

import com.allesplayer.library.BaseDialog;
import com.allesplayer.library.action.ActivityAction;
import com.allesplayer.library.action.BundleAction;
import com.allesplayer.library.action.ClickAction;
import com.allesplayer.library.action.HandlerAction;
import com.allesplayer.library.action.KeyboardAction;
import com.allesplayer.library.action.TitleBarAction;
import com.allesplayer.library.action.ToastAction;
import com.allesplayer.library.language.MultiLanguages;
import com.allesplayer.library.titlebar.TitleBar;
import com.hypaintbrush.app.R;
import com.hypaintbrush.app.entity.EventMessage;
import com.hypaintbrush.app.helper.AssistUtils;
import com.hypaintbrush.app.helper.EventBusUtils;
import com.hypaintbrush.app.helper.Logger;
import com.hypaintbrush.app.helper.MMKVUtils;
import com.hypaintbrush.app.ui.dialog.WaitDialog;
import com.gyf.immersionbar.ImmersionBar;

import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

import java.util.Locale;
import java.util.Random;

public abstract class BaseActivity<VB extends ViewBinding> extends FragmentActivity implements ActivityAction, ClickAction,HandlerAction, BundleAction, KeyboardAction, ToastAction, TitleBarAction {

    protected VB viewBinding;

    // 子类需要实现，用于初始化ViewBinding
    protected abstract VB getViewBinding();

    //标题栏对象
    private TitleBar mTitleBar;

    //状态栏沉浸
    private ImmersionBar mImmersionBar;

    //加载对话框
    private BaseDialog mDialog;

    //对话框数量
    private int mDialogCount;

    //当前加载对话框是否在显示中
    public boolean isShowDialog() {
        return mDialog != null && mDialog.isShowing();
    }

    //是否使用沉浸式状态栏
    protected boolean isStatusBarEnabled() {
        return true;
    }

    //状态栏字体深色模式
    protected boolean isStatusBarDarkFont() {
        return false;
    }

    //错误结果码
    public static final int RESULT_ERROR = -2;

    //Activity 回调集合
    private SparseArray<OnActivityCallback> mActivityCallbacks;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        int theme = MMKVUtils.get().getInt(Constant.CurrentAppearance, Constant.DarkTheme);
        // 注册eventbus
        if (!EventBusUtils.isRegist(this)) {
            EventBusUtils.register(this);
        }
        viewBinding = getViewBinding();
        setContentView(viewBinding.getRoot());
        initData();
        initSoftKeyboard();
        if (getTitleBar() != null) {
            getTitleBar().setOnTitleBarListener(this);
        }
        // 初始化沉浸式状态栏
        if (isStatusBarEnabled()) {
            getStatusBarConfig().init();
            // 设置标题栏沉浸
            if (getTitleBar() != null) {
                ImmersionBar.setTitleBar(this, getTitleBar());
            }
        }
    }


    //初始化数据
    protected abstract void initData();



    //获取状态栏沉浸的配置对象
    @NonNull
    public ImmersionBar getStatusBarConfig() {
        if (mImmersionBar == null) {
            mImmersionBar = createStatusBarConfig();
        }
        return mImmersionBar;
    }

    //初始化沉浸式状态栏
    @NonNull
    protected ImmersionBar createStatusBarConfig() {
        return ImmersionBar.with(this)
                // 默认状态栏字体颜色为黑色
                .statusBarDarkFont(isStatusBarDarkFont())
                // 指定导航栏背景颜色
                .navigationBarColor(com.allesplayer.library.R.color.black)
                // 状态栏字体和导航栏内容自动变色，必须指定状态栏颜色和导航栏颜色才可以自动变色
                .autoDarkModeEnable(true, 0.2f);
    }

    //设置标题栏的标题
    @Override
    public void setTitle(@StringRes int id) {
        setTitle(getString(id));
    }


    //设置标题栏的标题
    @Override
    public void setTitle(CharSequence title) {
        super.setTitle(title);
        if (getTitleBar() != null) {
            getTitleBar().setTitle(title);
        }
    }

    @Override
    @Nullable
    public TitleBar getTitleBar() {
        if (mTitleBar == null) {
            mTitleBar = obtainTitleBar(getContentView());
        }
        return mTitleBar;
    }


    //初始化软键盘
    protected void initSoftKeyboard() {
        // 点击外部隐藏软键盘，提升用户体验
        getContentView().setOnClickListener(v -> {
            // 隐藏软键，避免内存泄漏
            hideKeyboard(getCurrentFocus());
        });
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (EventBusUtils.isRegist(this)) {
            EventBusUtils.unregister(this);
        }
        if (isShowDialog()) {
            hideDialog();
        }
        removeCallbacks();
        mDialog = null;
        viewBinding = null; // 释放binding，防止内存泄漏
    }

    @Override
    public void finish() {
        super.finish();
//        overridePendingTransition(R.anim.left_in_activity, R.anim.left_out_activity);
        overridePendingTransition(R.anim.anim_fade_in, R.anim.anim_fade_out);
        // 隐藏软键，避免内存泄漏
        hideKeyboard(getCurrentFocus());
    }

    //如果当前的 Activity（singleTop 启动模式） 被复用时会回调
    @Override
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        // 设置为当前的 Intent，避免 Activity 被杀死后重启 Intent 还是最原先的那个
        setIntent(intent);
    }

    @Override
    public Bundle getBundle() {
        return getIntent().getExtras();
    }

    //和 setContentView 对应的方法
    public ViewGroup getContentView() {
        return findViewById(Window.ID_ANDROID_CONTENT);
    }

    @Override
    public Context getContext() {
        return this;
    }

    @Override
    protected void attachBaseContext(Context newBase) {
        int langType = MMKVUtils.get().getInt(Constant.CurrentLanguage, Constant.LanguageEnglish);
        Locale locale = AssistUtils.getInstance().getTargetLocale(langType);
        Context context = MultiLanguages.attachLanguages(newBase, locale);
        super.attachBaseContext(MultiLanguages.attach(context));
    }

//    @Override
//    public boolean dispatchKeyEvent(KeyEvent event) {
//        List<Fragment> fragments = getSupportFragmentManager().getFragments();
//        for (Fragment fragment : fragments) {
//            // 这个 Fragment 必须是 BaseFragment 的子类，并且处于可见状态
//            if (!(fragment instanceof BaseFragment) ||
//                    fragment.getLifecycle().getCurrentState() != Lifecycle.State.RESUMED) {
//                continue;
//            }
//            // 将按键事件派发给 Fragment 进行处理
//            if (((BaseFragment<?,?>) fragment).dispatchKeyEvent(event)) {
//                // 如果 Fragment 拦截了这个事件，那么就不交给 Activity 处理
//                return true;
//            }
//        }
//        return super.dispatchKeyEvent(event);
//    }

    @SuppressWarnings("deprecation")
    @Override
    public void startActivityForResult(Intent intent, int requestCode, @Nullable Bundle options) {
        // 隐藏软键，避免内存泄漏
        hideKeyboard(getCurrentFocus());
        // 查看源码得知 startActivity 最终也会调用 startActivityForResult
        super.startActivityForResult(intent, requestCode, options);
//        overridePendingTransition(R.anim.right_in_activity, R.anim.right_out_activity);
        overridePendingTransition(R.anim.anim_fade_in, R.anim.anim_fade_out);
    }

    //startActivityForResult 方法优化
    public void startActivityForResult(Class<? extends Activity> clazz, OnActivityCallback callback) {
        startActivityForResult(new Intent(this, clazz), null, callback);
    }

    public void startActivityForResult(Intent intent, OnActivityCallback callback) {
        startActivityForResult(intent, null, callback);
    }

    public void startActivityForResult(Intent intent, @Nullable Bundle options, OnActivityCallback callback) {
        if (mActivityCallbacks == null) {
            mActivityCallbacks = new SparseArray<>(1);
        }
        // 请求码必须在 2 的 16 次方以内
        int requestCode = new Random().nextInt((int) Math.pow(2, 16));
        mActivityCallbacks.put(requestCode, callback);
        startActivityForResult(intent, requestCode, options);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        OnActivityCallback callback;
        if (mActivityCallbacks != null && (callback = mActivityCallbacks.get(requestCode)) != null) {
            callback.onActivityResult(resultCode, data);
            mActivityCallbacks.remove(requestCode);
            return;
        }
        super.onActivityResult(requestCode, resultCode, data);
    }

    public interface OnActivityCallback {

        //结果回调 resultCode: 结果码 data：数据
        void onActivityResult(int resultCode, @Nullable Intent data);
    }

    public void showDialog(){
        crateWaitDialog(false,false);
    }

    public void showDialog(boolean cancelable){
        crateWaitDialog(cancelable,false);
    }

    public void showDialog(boolean cancelable,boolean isShowEdit){
        crateWaitDialog(cancelable,isShowEdit);
    }

    //显示加载对话框
    public void crateWaitDialog(boolean cancelable,boolean isShowEdit) {
        if (isFinishing() || isDestroyed()) {
            return;
        }
        mDialogCount++;
        postDelayed(() -> {
            if (mDialogCount <= 0 || isFinishing() || isDestroyed()) {
                return;
            }
            if (mDialog == null) {
                mDialog = new WaitDialog.Builder(this,isShowEdit)
                        .setCancelable(cancelable)
                        .create();
            }
            if (!mDialog.isShowing()) {
                try {
                    mDialog.show();
                } catch (Exception e) {
                    // 可能抛出 WindowManager$BadTokenException 等异常，进行捕获
                    Logger.e("WaitDialog", "Error showing dialog", e);
                }
            }
        }, 50);
    }


    //隐藏加载对话框
    public void hideDialog() {
        if (isFinishing() || isDestroyed()) {
            return;
        }
        if (mDialogCount > 0) {
            mDialogCount--;
        }
        if (mDialogCount != 0 || mDialog == null || !mDialog.isShowing()) {
            return;
        }
        postDelayed(() -> mDialog.dismiss(),500);

    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onMainThread(EventMessage event) {
        Logger.d("MainThread: " + Thread.currentThread().getName());
    }

}
