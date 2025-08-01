/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.content.SharedPreferences
 *  android.preference.PreferenceManager
 *  com.applovin.impl.sdk.c.d
 *  com.applovin.impl.sdk.c.e
 *  com.applovin.impl.sdk.o
 *  com.applovin.impl.sdk.utils.StringUtils
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.List
 */
package com.applovin.impl.b.b;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import com.applovin.impl.b.b.b;
import com.applovin.impl.sdk.c.e;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.StringUtils;
import java.util.List;

public class d {
    private final b.b a;
    private final b.e b;
    private final int c;
    private boolean d;
    private boolean e;
    private b.c f;

    public d(b.b b2, int n2, b.e e2) {
        this.a = b2;
        this.c = n2;
        this.b = e2;
        SharedPreferences sharedPreferences = PreferenceManager.getDefaultSharedPreferences((Context)o.au());
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("IABTCF_PublisherRestrictions");
        stringBuilder.append(b2.l);
        String string2 = (String)e.a((String)stringBuilder.toString(), null, String.class, (SharedPreferences)sharedPreferences);
        String string3 = (String)e.a((String)com.applovin.impl.sdk.c.d.C.a(), null, String.class, (SharedPreferences)sharedPreferences);
        String string4 = (String)e.a((String)com.applovin.impl.sdk.c.d.D.a(), null, String.class, (SharedPreferences)sharedPreferences);
        this.a(string2);
        this.b(string3);
        this.c(string4);
    }

    public void a(String string2) {
        if (string2 != null && this.c <= string2.length()) {
            String string3 = String.valueOf((char)string2.charAt(-1 + this.c));
            if (StringUtils.isNumeric((String)string3)) {
                this.f = b.c.a(Integer.parseInt((String)string3));
                return;
            }
        } else {
            this.f = b.c.d;
        }
    }

    public boolean a() {
        return this.d;
    }

    public boolean a(boolean bl, boolean bl2) {
        if (this.b == b.e.a) {
            return true;
        }
        if (this.b.e.contains((Object)this.f)) {
            return false;
        }
        boolean bl3 = this.b == b.e.b || this.b == b.e.d;
        if (bl && bl3 && this.d) {
            return true;
        }
        boolean bl4 = this.b == b.e.c || this.b == b.e.d;
        return bl2 && bl4 && this.e;
    }

    public void b(String string2) {
        this.d = b.a(string2, -1 + this.a.l);
    }

    public boolean b() {
        return this.e;
    }

    public void c() {
        this.d = false;
        this.e = false;
        this.f = b.c.d;
    }

    public void c(String string2) {
        this.e = b.a(string2, -1 + this.a.l);
    }

    public b.b d() {
        return this.a;
    }

    public b.e e() {
        return this.b;
    }
}

