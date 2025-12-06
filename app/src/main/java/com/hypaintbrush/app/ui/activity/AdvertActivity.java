package com.hypaintbrush.app.ui.activity;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.activity.OnBackPressedCallback;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.anythink.banner.api.ATBannerListener;
import com.anythink.banner.api.ATBannerView;
import com.anythink.core.api.ATAdConst;
import com.anythink.core.api.ATAdInfo;
import com.anythink.core.api.ATAdRevenueListener;
import com.anythink.core.api.ATNetworkConfirmInfo;
import com.anythink.core.api.AdError;
import com.anythink.interstitial.api.ATInterstitial;
import com.anythink.interstitial.api.ATInterstitialListener;
import com.anythink.nativead.api.ATNative;
import com.anythink.nativead.api.ATNativeNetworkListener;
import com.anythink.nativead.api.ATNativePrepareInfo;
import com.anythink.nativead.api.NativeAd;
import com.anythink.rewardvideo.api.ATRewardVideoAd;
import com.anythink.rewardvideo.api.ATRewardVideoListener;
import com.anythink.splashad.api.ATSplashAd;
import com.anythink.splashad.api.ATSplashAdExtraInfo;
import com.anythink.splashad.api.ATSplashExListener;
import com.hypaintbrush.app.aop.SingleClick;
import com.hypaintbrush.app.base.BaseActivity;
import com.hypaintbrush.app.databinding.ActivityAdvertBinding;
import com.hypaintbrush.app.helper.CacheDataManager;
import com.hypaintbrush.app.helper.ItemComparator;
import com.hypaintbrush.app.helper.Logger;
import com.hypaintbrush.app.helper.ObjectBoxHelper;
import com.hypaintbrush.app.helper.WLinearLayoutManager;
import com.hypaintbrush.app.objectbox.AdvertDataEntity;
import com.hypaintbrush.app.objectbox.FailedRecordEntity;
import com.hypaintbrush.app.ui.adapter.FailRecordAdapter;

import java.util.HashMap;
import java.util.List;
import java.util.Map;


public class AdvertActivity extends BaseActivity<ActivityAdvertBinding> {

    private ATSplashAd atSplashAd;
    private ATRewardVideoAd atRewardVideoAd;
    private ATBannerView atBannerAdView;
    private ATNative mATNative;
    private NativeAd mNativeAd;
    private ATInterstitial atInterstitialAd;

    private List<FailedRecordEntity> failedRecordEntities;
    private AdvertDataEntity advertDataEntity;
    private FailRecordAdapter adapter;


    public static void start(Context context) {
        Intent intent = new Intent(context, AdvertActivity.class);
        if (!(context instanceof Activity)) {
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
        }
        context.startActivity(intent);
    }

    @Override
    protected ActivityAdvertBinding getViewBinding() {
        return ActivityAdvertBinding.inflate(getLayoutInflater());
    }

    @Override
    protected void initData() {
        setOnClickListener(viewBinding.tvQingchu, viewBinding.llKaiping, viewBinding.llYuansheng, viewBinding.llChaping, viewBinding.llJili,viewBinding.llHengfu);
        List<AdvertDataEntity> list = ObjectBoxHelper.getInstance().getData(AdvertDataEntity.class);
        if (list==null||list.isEmpty()){
            advertDataEntity=new AdvertDataEntity(0,0,0,0,0,0,0,0,0,0,0);
            ObjectBoxHelper.getInstance().insertData(advertDataEntity, AdvertDataEntity.class);
        }else {
            advertDataEntity=list.get(0);
        }
        setData();
        failedRecordEntities=ObjectBoxHelper.getInstance().getData(FailedRecordEntity.class);
        viewBinding.rvView.setLayoutManager(new WLinearLayoutManager(getContext(), LinearLayoutManager.VERTICAL, false));
        adapter=new FailRecordAdapter(getContext(), new ItemComparator<FailedRecordEntity>() {
            @Override
            public boolean areItemsTheSame(FailedRecordEntity oldItem, FailedRecordEntity newItem) {
                return oldItem.getTime() == newItem.getTime();
            }

            @Override
            public boolean areContentsTheSame(FailedRecordEntity oldItem, FailedRecordEntity newItem) {
                return oldItem.getTime() == newItem.getTime();
            }
        });
        viewBinding.rvView.setAdapter(adapter);
        adapter.setData(failedRecordEntities);
        registerBackPressed();
    }

