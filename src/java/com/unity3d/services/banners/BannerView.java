/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.Context
 *  android.view.View
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.view.ViewManager
 *  android.view.ViewParent
 *  android.widget.RelativeLayout
 *  android.widget.RelativeLayout$LayoutParams
 *  com.unity3d.ads.UnityAdsLoadOptions
 *  com.unity3d.scar.adapter.common.scarads.ScarAdMetadata
 *  com.unity3d.services.ads.gmascar.GMAScarAdapterBridge
 *  com.unity3d.services.ads.webplayer.WebPlayerSettingsCache
 *  com.unity3d.services.banners.BannerErrorCode
 *  com.unity3d.services.banners.BannerErrorInfo
 *  com.unity3d.services.banners.BannerView$
 *  com.unity3d.services.banners.BannerView$$ExternalSyntheticLambda0
 *  com.unity3d.services.banners.UnityBannerSize
 *  com.unity3d.services.banners.view.BannerWebPlayerContainer
 *  com.unity3d.services.banners.view.ScarBannerContainer
 *  com.unity3d.services.core.configuration.ErrorState
 *  com.unity3d.services.core.configuration.IInitializationListener
 *  com.unity3d.services.core.configuration.InitializationNotificationCenter
 *  com.unity3d.services.core.misc.Utilities
 *  com.unity3d.services.core.properties.ClientProperties
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.UUID
 *  org.json.JSONObject
 */
