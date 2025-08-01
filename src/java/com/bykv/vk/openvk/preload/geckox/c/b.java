/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.bykv.vk.openvk.preload.a.b.d
 *  java.lang.Boolean
 *  java.lang.Class
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.reflect.Type
 *  java.sql.Date
 *  java.sql.Timestamp
 *  java.util.ArrayList
 *  java.util.Collection
 *  java.util.Collections
 *  java.util.Date
 *  java.util.List
 *  java.util.Map
 */
package com.bykv.vk.openvk.preload.geckox.c;

import com.bykv.vk.openvk.preload.a.b.a.n;
import com.bykv.vk.openvk.preload.a.b.d;
import com.bykv.vk.openvk.preload.a.e;
import com.bykv.vk.openvk.preload.a.f;
import com.bykv.vk.openvk.preload.a.g;
import com.bykv.vk.openvk.preload.a.h;
import com.bykv.vk.openvk.preload.a.s;
import com.bykv.vk.openvk.preload.a.u;
import com.bykv.vk.openvk.preload.geckox.c.a;
import java.lang.reflect.Type;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Map;

public final class b {
    private static b b = new b();
    public f a;

    private b() {
        ArrayList arrayList;
        f f2;
        g g2;
        block4 : {
            com.bykv.vk.openvk.preload.a.a a2;
            com.bykv.vk.openvk.preload.a.a a3;
            com.bykv.vk.openvk.preload.a.a a4;
            block3 : {
                int n2;
                int n3;
                block2 : {
                    g2 = new g();
                    g2.a((Type)Boolean.class, new a());
                    g2.a((Type)Boolean.TYPE, new a());
                    arrayList = new ArrayList(3 + (g2.e.size() + g2.f.size()));
                    arrayList.addAll(g2.e);
                    Collections.reverse((List)arrayList);
                    ArrayList arrayList2 = new ArrayList(g2.f);
                    Collections.reverse((List)arrayList2);
                    arrayList.addAll((Collection)arrayList2);
                    String string = g2.h;
                    n2 = g2.i;
                    n3 = g2.j;
                    if (string == null || "".equals((Object)string.trim())) break block2;
                    a2 = new com.bykv.vk.openvk.preload.a.a(Date.class, string);
                    a4 = new com.bykv.vk.openvk.preload.a.a(Timestamp.class, string);
                    a3 = new com.bykv.vk.openvk.preload.a.a(java.sql.Date.class, string);
                    break block3;
                }
                if (n2 == 2 || n3 == 2) break block4;
                com.bykv.vk.openvk.preload.a.a a5 = new com.bykv.vk.openvk.preload.a.a(Date.class, n2, n3);
                com.bykv.vk.openvk.preload.a.a a6 = new com.bykv.vk.openvk.preload.a.a(Timestamp.class, n2, n3);
                com.bykv.vk.openvk.preload.a.a a7 = new com.bykv.vk.openvk.preload.a.a(java.sql.Date.class, n2, n3);
                a2 = a5;
                a4 = a6;
                a3 = a7;
            }
            arrayList.add((Object)n.a(Date.class, a2));
            arrayList.add((Object)n.a(Timestamp.class, a4));
            arrayList.add((Object)n.a(java.sql.Date.class, a3));
        }
        this.a = f2 = new f(g2.a, g2.c, g2.d, g2.g, g2.k, g2.o, g2.m, g2.n, g2.p, g2.l, g2.b, g2.h, g2.i, g2.j, g2.e, g2.f, (List<u>)arrayList);
    }

    public static b a() {
        return b;
    }
}

