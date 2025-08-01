/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.util.ArrayList
 *  java.util.Collection
 *  java.util.Collections
 *  java.util.Iterator
 *  java.util.List
 */
package com.applovin.impl.mediation;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

public class h {
    private final List<a> a = Collections.synchronizedList((List)new ArrayList());

    public void a(com.applovin.impl.mediation.a.a a2) {
        Iterator iterator = new ArrayList(this.a).iterator();
        while (iterator.hasNext()) {
            ((a)iterator.next()).a(a2);
        }
    }

    public void a(a a2) {
        this.a.add((Object)a2);
    }

    public void b(a a2) {
        this.a.remove((Object)a2);
    }

    public static interface a {
        public void a(com.applovin.impl.mediation.a.a var1);
    }

}

