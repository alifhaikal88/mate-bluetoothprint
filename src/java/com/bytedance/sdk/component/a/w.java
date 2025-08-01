/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  java.lang.CharSequence
 *  java.lang.IllegalArgumentException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.Collection
 *  java.util.Map
 *  java.util.Set
 *  java.util.concurrent.Executor
 *  org.json.JSONObject
 */
package com.bytedance.sdk.component.a;

import android.text.TextUtils;
import com.bytedance.sdk.component.a.k;
import com.bytedance.sdk.component.a.v;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import org.json.JSONObject;

class w {
    private final Collection<String> a;
    private final Map<String, v> b;
    private final k c;
    private final Set<a> d;

    private v a(String string2, JSONObject jSONObject) {
        v v2 = (v)this.b.get((Object)string2);
        if (v2 == null) {
            v v3 = new v(string2, this.c.c(), this.c.a(), this.c.b(), jSONObject);
            this.b.put((Object)string2, (Object)v3);
            return v3;
        }
        if (jSONObject != null) {
            v2.a(jSONObject);
        }
        return v2;
    }

    v a(String string2) {
        if (!this.a.contains((Object)string2) && !TextUtils.equals((CharSequence)string2, (CharSequence)"host")) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Namespace: ");
            stringBuilder.append(string2);
            stringBuilder.append(" not registered.");
            throw new IllegalArgumentException(stringBuilder.toString());
        }
        return this.a(string2, null);
    }

    void a(a a2) {
        this.d.add((Object)a2);
    }

    void b(a a2) {
        this.d.remove((Object)a2);
    }

    static interface a {
    }

}

