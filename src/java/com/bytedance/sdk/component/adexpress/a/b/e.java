/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  com.bytedance.sdk.component.adexpress.a.a.a
 *  com.bytedance.sdk.component.adexpress.a.a.c
 *  com.bytedance.sdk.component.adexpress.a.c.b
 *  com.bytedance.sdk.component.adexpress.a.c.c
 *  com.bytedance.sdk.component.f.b
 *  com.bytedance.sdk.component.g.f
 *  com.bytedance.sdk.component.g.h
 *  com.bytedance.sdk.component.utils.l
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.Exception
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.lang.Throwable
 *  java.util.HashSet
 *  java.util.Iterator
 *  java.util.List
 *  java.util.Map
 *  java.util.Map$Entry
 *  java.util.Set
 *  java.util.TreeMap
 *  java.util.concurrent.atomic.AtomicBoolean
 *  org.json.JSONObject
 */
package com.bytedance.sdk.component.adexpress.a.b;

import android.text.TextUtils;
import com.bytedance.sdk.component.adexpress.a.b.a;
import com.bytedance.sdk.component.adexpress.a.b.c;
import com.bytedance.sdk.component.adexpress.a.b.d;
import com.bytedance.sdk.component.adexpress.a.b.f;
import com.bytedance.sdk.component.f.b.b;
import com.bytedance.sdk.component.g.h;
import com.bytedance.sdk.component.utils.l;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

public class e {
    private static volatile e a;
    private AtomicBoolean b = new AtomicBoolean(false);

