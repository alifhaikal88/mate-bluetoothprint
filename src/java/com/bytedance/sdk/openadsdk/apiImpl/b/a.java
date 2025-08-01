/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 */
package com.bytedance.sdk.openadsdk.apiImpl.b;

import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAd;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdLoadListener;
import com.bytedance.sdk.openadsdk.utils.aa;

public class a
implements PAGInterstitialAdLoadListener {
    private final PAGInterstitialAdLoadListener a;

    public a(PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener) {
        this.a = pAGInterstitialAdLoadListener;
    }

    public void a(final PAGInterstitialAd pAGInterstitialAd) {
        if (this.a == null) {
            return;
        }
        aa.a(new Runnable(){

            public void run() {
                if (a.this.a != null) {
                    a.this.a.onAdLoaded((Object)pAGInterstitialAd);
                }
            }
        });
    }

    @Override
    public /* synthetic */ void onAdLoaded(Object object) {
        this.a((PAGInterstitialAd)object);
    }

    @Override
    public void onError(final int n2, final String string2) {
        if (this.a == null) {
            return;
        }
        if (string2 == null) {
            string2 = "Unknown exception.";
        }
        aa.a(new Runnable(){

            public void run() {
                if (a.this.a != null) {
                    a.this.a.onError(n2, string2);
                }
            }
        });
    }

}

