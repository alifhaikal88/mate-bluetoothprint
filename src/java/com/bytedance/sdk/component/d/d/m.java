/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.bytedance.sdk.component.d.c.d
 *  com.bytedance.sdk.component.d.c.f
 *  com.bytedance.sdk.component.d.f
 *  com.bytedance.sdk.component.d.k
 *  com.bytedance.sdk.component.d.o
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Iterator
 *  java.util.List
 *  java.util.Map
 */
package com.bytedance.sdk.component.d.d;

import com.bytedance.sdk.component.d.c.c;
import com.bytedance.sdk.component.d.c.d;
import com.bytedance.sdk.component.d.d.a;
import com.bytedance.sdk.component.d.f;
import com.bytedance.sdk.component.d.k;
import com.bytedance.sdk.component.d.o;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class m<T>
extends a {
    private T a;
    private f b;
    private boolean c;

    public m(T t2, f f2, boolean bl) {
        this.a = t2;
        this.b = f2;
        this.c = bl;
    }

    private Map<String, String> b() {
        f f2 = this.b;
        if (f2 != null) {
            return f2.e();
        }
        return null;
    }

    private void b(c c2) {
        o o2 = c2.h();
        if (o2 != null) {
            o2.a((k)new d().a(c2, this.a, this.b(), this.c));
        }
    }

    @Override
    public String a() {
        return "success";
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void a(c c2) {
        String string = c2.t();
        Map map = c2.r().f();
        List list = (List)map.get((Object)string);
        if (list == null) {
            this.b(c2);
            return;
        }
        List list2 = list;
        synchronized (list2) {
            Iterator iterator = list.iterator();
            do {
                if (!iterator.hasNext()) {
                    list.clear();
                    map.remove((Object)string);
                    return;
                }
                this.b((c)iterator.next());
            } while (true);
        }
    }
}

