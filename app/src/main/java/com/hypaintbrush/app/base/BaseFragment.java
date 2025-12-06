package com.hypaintbrush.app.base;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.IdRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.viewbinding.ViewBinding;

import com.allesplayer.library.action.ActivityAction;
import com.allesplayer.library.action.BundleAction;
import com.allesplayer.library.action.ClickAction;
import com.allesplayer.library.action.HandlerAction;
import com.allesplayer.library.action.KeyboardAction;
import com.allesplayer.library.action.ResourcesAction;
import com.allesplayer.library.action.TitleBarAction;
import com.allesplayer.library.action.ToastAction;
import com.allesplayer.library.titlebar.TitleBar;
import com.hypaintbrush.app.entity.EventMessage;
import com.hypaintbrush.app.helper.EventBusUtils;
import com.hypaintbrush.app.helper.Logger;
import com.gyf.immersionbar.ImmersionBar;

import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

import java.util.List;


public abstract class BaseFragment<A extends BaseActivity<ViewBinding>, VB extends ViewBinding> extends Fragment implements ActivityAction, ResourcesAction, HandlerAction, ClickAction, BundleAction, KeyboardAction ,ToastAction, TitleBarAction  {

    //Activity 对象
    private A mActivity;
    //根布局
    public View mRootView;

    //当前是否加载过
    public boolean mLoading;

    protected VB viewBinding;
    //标题栏对象
    private TitleBar mTitleBar;

    //状态栏沉浸
    private ImmersionBar mImmersionBar;

