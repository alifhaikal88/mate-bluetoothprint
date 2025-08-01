/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdLoadListener
 *  com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdLoadListener
 *  com.bytedance.sdk.openadsdk.common.b
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 */
package com.bytedance.sdk.openadsdk;

import android.content.Context;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdLoadListener;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdLoadListener;
import com.bytedance.sdk.openadsdk.component.c.b;
import com.bytedance.sdk.openadsdk.component.reward.e;
import com.bytedance.sdk.openadsdk.component.reward.g;
import com.bytedance.sdk.openadsdk.component.reward.j;
import com.bytedance.sdk.openadsdk.component.reward.l;

public class TTC3Proxy {
    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    public static void a(Context var0) {
        try {
            l.a(var0).a();
            ** GOTO lbl-1000
        }
        catch (Throwable v0) {
            try lbl-1000: // 2 sources:
            {
                e.a(var0).a();
                return;
            }
            catch (Throwable v1) {}
        }
    }

    public static void loadFull(Context context, AdSlot adSlot, PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener) {
        adSlot.setDurationSlotType(8);
        e.a(context).a(adSlot, (com.bytedance.sdk.openadsdk.common.b)new b(pAGInterstitialAdLoadListener));
    }

    public static void loadReward(Context context, AdSlot adSlot, PAGRewardedAdLoadListener pAGRewardedAdLoadListener) {
        adSlot.setDurationSlotType(7);
        l.a(context).a(adSlot, (com.bytedance.sdk.openadsdk.common.b)new g(pAGRewardedAdLoadListener));
    }

    public static void verityPlayable(String string, int n2, String string2, String string3, String string4) {
        j.a(string, n2, string2, string3, string4);
    }
}

