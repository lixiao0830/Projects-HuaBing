package com.hypaintbrush.app.helper;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.AnimationUtils;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.view.animation.ScaleAnimation;
import android.view.animation.TranslateAnimation;
import android.widget.ImageView;

import androidx.annotation.NonNull;

import com.hypaintbrush.app.R;


public class AnimUtils {

    //透明度渐变的动画
    public static void alpha(View view, long duration) {
        AlphaAnimation aa = new AlphaAnimation(1.0f, 0.2f);
        // 动画播放的时间长度
        aa.setDuration(duration);//2000
        // 设置重复播放的次数
        aa.setRepeatCount(Animation.INFINITE);
        // 设置重复播放的模式
        aa.setRepeatMode(Animation.REVERSE);
        //动画结束后还原到初始状态
        aa.setFillAfter(true);
        // 让iv播放aa动画
        view.startAnimation(aa);
    }

    //透明度渐变的动画
    public static AlphaAnimation alpha(View view,float fromAlpha, float toAlpha, long duration) {
        AlphaAnimation aa = new AlphaAnimation(fromAlpha, toAlpha);
        // 动画播放的时间长度
        aa.setDuration(duration);//2000
        // 设置重复播放的次数
        aa.setRepeatCount(Animation.INFINITE);
        // 设置重复播放的模式
        aa.setRepeatMode(Animation.REVERSE);
        //动画结束后还原到初始状态
        aa.setFillAfter(true);
        // 让iv播放aa动画
        view.startAnimation(aa);
        return aa;
    }

    //平移动画
    public static void trans(View view,long duration) {
        //相对于父窗口是相对于view的父控件, 测试发现动画只在父窗口范围内显示, 超出父窗口的位置不显示
        TranslateAnimation ta = new TranslateAnimation(
                Animation.RELATIVE_TO_SELF, 0, Animation.RELATIVE_TO_SELF, 0.5f,
                Animation.RELATIVE_TO_PARENT, 0, Animation.RELATIVE_TO_PARENT, 0.5f);
        // 动画播放的时间长度
        ta.setDuration(duration);
        // 设置重复播放的次数
        ta.setRepeatCount(Animation.INFINITE);
        // 设置重复播放的模式
        ta.setRepeatMode(Animation.REVERSE);
        //动画结束后还原到初始状态
        ta.setFillAfter(false);
        // 让iv播放aa动画
        view.startAnimation(ta);
    }

    //缩放动画
    public static void scale(View view,long duration) {
        ScaleAnimation sa = new ScaleAnimation(0.2f, 2.0f, 0.2f, 2.0f,Animation.RELATIVE_TO_SELF, 0.5f, Animation.RELATIVE_TO_SELF, 0.5f);
        // 动画播放的时间长度
        sa.setDuration(duration);
        // 设置重复播放的次数
        sa.setRepeatCount(Animation.INFINITE);
        // 设置重复播放的模式
        sa.setRepeatMode(Animation.REVERSE);
        //动画结束后还原到初始状态
        sa.setFillAfter(false);
        // 让iv播放aa动画
        view.startAnimation(sa);
    }

    //缩放动画
    public static void scale(View view,long duration,float fromXY,float toXY) {
        ScaleAnimation sa = new ScaleAnimation(fromXY, toXY, fromXY, toXY,Animation.RELATIVE_TO_SELF, 0.5f, Animation.RELATIVE_TO_SELF, 0.5f);
        // 动画播放的时间长度
        sa.setDuration(duration);
        // 设置重复播放的次数
        sa.setRepeatCount(Animation.INFINITE);
        // 设置重复播放的模式
        sa.setRepeatMode(Animation.REVERSE);
        //动画结束后还原到初始状态
        sa.setFillAfter(false);
        // 让iv播放aa动画
        view.startAnimation(sa);
    }


    //旋转动画
    public static void rotate(View view,long duration) {
        RotateAnimation ra = new RotateAnimation(0, 360,Animation.RELATIVE_TO_SELF, 0.5f, Animation.RELATIVE_TO_SELF,0.5f);
        // 动画播放的时间长度
        ra.setDuration(duration);
        // 设置重复播放的次数
        ra.setRepeatCount(Animation.INFINITE);
        // 设置重复播放的模式
        ra.setRepeatMode(Animation.REVERSE);
        //动画结束后还原到初始状态
        ra.setFillAfter(false);
        // 让iv播放aa动画
        view.startAnimation(ra);
    }

