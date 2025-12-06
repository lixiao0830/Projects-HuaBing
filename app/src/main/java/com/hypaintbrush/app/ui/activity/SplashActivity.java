package com.hypaintbrush.app.ui.activity;

import com.hypaintbrush.app.base.BaseActivity;
import com.hypaintbrush.app.databinding.ActivitySplashBinding;
import com.hypaintbrush.app.helper.AdvertUtils;

public class SplashActivity extends BaseActivity<ActivitySplashBinding> {
    @Override
    protected ActivitySplashBinding getViewBinding() {
        return ActivitySplashBinding.inflate(getLayoutInflater());
    }

    @Override
    protected void initData() {
        AdvertUtils.getInstance().loadSplashAd(this,viewBinding.flSplash,"b692d4b5c1d688");
    }
}
