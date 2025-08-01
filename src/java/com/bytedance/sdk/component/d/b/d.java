/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.bytedance.sdk.component.d.f
 *  com.bytedance.sdk.component.d.g
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Map
 */
package com.bytedance.sdk.component.d.b;

import com.bytedance.sdk.component.d.f;
import com.bytedance.sdk.component.d.g;
import java.util.Map;

public class d<T>
implements f {
    Map<String, String> a;
    private int b;
    private T c;
    private String d;
    private g e;

    public d(int n2, T t2, String string2) {
        this.b = n2;
        this.c = t2;
        this.d = string2;
    }

    public d(int n2, T t2, String string2, Map<String, String> map) {
        this(n2, t2, string2);
        this.a = map;
    }

    public g a() {
        return this.e;
    }

    public void a(g g2) {
        this.e = g2;
    }

    public int b() {
        return this.b;
    }

    public T c() {
        return this.c;
    }

    public String d() {
        return this.d;
    }

    public Map<String, String> e() {
        return this.a;
    }
}

