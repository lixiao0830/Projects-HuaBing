package com.hypaintbrush.app.helper;

import android.animation.ValueAnimator;
import android.app.UiModeManager;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.util.Pair;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.TranslateAnimation;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;

import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.content.ContextCompat;

import com.allesplayer.library.language.LocaleContract;
import com.allesplayer.library.toast.Toaster;
import com.hypaintbrush.app.R;
import com.hypaintbrush.app.base.Constant;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Base64;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

//辅助工具类
public class AssistUtils {
    private static AssistUtils instance;

    private AlphaAnimation mShowAnim,mHideAnim;
    // 缓存Alpha动画
    private final AlphaAnimation alphaAnimationIn = new AlphaAnimation(0.0f, 1.0f);
    private final AlphaAnimation alphaAnimationOut = new AlphaAnimation(1.0f, 0.0f);

    public static AssistUtils getInstance() {
        if (instance == null) {
            instance = new AssistUtils();
        }
        return instance;
    }

    //tv
    public  boolean isTelevision(Context context) {
        Configuration configuration = context.getResources().getConfiguration();
        int uiMode = configuration.uiMode & Configuration.UI_MODE_TYPE_MASK;
        return uiMode == Configuration.UI_MODE_TYPE_TELEVISION;
    }


    //tablet
    public  boolean isTablet(Context context) {
        Configuration config = context.getResources().getConfiguration();
        int screenLayout = config.screenLayout & Configuration.SCREENLAYOUT_SIZE_MASK;
        boolean isLargeScreen = screenLayout >= Configuration.SCREENLAYOUT_SIZE_LARGE; // LARGE 或 XLARGE
        boolean isNotFoldable = (config.smallestScreenWidthDp >= 600); // 确保最小宽度适配平板（>=600dp）
        return isLargeScreen && isNotFoldable;
    }

    public static boolean isPhone(Context context) {
        // 判断是否是电视
        UiModeManager uiModeManager = (UiModeManager) context.getSystemService(Context.UI_MODE_SERVICE);
        if (uiModeManager != null &&
                uiModeManager.getCurrentModeType() == Configuration.UI_MODE_TYPE_TELEVISION) {
            return false;
        }

        // 判断是否是平板
        boolean isTablet = (context.getResources().getConfiguration().screenLayout
                & Configuration.SCREENLAYOUT_SIZE_MASK)
                >= Configuration.SCREENLAYOUT_SIZE_LARGE;

        return !isTablet;
    }


    //copy
    public void copy(Context context,String str){
        try {
            ClipboardManager clipboard = (ClipboardManager) context.getSystemService(Context.CLIPBOARD_SERVICE);
            android.content.ClipData clip = android.content.ClipData.newPlainText("label", str);
            if (clipboard != null) {
                clipboard.setPrimaryClip(clip);
                Toaster.showShort(context.getString(R.string.copied));
            }else {
                Toaster.showShort(context.getString(R.string.copy_failed));
            }
        }catch (Exception e){
            Toaster.showShort(context.getString(R.string.copy_failed));
        }

    }


    //提取URL的基础部分（base URL）和路径部分（path）
    public Pair<String, String> parseBaseAndPath(String url) {
        // 正则表达式来提取域名（带端口或不带端口）
        String regex = "(https?://[^/]+)(/.*)?";
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(url);
        if (matcher.find()) {
            String baseUrl = matcher.group(1); // 提取主域名和端口
            String path = matcher.group(2) != null ? matcher.group(2) : ""; // 提取路径（如果没有路径，默认返回空字符串）
            return new Pair<>(baseUrl, path);
        } else {
            return null; // 返回null，表示无法解析此URL
        }
    }


    //格式化时间
    public  String stringForTime(long timeMs) {
        long totalSeconds = timeMs / 1000;
        long seconds = totalSeconds % 60;
        long minutes = (totalSeconds / 60) % 60;
        long hours = totalSeconds / 3600;
        if (hours > 0) {
            return String.format(Locale.getDefault(), "%d:%02d:%02d", hours, minutes, seconds);
        } else {
            return String.format(Locale.getDefault(), "%02d:%02d", minutes, seconds);
        }
    }

