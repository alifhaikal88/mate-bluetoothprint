/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.view.View
 *  java.lang.Object
 *  java.lang.String
 */
package com.bytedance.sdk.openadsdk.core.bannerexpress;

import android.view.View;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdInteractionListener;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdWrapperListener;

public class b
implements PAGBannerAdWrapperListener {
    private final PAGBannerAdInteractionListener a;

    public b(PAGBannerAdInteractionListener pAGBannerAdInteractionListener) {
        this.a = pAGBannerAdInteractionListener;
    }

    @Override
    public void onAdClicked(View view, int n2) {
        PAGBannerAdInteractionListener pAGBannerAdInteractionListener = this.a;
        if (pAGBannerAdInteractionListener != null) {
            pAGBannerAdInteractionListener.onAdClicked();
        }
    }

    @Override
    public void onAdDismissed() {
        PAGBannerAdInteractionListener pAGBannerAdInteractionListener = this.a;
        if (pAGBannerAdInteractionListener != null) {
            pAGBannerAdInteractionListener.onAdDismissed();
        }
    }

    @Override
    public void onAdShow(View view, int n2) {
        PAGBannerAdInteractionListener pAGBannerAdInteractionListener = this.a;
        if (pAGBannerAdInteractionListener != null) {
            pAGBannerAdInteractionListener.onAdShowed();
        }
    }

    @Override
    public void onRenderFail(View view, String string2, int n2) {
    }

    @Override
    public void onRenderSuccess(View view, float f2, float f3) {
    }
}

