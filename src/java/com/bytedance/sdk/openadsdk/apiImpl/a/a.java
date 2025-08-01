/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.bytedance.sdk.openadsdk.api.banner.PAGBannerAd
 *  com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdLoadListener
 *  com.bytedance.sdk.openadsdk.utils.aa
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 */
package com.bytedance.sdk.openadsdk.apiImpl.a;

import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAd;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdLoadListener;
import com.bytedance.sdk.openadsdk.utils.aa;

public class a
implements PAGBannerAdLoadListener {
    private final PAGBannerAdLoadListener a;

    public a(PAGBannerAdLoadListener pAGBannerAdLoadListener) {
        this.a = pAGBannerAdLoadListener;
    }

    public void a(final PAGBannerAd pAGBannerAd) {
        if (this.a == null) {
            return;
        }
        aa.a((Runnable)new Runnable(){

            public void run() {
                a.this.a.onAdLoaded((Object)pAGBannerAd);
            }
        });
    }

    public /* synthetic */ void onAdLoaded(Object object) {
        this.a((PAGBannerAd)object);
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
                a.this.a.onError(n2, string);
            }
        });
    }

}