package com.unity3d.services.banners;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewManager;
import android.view.ViewParent;
import android.widget.RelativeLayout;
import com.unity3d.ads.UnityAdsLoadOptions;
import com.unity3d.scar.adapter.common.scarads.ScarAdMetadata;
import com.unity3d.services.ads.gmascar.GMA;
import com.unity3d.services.ads.gmascar.GMAScarAdapterBridge;
import com.unity3d.services.ads.webplayer.WebPlayerSettingsCache;
import com.unity3d.services.banners.BannerErrorCode;
import com.unity3d.services.banners.BannerErrorInfo;
import com.unity3d.services.banners.BannerView$;
import com.unity3d.services.banners.BannerViewCache;
import com.unity3d.services.banners.UnityBannerSize;
import com.unity3d.services.banners.bridge.BannerBridge;
import com.unity3d.services.banners.view.BannerWebPlayerContainer;
import com.unity3d.services.banners.view.ScarBannerContainer;
import com.unity3d.services.core.configuration.ErrorState;
import com.unity3d.services.core.configuration.IInitializationListener;
import com.unity3d.services.core.configuration.InitializationNotificationCenter;
import com.unity3d.services.core.log.DeviceLog;
import com.unity3d.services.core.misc.Utilities;
import com.unity3d.services.core.misc.ViewUtilities;
import com.unity3d.services.core.properties.ClientProperties;
import java.util.UUID;
import org.json.JSONObject;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class BannerView
extends RelativeLayout {
    private BannerWebPlayerContainer bannerWebPlayerContainer;
    private final GMAScarAdapterBridge gmaScarAdapterBridge = GMA.getInstance().getBridge();
    private IInitializationListener initializationListener;
    private IListener listener;
    private String placementId;
    private ScarBannerContainer scarBannerContainer;
    private UnityBannerSize size;
    private String viewId = UUID.randomUUID().toString();

    public BannerView(Activity activity, String string, UnityBannerSize unityBannerSize) {
        super((Context)activity);
        this.placementId = string;
        this.size = unityBannerSize;
        this.setupLayoutParams();
        this.setBackgroundColor(0);
        ClientProperties.setActivity((Activity)activity);
        BannerViewCache.getInstance().addBannerView(this);
    }

    private void bridgeLoad() {
        BannerBridge.load(this.placementId, this.viewId, this.size, new UnityAdsLoadOptions());
    }

    private void bridgeLoad(UnityAdsLoadOptions unityAdsLoadOptions) {
        BannerBridge.load(this.placementId, this.viewId, this.size, unityAdsLoadOptions);
    }

    private void registerInitializeListener() {
        this.unregisterInitializeListener();
        this.initializationListener = new IInitializationListener(){

            public void onSdkInitializationFailed(String string, ErrorState errorState, int n) {
                this.unregisterInitializeListener();
                if (this.getListener() != null) {
                    this.getListener().onBannerFailedToLoad(this, new BannerErrorInfo("UnityAds sdk initialization failed", BannerErrorCode.NATIVE_ERROR));
                }
            }

            public void onSdkInitialized() {
                this.unregisterInitializeListener();
                this.bridgeLoad();
            }
        };
        InitializationNotificationCenter.getInstance().addListener(this.initializationListener);
    }

    private void setupLayoutParams() {
        this.setLayoutParams((ViewGroup.LayoutParams)new RelativeLayout.LayoutParams(Math.round((float)ViewUtilities.pxFromDp(this.getContext(), this.size.getWidth())), Math.round((float)ViewUtilities.pxFromDp(this.getContext(), this.size.getHeight()))));
        this.setGravity(17);
        this.requestLayout();
    }

    private void unregisterInitializeListener() {
        if (this.initializationListener != null) {
            InitializationNotificationCenter.getInstance().removeListener(this.initializationListener);
        }
        this.initializationListener = null;
    }

    public void addScarContainer() {
        this.scarBannerContainer = new ScarBannerContainer(this.getContext(), this.viewId);
        Utilities.runOnUiThread((Runnable)new $ExternalSyntheticLambda0(this));
    }

    public void destroy() {
        ScarBannerContainer scarBannerContainer;
        BannerViewCache.getInstance().removeBannerView(this.viewId);
        this.unregisterInitializeListener();
        BannerBridge.destroy(this.placementId);
        Utilities.runOnUiThread((Runnable)new Runnable(){

            public void run() {
                ViewParent viewParent = this.getParent();
                if (viewParent != null && viewParent instanceof ViewManager) {
                    ((ViewManager)viewParent).removeView((View)this);
                }
            }
        });
        BannerWebPlayerContainer bannerWebPlayerContainer = this.bannerWebPlayerContainer;
        if (bannerWebPlayerContainer != null) {
            bannerWebPlayerContainer.destroy();
        }
        if ((scarBannerContainer = this.scarBannerContainer) != null) {
            scarBannerContainer.destroy();
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Banner [");
        stringBuilder.append(this.placementId);
        stringBuilder.append("] was destroyed");
        DeviceLog.info(stringBuilder.toString());
        this.viewId = null;
        this.listener = null;
        this.bannerWebPlayerContainer = null;
    }

    public IListener getListener() {
        return this.listener;
    }

    public String getPlacementId() {
        return this.placementId;
    }

    public UnityBannerSize getSize() {
        return this.size;
    }

    String getViewId() {
        return this.viewId;
    }

    public /* synthetic */ void lambda$addScarContainer$0$com-unity3d-services-banners-BannerView() {
        this.addView((View)this.scarBannerContainer);
    }

    public void load() {
        this.bridgeLoad();
    }

    public void load(UnityAdsLoadOptions unityAdsLoadOptions) {
        this.bridgeLoad(unityAdsLoadOptions);
    }

    void loadScarPlayer(String string, ScarAdMetadata scarAdMetadata, UnityBannerSize unityBannerSize) {
        this.gmaScarAdapterBridge.loadBanner(this.getContext(), this, string, scarAdMetadata, unityBannerSize);
    }

    void loadWebPlayer(final UnityBannerSize unityBannerSize) {
        Utilities.runOnUiThread((Runnable)new Runnable(){

            public void run() {
                JSONObject jSONObject = WebPlayerSettingsCache.getInstance().getWebSettings(this.viewId);
                JSONObject jSONObject2 = WebPlayerSettingsCache.getInstance().getWebPlayerSettings(this.viewId);
                JSONObject jSONObject3 = WebPlayerSettingsCache.getInstance().getWebPlayerEventSettings(this.viewId);
                if (this.bannerWebPlayerContainer == null) {
                    BannerView bannerView = this;
                    BannerWebPlayerContainer bannerWebPlayerContainer = new BannerWebPlayerContainer(this.getContext(), this.viewId, jSONObject, jSONObject2, jSONObject3, unityBannerSize);
                    bannerView.bannerWebPlayerContainer = bannerWebPlayerContainer;
                    BannerView bannerView2 = this;
                    bannerView2.addView((View)bannerView2.bannerWebPlayerContainer);
                    return;
                }
                this.bannerWebPlayerContainer.setWebPlayerSettings(jSONObject, jSONObject2);
                this.bannerWebPlayerContainer.setWebPlayerEventSettings(jSONObject3);
            }
        });
    }

    protected void onMeasure(int n, int n2) {
        if (!true) {
            this.setMeasuredDimension(0, 0);
            return;
        }
        super.onMeasure(n, n2);
    }

    public void setListener(IListener iListener) {
        this.listener = iListener;
    }

    public static interface IListener {
        public void onBannerClick(BannerView var1);

        public void onBannerFailedToLoad(BannerView var1, BannerErrorInfo var2);

        public void onBannerLeftApplication(BannerView var1);

        public void onBannerLoaded(BannerView var1);

        public void onBannerShown(BannerView var1);
    }

    public static abstract class Listener
    implements IListener {
        @Override
        public void onBannerClick(BannerView bannerView) {
        }

        @Override
        public void onBannerFailedToLoad(BannerView bannerView, BannerErrorInfo bannerErrorInfo) {
        }

        @Override
        public void onBannerLeftApplication(BannerView bannerView) {
        }

        @Override
        public void onBannerLoaded(BannerView bannerView) {
        }

        @Override
        public void onBannerShown(BannerView bannerView) {
        }
    }

}

