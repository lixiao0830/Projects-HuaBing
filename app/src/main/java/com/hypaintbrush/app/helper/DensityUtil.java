package com.hypaintbrush.app.helper;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.DisplayCutout;
import android.view.View;
import android.view.WindowInsets;
import android.view.WindowManager;

import com.hypaintbrush.app.helper.ActivityManager;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;

/**
 * @Author : admin
 * @Des : DensityUtil
 */
public class DensityUtil {

    //DP转PX
    public static int dp2px(Context context,float dpValue) {
        return (int) (0.5f + dpValue * getRealScreenDisplayMetrics(context).density);
    }

    //DP转PX
    public static int dp2pxII(Context context,float dpValue) {
        return (int) (dpValue * getRealScreenDisplayMetrics(context).density);
    }

    //PX转DP
    public static float px2dp(Context context,int pxValue) {
        return (pxValue / getRealScreenDisplayMetrics(context).density);
    }

    /**
     * 获取屏幕宽
     */
    public static int getScreenWidth(Context context) {
        //DisplayMetrics metric = new DisplayMetrics();
        return context.getResources().getDisplayMetrics().widthPixels;
    }
    /**
     * 获取屏幕高
     */
    public static int getScreenHeight(Context context) {
       // DisplayMetrics metric = new DisplayMetrics();
        return context.getResources().getDisplayMetrics().heightPixels;
    }

    /**
     * 获取屏幕高
     */
    public static int getScreenHeight() {
        //DisplayMetrics metric = new DisplayMetrics();
        return ActivityManager.getInstance().getApplication().getResources().getDisplayMetrics().heightPixels;
    }

    //屏幕的宽
    public static int screenWidth(Context context){
        return (int) (getRealScreenDisplayMetrics(context).widthPixels/getRealScreenDisplayMetrics(context).density);
    }

    //屏幕的宽 px
    public static int screenWidthPx(Context context){
        return getRealScreenDisplayMetrics(context).widthPixels;
    }

    //屏幕的高 px
    public static int screenHeightPx(Context context){
        return getRealScreenDisplayMetrics(context).heightPixels;
    }
    //屏幕的高--显示区域
    public static int screenHeight(Context context){
        return (int) (getScreenRelatedDisplayMetrics(context).heightPixels/getScreenRelatedDisplayMetrics(context).density);
    }

    //屏幕的高--物理区域
    public static int screenHeightReal(Context context){
        return (int) (getRealScreenDisplayMetrics(context).heightPixels/getRealScreenDisplayMetrics(context).density);
    }    //屏幕的高--物理区域

    //横屏屏幕的高--物理区域
    public static int screenHorizontalHeight(Context context){
        return (int) (getRealScreenDisplayMetrics(context).widthPixels);
    }


    //广告的宽度
    public static float advertWidth(Context context,int margin){
        return getRealScreenDisplayMetrics(context).widthPixels/getRealScreenDisplayMetrics(context).density-margin;
    }

    //广告的高度(一般横屏时用到)
    public static float advertHeight(Context context,int margin){
        return getRealScreenDisplayMetrics(context).heightPixels/getRealScreenDisplayMetrics(context).density-margin;
    }

    //显示区域的DisplayMetrics
    public static DisplayMetrics getScreenRelatedDisplayMetrics(Context context) {
        DisplayMetrics outMetrics =null;
        WindowManager windowManager = (WindowManager) context.getSystemService(Context.WINDOW_SERVICE);
        if (windowManager != null) {
             outMetrics = new DisplayMetrics();
            windowManager.getDefaultDisplay().getMetrics(outMetrics);
            int widthPixels = outMetrics.widthPixels;
            int heightPixels = outMetrics.heightPixels;
            int densityDpi = outMetrics.densityDpi;
            float density = outMetrics.density;
            float scaledDensity = outMetrics.scaledDensity;
            //可用显示大小的绝对宽度（以像素为单位）。
            //可用显示大小的绝对高度（以像素为单位）。
            //屏幕密度表示为每英寸点数。
            //显示器的逻辑密度。
            //显示屏上显示的字体缩放系数。
            String str="widthPixels = " + widthPixels + ",heightPixels = " + heightPixels +
                    ",densityDpi = " + densityDpi +
                    ",density = " + density + ",scaledDensity = " + scaledDensity;
            Logger.d("display", str);
        }
        return outMetrics;
    }

