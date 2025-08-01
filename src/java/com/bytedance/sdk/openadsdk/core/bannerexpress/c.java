/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.view.View
 *  android.view.View$OnAttachStateChangeListener
 */
package com.bytedance.sdk.openadsdk.core.bannerexpress;

import android.content.Context;
import android.view.View;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.core.bannerexpress.BannerExpressVideoView;
import com.bytedance.sdk.openadsdk.core.bannerexpress.BannerExpressView;
import com.bytedance.sdk.openadsdk.core.bannerexpress.a;
import com.bytedance.sdk.openadsdk.core.model.q;

public class c
extends a {
    public c(Context context, q q2, AdSlot adSlot) {
        super(context, q2, adSlot);
    }

    @Override
    public void a(Context context, q q2, AdSlot adSlot) {
        this.a = new BannerExpressVideoView(context, q2, adSlot);
        this.a.addOnAttachStateChangeListener(this.f);
    }

    public com.bytedance.sdk.openadsdk.multipro.b.a c() {
        if (this.a != null) {
            return ((BannerExpressVideoView)this.a).getVideoModel();
        }
        return null;
    }
}

