/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.impl.mediation.debugger.b.b.a
 *  com.applovin.impl.mediation.debugger.b.b.b
 *  com.applovin.impl.mediation.debugger.c.b
 *  com.applovin.impl.mediation.debugger.c.b$a
 *  com.applovin.impl.sdk.e.d
 *  com.applovin.impl.sdk.e.r
 *  com.applovin.impl.sdk.o
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.ArrayList
 *  java.util.HashMap
 *  java.util.List
 *  java.util.Map
 */
package com.applovin.impl.mediation.debugger;

import com.applovin.impl.mediation.debugger.c.a;
import com.applovin.impl.mediation.debugger.c.b;
import com.applovin.impl.sdk.e.d;
import com.applovin.impl.sdk.e.r;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.y;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class a
implements a.a,
b.a {
    private final o a;
    private final a b;
    private com.applovin.impl.mediation.debugger.b.b.a c;
    private String d;

    public a(o o2, a a2) {
        this.a = o2;
        this.b = a2;
    }

    public void a() {
        com.applovin.impl.mediation.debugger.b.b.a a2 = this.c;
        if (a2 != null) {
            this.b.a(a2, this.d);
            return;
        }
        com.applovin.impl.mediation.debugger.c.b b2 = new com.applovin.impl.mediation.debugger.c.b(this.a, (b.a)this);
        this.a.G().a((d)b2);
    }

    public void a(b b2) {
        this.b.a(b2, null);
    }

    @Override
    public void a(b b2, String string) {
        this.b.a(b2, string);
    }

    public void a(String string) {
        com.applovin.impl.mediation.debugger.c.a a2 = new com.applovin.impl.mediation.debugger.c.a(this.a, string, this);
        this.a.G().a((d)a2);
    }

    @Override
    public void a(String string, String string2) {
        HashMap hashMap = new HashMap();
        ArrayList arrayList = new ArrayList();
        String[] arrstring = string.split("\n");
        int n2 = arrstring.length;
        int n3 = 1;
        for (int i2 = 0; i2 < n2; ++i2) {
            String string3 = arrstring[i2];
            int n4 = n3 + 1;
            com.applovin.impl.mediation.debugger.b.b.b b2 = new com.applovin.impl.mediation.debugger.b.b.b(string3, n3);
            if (b2.h()) {
                String string4 = b2.b();
                Object object = hashMap.containsKey((Object)string4) ? (List)hashMap.get((Object)string4) : new ArrayList();
                if (object != null) {
                    object.add((Object)b2);
                    hashMap.put((Object)string4, object);
                }
            } else {
                arrayList.add((Object)b2);
            }
            n3 = n4;
        }
        this.c = new com.applovin.impl.mediation.debugger.b.b.a((Map)hashMap, (List)arrayList);
        this.d = string2;
        this.a.F();
        if (y.a()) {
            y y2 = this.a.F();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("app-ads.txt fetched: ");
            stringBuilder.append((Object)this.c);
            y2.b("AppAdsTxtService", stringBuilder.toString());
        }
        this.b.a(this.c, string2);
    }

    public static interface a {
        public void a(b var1, String var2);

        public void a(com.applovin.impl.mediation.debugger.b.b.a var1, String var2);
    }

    public static final class b
    extends Enum<b> {
        public static final /* enum */ b a;
        public static final /* enum */ b b;
        public static final /* enum */ b c;
        public static final /* enum */ b d;
        private static final /* synthetic */ b[] e;

        static {
            b b2;
            b b3;
            b b4;
            b b5;
            a = b4 = new b();
            b = b3 = new b();
            c = b5 = new b();
            d = b2 = new b();
            e = new b[]{b4, b3, b5, b2};
        }

        public static b valueOf(String string) {
            return (b)Enum.valueOf(b.class, (String)string);
        }

        public static b[] values() {
            return (b[])e.clone();
        }
    }

}

