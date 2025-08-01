/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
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

public final class i
extends f {
    public i(d d2) {
        super(d2);
    }

    public final void a() {
        HashMap hashMap = new HashMap();
        this.a(b.D, (Map<String, Object>)hashMap);
    }

    public final void a(long l2) {
        HashMap hashMap = new HashMap();
        hashMap.put((Object)"duration", (Object)l2);
        this.a(b.E, (Map<String, Object>)hashMap);
    }

    public final void a(String string2) {
        HashMap hashMap = new HashMap();
        if (!TextUtils.isEmpty((CharSequence)string2)) {
            hashMap.put((Object)"reason", (Object)string2);
        }
        this.a(b.F, (Map<String, Object>)hashMap);
    }

    public final void a(Map<String, Object> map) {
        HashMap hashMap = new HashMap();
        if (map != null && !map.isEmpty()) {
            hashMap.putAll(map);
        }
        this.a(b.G, (Map<String, Object>)hashMap);
    }

    public final void a(Map<String, Object> map, long l2) {
        HashMap hashMap = new HashMap();
        hashMap.put((Object)"duration", (Object)l2);
        if (map != null && !map.isEmpty()) {
            hashMap.putAll(map);
        }
        this.a(b.H, (Map<String, Object>)hashMap);
    }

    public final void a(Map<String, Object> map, long l2, String string2) {
        HashMap hashMap = new HashMap();
        hashMap.put((Object)"duration", (Object)l2);
        if (!TextUtils.isEmpty((CharSequence)string2)) {
            hashMap.put((Object)"reason", (Object)string2);
        }
        if (map != null && !map.isEmpty()) {
            hashMap.putAll(map);
        }
        this.a(b.I, (Map<String, Object>)hashMap);
    }

    public final void b(Map<String, Object> map, long l2) {
        HashMap hashMap = new HashMap();
        hashMap.put((Object)"duration", (Object)l2);
        if (map != null && !map.isEmpty()) {
            hashMap.putAll(map);
        }
        this.a(b.J, (Map<String, Object>)hashMap);
    }
}

