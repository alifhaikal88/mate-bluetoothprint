/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.net.URL
 *  java.util.List
 */
package com.bytedance.sdk.component.b.a.a.a;

import android.text.TextUtils;
import com.bytedance.sdk.component.b.a.a.a.a;
import com.bytedance.sdk.component.b.a.a.a.d;
import com.bytedance.sdk.component.b.a.b;
import com.bytedance.sdk.component.b.a.g;
import com.bytedance.sdk.component.b.a.j;
import com.bytedance.sdk.component.b.a.l;
import java.net.URL;
import java.util.List;

public class c
extends j {
    public d h = new d();

    public c(j.a a2) {
        super(a2);
    }

    @Override
    public b a(l l2) {
        l2.a(this);
        if (l2 != null && l2.b() != null && l2.b().a() != null && !TextUtils.isEmpty((CharSequence)l2.b().a().toString())) {
            a a2 = new a(l2, this.h);
            this.h.c().add((Object)a2);
            return a2;
        }
        return null;
    }

    @Override
    public com.bytedance.sdk.component.b.a.d a() {
        return this.h;
    }
}

