/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  com.bytedance.sdk.component.b.a.j
 *  com.bytedance.sdk.component.b.a.l
 *  com.bytedance.sdk.component.b.a.l$a
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.util.HashMap
 *  java.util.Map
 *  java.util.Map$Entry
 *  java.util.Set
 *  java.util.UUID
 */
package com.bytedance.sdk.component.f.b;

import android.text.TextUtils;
import com.bytedance.sdk.component.b.a.j;
import com.bytedance.sdk.component.b.a.l;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

public abstract class c {
    protected j c;
    protected String d = null;
    protected final Map<String, String> e = new HashMap();
    protected String f = null;

    public c(j j2) {
        this.c = j2;
        this.b(UUID.randomUUID().toString());
    }

    protected void a(l.a a2) {
        if (a2 == null) {
            return;
        }
        if (this.e.size() > 0) {
            for (Map.Entry entry : this.e.entrySet()) {
                String string = (String)entry.getKey();
                if (TextUtils.isEmpty((CharSequence)string)) continue;
                String string2 = (String)entry.getValue();
                if (string2 == null) {
                    string2 = "";
                }
                a2.b(string, string2);
            }
        }
    }

    public void a(String string) {
        this.f = string;
    }

    public String b() {
        return this.d;
    }

    public void b(String string) {
        this.d = string;
    }

    public void b(String string, String string2) {
        this.e.put((Object)string, (Object)string2);
    }

    public void d(Map<String, String> map) {
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                this.e.put(entry.getKey(), entry.getValue());
            }
        }
    }
}

