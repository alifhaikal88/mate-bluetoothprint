/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.IllegalStateException
 *  java.lang.Iterable
 *  java.lang.Number
 *  java.lang.Object
 *  java.lang.String
 *  java.util.ArrayList
 *  java.util.Iterator
 *  java.util.List
 */
package com.bykv.vk.openvk.preload.a;

import com.bykv.vk.openvk.preload.a.k;
import com.bykv.vk.openvk.preload.a.m;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public final class i
extends k
implements Iterable<k> {
    private final List<k> a = new ArrayList();

    @Override
    public final Number a() {
        if (this.a.size() == 1) {
            return ((k)this.a.get(0)).a();
        }
        throw new IllegalStateException();
    }

    public final void a(k k2) {
        if (k2 == null) {
            k2 = m.a;
        }
        this.a.add((Object)k2);
    }

    @Override
    public final String b() {
        if (this.a.size() == 1) {
            return ((k)this.a.get(0)).b();
        }
        throw new IllegalStateException();
    }

    @Override
    public final double c() {
        if (this.a.size() == 1) {
            return ((k)this.a.get(0)).c();
        }
        throw new IllegalStateException();
    }

    @Override
    public final long d() {
        if (this.a.size() == 1) {
            return ((k)this.a.get(0)).d();
        }
        throw new IllegalStateException();
    }

    @Override
    public final int e() {
        if (this.a.size() == 1) {
            return ((k)this.a.get(0)).e();
        }
        throw new IllegalStateException();
    }

    public final boolean equals(Object object) {
        return object == this || object instanceof i && ((i)object).a.equals(this.a);
        {
        }
    }

    @Override
    public final boolean f() {
        if (this.a.size() == 1) {
            return ((k)this.a.get(0)).f();
        }
        throw new IllegalStateException();
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final Iterator<k> iterator() {
        return this.a.iterator();
    }
}

