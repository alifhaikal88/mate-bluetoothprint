/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  com.bytedance.sdk.component.d.c.f
 *  com.bytedance.sdk.component.d.d.g
 *  com.bytedance.sdk.component.d.i
 *  com.bytedance.sdk.component.d.l
 *  java.lang.CharSequence
 *  java.lang.String
 */
package com.bytedance.sdk.component.d.d;

import android.text.TextUtils;
import com.bytedance.sdk.component.d.c.f;
import com.bytedance.sdk.component.d.d.a;
import com.bytedance.sdk.component.d.d.g;
import com.bytedance.sdk.component.d.d.i;
import com.bytedance.sdk.component.d.l;

public class c
extends a {
    @Override
    public String a() {
        return "generate_key";
    }

    @Override
    public void a(com.bytedance.sdk.component.d.c.c c2) {
        if (TextUtils.isEmpty((CharSequence)c2.e())) {
            l l2 = c2.r().d();
            c2.b(l2.a((com.bytedance.sdk.component.d.i)c2));
            c2.a(l2.b((com.bytedance.sdk.component.d.i)c2));
        }
        c2.a((i)new g());
    }
}

