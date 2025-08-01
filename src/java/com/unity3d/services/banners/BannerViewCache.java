/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.unity3d.ads.UnityAds
 *  com.unity3d.ads.UnityAds$UnityAdsLoadError
 *  com.unity3d.scar.adapter.common.scarads.ScarAdMetadata
 *  com.unity3d.services.ads.operation.load.LoadBannerModule
 *  com.unity3d.services.banners.BannerErrorInfo
 *  com.unity3d.services.banners.UnityBannerSize
 *  com.unity3d.services.core.misc.Utilities
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.ref.WeakReference
 *  java.util.HashMap
 */
package com.unity3d.services.banners;

import com.unity3d.ads.UnityAds;
import com.unity3d.scar.adapter.common.scarads.ScarAdMetadata;
import com.unity3d.services.ads.operation.load.LoadBannerModule;
import com.unity3d.services.ads.operation.load.LoadBannerOperationState;
import com.unity3d.services.banners.BannerErrorInfo;
import com.unity3d.services.banners.BannerView;
import com.unity3d.services.banners.UnityBannerSize;
import com.unity3d.services.banners.bridge.BannerBridge;
import com.unity3d.services.core.misc.Utilities;
import java.lang.ref.WeakReference;
import java.util.HashMap;

public class BannerViewCache {
    private static BannerViewCache instance;
    private HashMap<String, WeakReference<BannerView>> _bannerViews = new HashMap();

    public static BannerViewCache getInstance() {
        if (instance == null) {
            instance = new BannerViewCache();
        }
        return instance;
    }

