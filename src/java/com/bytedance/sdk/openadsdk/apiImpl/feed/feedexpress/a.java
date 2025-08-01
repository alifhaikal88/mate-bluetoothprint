/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  java.lang.String
 */
package com.bytedance.sdk.openadsdk.apiImpl.feed.feedexpress;

import android.content.Context;
import com.bykv.vk.openvk.component.video.api.d.c;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.apiImpl.feed.feedexpress.b;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressVideoView;
import com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView;

public class a
extends b {
    public a(Context context, q q2, AdSlot adSlot) {
        super(context, q2, adSlot);
    }

    @Override
    protected void a() {
        this.j = new NativeExpressVideoView(this.h, this.b, this.i, this.k);
        this.a.a(((NativeExpressVideoView)this.j).getVideoController());
        this.c();
    }

    public com.bytedance.sdk.openadsdk.multipro.b.a b() {
        if (this.j != null) {
            return ((NativeExpressVideoView)this.j).getVideoModel();
        }
        return null;
    }
}

