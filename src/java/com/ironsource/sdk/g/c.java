/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Boolean
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.String
 *  java.util.HashMap
 *  java.util.Map
 */
package com.ironsource.sdk.g;

import com.ironsource.sdk.a;
import com.ironsource.sdk.b;
import java.util.HashMap;
import java.util.Map;

public final class c {
    public String a;
    public String b;
    public int c;
    public Map<String, String> d;
    public int e;
    public boolean f;
    public com.ironsource.sdk.j.a g;
    public b h;

    public c(b b2) {
        String string2 = b2.b;
        String string3 = b2.c;
        HashMap hashMap = new HashMap();
        hashMap.put((Object)"instanceId", (Object)b2.b);
        hashMap.put((Object)"instanceName", (Object)b2.c);
        hashMap.put((Object)"rewarded", (Object)Boolean.toString((boolean)b2.a));
        hashMap.put((Object)"inAppBidding", (Object)Boolean.toString((boolean)b2.d));
        hashMap.put((Object)"isOneFlow", (Object)Boolean.toString((boolean)b2.h));
        hashMap.put((Object)"apiVersion", (Object)"2");
        a a2 = b2.e;
        String string4 = "0";
        String string5 = a2 != null ? Integer.toString((int)b2.e.a) : string4;
        hashMap.put((Object)"width", (Object)string5);
        if (b2.e != null) {
            string4 = Integer.toString((int)b2.e.b);
        }
        hashMap.put((Object)"height", (Object)string4);
        String string6 = b2.e != null ? b2.e.c : "";
        hashMap.put((Object)"label", (Object)string6);
        hashMap.put((Object)"isBanner", (Object)Boolean.toString((boolean)b2.a()));
        if (b2.f != null) {
            hashMap.putAll(b2.f);
        }
        this(string2, string3, (Map<String, String>)hashMap, b2.g);
        this.h = b2;
    }

    private c(String string2, String string3, Map<String, String> map, com.ironsource.sdk.j.a a2) {
        this.c = -1;
        this.b = string2;
        this.a = string3;
        this.d = map;
        this.g = a2;
        this.e = 0;
        this.f = false;
        this.h = null;
    }

    public final Map<String, String> a() {
        HashMap hashMap = new HashMap();
        hashMap.put((Object)"demandSourceId", (Object)this.b);
        hashMap.put((Object)"demandSourceName", (Object)this.a);
        Map<String, String> map = this.d;
        if (map != null) {
            hashMap.putAll(map);
        }
        return hashMap;
    }

    public final void a(int n2) {
        c c2 = this;
        synchronized (c2) {
            this.e = n2;
            return;
        }
    }
}

