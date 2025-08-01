/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 */
package com.bytedance.sdk.openadsdk.api.banner;

import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdInteractionListener;
import com.bytedance.sdk.openadsdk.api.model.PAGErrorModel;

public abstract class PAGBannerAdInteractionCallback
implements PAGBannerAdInteractionListener {
    @Override
    public void onAdClicked() {
    }

    @Override
    public void onAdDismissed() {
    }

    public void onAdShowFailed(PAGErrorModel pAGErrorModel) {
    }

    @Override
    public void onAdShowed() {
    }
}

