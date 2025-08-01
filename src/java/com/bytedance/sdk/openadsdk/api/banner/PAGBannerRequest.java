/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.bytedance.sdk.openadsdk.api.PAGRequest
 *  com.bytedance.sdk.openadsdk.api.banner.PAGBannerSize
 */
package com.bytedance.sdk.openadsdk.api.banner;

import com.bytedance.sdk.openadsdk.api.PAGRequest;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerSize;

public class PAGBannerRequest
extends PAGRequest {
    private PAGBannerSize a;

    public PAGBannerRequest(PAGBannerSize pAGBannerSize) {
        this.a = pAGBannerSize;
    }

    public PAGBannerSize getAdSize() {
        return this.a;
    }

    public void setAdSize(PAGBannerSize pAGBannerSize) {
        this.a = pAGBannerSize;
    }
}