    //CurrentSystem
    public  String getCurrentSystemTime() {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("HH:mm", Locale.getDefault());
        Date date = new Date();
        return simpleDateFormat.format(date);
    }


    public void animateToHeight(int currentH,int targetH, View view) {
        ValueAnimator animator = ValueAnimator.ofInt(currentH, targetH);
        animator.setDuration(300);
        animator.setInterpolator(new DecelerateInterpolator());
        animator.addUpdateListener(animation -> {
            int value = (int) animation.getAnimatedValue();
            ViewGroup.LayoutParams params =  view.getLayoutParams();
            params.height = value;
            view.setLayoutParams(params);
        });
        animator.start();
    }

    public  void removeViewFormParent(View v) {
        if (v == null) return;
        ViewParent parent = v.getParent();
        if (parent instanceof FrameLayout) {
            ((FrameLayout) parent).removeView(v);
        }
    }

    public void showAnim(View view){
        view.setVisibility(View.VISIBLE);
        if (mShowAnim==null){
            mShowAnim = new AlphaAnimation(0f, 1f);
        }
        view.startAnimation(mShowAnim);
    }


    public void hideAnim(View view){
        view.setVisibility(View.GONE);
        if (mHideAnim==null){
            mHideAnim = new AlphaAnimation(1f, 0f);
        }
        view.startAnimation(mHideAnim);
    }

    public AlphaAnimation getShowAnim() {
        if (mShowAnim==null){
            mShowAnim = new AlphaAnimation(0f, 1f);
        }
        return mShowAnim;
    }

    public AlphaAnimation getHideAnim() {
        if (mHideAnim==null){
            mHideAnim = new AlphaAnimation(1f, 0f);
        }
        return mHideAnim;
    }

    // 从底部向上消失 & 从顶部向下消失
    public void hideAnim(View view, boolean fromBottom) {
        view.setVisibility(View.VISIBLE); // 需要先设置为VISIBLE以便进行动画
        if (mHideAnim == null) {
            mHideAnim = new AlphaAnimation(1f, 0f);  // Alpha动画，让视图逐渐消失
            mHideAnim.setDuration(300);  // 动画时长
        }
        TranslateAnimation translateAnim;// 根据fromBottom判断动画方向
        if (fromBottom) {
            translateAnim = new TranslateAnimation(0, 0, 0, view.getHeight()); // 从底部向上消失
        } else {
            translateAnim = new TranslateAnimation(0, 0, 0, -view.getHeight());// 从顶部向下消失
        }
        translateAnim.setDuration(300);  // 设置动画时长
        translateAnim.setFillAfter(true);  // 动画结束后保持在消失状态
        // 设置动画监听器，动画结束后将视图设置为GONE
        Animation.AnimationListener animationListener = new Animation.AnimationListener() {
            @Override
            public void onAnimationStart(Animation animation) {
                view.setVisibility(View.VISIBLE);// 动画开始时设置可见
            }

            @Override
            public void onAnimationEnd(Animation animation) {
                view.setVisibility(View.GONE);// 动画结束时设置为GONE，隐藏视图
            }

            @Override
            public void onAnimationRepeat(Animation animation) {
                // 不需要处理重复
            }
        };
        mHideAnim.setAnimationListener(animationListener);
        view.startAnimation(translateAnim);// 启动动画
        view.startAnimation(mHideAnim);  // 渐变动画
    }

