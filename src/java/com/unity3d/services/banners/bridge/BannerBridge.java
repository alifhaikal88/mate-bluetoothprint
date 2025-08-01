/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.unity3d.ads.IUnityAdsLoadListener
 *  com.unity3d.ads.UnityAds
 *  com.unity3d.ads.UnityAds$UnityAdsLoadError
 *  com.unity3d.ads.UnityAdsLoadOptions
 *  com.unity3d.services.ads.operation.load.LoadBannerModule
 *  com.unity3d.services.banners.BannerErrorCode
 *  com.unity3d.services.banners.BannerErrorInfo
 *  com.unity3d.services.banners.UnityBannerSize
 *  com.unity3d.services.core.configuration.Configuration
 *  com.unity3d.services.core.configuration.ConfigurationReader
 *  com.unity3d.services.core.webview.WebViewApp
 *  com.unity3d.services.core.webview.WebViewEventCategory
 *  com.unity3d.services.core.webview.bridge.IWebViewBridgeInvoker
 *  java.lang.Enum
 *  java.lang.Float
 *  java.lang.Object
 *  java.lang.String
 */
package com.unity3d.services.banners.bridge;

import com.unity3d.ads.IUnityAdsLoadListener;
import com.unity3d.ads.UnityAds;
import com.unity3d.ads.UnityAdsLoadOptions;
import com.unity3d.services.ads.operation.load.ILoadModule;
import com.unity3d.services.ads.operation.load.LoadBannerModule;
import com.unity3d.services.ads.operation.load.LoadBannerOperationState;
import com.unity3d.services.banners.BannerErrorCode;
import com.unity3d.services.banners.BannerErrorInfo;
import com.unity3d.services.banners.BannerView;
import com.unity3d.services.banners.BannerViewCache;
import com.unity3d.services.banners.UnityBannerSize;
import com.unity3d.services.core.configuration.Configuration;
import com.unity3d.services.core.configuration.ConfigurationReader;
import com.unity3d.services.core.webview.WebViewApp;
import com.unity3d.services.core.webview.WebViewEventCategory;
import com.unity3d.services.core.webview.bridge.IWebViewBridgeInvoker;
import com.unity3d.services.core.webview.bridge.WebViewBridgeInvoker;

public class BannerBridge {
    public static void destroy(String string) {
        WebViewApp webViewApp = WebViewApp.getCurrentApp();
        if (webViewApp != null) {
            webViewApp.sendEvent((Enum)WebViewEventCategory.BANNER, (Enum)BannerEvent.BANNER_DESTROY_BANNER, new Object[]{string});
        }
    }

    public static void didAttach(String string) {
        WebViewApp webViewApp = WebViewApp.getCurrentApp();
        if (webViewApp != null) {
            webViewApp.sendEvent((Enum)WebViewEventCategory.BANNER, (Enum)BannerEvent.BANNER_ATTACHED, new Object[]{string});
        }
    }

    public static void didAttachScarBanner(String string) {
        WebViewApp webViewApp = WebViewApp.getCurrentApp();
        if (webViewApp != null) {
            webViewApp.sendEvent((Enum)WebViewEventCategory.BANNER, (Enum)BannerEvent.SCAR_BANNER_ATTACHED, new Object[]{string});
        }
    }

    public static void didDestroy(String string) {
        WebViewApp webViewApp = WebViewApp.getCurrentApp();
        if (webViewApp != null) {
            webViewApp.sendEvent((Enum)WebViewEventCategory.BANNER, (Enum)BannerEvent.BANNER_DESTROYED, new Object[]{string});
        }
    }

    public static void didDetach(String string) {
        WebViewApp webViewApp = WebViewApp.getCurrentApp();
        if (webViewApp != null) {
            webViewApp.sendEvent((Enum)WebViewEventCategory.BANNER, (Enum)BannerEvent.BANNER_DETACHED, new Object[]{string});
        }
    }

    public static void didDetachScarBanner(String string) {
        WebViewApp webViewApp = WebViewApp.getCurrentApp();
        if (webViewApp != null) {
            webViewApp.sendEvent((Enum)WebViewEventCategory.BANNER, (Enum)BannerEvent.SCAR_BANNER_DETACHED, new Object[]{string});
        }
    }

