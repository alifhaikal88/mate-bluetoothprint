/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.text.TextUtils
 *  android.webkit.WebView
 *  java.lang.CharSequence
 *  java.lang.IllegalArgumentException
 *  java.lang.Object
 *  java.lang.String
 *  java.util.LinkedHashSet
 *  java.util.Set
 */
package com.bytedance.sdk.component.a;

import android.content.Context;
import android.text.TextUtils;
import android.webkit.WebView;
import com.bytedance.sdk.component.a.a;
import com.bytedance.sdk.component.a.h;
import com.bytedance.sdk.component.a.k;
import com.bytedance.sdk.component.a.l;
import com.bytedance.sdk.component.a.m;
import com.bytedance.sdk.component.a.n;
import com.bytedance.sdk.component.a.r;
import java.util.LinkedHashSet;
import java.util.Set;

public class j {
    WebView a;
    a b;
    String c = "IESJSBridge";
    h d;
    Context e;
    boolean f;
    boolean g;
    boolean h;
    m i;
    n j;
    String k = "host";
    final Set<String> l = new LinkedHashSet();
    final Set<String> m = new LinkedHashSet();
    boolean n;
    boolean o;
    k.b p;

    j() {
    }

    j(WebView webView) {
        this.a = webView;
    }

    private void c() {
        if (!(this.a == null && !this.n && this.b == null || TextUtils.isEmpty((CharSequence)this.c) && this.a != null || this.d == null)) {
            return;
        }
        throw new IllegalArgumentException("Requested arguments aren't set properly when building JsBridge.");
    }

    public j a() {
        this.o = true;
        return this;
    }

    public j a(a a2) {
        this.b = a2;
        return this;
    }

    public j a(l l2) {
        this.d = h.a(l2);
        return this;
    }

    public j a(String string2) {
        this.c = string2;
        return this;
    }

    public j a(boolean bl) {
        this.f = bl;
        return this;
    }

    public j b(boolean bl) {
        this.g = bl;
        return this;
    }

    public r b() {
        this.c();
        return new r(this);
    }
}