    //物理实际的DisplayMetrics
    public static DisplayMetrics getRealScreenDisplayMetrics(Context context) {
        WindowManager windowManager = (WindowManager) context.getSystemService(Context.WINDOW_SERVICE);
        DisplayMetrics outMetrics =null;
        if (windowManager != null) {
            outMetrics = new DisplayMetrics();
            windowManager.getDefaultDisplay().getRealMetrics(outMetrics);
            //可用显示大小的绝对宽度（以像素为单位）。
            int widthPixels = outMetrics.widthPixels;
            //可用显示大小的绝对高度（以像素为单位）。
            int heightPixels = outMetrics.heightPixels;
            //屏幕密度表示为每英寸点数。
            int densityDpi = outMetrics.densityDpi;
            //显示器的逻辑密度。
            float density = outMetrics.density;
            //显示屏上显示的字体缩放系数。
            float scaledDensity = outMetrics.scaledDensity;
            String str="widthPixels = " + widthPixels + ",heightPixels = " + heightPixels +
                    ",densityDpi = " + densityDpi  +
                    ",density = " + density + ",scaledDensity = " + scaledDensity;
        }
        return outMetrics;
    }

    /**
     * @return 是否显示底部导航
     */
    public static boolean isShowNav(Activity activity) {
        boolean flag = false;
        View content = activity.getWindow().getDecorView().findViewById(android.R.id.content);
        if ( null  != content) {
            WindowManager wm = (WindowManager) activity.getSystemService(Context.WINDOW_SERVICE);
            Display display = wm.getDefaultDisplay();
            Point point = new Point();
            display.getRealSize(point);
            int bottom = content.getBottom();// 页面的底部
            if (bottom != point.y) {
                flag = true;
            }
        }
        return flag;
    }



    private static final String SP_NAME = "MY_NOTCH_SP";//保存异形屏Name
    private static final String KEY_IS_NOTCH_SCREEN = "KEY_IS_NOTCH_SCREEN";//是否是异形屏KEY

    /**
     * 保存当前手机是否是异形屏
     *
     * @param isNotchScreen 是否是异形屏(刘海屏,水滴屏,挖孔屏等)
     */
    public static void saveScreen(Context context, boolean isNotchScreen) {
        SharedPreferences sp = context.getSharedPreferences(SP_NAME, Context.MODE_PRIVATE);
        SharedPreferences.Editor edit = sp.edit();
        if (!sp.contains(KEY_IS_NOTCH_SCREEN)) {//不存在的时候保存
            edit.putBoolean(KEY_IS_NOTCH_SCREEN, isNotchScreen);
        } else if (sp.contains(KEY_IS_NOTCH_SCREEN) && !sp.getBoolean(KEY_IS_NOTCH_SCREEN, false)) {
            //当这个值存在并且是false的时候也保存
            edit.putBoolean(KEY_IS_NOTCH_SCREEN, isNotchScreen);
        }
        //当这个值存在并且为true的时候不去覆盖数据.
        edit.commit();
    }

    /**
     * 获取保存在本地的屏幕类型,是否是异形屏(刘海屏,水滴屏,挖孔屏等)
     */
    public static boolean getScreenType(Context context) {
        return context.getSharedPreferences(SP_NAME, Context.MODE_PRIVATE).getBoolean(KEY_IS_NOTCH_SCREEN, false);
    }


    /**
     * 判断是否是8.0系统之后的异形屏(刘海屏,水滴屏,挖孔屏等)
     * 必须在Activity的onAttachedToWindow()方法中才会生效,其他地方windowInsets为 null
     * onCreate->onStart->onResume->onAttachedToWindow
     */
    public static boolean IsNotchScreen(Context context, WindowInsets windowInsets) {
        if (Build.VERSION.SDK_INT >= 26) {
            if (isAndroidPNotchScreen(windowInsets) || hasNotchInScreenAtVivo(context) || hasNotchInScreenAtOppo(context)
                    || hasNotchInScreenAtHuawei(context) || hasNotchInScreenAtMI()) { //TODO 各种品牌
                return true;
            }
        }
        return false;
    }


    /**
     * Android P 异形屏判断
     *
     * @param windowInsets 必须使用控件的setOnApplyWindowInsetsListener()接口回调方法中的才或者在Activity的
     *                     onAttachedToWindow()方法中调用getWindow().getDecorView().getRootWindowInsets();
     *                     其他地方获取会直接为空
     */
    @SuppressLint("NewApi")
    public static boolean isAndroidPNotchScreen(WindowInsets windowInsets) {
        boolean isNotchScreen = false;
        if (Build.VERSION.SDK_INT >=28 && null != windowInsets) {
            DisplayCutout cutout = windowInsets.getDisplayCutout();
            if (cutout != null) {
                List<Rect> rects = cutout.getBoundingRects();
                if (rects != null && rects.size() > 0) {
                    isNotchScreen = true;
                }
            }
        }
        return isNotchScreen;
    }

