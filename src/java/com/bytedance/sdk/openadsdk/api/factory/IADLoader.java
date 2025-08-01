/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.bytedance.sdk.openadsdk.api.PAGRequest
 *  com.bytedance.sdk.openadsdk.common.b
 *  java.lang.Object
 *  java.lang.String
 */
package com.bytedance.sdk.openadsdk.api.factory;

import com.bytedance.sdk.openadsdk.api.PAGRequest;
import com.bytedance.sdk.openadsdk.common.b;

public interface IADLoader<R extends PAGRequest, L extends b> {
    public void loadAd(String var1, R var2, L var3);
}

