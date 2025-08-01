/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  com.bytedance.sdk.openadsdk.TTClientBidding
 *  java.lang.Double
 *  java.lang.Object
 *  java.lang.String
 */
package com.bytedance.sdk.openadsdk.component.reward;

import android.content.Context;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.TTClientBidding;
import com.bytedance.sdk.openadsdk.component.reward.h;
import com.bytedance.sdk.openadsdk.core.model.a;

class o
implements TTClientBidding {
    private final h a;

    o(Context context, a a2, AdSlot adSlot) {
        this.a = new h(context, a2, adSlot);
    }

    public h a() {
        return this.a;
    }

    public void b() {
        this.a.a();
    }

    public void loss(Double d2, String string, String string2) {
        this.a.loss(d2, string, string2);
    }

    public void win(Double d2) {
        this.a.win(d2);
    }
}

