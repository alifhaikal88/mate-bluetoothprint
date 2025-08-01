/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.util.Iterator
 *  java.util.List
 *  java.util.concurrent.atomic.AtomicBoolean
 */
package com.bytedance.sdk.component.adexpress.b;

import com.bytedance.sdk.component.adexpress.b.i;
import com.bytedance.sdk.component.adexpress.b.j;
import com.bytedance.sdk.component.adexpress.b.o;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

public class l
implements j.a {
    o a;
    private List<j> b;
    private i c;
    private AtomicBoolean d = new AtomicBoolean(false);

    public l(List<j> list, i i2) {
        this.b = list;
        this.c = i2;
    }

    @Override
    public void a() {
        this.c.a();
        Iterator iterator = this.b.iterator();
        while (iterator.hasNext() && !((j)iterator.next()).a(this)) {
        }
    }

    @Override
    public void a(j j2) {
        int n2 = this.b.indexOf((Object)j2);
        if (n2 < 0) {
            return;
        }
        while (++n2 < this.b.size() && !((j)this.b.get(n2)).a(this)) {
        }
    }

    @Override
    public void a(o o2) {
        this.a = o2;
    }

    @Override
    public void a(boolean bl) {
        this.d.getAndSet(bl);
    }

    @Override
    public o b() {
        return this.a;
    }

    @Override
    public boolean b(j j2) {
        int n2 = this.b.indexOf((Object)j2);
        return n2 < this.b.size() - 1 && n2 >= 0;
    }

    @Override
    public boolean c() {
        return this.d.get();
    }
}

