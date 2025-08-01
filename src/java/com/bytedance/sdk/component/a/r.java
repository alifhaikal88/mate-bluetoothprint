/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.webkit.WebView
 *  java.lang.IllegalStateException
 *  java.lang.Object
 *  java.lang.RuntimeException
 *  java.lang.String
 *  java.util.ArrayList
 *  java.util.List
 */
package com.bytedance.sdk.component.a;

import android.webkit.WebView;
import com.bytedance.sdk.component.a.a;
import com.bytedance.sdk.component.a.d;
import com.bytedance.sdk.component.a.e;
import com.bytedance.sdk.component.a.g;
import com.bytedance.sdk.component.a.i;
import com.bytedance.sdk.component.a.j;
import com.bytedance.sdk.component.a.n;
import com.bytedance.sdk.component.a.o;
import com.bytedance.sdk.component.a.v;
import com.bytedance.sdk.component.a.w;
import com.bytedance.sdk.component.a.y;
import com.bytedance.sdk.component.a.z;
import java.util.ArrayList;
import java.util.List;

public class r {
    static w a;
    private final a b;
    private final WebView c;
    private final j d;
    private final List<n> e;
    private o f;
    private volatile boolean g;

    r(j j2) {
        w w2;
        ArrayList arrayList;
        this.e = arrayList = new ArrayList();
        this.g = false;
        this.d = j2;
        v v2 = j2.h && (w2 = a) != null ? w2.a(j2.k) : null;
        this.b = j2.a != null ? (j2.b == null ? new z() : j2.b) : j2.b;
        this.b.a(j2, v2);
        this.c = j2.a;
        arrayList.add((Object)j2.j);
        i.a(j2.f);
        y.a(j2.g);
    }

    public static j a(WebView webView) {
        return new j(webView);
    }

    private void b() {
        if (this.g) {
            i.a((RuntimeException)((Object)new IllegalStateException("JsBridge2 is already released!!!")));
        }
    }

    public r a(String string2, d.b b2) {
        return this.a(string2, null, b2);
    }

    public r a(String string2, e<?, ?> e2) {
        return this.a(string2, null, e2);
    }

    public r a(String string2, String string3, d.b b2) {
        this.b();
        this.b.g.a(string2, b2);
        o o2 = this.f;
        if (o2 != null) {
            o2.a(string2);
        }
        return this;
    }

    public r a(String string2, String string3, e<?, ?> e2) {
        this.b();
        this.b.g.a(string2, e2);
        o o2 = this.f;
        if (o2 != null) {
            o2.a(string2);
        }
        return this;
    }

    public void a() {
        if (this.g) {
            return;
        }
        this.b.b();
        this.g = true;
        for (n n2 : this.e) {
            if (n2 == null) continue;
            n2.a();
        }
    }
}

