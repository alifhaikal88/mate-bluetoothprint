/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.net.Uri
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.Collection
 *  java.util.LinkedHashSet
 *  java.util.Set
 */
package com.bytedance.sdk.component.a;

import android.net.Uri;
import com.bytedance.sdk.component.a.b;
import com.bytedance.sdk.component.a.k;
import com.bytedance.sdk.component.a.r;
import com.bytedance.sdk.component.a.v;
import com.bytedance.sdk.component.a.w;
import com.bytedance.sdk.component.a.x;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Set;

class u {
    private final Set<String> a;
    private final Set<String> b;
    private final w c = r.a;
    private final v d;
    private k.b e;

    u(v v2, Set<String> set, Set<String> set2) {
        this.d = v2;
        this.a = set != null && !set.isEmpty() ? new LinkedHashSet(set) : new LinkedHashSet();
        if (set2 != null && !set2.isEmpty()) {
            this.b = new LinkedHashSet(set2);
            return;
        }
        this.b = new LinkedHashSet();
    }

    private x a(String string2, b b2, boolean bl) {
        if (bl) {
            v v2 = this.d;
            if (v2 == null) {
                return null;
            }
            v.c c2 = v2.a(string2, this.a);
            if (c2.c.contains((Object)b2.a())) {
                return null;
            }
            if (c2.b.contains((Object)b2.a())) {
                return x.c;
            }
            boolean bl2 = c2.a.compareTo((Enum)b2.b()) < 0;
            if (bl2) {
                return null;
            }
            return c2.a;
        }
        return null;
    }

    final x a(String string2, b b2) throws v.a {
        u u2 = this;
        synchronized (u2) {
            x x2 = this.a(string2, b2, true);
            return x2;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    final x a(boolean bl, String string2, b b2) throws v.a {
        u u2 = this;
        synchronized (u2) {
            k.b b3;
            Uri uri = Uri.parse((String)string2);
            String string3 = uri.getHost();
            if (string3 == null) {
                return null;
            }
            x x2 = this.b.contains((Object)b2.a()) ? x.a : null;
            for (String string4 : this.a) {
                if (!uri.getHost().equals((Object)string4)) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(".");
                    stringBuilder.append(string4);
                    if (!string3.endsWith(stringBuilder.toString())) continue;
                }
                x2 = x.c;
                break;
            }
            if (x2 == null && (b3 = this.e) != null && b3.a(string2)) {
                boolean bl2 = this.e.a(string2, b2.a());
                if (bl2) {
                    return null;
                }
                x2 = x.c;
            }
            x x3 = bl ? this.a(string2, b2) : this.b(string2, b2);
            if (x3 == null) return x2;
            return x3;
        }
    }

    void a(k.b b2) {
        this.e = b2;
    }

    void a(w.a a2) {
        w w2 = this.c;
        if (w2 != null) {
            w2.a(a2);
        }
    }

    final x b(String string2, b b2) {
        u u2 = this;
        synchronized (u2) {
            x x2 = this.a(string2, b2, false);
            return x2;
        }
    }

    void b(w.a a2) {
        w w2 = this.c;
        if (w2 != null) {
            w2.b(a2);
        }
    }
}

