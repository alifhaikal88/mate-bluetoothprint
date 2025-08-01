/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  com.apm.insight.CrashType
 *  com.apm.insight.c
 *  com.apm.insight.entity.Header
 *  com.apm.insight.entity.a
 *  com.apm.insight.i
 *  com.apm.insight.runtime.a.a
 *  com.apm.insight.runtime.a.c
 *  com.apm.insight.runtime.a.c$a
 *  com.apm.insight.runtime.a.e
 *  com.apm.insight.runtime.a.g
 *  com.apm.insight.runtime.a.h
 *  com.apm.insight.runtime.a.i
 *  com.apm.insight.runtime.a.j
 *  com.apm.insight.runtime.a.k
 *  com.apm.insight.runtime.a.l
 *  java.lang.IllegalArgumentException
 *  java.lang.NoSuchFieldError
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 *  java.util.HashMap
 *  java.util.Iterator
 *  java.util.List
 *  java.util.Map
 *  org.json.JSONArray
 *  org.json.JSONObject
 */
package com.apm.insight.runtime.a;

import android.content.Context;
import com.apm.insight.CrashType;
import com.apm.insight.c;
import com.apm.insight.entity.Header;
import com.apm.insight.i;
import com.apm.insight.runtime.a.a;
import com.apm.insight.runtime.a.b;
import com.apm.insight.runtime.a.c;
import com.apm.insight.runtime.a.d;
import com.apm.insight.runtime.a.e;
import com.apm.insight.runtime.a.g;
import com.apm.insight.runtime.a.h;
import com.apm.insight.runtime.a.j;
import com.apm.insight.runtime.a.k;
import com.apm.insight.runtime.a.l;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

public class f {
    private static volatile f a;
    private Context b;
    private Map<CrashType, com.apm.insight.runtime.a.c> c = new HashMap();
    private b d;
    private d e;

    private f(Context context) {
        this.b = context;
        try {
            this.d = b.d();
            this.e = new d(this.b);
            return;
        }
        catch (Throwable throwable) {
            c.a().a("NPTH_CATCH", throwable);
            return;
        }
    }

    private com.apm.insight.runtime.a.c a(CrashType crashType) {
        com.apm.insight.runtime.a.c c2 = (com.apm.insight.runtime.a.c)this.c.get((Object)crashType);
        if (c2 != null) {
            return c2;
        }
        switch (1.a[crashType.ordinal()]) {
            default: {
                break;
            }
            case 8: {
                c2 = new com.apm.insight.runtime.a.i(this.b, this.d, this.e);
                break;
            }
            case 7: {
                c2 = new e(this.b, this.d, this.e);
                break;
            }
            case 6: {
                c2 = new g(this.b, this.d, this.e);
                break;
            }
            case 5: {
                c2 = new h(this.b, this.d, this.e);
                break;
            }
            case 4: {
                c2 = new a(this.b, this.d, this.e);
                break;
            }
            case 3: {
                c2 = new l(this.b, this.d, this.e);
                break;
            }
            case 2: {
                c2 = new k(this.b, this.d, this.e);
                break;
            }
            case 1: {
                c2 = new j(this.b, this.d, this.e);
            }
        }
        if (c2 != null) {
            this.c.put((Object)crashType, (Object)c2);
        }
        return c2;
    }

    public static f a() {
        if (a == null) {
            Context context = i.g();
            if (context != null) {
                a = new f(context);
            } else {
                throw new IllegalArgumentException("NpthBus not init");
            }
        }
        return a;
    }

    public com.apm.insight.entity.a a(CrashType crashType, com.apm.insight.entity.a a2) {
        if (crashType == null) {
            return a2;
        }
        com.apm.insight.runtime.a.c c2 = this.a(crashType);
        if (c2 != null) {
            return c2.a(a2, null, false);
        }
        return a2;
    }

    public com.apm.insight.entity.a a(CrashType crashType, com.apm.insight.entity.a a2, c.a a3, boolean bl) {
        if (crashType == null) {
            return a2;
        }
        com.apm.insight.runtime.a.c c2 = this.a(crashType);
        if (c2 != null) {
            return c2.a(a2, a3, bl);
        }
        return a2;
    }

    public com.apm.insight.entity.a a(List<com.apm.insight.entity.a> list, JSONArray jSONArray) {
        if (list != null && !list.isEmpty()) {
            com.apm.insight.entity.a a2 = new com.apm.insight.entity.a();
            JSONArray jSONArray2 = new JSONArray();
            Iterator iterator = list.iterator();
            while (iterator.hasNext()) {
                jSONArray2.put((Object)((com.apm.insight.entity.a)iterator.next()).h());
            }
            a2.a("data", (Object)jSONArray2);
            a2.a("all_data", (Object)jSONArray);
            Header header = Header.a((Context)this.b);
            Header.a((Header)header);
            header.c();
            header.d();
            header.e();
            Header.b((Header)header);
            a2.a(header);
            return a2;
        }
        return null;
    }

}

