/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAd
 *  com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdLoadListener
 *  com.bytedance.sdk.openadsdk.utils.aa
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 */
package com.bytedance.sdk.openadsdk.component.c;

import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAd;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdLoadListener;
import com.bytedance.sdk.openadsdk.utils.aa;

public class b
implements PAGInterstitialAdLoadListener {
    final PAGInterstitialAdLoadListener a;

    public b(PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener) {
        this.a = pAGInterstitialAdLoadListener;
    }

    public void a(final PAGInterstitialAd pAGInterstitialAd) {
        if (this.a != null) {
            aa.a((Runnable)new Runnable(){

                public void run() {
                    if (b.this.a != null) {
                        b.this.a.onAdLoaded((Object)pAGInterstitialAd);
                    }
                }
            });
        }
    }

    public /* synthetic */ void onAdLoaded(Object object) {
        this.a((PAGInterstitialAd)object);
    }

    public void onError(final int n2, final String string) {
        if (this.a != null) {
            aa.a((Runnable)new Runnable(){

                public void run() {
                    if (b.this.a != null) {
                        b.this.a.onError(n2, string);
                    }
                }
            });
        }
    }

}

