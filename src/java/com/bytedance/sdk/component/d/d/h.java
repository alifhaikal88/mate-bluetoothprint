/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.bytedance.sdk.component.d.c.a
 *  com.bytedance.sdk.component.d.c.f
 *  com.bytedance.sdk.component.d.o
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 *  java.util.Iterator
 *  java.util.List
 *  java.util.Map
 */
package com.bytedance.sdk.component.d.d;

import com.bytedance.sdk.component.d.c.c;
import com.bytedance.sdk.component.d.c.f;
import com.bytedance.sdk.component.d.d.a;
import com.bytedance.sdk.component.d.o;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class h
extends a {
    private Throwable a;
    private int b;
    private String c;

    public h(int n2, String string, Throwable throwable) {
        this.b = n2;
        this.c = string;
        this.a = throwable;
    }

    private void b(c c2) {
        o o2 = c2.h();
        if (o2 != null) {
            o2.a(this.b, this.c, this.a);
        }
    }

    @Override
    public String a() {
        return "failed";
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void a(c c2) {
        c2.a(new com.bytedance.sdk.component.d.c.a(this.b, this.c, this.a));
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

