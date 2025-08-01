/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.io.IOException
 *  java.lang.Object
 *  java.util.List
 */
package com.bytedance.sdk.component.b.a.a.a;

import com.bytedance.sdk.component.b.a.h;
import com.bytedance.sdk.component.b.a.l;
import com.bytedance.sdk.component.b.a.n;
import java.io.IOException;
import java.util.List;

public class b
implements h.a {
    List<h> a;
    l b;
    int c = 0;

    b(List<h> list, l l2) {
        this.a = list;
        this.b = l2;
    }

    @Override
    public l a() {
        return this.b;
    }

    @Override
    public n a(l l2) throws IOException {
        int n2;
        this.b = l2;
        this.c = n2 = 1 + this.c;
        if (n2 >= this.a.size()) {
            return null;
        }
        return ((h)this.a.get(this.c)).a(this);
    }
}

