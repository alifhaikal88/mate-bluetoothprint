/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.unity3d.ads.UnityAds
 *  com.unity3d.ads.UnityAds$UnityAdsLoadError
 *  com.unity3d.scar.adapter.common.scarads.ScarAdMetadata
 *  com.unity3d.services.ads.operation.load.ILoadOperation
 *  com.unity3d.services.ads.operation.load.LoadBannerModule
 *  com.unity3d.services.banners.UnityBannerSize
 *  com.unity3d.services.banners.properties.BannerRefreshInfo
 *  com.unity3d.services.core.webview.bridge.WebViewCallback
 *  com.unity3d.services.core.webview.bridge.WebViewExposed
 *  java.lang.Enum
 *  java.lang.IllegalArgumentException
 *  java.lang.Integer
 *  java.lang.NoSuchFieldError
 *  java.lang.Object
 *  java.lang.String
 */
package com.unity3d.services.banners.api;

import com.unity3d.ads.UnityAds;
import com.unity3d.scar.adapter.common.scarads.ScarAdMetadata;
import com.unity3d.services.ads.operation.load.ILoadOperation;
import com.unity3d.services.ads.operation.load.LoadBannerModule;
import com.unity3d.services.ads.operation.load.LoadBannerOperationState;
import com.unity3d.services.ads.operation.load.LoadOperationState;
import com.unity3d.services.banners.BannerViewCache;
import com.unity3d.services.banners.UnityBannerSize;
import com.unity3d.services.banners.properties.BannerRefreshInfo;
import com.unity3d.services.core.webview.bridge.IWebViewSharedObject;
import com.unity3d.services.core.webview.bridge.WebViewCallback;
import com.unity3d.services.core.webview.bridge.WebViewExposed;

public class Banner {
    private static LoadBannerOperationState getBannerOperationState(String string) {
        ILoadOperation iLoadOperation = (ILoadOperation)LoadBannerModule.getInstance().get(string);
        if (iLoadOperation != null && iLoadOperation.getLoadOperationState() != null) {
            LoadOperationState loadOperationState = iLoadOperation.getLoadOperationState();
            if (loadOperationState instanceof LoadBannerOperationState) {
                return (LoadBannerOperationState)loadOperationState;
            }
            LoadBannerModule.getInstance().onUnityAdsFailedToLoad(string, UnityAds.UnityAdsLoadError.INTERNAL_ERROR, "Operation state found is not for banner ad");
            return null;
        }
        LoadBannerModule.getInstance().onUnityAdsFailedToLoad(string, UnityAds.UnityAdsLoadError.INTERNAL_ERROR, "No operation found for requested banner");
        return null;
    }

    @WebViewExposed
    public static void load(String string, Integer n, Integer n2, String string2, WebViewCallback webViewCallback) {
        BannerViewType bannerViewType = BannerViewType.fromString(string);
        int n3 = 1.$SwitchMap$com$unity3d$services$banners$api$Banner$BannerViewType[bannerViewType.ordinal()];
        if (n3 != 1) {
            if (n3 == 2) {
                LoadBannerModule.getInstance().onUnityAdsFailedToLoad(string2, UnityAds.UnityAdsLoadError.INTERNAL_ERROR, "Unknown banner type");
            }
        } else {
            LoadBannerOperationState loadBannerOperationState = Banner.getBannerOperationState(string2);
            if (loadBannerOperationState != null) {
                loadBannerOperationState.setSize(new UnityBannerSize(n.intValue(), n2.intValue()));
                BannerViewCache.getInstance().loadBanner(loadBannerOperationState);
            }
        }
        webViewCallback.invoke(new Object[0]);
    }

    @WebViewExposed
    public static void loadScar(String string, String string2, String string3, String string4, String string5, Integer n, Integer n2, WebViewCallback webViewCallback) {
        LoadBannerOperationState loadBannerOperationState = Banner.getBannerOperationState(string);
        if (loadBannerOperationState == null) {
            webViewCallback.invoke(new Object[0]);
            return;
        }
        loadBannerOperationState.setSize(new UnityBannerSize(n.intValue(), n2.intValue()));
        ScarAdMetadata scarAdMetadata = new ScarAdMetadata(string2, string3, string4, string5, Integer.valueOf((int)0));
        loadBannerOperationState.setScarAdMetadata(scarAdMetadata);
        BannerViewCache.getInstance().loadBanner(loadBannerOperationState);
        webViewCallback.invoke(new Object[0]);
    }

    @WebViewExposed
    public static void setRefreshRate(String string, Integer n, WebViewCallback webViewCallback) {
        if (string != null && n != null) {
            BannerRefreshInfo.getInstance().setRefreshRate(string, n);
        }
        webViewCallback.invoke(new Object[0]);
    }

    private static final class BannerViewType
    extends Enum<BannerViewType> {
        private static final /* synthetic */ BannerViewType[] $VALUES;
        public static final /* enum */ BannerViewType UNKNOWN;
        public static final /* enum */ BannerViewType WEB_PLAYER;

        static {
            BannerViewType bannerViewType;
            BannerViewType bannerViewType2;
            WEB_PLAYER = bannerViewType2 = new BannerViewType();
            UNKNOWN = bannerViewType = new BannerViewType();
            $VALUES = new BannerViewType[]{bannerViewType2, bannerViewType};
        }

        public static BannerViewType fromString(String string) {
            try {
                BannerViewType bannerViewType = BannerViewType.valueOf(string);
                return bannerViewType;
            }
            catch (IllegalArgumentException illegalArgumentException) {
                return UNKNOWN;
            }
        }

        public static BannerViewType valueOf(String string) {
            return (BannerViewType)Enum.valueOf(BannerViewType.class, (String)string);
        }

        public static BannerViewType[] values() {
            return (BannerViewType[])$VALUES.clone();
        }
    }

}