    //连续旋转
    public static void rotateContinue(View view,long duration) {
        RotateAnimation ra = new RotateAnimation(0, 360,Animation.RELATIVE_TO_SELF, 0.5f, Animation.RELATIVE_TO_SELF,0.5f);
        // 动画播放的时间长度
        ra.setDuration(duration);//252
        // 设置重复播放的次数
        ra.setRepeatCount(Animation.INFINITE);
        // 设置重复播放的模式
        ra.setRepeatMode(Animation.RESTART);
        //动画结束后还原到初始位置
        ra.setFillAfter(false);
        ra.setInterpolator(new LinearInterpolator());//速度平均
        // 让iv播放aa动画
        view.startAnimation(ra);
    }

    /**
     * 持续重复
     * @param imageView
     * @param drawableStart
     * @param drawableEnd
     * @param duration
     */

    public static AnimationDrawable continueRepeat(ImageView imageView, Drawable drawableStart, Drawable drawableEnd, int duration){
        AnimationDrawable animationDrawable = new AnimationDrawable();
        animationDrawable.setOneShot(false);
        animationDrawable.addFrame(drawableStart,duration);
        animationDrawable.addFrame(drawableEnd,duration);
        imageView.setImageDrawable(animationDrawable);
        animationDrawable.start();
        return animationDrawable;
    }

    //动画合集 集合
    public static void set(View view,long duration) {
        AnimationSet set = new AnimationSet(false);
        AlphaAnimation aa = new AlphaAnimation(0.0f, 1.0f);
        // 动画播放的时间长度
        aa.setDuration(duration);//2000
        // 设置重复播放的次数
        aa.setRepeatCount(Animation.INFINITE);
        // 设置重复播放的模式
        aa.setRepeatMode(Animation.REVERSE);

        RotateAnimation ra = new RotateAnimation(0, 360,
                Animation.RELATIVE_TO_SELF, 0.5f, Animation.RELATIVE_TO_SELF,
                0.5f);
        // 动画播放的时间长度
        ra.setDuration(duration);//2000
        // 设置重复播放的次数
        ra.setRepeatCount(Animation.INFINITE);
        // 设置重复播放的模式
        ra.setRepeatMode(Animation.REVERSE);

        ScaleAnimation sa = new ScaleAnimation(0.2f, 2.0f, 0.2f, 2.0f,
                Animation.RELATIVE_TO_SELF, 0.5f, Animation.RELATIVE_TO_SELF,
                0.5f);
        // 动画播放的时间长度
        sa.setDuration(duration);//2000
        // 设置重复播放的次数
        sa.setRepeatCount(Animation.INFINITE);
        // 设置重复播放的模式
        sa.setRepeatMode(Animation.REVERSE);

        TranslateAnimation ta = new TranslateAnimation(
                Animation.RELATIVE_TO_SELF, 0, Animation.RELATIVE_TO_SELF, 0.5f,
                Animation.RELATIVE_TO_SELF, 0, Animation.RELATIVE_TO_SELF, 0.5f);
        // 动画播放的时间长度
        ta.setDuration(duration);//2000
        // 设置重复播放的次数
        ta.setRepeatCount(Animation.INFINITE);
        // 设置重复播放的模式
        ta.setRepeatMode(Animation.REVERSE);
        set.addAnimation(aa);
        set.addAnimation(ta);
        set.addAnimation(sa);
        set.addAnimation(ra);
        view.startAnimation(set);
    }

    //往左隐藏 往右显示
    public static void rightHideLeftShow(Context context, View view, boolean isShow) {
        if (isShow){
            anim(context, view, R.anim.left_in_activity);
        }else {
            anim(context, view, R.anim.right_out_activity);
        }
    }


    //往左显示 往右隐藏
    public static void leftShowRightHide(Context context, View view,boolean isShow) {
        if (isShow){
            anim(context, view, R.anim.right_in_activity);
        }else {
            anim(context, view, R.anim.left_out_activity);
        }
    }

    //往上隐藏 往下显示
    public static void topHideBottomShow(Context context, View view, boolean isShow) {
        if (isShow){
            anim(context, view, R.anim.top_in_activity);
        }else {
            anim(context, view, R.anim.top_out_activity);
        }
    }

