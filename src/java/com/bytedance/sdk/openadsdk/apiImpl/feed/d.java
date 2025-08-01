/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.view.View
 *  java.lang.Object
 *  java.lang.String
 */
package com.bytedance.sdk.openadsdk.apiImpl.feed;

import android.view.View;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGImageItem;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGMediaView;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdData;
import com.bytedance.sdk.openadsdk.apiImpl.feed.a;
import com.bytedance.sdk.openadsdk.core.model.q;

public class d
implements PAGNativeAdData {
    private final a a;

    public d(a a2) {
        this.a = a2;
    }

    @Override
    public View getAdChoicesView() {
        a a2 = this.a;
        if (a2 != null) {
            return a2.k();
        }
        return null;
    }

    @Override
    public View getAdLogoView() {
        a a2 = this.a;
        if (a2 != null) {
            return a2.j();
        }
        return null;
    }

    @Override
    public String getButtonText() {
        a a2 = this.a;
        if (a2 != null) {
            return a2.f();
        }
        return null;
    }

    @Override
    public String getDescription() {
        a a2 = this.a;
        if (a2 != null) {
            return a2.e();
        }
        return null;
    }

    @Override
    public PAGImageItem getIcon() {
        a a2 = this.a;
        if (a2 != null) {
            return a2.c();
        }
        return null;
    }

    @Override
    public PAGNativeAdData.PAGNativeMediaType getMediaType() {
        if (q.c(this.a.a)) {
            return PAGNativeAdData.PAGNativeMediaType.PAGNativeMediaTypeVideo;
        }
        return PAGNativeAdData.PAGNativeMediaType.PAGNativeMediaTypeImage;
    }

    @Override
    public PAGMediaView getMediaView() {
        a a2 = this.a;
        if (a2 != null) {
            return a2.g();
        }
        return null;
    }

    @Override
    public String getTitle() {
        a a2 = this.a;
        if (a2 != null) {
            return a2.d();
        }
        return null;
    }
}

