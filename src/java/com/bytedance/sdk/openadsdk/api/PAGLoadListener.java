/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.bytedance.sdk.openadsdk.common.b
 *  java.lang.Object
 *  java.lang.String
 */
package com.bytedance.sdk.openadsdk.api;

import com.bytedance.sdk.openadsdk.common.b;

public interface PAGLoadListener<Ad>
extends b {
    public void onAdLoaded(Ad var1);

    public void onError(int var1, String var2);
}

