/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.bytedance.sdk.openadsdk.api.model.PAGErrorModel
 *  java.lang.Object
 */
package com.bytedance.sdk.openadsdk.api.open;

import com.bytedance.sdk.openadsdk.api.model.PAGErrorModel;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAdInteractionListener;

public abstract class PAGAppOpenAdInteractionCallback
implements PAGAppOpenAdInteractionListener {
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

