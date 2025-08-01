/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  com.bytedance.sdk.openadsdk.api.PangleAd
 *  com.bytedance.sdk.openadsdk.api.factory.IADTypeLoaderFactory
 *  com.bytedance.sdk.openadsdk.api.factory.SDKTypeConfig
 *  com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdInteractionListener
 *  com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdLoadCallback
 *  com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdLoadListener
 *  com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialRequest
 *  com.bytedance.sdk.openadsdk.api.model.PAGErrorModel
 *  java.lang.Object
 *  java.lang.String
 */
package com.bytedance.sdk.openadsdk.api.interstitial;

import android.app.Activity;
import com.bytedance.sdk.openadsdk.api.PAGClientBidding;
import com.bytedance.sdk.openadsdk.api.PangleAd;
import com.bytedance.sdk.openadsdk.api.factory.IADLoader;
import com.bytedance.sdk.openadsdk.api.factory.IADTypeLoaderFactory;
import com.bytedance.sdk.openadsdk.api.factory.ISDKTypeFactory;
import com.bytedance.sdk.openadsdk.api.factory.SDKTypeConfig;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdInteractionCallback;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdInteractionListener;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdLoadCallback;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdLoadListener;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialRequest;
import com.bytedance.sdk.openadsdk.api.model.PAGErrorModel;

public abstract class PAGInterstitialAd
implements PAGClientBidding,
PangleAd {
    public static void loadAd(String string, PAGInterstitialRequest pAGInterstitialRequest, final PAGInterstitialAdLoadCallback pAGInterstitialAdLoadCallback) {
        ISDKTypeFactory iSDKTypeFactory = SDKTypeConfig.getSdkTypeFactory();
        if (iSDKTypeFactory == null) {
            pAGInterstitialAdLoadCallback.onError(new PAGErrorModel(5000, "SDK load ad factory should not be null"));
            return;
        }
        iSDKTypeFactory.createADTypeLoaderFactory(string).createInterstitialAdLoader().loadAd(string, pAGInterstitialRequest, new PAGInterstitialAdLoadListener(){

            public void onAdLoaded(PAGInterstitialAd pAGInterstitialAd) {
                pAGInterstitialAdLoadCallback.onAdLoaded((Object)pAGInterstitialAd);
            }

            public void onError(int n2, String string) {
                pAGInterstitialAdLoadCallback.onError(new PAGErrorModel(n2, string));
            }
        });
    }

    public static void loadAd(String string, PAGInterstitialRequest pAGInterstitialRequest, PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener) {
        ISDKTypeFactory iSDKTypeFactory = SDKTypeConfig.getSdkTypeFactory();
        if (iSDKTypeFactory == null) {
            pAGInterstitialAdLoadListener.onError(5000, "SDK load ad factory should not be null");
            return;
        }
        iSDKTypeFactory.createADTypeLoaderFactory(string).createInterstitialAdLoader().loadAd(string, pAGInterstitialRequest, pAGInterstitialAdLoadListener);
    }

    public abstract void setAdInteractionCallback(PAGInterstitialAdInteractionCallback var1);

    public abstract void setAdInteractionListener(PAGInterstitialAdInteractionListener var1);

    public abstract void show(Activity var1);

}

