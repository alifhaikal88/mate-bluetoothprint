/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.view.View
 *  com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd
 *  com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdInteractionListener
 *  com.bytedance.sdk.openadsdk.apiImpl.feed.f
 *  com.bytedance.sdk.openadsdk.utils.aa
 *  java.lang.Object
 *  java.lang.Runnable
 */
package com.bytedance.sdk.openadsdk.apiImpl.feed;

import android.view.View;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdInteractionListener;
import com.bytedance.sdk.openadsdk.apiImpl.feed.f;
import com.bytedance.sdk.openadsdk.utils.aa;

public class g
implements f {
    private final PAGNativeAdInteractionListener a;

    public g(PAGNativeAdInteractionListener pAGNativeAdInteractionListener) {
        this.a = pAGNativeAdInteractionListener;
    }

    public void a() {
        aa.a((Runnable)new Runnable(){

            public void run() {
                if (g.this.a != null) {
                    g.this.a.onAdDismissed();
                }
            }
        });
    }

    public void a(View view, PAGNativeAd pAGNativeAd) {
        aa.a((Runnable)new Runnable(){

            public void run() {
                if (g.this.a != null) {
                    g.this.a.onAdClicked();
                }
            }
        });
    }

    public void a(PAGNativeAd pAGNativeAd) {
        aa.a((Runnable)new Runnable(){

            public void run() {
                if (g.this.a != null) {
                    g.this.a.onAdShowed();
                }
            }
        });
    }

    public void b(View view, PAGNativeAd pAGNativeAd) {
        aa.a((Runnable)new Runnable(){

            public void run() {
                if (g.this.a != null) {
                    g.this.a.onAdClicked();
                }
            }
        });
    }

    public boolean b() {
        return this.a != null;
    }

}

