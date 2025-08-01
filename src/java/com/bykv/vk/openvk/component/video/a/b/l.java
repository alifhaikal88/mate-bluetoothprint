/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.IllegalArgumentException
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.String
 *  java.util.ArrayList
 *  java.util.Collection
 *  java.util.HashSet
 *  java.util.Iterator
 *  java.util.List
 *  java.util.NoSuchElementException
 *  java.util.Set
 */
package com.bykv.vk.openvk.component.video.a.b;

import com.bykv.vk.openvk.component.video.a.b.e;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;

public class l {
    private static final Set<String> a = new HashSet();
    private static final Set<String> b = new HashSet();
    private final ArrayList<a> c;
    private final int d;
    private int e = -1;
    private int f;
    private final int g;

    l(String string2) {
        ArrayList arrayList;
        this.c = arrayList = new ArrayList(1);
        arrayList.add((Object)new a(string2));
        this.d = 1;
        this.g = 1;
    }

    l(List<String> list) {
        IllegalArgumentException illegalArgumentException;
        if (!list.isEmpty()) {
            Integer n2;
            int n3;
            this.d = n3 = list.size();
            this.c = new ArrayList(n3);
            Iterator iterator = list.iterator();
            ArrayList arrayList = null;
            ArrayList arrayList2 = null;
            while (iterator.hasNext()) {
                String string2 = (String)iterator.next();
                a a2 = new a(string2);
                if (a.contains((Object)string2)) {
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                    }
                    arrayList2.add((Object)a2);
                    continue;
                }
                if (b.contains((Object)string2)) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add((Object)a2);
                    continue;
                }
                this.c.add((Object)a2);
            }
            if (arrayList != null) {
                this.c.addAll(arrayList);
            }
            if (arrayList2 != null) {
                this.c.addAll(arrayList2);
            }
            int n4 = (n2 = e.i) != null && n2 > 0 ? n2 : (this.d >= 2 ? 1 : 2);
            this.g = n4;
            return;
        }
        illegalArgumentException = new IllegalArgumentException("urls can't be empty");
        throw illegalArgumentException;
    }

    boolean a() {
        return this.f < this.g;
    }

    a b() {
        if (this.a()) {
            int n2 = 1 + this.e;
            if (n2 >= -1 + this.d) {
                this.e = -1;
                this.f = 1 + this.f;
            } else {
                this.e = n2;
            }
            a a2 = (a)this.c.get(n2);
            a2.b = this.f * this.d + this.e;
            return a2;
        }
        throw new NoSuchElementException();
    }

    public class a {
        final String a;
        int b;

        a(String string2) {
            this.a = string2;
        }

        void a() {
            a.add((Object)this.a);
        }

        void b() {
            b.add((Object)this.a);
        }

        public String toString() {
            return this.a;
        }
    }

}