    private e() {
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static e a() {
        if (a != null) return a;
        Class<e> class_ = e.class;
        synchronized (e.class) {
            if (a != null) return a;
            a = new e();
            // ** MonitorExit[var1] (shouldn't be in output)
            return a;
        }
    }

    private void a(String string, String string2, String string3) {
        if (TextUtils.isEmpty((CharSequence)string)) {
            return;
        }
        JSONObject jSONObject = this.c(string);
        if (jSONObject != null) {
            String string4 = jSONObject.optString("md5");
            String string5 = jSONObject.optString("version");
            String string6 = jSONObject.optString("data");
            if (!TextUtils.isEmpty((CharSequence)string4) && !TextUtils.isEmpty((CharSequence)string5)) {
                if (TextUtils.isEmpty((CharSequence)string6)) {
                    return;
                }
                com.bytedance.sdk.component.adexpress.a.c.b b2 = new com.bytedance.sdk.component.adexpress.a.c.b().a(string2).b(string3).c(string4).d(string).e(string6).f(string5).a(Long.valueOf((long)System.currentTimeMillis()));
                d.a().a(b2);
                this.b();
                if (f.b(string5)) {
                    b2.f(string5);
                    c.a().a(true);
                }
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    private void a(String string, String string2, String string3, String string4, String string5, String string6) {
        e e2 = this;
        // MONITORENTER : e2
        if (this.a(string) != null) {
            if (TextUtils.isEmpty((CharSequence)string4)) {
                // MONITOREXIT : e2
                return;
            }
            if (TextUtils.isEmpty((CharSequence)string3)) {
                return;
            }
            this.b(string6, string, string3, string2, string4, string5);
        } else if (TextUtils.isEmpty((CharSequence)string4)) {
            this.a(string2, string6, string);
        } else if (TextUtils.isEmpty((CharSequence)string3)) {
            this.a(string2, string6, string);
        } else {
            this.b(string6, string, string3, string2, string4, string5);
        }
        boolean bl = f.b(string5);
        if (!a.f() || bl) {
            c.a().a(true);
        }
        // MONITOREXIT : e2
    }

    private void b() {
        List<com.bytedance.sdk.component.adexpress.a.c.b> list;
        if (com.bytedance.sdk.component.adexpress.a.a.a.a().c() == null) {
            return;
        }
        int n2 = com.bytedance.sdk.component.adexpress.a.a.a.a().c().a();
        if (n2 <= 0) {
            n2 = 100;
        }
        if ((list = d.a().b()) != null && !list.isEmpty() && n2 < list.size()) {
            TreeMap treeMap = new TreeMap();
            for (com.bytedance.sdk.component.adexpress.a.c.b b2 : list) {
                treeMap.put((Object)b2.g(), (Object)b2);
            }
            HashSet hashSet = new HashSet();
            int n3 = (int)((float)list.size() - 0.75f * (float)n2);
            Iterator iterator = treeMap.entrySet().iterator();
            int n4 = 0;
            while (iterator.hasNext()) {
                Map.Entry entry = (Map.Entry)iterator.next();
                if (entry == null || n4 >= n3) continue;
                ++n4;
                ((Long)entry.getKey()).longValue();
                com.bytedance.sdk.component.adexpress.a.c.b b3 = (com.bytedance.sdk.component.adexpress.a.c.b)entry.getValue();
                if (b3 == null) continue;
                hashSet.add((Object)b3.b());
            }
            this.a((Set<String>)hashSet);
            this.b.set(false);
            return;
        }
        int n5 = list == null ? 0 : list.size();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("end doCheckAndDeleteTask maxTplCnt,local size");
        stringBuilder.append(n2);
        stringBuilder.append(", Number of templates currently stored");
        stringBuilder.append(n5);
        l.b((String)"TmplDiffManager", (String)stringBuilder.toString());
    }

    private void b(String string, String string2, String string3, String string4, String string5, String string6) {
        com.bytedance.sdk.component.adexpress.a.c.b b2 = new com.bytedance.sdk.component.adexpress.a.c.b().a(string).b(string2).c(string3).d(string4).e(string5).f(string6).a(Long.valueOf((long)System.currentTimeMillis()));
        d.a().a(b2);
        this.b();
    }

    private JSONObject c(String string) {
        if (com.bytedance.sdk.component.adexpress.a.a.a.a().c() == null) {
            return null;
        }
        b b2 = com.bytedance.sdk.component.adexpress.a.a.a.a().c().g();
        b2.a(string);
        com.bytedance.sdk.component.f.b b3 = b2.a();
        if (b3 != null) {
            try {
                if (b3.f() && b3.d() != null) {
                    JSONObject jSONObject = new JSONObject(b3.d());
                    return jSONObject;
                }
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
        }
        return null;
    }

    public com.bytedance.sdk.component.adexpress.a.c.b a(String string) {
        if (TextUtils.isEmpty((CharSequence)string)) {
            return null;
        }
        return d.a().a(string);
    }

    public void a(com.bytedance.sdk.component.adexpress.a.c.c c2, String string) {
        if (c2 == null) {
            l.e((String)"TmplDiffManager", (String)"saveTemplate error: tplInfo == null");
            return;
        }
        final String string2 = c2.a;
        final String string3 = c2.c;
        final String string4 = c2.b;
        final String string5 = c2.d;
        final String string6 = c2.e;
        String string7 = com.bytedance.sdk.component.adexpress.a.a.a.a().c() != null ? com.bytedance.sdk.component.adexpress.a.a.a.a().c().h() : "";
        final String string8 = TextUtils.isEmpty((CharSequence)string) ? string7 : string;
        if (TextUtils.isEmpty((CharSequence)string2)) {
            l.e((String)"TmplDiffManager", (String)"saveTemplate error:tmpId is empty");
            return;
        }
        h h2 = new h("saveTemplate"){

            public void run() {
                e.this.a(string2, string3, string4, string5, string6, string8);
            }
        };
        com.bytedance.sdk.component.g.f.a((h)h2, (int)10);
    }

    public void a(Set<String> set) {
        try {
            d.a().a(set);
            return;
        }
        catch (Throwable throwable) {
            l.b((String)"TmplDiffManager", (String)throwable.getMessage());
            return;
        }
    }

    public Set<String> b(String string) {
        if (TextUtils.isEmpty((CharSequence)string)) {
            return null;
        }
        return d.a().b(string);
    }

}