    protected abstract VB getViewBinding(LayoutInflater inflater, ViewGroup container);
    @SuppressWarnings("unchecked")
    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        // 获得全局的 Activity
        mActivity = (A) requireActivity();
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        viewBinding = getViewBinding(inflater, container);
        mRootView = viewBinding.getRoot();
        mLoading = false;
        return mRootView;
    }


    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        if (!EventBusUtils.isRegist(this)) {
            EventBusUtils.register(this);
        }
        // 设置标题栏点击监听
        if (getTitleBar() != null) {
            getTitleBar().setOnTitleBarListener(this);
        }
        if (isStatusBarEnabled()) {
            // 初始化沉浸式状态栏
            getStatusBarConfig().init();

            if (getTitleBar() != null) {
                // 设置标题栏沉浸
                ImmersionBar.setTitleBar(getAttachActivity(), getTitleBar());
            }
        }
    }


    @Override
    public void onResume() {
        super.onResume();
        if (isStatusBarEnabled()) {
            // 重新初始化状态栏
            getStatusBarConfig().init();
        }
        if (!mLoading) {
            mLoading = true;
            initData();
            onFragmentResume(true);
            return;
        }

        if (mActivity != null && mActivity.getLifecycle().getCurrentState() == Lifecycle.State.STARTED) {
            onActivityResume();
        } else {
            onFragmentResume(false);
        }
    }

    //Fragment 可见回调 first 是否首次调用
    protected void onFragmentResume(boolean first) {}

    //Activity 可见回调
    protected void onActivityResume() {}

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        if (EventBusUtils.isRegist(this)) {
            EventBusUtils.unregister(this);
        }
        mRootView = null;
        viewBinding = null;
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        mLoading = false;
        mTitleBar = null;
        removeCallbacks();
    }

    @Override
    public void onDetach() {
        super.onDetach();
        mActivity = null;
    }

    //这个 Fragment 是否已经加载过了
    public boolean isLoading() {
        return mLoading;
    }

    @NonNull
    @Override
    public View getView() {
        return mRootView;
    }

    //获取绑定的 Activity，防止出现 getActivity 为空
    public A getAttachActivity() {
        return mActivity;
    }

    //获取 Application 对象
    public Application getApplication() {
        return mActivity != null ? mActivity.getApplication() : null;
    }


    //初始化数据
    protected abstract void initData();

    //根据资源 id 获取一个 View 对象
    @Override
    public <V extends View> V findViewById(@IdRes int id) {
        return mRootView.findViewById(id);
    }

    @Override
    public Bundle getBundle() {
        return getArguments();
    }

    //startActivityForResult 方法优化
    public void startActivityForResult(Class<? extends Activity> clazz, BaseActivity.OnActivityCallback callback) {
        getAttachActivity().startActivityForResult(clazz, callback);
    }

    public void startActivityForResult(Intent intent, BaseActivity.OnActivityCallback callback) {
        getAttachActivity().startActivityForResult(intent, null, callback);
    }

    public void startActivityForResult(Intent intent, Bundle options, BaseActivity.OnActivityCallback callback) {
        getAttachActivity().startActivityForResult(intent, options, callback);
    }

    //销毁当前 Fragment 所在的 Activity
    public void finish() {
        if (mActivity == null || mActivity.isFinishing() || mActivity.isDestroyed()) {
            return;
        }
        mActivity.finish();
    }

    //Fragment 按键事件派发
    public boolean dispatchKeyEvent(KeyEvent event) {
        List<Fragment> fragments = getChildFragmentManager().getFragments();
        for (Fragment fragment : fragments) {
            // 这个子 Fragment 必须是 BaseFragment 的子类，并且处于可见状态
            if (!(fragment instanceof BaseFragment) ||
                    fragment.getLifecycle().getCurrentState() != Lifecycle.State.RESUMED) {
                continue;
            }
            // 将按键事件派发给子 Fragment 进行处理
            if (((BaseFragment<?,?>) fragment).dispatchKeyEvent(event)) {
                // 如果子 Fragment 拦截了这个事件，那么就不交给父 Fragment 处理
                return true;
            }
        }
        switch (event.getAction()) {
            case KeyEvent.ACTION_DOWN:
                return onKeyDown(event.getKeyCode(), event);
            case KeyEvent.ACTION_UP:
                return onKeyUp(event.getKeyCode(), event);
            default:
                return false;
        }
    }

    //按键按下事件回调
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        // 默认不拦截按键事件
        return false;
    }

    //按键抬起事件回调
    public boolean onKeyUp(int keyCode, KeyEvent event) {
        // 默认不拦截按键事件
        return false;
    }


    //是否在 Fragment 使用沉浸式
    public boolean isStatusBarEnabled() {
        return false;
    }

    //获取状态栏沉浸的配置对象
    @NonNull
    protected ImmersionBar getStatusBarConfig() {
        if (mImmersionBar == null) {
            mImmersionBar = createStatusBarConfig();
        }
        return mImmersionBar;
    }

    //初始化沉浸式
    @NonNull
    protected ImmersionBar createStatusBarConfig() {
        return ImmersionBar.with(getAttachActivity())
                // 默认状态栏字体颜色为黑色
                .statusBarDarkFont(isStatusBarDarkFont())
                // 指定导航栏背景颜色
                .navigationBarColor(com.allesplayer.library.R.color.black)
                // 状态栏字体和导航栏内容自动变色，必须指定状态栏颜色和导航栏颜色才可以自动变色
                .autoDarkModeEnable(true, 0.2f);
    }

    //获取状态栏字体颜色
    protected boolean isStatusBarDarkFont() {
        // 返回真表示黑色字体
        return getAttachActivity().isStatusBarDarkFont();
    }

    @Override
    @Nullable
    public TitleBar getTitleBar() {
        if (mTitleBar == null || !isLoading()) {
            mTitleBar = obtainTitleBar((ViewGroup) getView());
        }
        return mTitleBar;
    }


    //当前加载对话框是否在显示中
    public boolean isShowDialog() {
        A activity = getAttachActivity();
        if (activity == null) {
            return false;
        }
        return activity.isShowDialog();
    }

    //显示加载对话框
    public void showDialog() {
        A activity = getAttachActivity();
        if (activity == null) {
            return;
        }
        activity.showDialog();
    }


    //隐藏加载对话框
    public void hideDialog() {
        A activity = getAttachActivity();
        if (activity == null) {
            return;
        }
        activity.hideDialog();
    }


    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onMainThread(EventMessage event) {
        Logger.d("MainThread: " + Thread.currentThread().getName());
    }


}
