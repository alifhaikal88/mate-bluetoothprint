/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.view.View
 *  com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdInteractionCallback
 *  com.bytedance.sdk.openadsdk.api.factory.IADTypeLoaderFactory
 *  com.bytedance.sdk.openadsdk.api.factory.SDKTypeConfig
 *  com.bytedance.sdk.openadsdk.api.model.PAGErrorModel
 *  java.lang.Object
 *  java.lang.String
 */
package com.bytedance.sdk.openadsdk.api.banner;

import android.view.View;
import com.bytedance.sdk.openadsdk.api.PAGClientBidding;
import com.bytedance.sdk.openadsdk.api.PangleAd;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdInteractionCallback;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdInteractionListener;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdLoadCallback;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdLoadListener;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerRequest;
import com.bytedance.sdk.openadsdk.api.factory.IADLoader;
import com.bytedance.sdk.openadsdk.api.factory.IADTypeLoaderFactory;
import com.bytedance.sdk.openadsdk.api.factory.ISDKTypeFactory;
import com.bytedance.sdk.openadsdk.api.factory.SDKTypeConfig;
import com.bytedance.sdk.openadsdk.api.model.PAGErrorModel;

public abstract class PAGBannerAd
implements PAGClientBidding,
PangleAd {
    public static void loadAd(String string, PAGBannerRequest pAGBannerRequest, final PAGBannerAdLoadCallback pAGBannerAdLoadCallback) {
        ISDKTypeFactory iSDKTypeFactory = SDKTypeConfig.getSdkTypeFactory();
        if (iSDKTypeFactory == null) {
            pAGBannerAdLoadCallback.onError(new PAGErrorModel(5000, "SDK load ad factory should not be null"));
            return;
        }
        iSDKTypeFactory.createADTypeLoaderFactory(string).createBannerAdLoader().loadAd(string, pAGBannerRequest, new PAGBannerAdLoadListener(){

            @Override
            public void onAdLoaded(PAGBannerAd pAGBannerAd) {
                pAGBannerAdLoadCallback.onAdLoaded((Object)pAGBannerAd);
            }

            @Override
            public void onError(int n2, String string) {
                pAGBannerAdLoadCallback.onError(new PAGErrorModel(n2, string));
            }
        });
    }

    public static void loadAd(String string, PAGBannerRequest pAGBannerRequest, PAGBannerAdLoadListener pAGBannerAdLoadListener) {
        ISDKTypeFactory iSDKTypeFactory = SDKTypeConfig.getSdkTypeFactory();
        if (iSDKTypeFactory == null) {
            pAGBannerAdLoadListener.onError(5000, "SDK load ad factory should not be null");
            return;
        }
        iSDKTypeFactory.createADTypeLoaderFactory(string).createBannerAdLoader().loadAd(string, pAGBannerRequest, pAGBannerAdLoadListener);
    }

    public abstract void destroy();

    public abstract View getBannerView();

    public abstract void setAdInteractionCallback(PAGBannerAdInteractionCallback var1);

    public abstract void setAdInteractionListener(PAGBannerAdInteractionListener var1);

}

