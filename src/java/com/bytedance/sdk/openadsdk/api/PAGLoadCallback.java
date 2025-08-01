/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 */
package com.bytedance.sdk.openadsdk.api;

import com.bytedance.sdk.openadsdk.api.model.PAGErrorModel;

public interface PAGLoadCallback<Ad> {
    public void onAdLoaded(Ad var1);

    public void onError(PAGErrorModel var1);
}