    @SingleClick
    @Override
    public void onClick(View view) {
        if (view == viewBinding.tvQingchu) {
            runOnUiThread(() -> {
                CacheDataManager.clearAllCache(getContext());
                ObjectBoxHelper.getInstance().deleteAllData(AdvertDataEntity.class);
                advertDataEntity=new AdvertDataEntity(0,0,0,0,0,0,0,0,0,0,0);
                ObjectBoxHelper.getInstance().insertData(advertDataEntity, AdvertDataEntity.class);
                setData();
                ObjectBoxHelper.getInstance().deleteAllData(FailedRecordEntity.class);
                failedRecordEntities.clear();
                adapter.clearData();
                toast("清除完成");
            });
        } else if (view == viewBinding.llKaiping) {
            loadSplashAd(this, viewBinding.flSplash, "b692d4b5c1d688");
        } else if (view == viewBinding.llYuansheng) {
            loadNativeAd();
        } else if (view == viewBinding.llChaping) {
            loadInterstitialAd();
        } else if (view == viewBinding.llJili) {
            loadRewardAd();
        } else if (view == viewBinding.llHengfu) {
            loadBannerAd();
        }
    }

    //开屏
    public void loadSplashAd(Activity activity, FrameLayout frameLayout, String placementId) {
        showDialog();
        atSplashAd = new ATSplashAd(activity, placementId, new ATSplashExListener() {
            @Override
            public void onDeeplinkCallback(ATAdInfo atAdInfo, boolean b) {
                Logger.d("loadSplashAd==onDeeplinkCallback " + b);
                hideDialog();
            }

            @Override
            public void onDownloadConfirm(Context context, ATAdInfo atAdInfo, ATNetworkConfirmInfo atNetworkConfirmInfo) {
                Logger.d("loadSplashAd==onDownloadConfirm " + atAdInfo);
                hideDialog();
            }

            @Override
            public void onAdLoaded(boolean b) {
                Logger.d("loadSplashAd==onAdLoaded " + b);
                frameLayout.setVisibility(View.VISIBLE);
                atSplashAd.show(activity, frameLayout);
                hideDialog();
            }

            @Override
            public void onAdLoadTimeout() {
                Logger.d("loadSplashAd==onAdLoadTimeout ");
                FailedRecordEntity entity=new FailedRecordEntity("开屏广告加载超时",System.currentTimeMillis());
                ObjectBoxHelper.getInstance().insertData(entity, FailedRecordEntity.class);
                adapter.addItem(entity);
            }

            @Override
            public void onNoAdError(AdError adError) {
                Logger.d("loadSplashAd==onNoAdError " + adError);
                FailedRecordEntity entity=new FailedRecordEntity("开屏广告加载失败："+adError.getDesc(),System.currentTimeMillis());
                ObjectBoxHelper.getInstance().insertData(entity, FailedRecordEntity.class);
                adapter.addItem(entity);
                hideDialog();
            }

            @Override
            public void onAdShow(ATAdInfo atAdInfo) {
                Logger.d("loadSplashAd==onAdShow " + atAdInfo.getEcpm());
                double ecpm = advertDataEntity.getKaiPingEcpm();
                int num = advertDataEntity.getKaiPingNum();
                ecpm=ecpm+atAdInfo.getEcpm();
                num=num+1;
                advertDataEntity.setKaiPingEcpm(ecpm);
                advertDataEntity.setKaiPingNum(num);
                ObjectBoxHelper.getInstance().updateData(advertDataEntity.getId(),advertDataEntity, AdvertDataEntity.class);
                setData();
                hideDialog();
            }

            @Override
            public void onAdClick(ATAdInfo atAdInfo) {
                Logger.d("loadSplashAd==onAdClick " + atAdInfo);
                hideDialog();
            }

            @Override
            public void onAdDismiss(ATAdInfo atAdInfo, ATSplashAdExtraInfo atSplashAdExtraInfo) {
                Logger.d("loadSplashAd==onAdDismiss " + atAdInfo);
                frameLayout.setVisibility(View.GONE);
                atSplashAd = null;
                hideDialog();
            }
        });
        if (atSplashAd.isAdReady()) {
            frameLayout.setVisibility(View.VISIBLE);
            atSplashAd.show(activity, frameLayout);
        } else {
            atSplashAd.loadAd();
        }
    }