    public static void didLoad(String string) {
        WebViewApp webViewApp = WebViewApp.getCurrentApp();
        if (webViewApp != null) {
            webViewApp.sendEvent((Enum)WebViewEventCategory.BANNER, (Enum)BannerEvent.BANNER_LOADED, new Object[]{string});
        }
    }

    public static void load(String string, String string2, UnityBannerSize unityBannerSize) {
        WebViewApp webViewApp = WebViewApp.getCurrentApp();
        if (webViewApp != null) {
            WebViewEventCategory webViewEventCategory = WebViewEventCategory.BANNER;
            BannerEvent bannerEvent = BannerEvent.BANNER_LOAD_PLACEMENT;
            Object[] arrobject = new Object[]{string, string2, unityBannerSize.getWidth(), unityBannerSize.getHeight()};
            webViewApp.sendEvent((Enum)webViewEventCategory, (Enum)bannerEvent, arrobject);
            return;
        }
        BannerView bannerView = BannerViewCache.getInstance().getBannerView(string2);
        if (bannerView != null && bannerView.getListener() != null) {
            bannerView.getListener().onBannerFailedToLoad(bannerView, new BannerErrorInfo("WebViewApp was not available, this is likely because UnityAds has not been initialized", BannerErrorCode.WEBVIEW_ERROR));
        }
    }

    public static void load(String string, String string2, UnityBannerSize unityBannerSize, UnityAdsLoadOptions unityAdsLoadOptions) {
        if (BannerViewCache.getInstance().getBannerView(string2) == null) {
            return;
        }
        IUnityAdsLoadListener iUnityAdsLoadListener = new IUnityAdsLoadListener(){

            public void onUnityAdsAdLoaded(String string) {
            }

            public void onUnityAdsFailedToLoad(String string, UnityAds.UnityAdsLoadError unityAdsLoadError, String string2) {
                BannerView bannerView = BannerViewCache.getInstance().getBannerView(String.this);
                if (bannerView != null) {
                    if (bannerView.getListener() == null) {
                        return;
                    }
                    BannerErrorInfo bannerErrorInfo = BannerErrorInfo.fromLoadError((UnityAds.UnityAdsLoadError)unityAdsLoadError, (String)string2);
                    bannerView.getListener().onBannerFailedToLoad(bannerView, bannerErrorInfo);
                }
            }
        };
        ILoadModule iLoadModule = LoadBannerModule.getInstance();
        WebViewBridgeInvoker webViewBridgeInvoker = new WebViewBridgeInvoker();
        LoadBannerOperationState loadBannerOperationState = new LoadBannerOperationState(string, string2, unityBannerSize, iUnityAdsLoadListener, unityAdsLoadOptions, new ConfigurationReader().getCurrentConfiguration());
        iLoadModule.executeAdOperation((IWebViewBridgeInvoker)webViewBridgeInvoker, (Object)loadBannerOperationState);
    }

    public static void resize(String string, int n, int n2, int n3, int n4, float f) {
        WebViewApp webViewApp = WebViewApp.getCurrentApp();
        if (webViewApp != null) {
            WebViewEventCategory webViewEventCategory = WebViewEventCategory.BANNER;
            BannerEvent bannerEvent = BannerEvent.BANNER_RESIZED;
            Object[] arrobject = new Object[]{string, n, n2, n3, n4, Float.valueOf((float)f)};
            webViewApp.sendEvent((Enum)webViewEventCategory, (Enum)bannerEvent, arrobject);
        }
    }

    public static void visibilityChanged(String string, int n) {
        WebViewApp webViewApp = WebViewApp.getCurrentApp();
        if (webViewApp != null) {
            WebViewEventCategory webViewEventCategory = WebViewEventCategory.BANNER;
            BannerEvent bannerEvent = BannerEvent.BANNER_VISIBILITY_CHANGED;
            Object[] arrobject = new Object[]{string, n};
            webViewApp.sendEvent((Enum)webViewEventCategory, (Enum)bannerEvent, arrobject);
        }
    }

