/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.net.Uri
 *  java.lang.Deprecated
 *  java.lang.IllegalStateException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.Collections
 *  java.util.HashMap
 *  java.util.Map
 */
package com.applovin.exoplayer2.k;

import android.net.Uri;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public final class l {
    public final Uri a;
    public final long b;
    public final int c;
    public final byte[] d;
    public final Map<String, String> e;
    @Deprecated
    public final long f;
    public final long g;
    public final long h;
    public final String i;
    public final int j;
    public final Object k;

    private l(Uri uri, long l2, int n2, byte[] arrby, Map<String, String> map, long l3, long l4, String string, int n3, Object object) {
        byte[] arrby2 = arrby;
        long l5 = l2 + l3;
        boolean bl = true;
        boolean bl2 = l5 >= 0L;
        com.applovin.exoplayer2.l.a.a(bl2);
        boolean bl3 = l3 >= 0L;
        com.applovin.exoplayer2.l.a.a(bl3);
        if (l4 <= 0L && l4 != -1L) {
            bl = false;
        }
        com.applovin.exoplayer2.l.a.a(bl);
        this.a = uri;
        this.b = l2;
        this.c = n2;
        if (arrby2 == null || arrby2.length == 0) {
            arrby2 = null;
        }
        this.d = arrby2;
        this.e = Collections.unmodifiableMap((Map)new HashMap(map));
        this.g = l3;
        this.f = l5;
        this.h = l4;
        this.i = string;
        this.j = n3;
        this.k = object;
    }

    public static String a(int n2) {
        if (n2 != 1) {
            if (n2 != 2) {
                if (n2 == 3) {
                    return "HEAD";
                }
                throw new IllegalStateException();
            }
            return "POST";
        }
        return "GET";
    }

    public final String a() {
        return l.a(this.c);
    }

    public a b() {
        return new a(this);
    }

    public boolean b(int n2) {
        return (n2 & this.j) == n2;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("DataSpec[");
        stringBuilder.append(this.a());
        stringBuilder.append(" ");
        stringBuilder.append((Object)this.a);
        stringBuilder.append(", ");
        stringBuilder.append(this.g);
        stringBuilder.append(", ");
        stringBuilder.append(this.h);
        stringBuilder.append(", ");
        stringBuilder.append(this.i);
        stringBuilder.append(", ");
        stringBuilder.append(this.j);
        stringBuilder.append("]");
        return stringBuilder.toString();
    }

    public static final class a {
        private Uri a;
        private long b;
        private int c;
        private byte[] d;
        private Map<String, String> e;
        private long f;
        private long g;
        private String h;
        private int i;
        private Object j;

        public a() {
            this.c = 1;
            this.e = Collections.emptyMap();
            this.g = -1L;
        }

        private a(l l2) {
            this.a = l2.a;
            this.b = l2.b;
            this.c = l2.c;
            this.d = l2.d;
            this.e = l2.e;
            this.f = l2.g;
            this.g = l2.h;
            this.h = l2.i;
            this.i = l2.j;
            this.j = l2.k;
        }

        public a a(int n2) {
            this.c = n2;
            return this;
        }

        public a a(long l2) {
            this.f = l2;
            return this;
        }

        public a a(Uri uri) {
            this.a = uri;
            return this;
        }

        public a a(String string) {
            this.a = Uri.parse((String)string);
            return this;
        }

        public a a(Map<String, String> map) {
            this.e = map;
            return this;
        }

        public a a(byte[] arrby) {
            this.d = arrby;
            return this;
        }

        public l a() {
            com.applovin.exoplayer2.l.a.a(this.a, (Object)"The uri must be set.");
            l l2 = new l(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j);
            return l2;
        }

        public a b(int n2) {
            this.i = n2;
            return this;
        }

        public a b(String string) {
            this.h = string;
            return this;
        }
    }

}