    public void showAnim(View view, boolean fromTop) {
        view.setVisibility(View.VISIBLE);// 确保视图设置为VISIBLE，以便进行动画
        AlphaAnimation alphaAnimation = new AlphaAnimation(0f, 1f);// 透明度动画，视图从透明变为可见
        alphaAnimation.setDuration(300);  // 设置透明度动画时长
        TranslateAnimation translateAnimation;// 根据fromTop参数决定动画的方向
        if (fromTop) {
            translateAnimation = new TranslateAnimation(0, 0, -view.getHeight(), 0);// 从顶部往下显示，视图从上方移入
        } else {
            translateAnimation = new TranslateAnimation(0, 0, -view.getHeight(), 0);// 从顶部显示到当前视图的高度
        }
        translateAnimation.setDuration(300);  // 设置平移动画时长
        translateAnimation.setFillAfter(true);  // 保持动画结束后状态
        Animation.AnimationListener animationListener = new Animation.AnimationListener() { // 设置动画监听器
            @Override
            public void onAnimationStart(Animation animation) {
                // 动画开始时不需要做任何操作，视图已经是VISIBLE
            }

            @Override
            public void onAnimationEnd(Animation animation) {
                // 动画结束时，保持视图的最终状态
            }

            @Override
            public void onAnimationRepeat(Animation animation) {
                // 不需要处理重复动画
            }
        };
        // 为动画添加监听器
        translateAnimation.setAnimationListener(animationListener);
        // 启动平移动画和透明度动画
        view.startAnimation(translateAnimation);
        view.startAnimation(alphaAnimation);
    }


    //从下往上显示动画
    public void fadeInAndSlideUp(View view, long duration) {
        alphaAnimationIn.setDuration(duration);
        TranslateAnimation translateAnimation = new TranslateAnimation(
                0, 0, view.getHeight(), 0);
        translateAnimation.setDuration(duration);
        AnimationSet animationSet = new AnimationSet(true);
        animationSet.addAnimation(alphaAnimationIn);
        animationSet.addAnimation(translateAnimation);
        view.startAnimation(animationSet);
    }

    //从上往下消失动画
    public void fadeOutAndSlideDown(View view, long duration) {
        alphaAnimationOut.setDuration(duration);
        TranslateAnimation translateAnimation = new TranslateAnimation(
                0, 0, 0, view.getHeight());
        translateAnimation.setDuration(duration);
        AnimationSet animationSet = new AnimationSet(true);
        animationSet.addAnimation(alphaAnimationOut);
        animationSet.addAnimation(translateAnimation);
        view.startAnimation(animationSet);
    }

    //从下往上消失动画
    public  void fadeOutAndSlideUp(View view, long duration) {
        alphaAnimationOut.setDuration(duration);
        TranslateAnimation translateAnimation = new TranslateAnimation(
                0, 0, 0, -view.getHeight());
        translateAnimation.setDuration(duration);
        AnimationSet animationSet = new AnimationSet(true);
        animationSet.addAnimation(alphaAnimationOut);
        animationSet.addAnimation(translateAnimation);
        view.startAnimation(animationSet);
    }

    //从上往下显示动画
    public  void fadeInAndSlideDown(View view, long duration) {
        alphaAnimationIn.setDuration(duration);
        TranslateAnimation translateAnimation = new TranslateAnimation(
                0, 0, -view.getHeight(), 0);
        translateAnimation.setDuration(duration);
        AnimationSet animationSet = new AnimationSet(true);
        animationSet.addAnimation(alphaAnimationIn);
        animationSet.addAnimation(translateAnimation);
        view.startAnimation(animationSet);
    }

    // 显示软键盘
    public void showKeyboard(View view) {
        if (view==null)return;
        InputMethodManager manager = (InputMethodManager) view.getContext().getSystemService(Context.INPUT_METHOD_SERVICE);
        if (manager==null)return;
        manager.showSoftInput(view, InputMethodManager.SHOW_FORCED);
    }

    // 隐藏软键盘
    public void hideKeyboard(View view) {
        if (view==null)return;
        InputMethodManager manager = (InputMethodManager) view.getContext().getSystemService(Context.INPUT_METHOD_SERVICE);
        if (manager==null)return;
        manager.hideSoftInputFromWindow(view.getWindowToken(), InputMethodManager.HIDE_NOT_ALWAYS);
    }


