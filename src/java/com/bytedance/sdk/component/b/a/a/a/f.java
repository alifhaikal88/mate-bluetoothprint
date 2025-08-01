/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  java.io.IOException
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.net.HttpURLConnection
 *  java.util.ArrayList
 *  java.util.List
 *  java.util.Map
 *  java.util.Map$Entry
 *  java.util.Set
 */
package com.bytedance.sdk.component.b.a.a.a;

import android.text.TextUtils;
import com.bytedance.sdk.component.b.a.a.a.g;
import com.bytedance.sdk.component.b.a.k;
import com.bytedance.sdk.component.b.a.l;
import com.bytedance.sdk.component.b.a.n;
import com.bytedance.sdk.component.b.a.o;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class f
extends n {
    HttpURLConnection a;
    l b;

    public f(HttpURLConnection httpURLConnection, l l2) {
        this.a = httpURLConnection;
        this.b = l2;
    }

    @Override
    public long a() {
        return 0L;
    }

    public String a(String string) {
        return this.a.getHeaderField(string);
    }

    @Override
    public String a(String string, String string2) {
        if (!TextUtils.isEmpty((CharSequence)this.a(string))) {
            return this.a(string);
        }
        return string2;
    }

    @Override
    public long b() {
        return 0L;
    }

    @Override
    public int c() {
        try {
            int n2 = this.a.getResponseCode();
            return n2;
        }
        catch (Exception exception) {
            return -1;
        }
    }

    @Override
    public void close() {
        try {
            this.f().close();
        }
        catch (Exception exception) {}
    }

    @Override
    public boolean d() {
        return this.c() >= 200 && this.c() < 300;
    }

    @Override
    public String e() throws IOException {
        return this.a.getResponseMessage();
    }

    @Override
    public o f() {
        try {
            g g2 = new g(this.a);
            return g2;
        }
        catch (Exception exception) {
            return null;
        }
    }

    @Override
    public com.bytedance.sdk.component.b.a.f g() {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : this.a.getHeaderFields().entrySet()) {
            for (String string : (List)entry.getValue()) {
                if ("Content-Range".equalsIgnoreCase((String)entry.getKey()) && this.c() == 206) continue;
                arrayList.add(entry.getKey());
                arrayList.add((Object)string);
            }
        }
        return new com.bytedance.sdk.component.b.a.f((String[])arrayList.toArray((Object[])new String[arrayList.size()]));
    }

    @Override
    public k h() {
        return k.b;
    }

    public String toString() {
        return "";
    }
}

