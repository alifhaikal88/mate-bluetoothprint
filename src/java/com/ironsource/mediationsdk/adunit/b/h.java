/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  java.lang.Boolean
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.util.HashMap
 *  java.util.Map
 */
package com.ironsource.mediationsdk.adunit.b;

import android.text.TextUtils;
import com.ironsource.mediationsdk.adunit.b.b;
import com.ironsource.mediationsdk.adunit.b.d;
import com.ironsource.mediationsdk.adunit.b.f;
import java.util.HashMap;
import java.util.Map;

public final class h
extends f {
    public h(d d2) {
        super(d2);
    }

    public final void a() {
        HashMap hashMap = new HashMap();
        this.a(b.f, (Map<String, Object>)hashMap);
    }

    public final void a(int n2) {
        HashMap hashMap = new HashMap();
        hashMap.put((Object)"sessionDepth", (Object)n2);
        this.a(b.S, (Map<String, Object>)hashMap);
    }

    public final void a(long l2) {
        HashMap hashMap = new HashMap();
        hashMap.put((Object)"duration", (Object)l2);
        this.a(b.h, (Map<String, Object>)hashMap);
    }

    public final void a(long l2, int n2) {
        HashMap hashMap = new HashMap();
        hashMap.put((Object)"duration", (Object)l2);
        hashMap.put((Object)"errorCode", (Object)n2);
        this.a(b.i, (Map<String, Object>)hashMap);
    }

    public final void a(long l2, int n2, String string2) {
        HashMap hashMap = new HashMap();
        hashMap.put((Object)"duration", (Object)l2);
        hashMap.put((Object)"errorCode", (Object)n2);
        if (!TextUtils.isEmpty((CharSequence)string2)) {
            hashMap.put((Object)"reason", (Object)string2);
        }
        this.a(b.j, (Map<String, Object>)hashMap);
    }

    public final void a(long l2, boolean bl) {
        HashMap hashMap = new HashMap();
        hashMap.put((Object)"duration", (Object)l2);
        if (bl) {
            hashMap.put((Object)"publisherLoad", (Object)Boolean.TRUE);
        }
        this.a(b.g, (Map<String, Object>)hashMap);
    }

    public final void a(boolean bl) {
        HashMap hashMap = new HashMap();
        if (bl) {
            hashMap.put((Object)"publisherLoad", (Object)Boolean.TRUE);
        }
        this.a(b.e, (Map<String, Object>)hashMap);
    }

    public final void a(boolean bl, long l2, boolean bl2) {
        HashMap hashMap = new HashMap();
        hashMap.put((Object)"duration", (Object)l2);
        if (bl2) {
            hashMap.put((Object)"errorCode", (Object)1057);
            hashMap.put((Object)"reason", (Object)"loaded ads are expired");
        }
        b b2 = bl ? b.B : b.C;
        this.a(b2, (Map<String, Object>)hashMap);
    }

    public final void b(int n2) {
        HashMap hashMap = new HashMap();
        hashMap.put((Object)"errorCode", (Object)n2);
        this.a(b.T, (Map<String, Object>)hashMap);
    }

    public final void b(long l2, int n2) {
        HashMap hashMap = new HashMap();
        hashMap.put((Object)"duration", (Object)l2);
        hashMap.put((Object)"errorCode", (Object)n2);
        this.a(b.l, (Map<String, Object>)hashMap);
    }

    public final void b(long l2, int n2, String string2) {
        HashMap hashMap = new HashMap();
        hashMap.put((Object)"duration", (Object)l2);
        hashMap.put((Object)"errorCode", (Object)n2);
        if (!TextUtils.isEmpty((CharSequence)string2)) {
            hashMap.put((Object)"reason", (Object)string2);
        }
        this.a(b.k, (Map<String, Object>)hashMap);
    }

    public final void c(long l2, int n2) {
        HashMap hashMap = new HashMap();
        hashMap.put((Object)"duration", (Object)l2);
        hashMap.put((Object)"errorCode", (Object)n2);
        this.a(b.m, (Map<String, Object>)hashMap);
    }
}