    //往下隐藏 往上显示
    public static void bottomHideTopShow(Context context, View view, boolean isShow) {
        if (isShow){
            anim(context, view, R.anim.bottom_in_activity);
        }else {
            anim(context, view, R.anim.bottom_out_activity);
        }
    }

    //透明度渐变的动画
    public static void alpha(Context context, View view) {
        anim(context, view, R.anim.anim_view_alpha);
    }

    //平移动画
    public static void trans(Context context, View view) {
        anim(context, view, R.anim.anim_view_trans);
    }

    //缩放动画
    public static void scale(Context context, View view) {
        anim(context, view, R.anim.anim_view_scale);
    }

    //旋转动画
    public static void rotate(Context context, View view) {
        anim(context, view, R.anim.anim_view_rotate);
    }

    //连续旋转动画
    public static void rotateContinue(Context context, View view) {
        anim(context, view, R.anim.anim_view_rotate_continue);
    }

    //动画合集 集合
    public static void set(Context context, View view) {
        anim(context, view, R.anim.anim_view_set);
    }

    //资源动画
    public static void anim(Context context, View view, int animId) {
        Animation aa = AnimationUtils.loadAnimation(context, animId);
        view.startAnimation(aa);
    }

    //透明度渐变的动画 new float[]{0.2f, 0.4f, 0.6f, 0.8f, 1.0f}
    public static void alphaOfObject(View view,long duration) {
        animOfObject(view, "alpha",duration, 0.2f, 0.4f, 0.6f, 0.8f, 1.0f);
    }

    //平移动画
    public static void transOfObject(View view,long duration) {
        animOfObject(view, "translationX",duration,10f, 20f, 30f, 40f, 60f, 80f);
    }

    //缩放动画
    public static void scaleOfObject(View view,long duration) {
        animOfObject(view, "scaleX",duration, 1f, 2f, 3f, 4f, 5f, 6f);
    }

    //旋转动画
    public static void rotateOfObject(View view,long duration) {
        animOfObject(view, "rotationY",duration,90f, 180f, 270f, 360f);
    }

    //属性动画(执行时不会清除原有动画)
    public static void animOfObject(View target, String propertyName, long duration,float... values) {
        ObjectAnimator oa = ObjectAnimator.ofFloat(target, propertyName, values);
        oa.setDuration(duration);//2000
        oa.setRepeatCount(ObjectAnimator.INFINITE);
        oa.setRepeatMode(ObjectAnimator.REVERSE);
        oa.start();
    }

    //属性动画合集 集合  new float[]{10f, 20f, 30f, 40f, 60f, 80f}
    public static void setOfObject(View view,long duration) {
        AnimatorSet set = new AnimatorSet();
        ObjectAnimator oa = ObjectAnimator.ofFloat(view, "translationX",10f, 20f, 30f, 40f, 60f, 80f);
        oa.setDuration(duration);//3000
        ObjectAnimator oa2 = ObjectAnimator.ofFloat(view, "translationY",-10f, -20f, -30f, -40f, -60f, -80f);
        oa2.setDuration(duration);//3000
        set.playTogether(oa, oa2);
        set.start();
    }

    //清除动画
    public static void clearAnimation(View... views) {
        if (views==null)return;
        for (int i = 0; i < views.length; i++) {
            views[0].clearAnimation();
        }
    }

    public static void showView(@NonNull View view) {
        view.animate()
                .translationY(0)
                .setInterpolator(new DecelerateInterpolator()) // 阻尼效果
                .setDuration(300)
                .start();
    }

    public static void hideView(@NonNull View view) {
        view.animate()
                .translationY(-view.getHeight())
                .setInterpolator(new AccelerateInterpolator()) // 阻尼效果
                .setDuration(300)
                .start();
    }

    public static void showAnim(View view){
        AlphaAnimation showAnim = new AlphaAnimation(0f, 1f);
        showAnim.setDuration(300);
        view.startAnimation(showAnim);
    }

    public static void hideAnim(View view){
        AlphaAnimation hideAnima = new AlphaAnimation(1f, 0f);
        hideAnima.setDuration(300);
        view.startAnimation(hideAnima);
    }
}
