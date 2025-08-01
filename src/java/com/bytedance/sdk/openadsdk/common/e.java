/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.view.View
 *  java.lang.Object
 *  java.lang.String
 */
package com.bytedance.sdk.openadsdk.common;

import android.content.Context;
import android.view.View;
import com.bytedance.sdk.openadsdk.core.model.n;
import com.bytedance.sdk.openadsdk.core.model.p;

public abstract class e {
    protected final n b;
    protected String c;
    protected String[] d;
    protected View e;
    protected Context f;
    protected p g;

    public e(Context context, String string, String[] arrstring, n n2, p p2) {
        this.c = string;
        this.d = arrstring;
        this.f = context;
        this.b = n2;
        this.g = p2;
        this.a();
    }

    protected abstract void a();

    public abstract void a(int var1);

    public abstract void b();

    public abstract void c();

    public void d() {
        this.c();
        this.e = null;
        this.f = null;
    }

    public View e() {
        return this.e;
    }
}