    //原生
    private void loadNativeAd() {
        showDialog();
        mATNative = new ATNative(this, "b692d4ba4dc93c", new ATNativeNetworkListener() {
            @Override
            public void onNativeAdLoaded() {
                Logger.d("loadNativeAd==onNativeAdLoaded ");
                showNativeAd();
                hideDialog();
            }

            @Override
            public void onNativeAdLoadFail(AdError adError) {
                Logger.d("loadNativeAd==onNativeAdLoadFail " + adError);
                FailedRecordEntity entity=new FailedRecordEntity("原生广告加载失败："+adError.getDesc(),System.currentTimeMillis());
                ObjectBoxHelper.getInstance().insertData(entity, FailedRecordEntity.class);
                adapter.addItem(entity);
                hideDialog();
            }
        });
        int width = getResources().getDisplayMetrics().widthPixels;
        int height = width * 3 / 4;
        Map<String, Object> extra = new HashMap<>();
        extra.put(ATAdConst.KEY.AD_WIDTH, width);
        extra.put(ATAdConst.KEY.AD_HEIGHT, height);
        mATNative.setLocalExtra(extra);
        mATNative.makeAdRequest();
    }

    private void showNativeAd() {
        NativeAd nativeAd = mATNative.getNativeAd();
        if (nativeAd == null) return;
        if (mNativeAd != null) mNativeAd.destory();
        mNativeAd = nativeAd;
        mNativeAd.setAdRevenueListener(new ATAdRevenueListener() {
            @Override
            public void onAdRevenuePaid(ATAdInfo atAdInfo) {
                Logger.d("loadNativeAd==onAdRevenuePaid "+atAdInfo);
                double ecpm = advertDataEntity.getYuanShengEcpm();
                int num = advertDataEntity.getYuanShengNum();
                ecpm=ecpm+atAdInfo.getEcpm();
                num=num+1;
                advertDataEntity.setYuanShengEcpm(ecpm);
                advertDataEntity.setYuanShengEcpm(num);
                ObjectBoxHelper.getInstance().updateData(advertDataEntity.getId(),advertDataEntity, AdvertDataEntity.class);
                setData();
            }
        });
        viewBinding.nativeAdView.removeAllViews();
        try {
            nativeAd.renderAdContainer(viewBinding.nativeAdView, null);
            ATNativePrepareInfo info = new ATNativePrepareInfo();
            nativeAd.prepare(viewBinding.nativeAdView, info);
            viewBinding.nativeAdView.setVisibility(View.VISIBLE);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    //插屏
    private void loadInterstitialAd() {
        showDialog();
        atInterstitialAd = new ATInterstitial(this, "b692d4b7176243");
        atInterstitialAd.setAdListener(new ATInterstitialListener() {
            @Override
            public void onInterstitialAdLoaded() {
                Logger.d("loadInterstitialAd==onInterstitialAdLoaded ");
                atInterstitialAd.show(AdvertActivity.this);
                hideDialog();
            }

            @Override
            public void onInterstitialAdLoadFail(AdError adError) {
                Logger.d("loadInterstitialAd==onInterstitialAdLoadFail " + adError);
                FailedRecordEntity entity=new FailedRecordEntity("插屏广告加载失败："+adError.getDesc(),System.currentTimeMillis());
                ObjectBoxHelper.getInstance().insertData(entity, FailedRecordEntity.class);
                adapter.addItem(entity);
                hideDialog();
            }

            @Override
            public void onInterstitialAdClicked(ATAdInfo atAdInfo) {
                Logger.d("loadInterstitialAd==onInterstitialAdClicked " + atAdInfo);
                hideDialog();
            }

            @Override
            public void onInterstitialAdShow(ATAdInfo atAdInfo) {
                Logger.d("loadInterstitialAd==onInterstitialAdShow " + atAdInfo);
                double ecpm = advertDataEntity.getChaPingEcpm();
                int num = advertDataEntity.getChaPingNum();
                ecpm=ecpm+atAdInfo.getEcpm();
                num=num+1;
                advertDataEntity.setChaPingEcpm(ecpm);
                advertDataEntity.setChaPingNum(num);
                ObjectBoxHelper.getInstance().updateData(advertDataEntity.getId(),advertDataEntity, AdvertDataEntity.class);
                setData();
                hideDialog();
            }

            @Override
            public void onInterstitialAdClose(ATAdInfo atAdInfo) {
                Logger.d("loadInterstitialAd==onInterstitialAdClose " + atAdInfo);
                atInterstitialAd = null;
                hideDialog();
            }

            @Override
            public void onInterstitialAdVideoStart(ATAdInfo atAdInfo) {
                Logger.d("loadInterstitialAd==onInterstitialAdVideoStart " + atAdInfo);
                hideDialog();
            }

            @Override
            public void onInterstitialAdVideoEnd(ATAdInfo atAdInfo) {
                Logger.d("loadInterstitialAd==onInterstitialAdVideoEnd " + atAdInfo);
                hideDialog();
            }

            @Override
            public void onInterstitialAdVideoError(AdError adError) {
                Logger.d("loadInterstitialAd==onInterstitialAdVideoError " + adError);
                hideDialog();
            }
        });
        atInterstitialAd.load();
    }

    //激励
    private void loadRewardAd() {
        showDialog();
        atRewardVideoAd = new ATRewardVideoAd(this, "b692d4b8e0c5b9");
        atRewardVideoAd.setAdListener(new ATRewardVideoListener() {
            @Override
            public void onRewardedVideoAdLoaded() {
                Logger.d("loadRewardAd==onRewardedVideoAdLoaded ");
                atRewardVideoAd.show(AdvertActivity.this);
                hideDialog();
            }

            @Override
            public void onRewardedVideoAdFailed(AdError adError) {
                Logger.d("loadRewardAd==onRewardedVideoAdFailed " + adError);
                FailedRecordEntity entity=new FailedRecordEntity("激励广告加载失败："+adError.getDesc(),System.currentTimeMillis());
                ObjectBoxHelper.getInstance().insertData(entity, FailedRecordEntity.class);
                adapter.addItem(entity);
                hideDialog();
            }

            @Override
            public void onRewardedVideoAdPlayStart(ATAdInfo atAdInfo) {
                Logger.d("loadRewardAd==onRewardedVideoAdPlayStart " + atAdInfo);
                hideDialog();
            }

            @Override
            public void onRewardedVideoAdPlayEnd(ATAdInfo atAdInfo) {
                Logger.d("loadRewardAd==onRewardedVideoAdPlayEnd " + atAdInfo);
                hideDialog();
            }

            @Override
            public void onRewardedVideoAdPlayFailed(AdError adError, ATAdInfo atAdInfo) {
                Logger.d("loadRewardAd==onRewardedVideoAdPlayFailed " + adError);
                hideDialog();
            }

            @Override
            public void onRewardedVideoAdClosed(ATAdInfo atAdInfo) {
                Logger.d("loadRewardAd==onRewardedVideoAdClosed " + atAdInfo);
                atRewardVideoAd = null;
                hideDialog();
            }

            @Override
            public void onRewardedVideoAdPlayClicked(ATAdInfo atAdInfo) {
                Logger.d("loadRewardAd==onRewardedVideoAdPlayClicked " + atAdInfo);
                hideDialog();
            }

            @Override
            public void onReward(ATAdInfo atAdInfo) {
                Logger.d("loadRewardAd==onReward " + atAdInfo);
                double ecpm = advertDataEntity.getJiLiEcpm();
                int num = advertDataEntity.getJiLiNum();
                ecpm=ecpm+atAdInfo.getEcpm();
                num=num+1;
                advertDataEntity.setJiLiEcpm(ecpm);
                advertDataEntity.setJiLiNum(num);
                ObjectBoxHelper.getInstance().updateData(advertDataEntity.getId(),advertDataEntity, AdvertDataEntity.class);
                setData();
                hideDialog();
            }
        });
        atRewardVideoAd.load();
    }

    private void loadBannerAd() {
        showDialog();
        atBannerAdView = new ATBannerView(this);
        viewBinding.flBanner.addView(atBannerAdView, new FrameLayout.LayoutParams(FrameLayout.LayoutParams.MATCH_PARENT, viewBinding.flBanner.getLayoutParams().height));
        atBannerAdView.setPlacementId("b692d4bb78f44a");
        atBannerAdView.setBannerAdListener(new ATBannerListener() {
            @Override
            public void onBannerLoaded() {
                Logger.d("loadBannerAd==onBannerLoaded ");
                viewBinding.flBanner.setVisibility(View.VISIBLE);
                hideDialog();
            }

            @Override
            public void onBannerFailed(AdError adError) {
                Logger.d("loadBannerAd==onBannerFailed " + adError);
                FailedRecordEntity entity=new FailedRecordEntity("横幅广告加载失败："+adError.getDesc(),System.currentTimeMillis());
                ObjectBoxHelper.getInstance().insertData(entity, FailedRecordEntity.class);
                adapter.addItem(entity);
                hideDialog();
            }

            @Override
            public void onBannerClicked(ATAdInfo atAdInfo) {
                Logger.d("loadBannerAd==onBannerClicked " + atAdInfo);
                hideDialog();
            }

            @Override
            public void onBannerShow(ATAdInfo atAdInfo) {
                Logger.d("loadBannerAd==onBannerShow " + atAdInfo);
                double ecpm = advertDataEntity.getHengFuEcpm();
                int num = advertDataEntity.getHengFuNum();
                ecpm=ecpm+atAdInfo.getEcpm();
                num=num+1;
                advertDataEntity.setHengFuEcpm(ecpm);
                advertDataEntity.setHengFuNum(num);
                ObjectBoxHelper.getInstance().updateData(advertDataEntity.getId(),advertDataEntity, AdvertDataEntity.class);
                setData();
                hideDialog();
            }

            @Override
            public void onBannerClose(ATAdInfo atAdInfo) {
                Logger.d("loadBannerAd==onBannerClose " + atAdInfo);
                viewBinding.flBanner.removeAllViews();
                atBannerAdView = null;
                hideDialog();
            }

            @Override
            public void onBannerAutoRefreshed(ATAdInfo atAdInfo) {
                Logger.d("loadBannerAd==onBannerAutoRefreshed " + atAdInfo);
                hideDialog();
            }

            @Override
            public void onBannerAutoRefreshFail(AdError adError) {
                Logger.d("loadBannerAd==onBannerAutoRefreshFail " + adError);
                hideDialog();
            }
        });
        atBannerAdView.loadAd();
    }


    private void registerBackPressed() {
        OnBackPressedCallback callback = new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                finish();
            }
        };
        getOnBackPressedDispatcher().addCallback(this, callback);
    }