    public static final class BannerEvent
    extends Enum<BannerEvent> {
        private static final /* synthetic */ BannerEvent[] $VALUES;
        public static final /* enum */ BannerEvent BANNER_ATTACHED;
        public static final /* enum */ BannerEvent BANNER_DESTROYED;
        public static final /* enum */ BannerEvent BANNER_DESTROY_BANNER;
        public static final /* enum */ BannerEvent BANNER_DETACHED;
        public static final /* enum */ BannerEvent BANNER_LOADED;
        public static final /* enum */ BannerEvent BANNER_LOAD_PLACEMENT;
        public static final /* enum */ BannerEvent BANNER_RESIZED;
        public static final /* enum */ BannerEvent BANNER_VISIBILITY_CHANGED;
        public static final /* enum */ BannerEvent SCAR_BANNER_ATTACHED;
        public static final /* enum */ BannerEvent SCAR_BANNER_CLICKED;
        public static final /* enum */ BannerEvent SCAR_BANNER_CLOSED;
        public static final /* enum */ BannerEvent SCAR_BANNER_DETACHED;
        public static final /* enum */ BannerEvent SCAR_BANNER_IMPRESSION;
        public static final /* enum */ BannerEvent SCAR_BANNER_LOADED;
        public static final /* enum */ BannerEvent SCAR_BANNER_LOAD_FAILED;
        public static final /* enum */ BannerEvent SCAR_BANNER_OPENED;

        static {
            BannerEvent bannerEvent;
            BannerEvent bannerEvent2;
            BannerEvent bannerEvent3;
            BannerEvent bannerEvent4;
            BannerEvent bannerEvent5;
            BannerEvent bannerEvent6;
            BannerEvent bannerEvent7;
            BannerEvent bannerEvent8;
            BannerEvent bannerEvent9;
            BannerEvent bannerEvent10;
            BannerEvent bannerEvent11;
            BannerEvent bannerEvent12;
            BannerEvent bannerEvent13;
            BannerEvent bannerEvent14;
            BannerEvent bannerEvent15;
            BannerEvent bannerEvent16;
            BANNER_VISIBILITY_CHANGED = bannerEvent13 = new BannerEvent();
            BANNER_RESIZED = bannerEvent6 = new BannerEvent();
            BANNER_LOADED = bannerEvent16 = new BannerEvent();
            BANNER_DESTROYED = bannerEvent = new BannerEvent();
            BANNER_ATTACHED = bannerEvent7 = new BannerEvent();
            BANNER_DETACHED = bannerEvent12 = new BannerEvent();
            BANNER_LOAD_PLACEMENT = bannerEvent2 = new BannerEvent();
            BANNER_DESTROY_BANNER = bannerEvent9 = new BannerEvent();
            SCAR_BANNER_LOADED = bannerEvent3 = new BannerEvent();
            SCAR_BANNER_LOAD_FAILED = bannerEvent15 = new BannerEvent();
            SCAR_BANNER_ATTACHED = bannerEvent11 = new BannerEvent();
            SCAR_BANNER_DETACHED = bannerEvent8 = new BannerEvent();
            SCAR_BANNER_OPENED = bannerEvent4 = new BannerEvent();
            SCAR_BANNER_CLOSED = bannerEvent14 = new BannerEvent();
            SCAR_BANNER_IMPRESSION = bannerEvent10 = new BannerEvent();
            SCAR_BANNER_CLICKED = bannerEvent5 = new BannerEvent();
            $VALUES = new BannerEvent[]{bannerEvent13, bannerEvent6, bannerEvent16, bannerEvent, bannerEvent7, bannerEvent12, bannerEvent2, bannerEvent9, bannerEvent3, bannerEvent15, bannerEvent11, bannerEvent8, bannerEvent4, bannerEvent14, bannerEvent10, bannerEvent5};
        }

        public static BannerEvent valueOf(String string) {
            return (BannerEvent)Enum.valueOf(BannerEvent.class, (String)string);
        }

        public static BannerEvent[] values() {
            return (BannerEvent[])$VALUES.clone();
        }
    }

}

