/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  com.bytedance.sdk.openadsdk.api.factory.IADTypeLoaderFactory
 *  com.bytedance.sdk.openadsdk.api.factory.SDKTypeConfig
 *  com.bytedance.sdk.openadsdk.api.model.PAGErrorModel
 *  java.lang.Object
 *  java.lang.String
 */
package com.bytedance.sdk.openadsdk.api.open;

import android.app.Activity;
import com.bytedance.sdk.openadsdk.api.PAGClientBidding;
import com.bytedance.sdk.openadsdk.api.PangleAd;
import com.bytedance.sdk.openadsdk.api.factory.IADLoader;
import com.bytedance.sdk.openadsdk.api.factory.IADTypeLoaderFactory;
import com.bytedance.sdk.openadsdk.api.factory.ISDKTypeFactory;
import com.bytedance.sdk.openadsdk.api.factory.SDKTypeConfig;
import com.bytedance.sdk.openadsdk.api.model.PAGErrorModel;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAdInteractionCallback;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAdInteractionListener;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAdLoadCallback;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAdLoadListener;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenRequest;

public abstract class PAGAppOpenAd
implements PAGClientBidding,
PangleAd {
    public static void loadAd(String string, PAGAppOpenRequest pAGAppOpenRequest, final PAGAppOpenAdLoadCallback pAGAppOpenAdLoadCallback) {
        ISDKTypeFactory iSDKTypeFactory = SDKTypeConfig.getSdkTypeFactory();
        if (iSDKTypeFactory == null) {
            pAGAppOpenAdLoadCallback.onError(new PAGErrorModel(5000, "SDK load ad factory should not be null"));
            return;
        }
        iSDKTypeFactory.createADTypeLoaderFactory(string).createOpenAdLoader().loadAd(string, pAGAppOpenRequest, new PAGAppOpenAdLoadListener(){

            @Override
            public void onAdLoaded(PAGAppOpenAd pAGAppOpenAd) {
                pAGAppOpenAdLoadCallback.onAdLoaded((Object)pAGAppOpenAd);
            }

            @Override
            public void onError(int n2, String string) {
                pAGAppOpenAdLoadCallback.onError(new PAGErrorModel(n2, string));
            }
        });
    }

    public static void loadAd(String string, PAGAppOpenRequest pAGAppOpenRequest, PAGAppOpenAdLoadListener pAGAppOpenAdLoadListener) {
        ISDKTypeFactory iSDKTypeFactory = SDKTypeConfig.getSdkTypeFactory();
        if (iSDKTypeFactory == null) {
            pAGAppOpenAdLoadListener.onError(5000, "SDK load ad factory should not be null");
            return;
        }
        iSDKTypeFactory.createADTypeLoaderFactory(string).createOpenAdLoader().loadAd(string, pAGAppOpenRequest, pAGAppOpenAdLoadListener);
    }

    public abstract void setAdInteractionCallback(PAGAppOpenAdInteractionCallback var1);

    public abstract void setAdInteractionListener(PAGAppOpenAdInteractionListener var1);

    public abstract void show(Activity var1);

}

