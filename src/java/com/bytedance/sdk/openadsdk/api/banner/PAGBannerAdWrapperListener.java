/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.view.View
 *  java.lang.Object
 *  java.lang.String
 */
package com.bytedance.sdk.openadsdk.api.banner;

import android.view.View;

public interface PAGBannerAdWrapperListener {
    public void onAdClicked(View var1, int var2);

    public void onAdDismissed();

    public void onAdShow(View var1, int var2);

    public void onRenderFail(View var1, String var2, int var3);

    public void onRenderSuccess(View var1, float var2, float var3);
}

