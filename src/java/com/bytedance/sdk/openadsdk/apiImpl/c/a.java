/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAd
 *  com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAdLoadListener
 *  com.bytedance.sdk.openadsdk.utils.aa
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 */
package com.bytedance.sdk.openadsdk.apiImpl.c;

import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAd;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAdLoadListener;
import com.bytedance.sdk.openadsdk.utils.aa;

public class a
implements PAGAppOpenAdLoadListener {
    private final PAGAppOpenAdLoadListener a;

    public a(PAGAppOpenAdLoadListener pAGAppOpenAdLoadListener) {
        this.a = pAGAppOpenAdLoadListener;
    }

    public void a(final PAGAppOpenAd pAGAppOpenAd) {
        if (this.a == null) {
            return;
        }
        aa.a((Runnable)new Runnable(){

            public void run() {
                if (a.this.a != null) {
                    a.this.a.onAdLoaded((Object)pAGAppOpenAd);
                }
            }
        });
    }

    public /* synthetic */ void onAdLoaded(Object object) {
        this.a((PAGAppOpenAd)object);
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
                if (a.this.a != null) {
                    a.this.a.onError(n2, string);
                }
            }
        });
    }

}

