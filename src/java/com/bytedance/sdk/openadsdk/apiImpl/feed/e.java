/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdLoadListener
 *  com.bytedance.sdk.openadsdk.utils.aa
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 */
package com.bytedance.sdk.openadsdk.apiImpl.feed;

import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdLoadListener;
import com.bytedance.sdk.openadsdk.utils.aa;

public class e
implements PAGNativeAdLoadListener {
    private final PAGNativeAdLoadListener a;

    public e(PAGNativeAdLoadListener pAGNativeAdLoadListener) {
        this.a = pAGNativeAdLoadListener;
    }

    public void a(final PAGNativeAd pAGNativeAd) {
        if (this.a == null) {
            return;
        }
        aa.a((Runnable)new Runnable(){

            public void run() {
                e.this.a.onAdLoaded((Object)pAGNativeAd);
            }
        });
    }

    public /* synthetic */ void onAdLoaded(Object object) {
        this.a((PAGNativeAd)object);
    }

    public void onError(final int n2, final String string) {
        if (this.a == null) {
            return;
        }
        if (string == null) {
            string = "Unknown exception.";
        }
        aa.a((Runnable)new Runnable(){

            public void run() {
                e.this.a.onError(n2, string);
            }
        });
    }

}

