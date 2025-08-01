/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAd
 *  com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdLoadListener
 *  com.bytedance.sdk.openadsdk.utils.aa
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 */
package com.bytedance.sdk.openadsdk.apiImpl.d;

import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAd;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdLoadListener;
import com.bytedance.sdk.openadsdk.utils.aa;

public class b
implements PAGRewardedAdLoadListener {
    private final PAGRewardedAdLoadListener a;

    public b(PAGRewardedAdLoadListener pAGRewardedAdLoadListener) {
        this.a = pAGRewardedAdLoadListener;
    }

    public void a(final PAGRewardedAd pAGRewardedAd) {
        if (this.a == null) {
            return;
        }
        aa.a((Runnable)new Runnable(){

            public void run() {
                if (b.this.a != null) {
                    b.this.a.onAdLoaded((Object)pAGRewardedAd);
                }
            }
        });
    }

    public /* synthetic */ void onAdLoaded(Object object) {
        this.a((PAGRewardedAd)object);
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
                if (b.this.a != null) {
                    b.this.a.onError(n2, string);
                }
            }
        });
    }

}

