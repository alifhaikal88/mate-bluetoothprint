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
package com.bytedance.sdk.openadsdk.component.reward;

import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAd;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdLoadListener;
import com.bytedance.sdk.openadsdk.utils.aa;

public class g
implements PAGRewardedAdLoadListener {
    final PAGRewardedAdLoadListener a;

    public g(PAGRewardedAdLoadListener pAGRewardedAdLoadListener) {
        this.a = pAGRewardedAdLoadListener;
    }

    public void a(final PAGRewardedAd pAGRewardedAd) {
        if (this.a != null) {
            aa.a((Runnable)new Runnable(){

                public void run() {
                    if (g.this.a != null) {
                        g.this.a.onAdLoaded((Object)pAGRewardedAd);
                    }
                }
            });
        }
    }

    public /* synthetic */ void onAdLoaded(Object object) {
        this.a((PAGRewardedAd)object);
    }

    public void onError(final int n2, final String string) {
        if (this.a != null) {
            aa.a((Runnable)new Runnable(){

                public void run() {
                    if (g.this.a != null) {
                        g.this.a.onError(n2, string);
                    }
                }
            });
        }
    }

}