    private void setData(){
        runOnUiThread(() -> {
            double kaiPingEcpm = advertDataEntity.getKaiPingEcpm();
            double yuanShengEcpm = advertDataEntity.getYuanShengEcpm();
            double chaPingEcpm = advertDataEntity.getChaPingEcpm();
            double jiLiEcpm = advertDataEntity.getJiLiEcpm();
            double hengFuEcpm = advertDataEntity.getHengFuEcpm();
            viewBinding.tvKaipingEcpm.setText(String.valueOf(kaiPingEcpm));
            viewBinding.tvYuanshengEcpm.setText(String.valueOf(yuanShengEcpm));
            viewBinding.tvChapingEcpm.setText(String.valueOf(chaPingEcpm));
            viewBinding.tvJiliEcpm.setText(String.valueOf(jiLiEcpm));
            viewBinding.tvHengfuEcpm.setText(String.valueOf(hengFuEcpm));
            double totalEcpm=kaiPingEcpm+yuanShengEcpm+chaPingEcpm+jiLiEcpm+hengFuEcpm;
            viewBinding.tvTotalEcpm.setText("设备数据-总ECPM: "+totalEcpm);
            viewBinding.tvKaipingNum.setText("开屏("+ advertDataEntity.getKaiPingNum() +")");
            viewBinding.tvYuanshengNum.setText("原生("+ advertDataEntity.getYuanShengNum() +")");
            viewBinding.tvChapingNum.setText("插屏("+ advertDataEntity.getChaPingNum() +")");
            viewBinding.tvJiliNum.setText("激励("+ advertDataEntity.getJiLiNum() +")");
            viewBinding.tvHengfuNum.setText("横幅("+ advertDataEntity.getHengFuNum() +")");
        });
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (mNativeAd != null) mNativeAd.destory();
    }
}
