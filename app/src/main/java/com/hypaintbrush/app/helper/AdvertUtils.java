package com.hypaintbrush.app.helper;

import android.app.Activity;
import android.content.Context;
import android.widget.FrameLayout;
import com.anythink.core.api.ATAdInfo;
import com.anythink.core.api.ATNetworkConfirmInfo;
import com.anythink.core.api.AdError;
import com.anythink.splashad.api.ATSplashAd;
import com.anythink.splashad.api.ATSplashAdExtraInfo;
import com.anythink.splashad.api.ATSplashExListener;
import com.hypaintbrush.app.ui.activity.AdvertActivity;

public class AdvertUtils {
    private ATSplashAd  atSplashAd;

    private static AdvertUtils instance;

    // 获取单例
    public static AdvertUtils getInstance() {
        if (instance == null) {
            instance = new AdvertUtils();
        }
        return instance;
    }

    private interface AdvertCallback{
        void diss(boolean isSuccess);

    }

    public void loadSplashAd(Activity activity, FrameLayout frameLayout,String placementId){
        atSplashAd = new ATSplashAd(activity, placementId, new ATSplashExListener(){

            @Override
            public void onAdLoaded(boolean b) {
                Logger.d("initSplashAd==onAdLoaded "+b);
                if (b){
                    atSplashAd.show(activity,frameLayout);
                }else {
                    AdvertActivity.start(activity);
                    activity.finish();
                }
            }

            @Override
            public void onAdLoadTimeout() {
                Logger.d("initSplashAd==onAdLoadTimeout ");
            }

            @Override
            public void onNoAdError(AdError adError) {
                Logger.d("initSplashAd==onNoAdError "+adError);
            }

            @Override
            public void onAdShow(ATAdInfo atAdInfo) {
                Logger.d("initSplashAd==onAdShow "+atAdInfo.getEcpm());
            }

            @Override
            public void onAdClick(ATAdInfo atAdInfo) {
                Logger.d("initSplashAd==onAdClick "+atAdInfo);
            }

            @Override
            public void onAdDismiss(ATAdInfo atAdInfo, ATSplashAdExtraInfo atSplashAdExtraInfo) {
                Logger.d("initSplashAd==onAdDismiss "+atAdInfo);
                AdvertActivity.start(activity);
                activity.finish();
            }

            @Override
            public void onDeeplinkCallback(ATAdInfo atAdInfo, boolean b) {
                Logger.d("initSplashAd==onDeeplinkCallback "+b);
            }

            @Override
            public void onDownloadConfirm(Context context, ATAdInfo atAdInfo, ATNetworkConfirmInfo atNetworkConfirmInfo) {
                Logger.d("initSplashAd==onDownloadConfirm "+atAdInfo);
            }
        }, 6000);
        if (atSplashAd.isAdReady()){
            atSplashAd.show(activity,frameLayout);
        }else {
            atSplashAd.loadAd();
        }
    }



}