    public String addBannerView(BannerView bannerView) {
        BannerViewCache bannerViewCache = this;
        synchronized (bannerViewCache) {
            WeakReference weakReference = new WeakReference((Object)bannerView);
            this._bannerViews.put((Object)bannerView.getViewId(), (Object)weakReference);
            String string = bannerView.getViewId();
            return string;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void addScarContainer(String string) {
        BannerViewCache bannerViewCache = this;
        synchronized (bannerViewCache) {
            BannerView bannerView = this.getBannerView(string);
            if (bannerView != null) {
                bannerView.addScarContainer();
            }
            return;
        }
    }

    public BannerView getBannerView(String string) {
        BannerViewCache bannerViewCache = this;
        synchronized (bannerViewCache) {
            block5 : {
                WeakReference weakReference = (WeakReference)this._bannerViews.get((Object)string);
                if (weakReference == null) break block5;
                if (weakReference.get() == null) break block5;
                BannerView bannerView = (BannerView)((Object)weakReference.get());
                return bannerView;
            }
            return null;
            finally {
            }
        }
    }

    public void loadBanner(LoadBannerOperationState loadBannerOperationState) {
        BannerViewCache bannerViewCache = this;
        synchronized (bannerViewCache) {
            String string = loadBannerOperationState.getId();
            UnityBannerSize unityBannerSize = loadBannerOperationState.getSize();
            if (loadBannerOperationState.isScarAd()) {
                this.loadScarPlayer(string, loadBannerOperationState.getScarAdMetadata(), unityBannerSize);
            } else if (this.loadWebPlayer(string, unityBannerSize)) {
                BannerBridge.didLoad(string);
            }
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void loadScarPlayer(String string, ScarAdMetadata scarAdMetadata, UnityBannerSize unityBannerSize) {
        BannerViewCache bannerViewCache = this;
        synchronized (bannerViewCache) {
            BannerView bannerView = this.getBannerView(string);
            if (bannerView != null) {
                bannerView.loadScarPlayer(string, scarAdMetadata, unityBannerSize);
            }
            return;
        }
    }

    public boolean loadWebPlayer(String string, UnityBannerSize unityBannerSize) {
        BannerViewCache bannerViewCache = this;
        synchronized (bannerViewCache) {
            block4 : {
                BannerView bannerView = this.getBannerView(string);
                if (bannerView == null) break block4;
                bannerView.loadWebPlayer(unityBannerSize);
                return true;
            }
            return false;
        }
    }

    public void removeBannerView(String string) {
        BannerViewCache bannerViewCache = this;
        synchronized (bannerViewCache) {
            this._bannerViews.remove((Object)string);
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void triggerBannerClickEvent(String string) {
        BannerViewCache bannerViewCache = this;
        synchronized (bannerViewCache) {
            BannerView bannerView = this.getBannerView(string);
            if (bannerView != null && bannerView.getListener() != null) {
                Utilities.runOnUiThread((Runnable)new Runnable(bannerView.getListener(), bannerView){
                    final /* synthetic */ BannerView val$bannerView;
                    final /* synthetic */ BannerView.IListener val$listener;
                    {
                        this.val$listener = iListener;
                        this.val$bannerView = bannerView;
                    }

                    public void run() {
                        BannerView.IListener iListener = this.val$listener;
                        if (iListener != null) {
                            iListener.onBannerClick(this.val$bannerView);
                        }
                    }
                });
            }
            return;
        }
    }

    public void triggerBannerErrorEvent(String string, BannerErrorInfo bannerErrorInfo) {
        BannerViewCache bannerViewCache = this;
        synchronized (bannerViewCache) {
            UnityAds.UnityAdsLoadError unityAdsLoadError = bannerErrorInfo.toLoadError();
            LoadBannerModule.getInstance().onUnityAdsFailedToLoad(string, unityAdsLoadError, bannerErrorInfo.errorMessage);
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void triggerBannerLeftApplicationEvent(String string) {
        BannerViewCache bannerViewCache = this;
        synchronized (bannerViewCache) {
            BannerView bannerView = this.getBannerView(string);
            if (bannerView != null && bannerView.getListener() != null) {
                Utilities.runOnUiThread((Runnable)new Runnable(bannerView.getListener(), bannerView){
                    final /* synthetic */ BannerView val$bannerView;
                    final /* synthetic */ BannerView.IListener val$listener;
                    {
                        this.val$listener = iListener;
                        this.val$bannerView = bannerView;
                    }

                    public void run() {
                        BannerView.IListener iListener = this.val$listener;
                        if (iListener != null) {
                            iListener.onBannerLeftApplication(this.val$bannerView);
                        }
                    }
                });
            }
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void triggerBannerLoadEvent(String string) {
        BannerViewCache bannerViewCache = this;
        synchronized (bannerViewCache) {
            BannerView bannerView = this.getBannerView(string);
            if (bannerView != null && bannerView.getListener() != null) {
                LoadBannerModule.getInstance().onUnityAdsAdLoaded(string);
                Utilities.runOnUiThread((Runnable)new Runnable(bannerView.getListener(), bannerView){
                    final /* synthetic */ BannerView val$bannerView;
                    final /* synthetic */ BannerView.IListener val$listener;
                    {
                        this.val$listener = iListener;
                        this.val$bannerView = bannerView;
                    }

                    public void run() {
                        BannerView.IListener iListener = this.val$listener;
                        if (iListener != null) {
                            iListener.onBannerLoaded(this.val$bannerView);
                        }
                    }
                });
            }
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void triggerBannerShowEvent(String string) {
        BannerViewCache bannerViewCache = this;
        synchronized (bannerViewCache) {
            BannerView bannerView = this.getBannerView(string);
            if (bannerView != null && bannerView.getListener() != null) {
                Utilities.runOnUiThread((Runnable)new Runnable(bannerView.getListener(), bannerView){
                    final /* synthetic */ BannerView val$bannerView;
                    final /* synthetic */ BannerView.IListener val$listener;
                    {
                        this.val$listener = iListener;
                        this.val$bannerView = bannerView;
                    }

                    public void run() {
                        BannerView.IListener iListener = this.val$listener;
                        if (iListener != null) {
                            iListener.onBannerShown(this.val$bannerView);
                        }
                    }
                });
            }
            return;
        }
    }

}

