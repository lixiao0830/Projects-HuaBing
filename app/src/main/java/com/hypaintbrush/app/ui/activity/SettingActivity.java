package com.hypaintbrush.app.ui.activity;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;

import com.hypaintbrush.app.base.BaseActivity;
import com.hypaintbrush.app.databinding.ActivitySettingsBinding;

public class SettingActivity extends BaseActivity<ActivitySettingsBinding> {

    public static void start(Context context) {
        Intent intent = new Intent(context, SettingActivity.class);
        if (!(context instanceof Activity)) {
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
        }
        context.startActivity(intent);
    }

    @Override
    protected ActivitySettingsBinding getViewBinding() {
        return ActivitySettingsBinding.inflate(getLayoutInflater());
    }

    @Override
    protected void initData() {

    }
}
