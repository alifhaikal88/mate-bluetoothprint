/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.view.View
 *  android.view.ViewGroup
 *  com.bytedance.sdk.openadsdk.api.PangleAd
 *  com.bytedance.sdk.openadsdk.api.factory.IADTypeLoaderFactory
 *  com.bytedance.sdk.openadsdk.api.factory.SDKTypeConfig
 *  com.bytedance.sdk.openadsdk.api.model.PAGErrorModel
 *  com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdInteractionCallback
 *  com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdInteractionListener
 *  com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdLoadListener
 *  java.lang.Object
 *  java.lang.String
 *  java.util.List
 */
package com.bytedance.sdk.openadsdk.api.nativeAd;

import android.view.View;
import android.view.ViewGroup;
import com.bytedance.sdk.openadsdk.api.PAGClientBidding;
import com.bytedance.sdk.openadsdk.api.PangleAd;
import com.bytedance.sdk.openadsdk.api.factory.IADLoader;
import com.bytedance.sdk.openadsdk.api.factory.IADTypeLoaderFactory;
import com.bytedance.sdk.openadsdk.api.factory.ISDKTypeFactory;
import com.bytedance.sdk.openadsdk.api.factory.SDKTypeConfig;
import com.bytedance.sdk.openadsdk.api.model.PAGErrorModel;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdData;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdInteractionCallback;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdInteractionListener;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdLoadCallback;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdLoadListener;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeRequest;
import java.util.List;

public abstract class PAGNativeAd
implements PAGClientBidding,
PangleAd {
    public static void loadAd(String string, PAGNativeRequest pAGNativeRequest, final PAGNativeAdLoadCallback pAGNativeAdLoadCallback) {
        ISDKTypeFactory iSDKTypeFactory = SDKTypeConfig.getSdkTypeFactory();
        if (iSDKTypeFactory == null) {
            pAGNativeAdLoadCallback.onError(new PAGErrorModel(5000, "SDK load ad factory should not be null"));
            return;
        }
        iSDKTypeFactory.createADTypeLoaderFactory(string).createNativeAdLoader().loadAd(string, pAGNativeRequest, new PAGNativeAdLoadListener(){

            public void onAdLoaded(PAGNativeAd pAGNativeAd) {
                pAGNativeAdLoadCallback.onAdLoaded((Object)pAGNativeAd);
            }

            public void onError(int n2, String string) {
                pAGNativeAdLoadCallback.onError(new PAGErrorModel(n2, string));
            }
        });
    }

    public static void loadAd(String string, PAGNativeRequest pAGNativeRequest, PAGNativeAdLoadListener pAGNativeAdLoadListener) {
        ISDKTypeFactory iSDKTypeFactory = SDKTypeConfig.getSdkTypeFactory();
        if (iSDKTypeFactory == null) {
            pAGNativeAdLoadListener.onError(5000, "SDK load ad factory should not be null");
            return;
        }
        iSDKTypeFactory.createADTypeLoaderFactory(string).createNativeAdLoader().loadAd(string, pAGNativeRequest, pAGNativeAdLoadListener);
    }

    public abstract PAGNativeAdData getNativeAdData();

    public abstract void registerViewForInteraction(ViewGroup var1, List<View> var2, List<View> var3, View var4, PAGNativeAdInteractionCallback var5);

    public abstract void registerViewForInteraction(ViewGroup var1, List<View> var2, List<View> var3, View var4, PAGNativeAdInteractionListener var5);

    public abstract void showPrivacyActivity();

}