    //根据语言类型获取对应的Locale
    public Locale getTargetLocale(int type) {
        switch (type) {
            case Constant.LanguageEnglish:
                return LocaleContract.getEnglishLocale();//英语
            case Constant.LanguageFrench:
                return LocaleContract.getFrenchLocale();//法语
            case Constant.LanguageDeutsch:
                return LocaleContract.getGermanLocale();//德语
            case Constant.LanguageNetherlands:
                return LocaleContract.getDutchLocale();//荷兰语
            case Constant.LanguageItaliano:
                return LocaleContract.getItalianLocale();//意大利
            case Constant.LanguagePortugal:
                return LocaleContract.getPortugalLocale();//葡萄牙
            case Constant.LanguageBrazil:
                return new Locale("pt", "BR"); // 巴西葡萄牙语
            case Constant.LanguageArab:
                return LocaleContract.getArabicLocale();//阿拉伯
            default:
                return LocaleContract.getEnglishLocale(); // 如果没有匹配的类型，英语
        }
    }

    //openVideoExternalApp
    public void openVideoExternalApp(Context context,String url){
        Uri uri=Uri.parse(url);
        Intent intent = new Intent(Intent.ACTION_VIEW,uri );
        intent.setDataAndType(uri, "video/*");
        //intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TOP);
        if (intent.resolveActivity(context.getPackageManager()) != null) {
            context.startActivity(intent);
        } else {
            Toaster.showShort("No app found to open video");
        }
    }

    //检查的关键字
    public boolean containsForbiddenKeywords(String input) {
        String[] forbiddenKeywords = {"adult", "成人", "nsfw", "xxx", "adxx"};
        for (String keyword : forbiddenKeywords) {
            if (input != null && input.toLowerCase().contains(keyword.toLowerCase())) {
                return true;
            }
        }
        return false;
    }

    public static void getKeyboardWidthHeight(final AppCompatEditText editText,final KeyboardListener listener) {
        editText.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() {
            @Override
            public void onGlobalLayout() {
                Rect r = new Rect();
                editText.getWindowVisibleDisplayFrame(r); // 获取可视窗口

                int screenHeight = editText.getRootView().getHeight(); // 获取屏幕总高度
                int keyboardHeight = screenHeight - r.bottom; // 计算键盘高度
                int keyboardWidth = r.width(); // 计算键盘宽度

                if (keyboardHeight > 200) { // 200px 作为键盘出现的阈值
                    listener.onKeyboardWidthHeightReceived(keyboardWidth, keyboardHeight);
                    editText.getViewTreeObserver().removeOnGlobalLayoutListener(this); // 防止重复调用
                }
            }
        });
    }


    public static void setKeyboardVisibilityListener(final View rootView, final KeyboardListener listener) {
        rootView.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() {
            private boolean isKeyboardVisible = false;

            @Override
            public void onGlobalLayout() {
                Rect r = new Rect();
                rootView.getWindowVisibleDisplayFrame(r); // 获取可视窗口
                int screenHeight = rootView.getRootView().getHeight();
                int keyboardHeight = screenHeight - r.bottom; // 计算键盘高度

                boolean keyboardNowVisible = keyboardHeight > 200; // 200px 阈值判断键盘是否弹起

                if (keyboardNowVisible != isKeyboardVisible) {
                    isKeyboardVisible = keyboardNowVisible;
                    listener.onKeyboardVisibilityChanged(isKeyboardVisible);
                }
            }
        });
    }


    public static String base64Decode(String str){
        byte[] decodedBytes = null;
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            decodedBytes = Base64.getDecoder().decode(str);
        }
        return new String(decodedBytes);
    }


    public static int getColorFromAttr(Context context,int attr) {
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(attr, typedValue, true);
        return typedValue.data;
    }

}
