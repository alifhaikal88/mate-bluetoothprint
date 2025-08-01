/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  com.applovin.impl.sdk.o
 *  java.lang.Boolean
 *  java.lang.CharSequence
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.Locale
 *  java.util.UUID
 */
package com.applovin.impl.sdk.utils;

import android.text.TextUtils;
import com.applovin.impl.sdk.c.b;
import com.applovin.impl.sdk.c.d;
import com.applovin.impl.sdk.c.e;
import com.applovin.impl.sdk.l;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.sdk.y;
import java.util.Locale;
import java.util.UUID;

public final class v {
    private final o a;
    private String b;
    private final String c;
    private final String d;

    public v(o o2) {
        this.a = o2;
        String string2 = e.b(d.i, null, o.au());
        this.c = this.a(d.j, string2);
        String string3 = (String)o2.a(b.ad);
        this.d = this.a(d.k, string3);
        this.a(this.d());
    }

    private String a(d<String> d2, String string2) {
        String string3 = e.b(d2, null, o.au());
        if (StringUtils.isValidString(string3)) {
            return string3;
        }
        if (!StringUtils.isValidString(string2)) {
            string2 = UUID.randomUUID().toString().toLowerCase(Locale.US);
        }
        e.a(d2, string2, o.au());
        return string2;
    }

    public static String a(o o2) {
        String string2 = (String)o2.a(d.l);
        if (TextUtils.isEmpty((CharSequence)string2)) {
            string2 = String.valueOf((int)(1 + (int)(100.0 * Math.random())));
            o2.a(d.l, (Object)string2);
        }
        return string2;
    }

    private String d() {
        String string2;
        if (!((Boolean)this.a.a(b.en)).booleanValue()) {
            this.a.b(d.h);
        }
        if (StringUtils.isValidString(string2 = (String)this.a.a(d.h))) {
            this.a.F();
            if (y.a()) {
                y y2 = this.a.F();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Using identifier (");
                stringBuilder.append(string2);
                stringBuilder.append(") from previous session");
                y2.b("AppLovinSdk", stringBuilder.toString());
            }
            return string2;
        }
        return null;
    }

    public String a() {
        return this.b;
    }

    public void a(String string2) {
        if (((Boolean)this.a.a(b.en)).booleanValue()) {
            this.a.a(d.h, (Object)string2);
        }
        this.b = string2;
        this.a.X().a(string2, this.c());
    }

    public String b() {
        return this.c;
    }

    public String c() {
        return this.d;
    }
}

