package com.hypaintbrush.app.helper;

import android.view.View;

import androidx.annotation.NonNull;
import androidx.viewpager2.widget.ViewPager2;

public class FadePageTransformer implements ViewPager2.PageTransformer {
    @Override
    public void transformPage(@NonNull View page, float position) {
        if (position < -1 || position > 1) {
            page.setAlpha(0f);
        } else {
            // 计算淡入淡出的alpha值
            float alpha = position < 0 ? 1 + position : 1 - position;
            page.setAlpha(alpha);

            // 禁用默认的滑动效果
            page.setTranslationX(0f);
        }
    }
}

