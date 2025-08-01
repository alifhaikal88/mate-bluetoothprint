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
import com.bytedance.sdk.openadsdk.TTClientBidding;
import com.bytedance.sdk.openadsdk.component.reward.f;
import com.bytedance.sdk.openadsdk.core.model.a;

class n
implements TTClientBidding {
    private final f a;

    n(Context context, a a2) {
        this.a = new f(context, a2);
    }

    public f a() {
        return this.a;
    }

    public void a(boolean bl) {
        this.a.a(bl);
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