    /**
     * 判断是否华为异形屏
     */
    public static boolean hasNotchInScreenAtHuawei(Context context) {
        boolean ret = false;
        try {
            ClassLoader cl = context.getClassLoader();
            Class HwNotchSizeUtil = cl.loadClass("com.huawei.android.util.HwNotchSizeUtil");
            Method get = HwNotchSizeUtil.getMethod("hasNotchInScreen");
            ret = (boolean) get.invoke(HwNotchSizeUtil);
        } catch (ClassNotFoundException e) {
           Logger.d("hasNotchInScreenAtHuawei()-> ClassNotFoundException");
        } catch (NoSuchMethodException e) {
           Logger.d("hasNotchInScreenAtHuawei()-> NoSuchMethodException");
        } catch (Exception e) {
           Logger.d("hasNotchInScreenAtHuawei()-> Exception");
        } finally {
           Logger.d("hasNotchInScreenAtHuawei()-> ClassNotFoundException");
            return ret;
        }
    }

    /**
     * 获取华为O版本异形屏宽高
     */
    public static int[] getNotchSizeForHuawei(Context context) {
        int[] ret = new int[]{0, 0};
        try {
            ClassLoader cl = context.getClassLoader();
            Class HwNotchSizeUtil = cl.loadClass("com.huawei.android.util.HwNotchSizeUtil");
            Method get = HwNotchSizeUtil.getMethod("getNotchSize");
            ret = (int[]) get.invoke(HwNotchSizeUtil);
        } catch (ClassNotFoundException e) {
           Logger.d("HUAWEI-getNotchSize()-> ClassNotFoundException");
        } catch (NoSuchMethodException e) {
           Logger.d("HUAWEI-getNotchSize()-> NoSuchMethodException");
        } catch (Exception e) {
           Logger.d("HUAWEI-getNotchSize()-> Exception");
        } finally {
            return ret;
        }
    }

    /**
     * 判断oppo 机型是否异形屏
     */
    public static boolean hasNotchInScreenAtOppo(Context context) {
        return context.getPackageManager().hasSystemFeature("com.oppo.feature.screen.heteromorphism");
    }

    public static String getNotchOppoProperty() {
        String value = "";
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            Method hideMethod = cls.getMethod("get", String.class);
            Object object = cls.newInstance();
            value = (String) hideMethod.invoke(object, "ro.oppo.screen.heteromorphism");
        } catch (ClassNotFoundException e) {
           Logger.d("getNotchOppoProperty()->get error() "+e.getMessage());
        } catch (NoSuchMethodException e) {
           Logger.d("getNotchOppoProperty()->get error() "+e.getMessage());
        } catch (InstantiationException e) {
           Logger.d("getNotchOppoProperty()->get error() "+e.getMessage());
        } catch (IllegalAccessException e) {
           Logger.d("getNotchOppoProperty()->get error() "+e.getMessage());
        } catch (IllegalArgumentException e) {
           Logger.d("getNotchOppoProperty()->get error() "+e.getMessage());
        } catch (InvocationTargetException e) {
           Logger.d("getNotchOppoProperty()->get error() "+e.getMessage());
        }
        return value;
    }

    /**
     * 判断vivo机型是否异形屏
     */
    public static final int NOTCH_IN_SCREEN_VOIO = 0x00000020;//是否有凹槽
    public static final int ROUNDED_IN_SCREEN_VOIO = 0x00000008;//是否有圆角

    public static boolean hasNotchInScreenAtVivo(Context context) {
        boolean ret = false;
        try {
            ClassLoader cl = context.getClassLoader();
            Class FtFeature = cl.loadClass("android.util.FtFeature");
            Method get = FtFeature.getMethod("isFeatureSupport", int.class);
            ret = (boolean) get.invoke(FtFeature, NOTCH_IN_SCREEN_VOIO);

        } catch (ClassNotFoundException e) {
           Logger.d("hasNotchInScreenAtVivo()-> ClassNotFoundException");
        } catch (NoSuchMethodException e) {
           Logger.d("hasNotchInScreenAtVivo()-> NoSuchMethodException");
        } catch (Exception e) {
           Logger.d("hasNotchInScreenAtVivo()-> Exception");
        } finally {
            return ret;
        }
    }

    /**
     * 判断小米机型是否异形屏
     */
    private static Method getBooleanMethod = null;

    public static boolean hasNotchInScreenAtMI() {
        try {
            if (getBooleanMethod == null) {
                getBooleanMethod = Class.forName("android.os.SystemProperties").getMethod("getBoolean", String.class, boolean.class);
            }
            //Log.i(TAG,"getBoolean:"+getBooleanMethod.invoke(null, key, def));
            return (Boolean) getBooleanMethod.invoke(null, "ro.miui.notch", false);
        } catch (Exception e) {
            return false;
        }
    }

}
