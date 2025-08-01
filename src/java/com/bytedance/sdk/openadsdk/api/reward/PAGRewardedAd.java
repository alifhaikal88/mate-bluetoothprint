/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  com.bytedance.sdk.openadsdk.api.PangleAd
 *  com.bytedance.sdk.openadsdk.api.factory.IADTypeLoaderFactory
 *  com.bytedance.sdk.openadsdk.api.factory.SDKTypeConfig
 *  com.bytedance.sdk.openadsdk.api.model.PAGErrorModel
 *  com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdInteractionListener
 *  com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdLoadListener
 *  com.bytedance.sdk.openadsdk.api.reward.PAGRewardedRequest
 *  java.lang.Object
 *  java.lang.String
 */
package com.bytedance.sdk.openadsdk.api.reward;

import android.app.Activity;
import com.bytedance.sdk.openadsdk.api.PAGClientBidding;
import com.bytedance.sdk.openadsdk.api.PangleAd;
import com.bytedance.sdk.openadsdk.api.factory.IADLoader;
import com.bytedance.sdk.openadsdk.api.factory.IADTypeLoaderFactory;
import com.bytedance.sdk.openadsdk.api.factory.ISDKTypeFactory;
import com.bytedance.sdk.openadsdk.api.factory.SDKTypeConfig;
import com.bytedance.sdk.openadsdk.api.model.PAGErrorModel;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdInteractionCallback;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdInteractionListener;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdLoadCallback;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdLoadListener;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedRequest;

public abstract class PAGRewardedAd
implements PAGClientBidding,
PangleAd {
    public static void loadAd(String string, PAGRewardedRequest pAGRewardedRequest, final PAGRewardedAdLoadCallback pAGRewardedAdLoadCallback) {
        ISDKTypeFactory iSDKTypeFactory = SDKTypeConfig.getSdkTypeFactory();
        if (iSDKTypeFactory == null) {
            pAGRewardedAdLoadCallback.onError(new PAGErrorModel(5000, "SDK load ad factory should not be null"));
            return;
        }
        iSDKTypeFactory.createADTypeLoaderFactory(string).createRewardAdLoader().loadAd(string, pAGRewardedRequest, new PAGRewardedAdLoadListener(){

            public void onAdLoaded(PAGRewardedAd pAGRewardedAd) {
                pAGRewardedAdLoadCallback.onAdLoaded((Object)pAGRewardedAd);
            }

            public void onError(int n2, String string) {
                pAGRewardedAdLoadCallback.onError(new PAGErrorModel(n2, string));
            }
        });
    }

    public static void loadAd(String string, PAGRewardedRequest pAGRewardedRequest, PAGRewardedAdLoadListener pAGRewardedAdLoadListener) {
        ISDKTypeFactory iSDKTypeFactory = SDKTypeConfig.getSdkTypeFactory();
        if (iSDKTypeFactory == null) {
            pAGRewardedAdLoadListener.onError(5000, "SDK load ad factory should not be null");
            return;
        }
        iSDKTypeFactory.createADTypeLoaderFactory(string).createRewardAdLoader().loadAd(string, pAGRewardedRequest, pAGRewardedAdLoadListener);
    }

    public abstract void setAdInteractionCallback(PAGRewardedAdInteractionCallback var1);

    public abstract void setAdInteractionListener(PAGRewardedAdInteractionListener var1);

    public abstract void show(Activity var1);

}

