/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.bykv.vk.openvk.preload.a.d.a
 *  java.io.IOException
 *  java.lang.AssertionError
 *  java.lang.Boolean
 *  java.lang.Class
 *  java.lang.Number
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.reflect.Type
 *  java.util.ArrayList
 *  java.util.Iterator
 *  java.util.Map
 *  java.util.Map$Entry
 *  java.util.Set
 */
package com.bykv.vk.openvk.preload.a.b.a;

import com.bykv.vk.openvk.preload.a.b.a.m;
import com.bykv.vk.openvk.preload.a.b.a.n;
import com.bykv.vk.openvk.preload.a.b.b;
import com.bykv.vk.openvk.preload.a.b.c;
import com.bykv.vk.openvk.preload.a.b.i;
import com.bykv.vk.openvk.preload.a.b.k;
import com.bykv.vk.openvk.preload.a.f;
import com.bykv.vk.openvk.preload.a.p;
import com.bykv.vk.openvk.preload.a.r;
import com.bykv.vk.openvk.preload.a.t;
import com.bykv.vk.openvk.preload.a.u;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

public final class g
implements u {
    final boolean a;
    private final c b;

    public g(c c2, boolean bl) {
        this.b = c2;
        this.a = bl;
    }

    @Override
    public final <T> t<T> a(f f2, com.bykv.vk.openvk.preload.a.c.a<T> a2) {
        Type type = a2.c;
        if (!Map.class.isAssignableFrom(a2.b)) {
            return null;
        }
        Type[] arrtype = b.b(type, b.b(type));
        Type type2 = arrtype[0];
        t<Object> t2 = type2 != Boolean.TYPE && type2 != Boolean.class ? f2.a(com.bykv.vk.openvk.preload.a.c.a.a(type2)) : n.f;
        t<Boolean> t3 = t2;
        t<?> t4 = f2.a(com.bykv.vk.openvk.preload.a.c.a.a(arrtype[1]));
        i<T> i2 = this.b.a(a2);
        a a3 = new a(f2, arrtype[0], t3, arrtype[1], t4, i2);
        return a3;
    }

    final class a<K, V>
    extends t<Map<K, V>> {
        private final t<K> b;
        private final t<V> c;
        private final i<? extends Map<K, V>> d;

        public a(f f2, Type type, t<K> t2, Type type2, t<V> t3, i<? extends Map<K, V>> i2) {
            this.b = new m<K>(f2, t2, type);
            this.c = new m<V>(f2, t3, type2);
            this.d = i2;
        }

        @Override
        public final /* synthetic */ Object a(com.bykv.vk.openvk.preload.a.d.a a2) throws IOException {
            com.bykv.vk.openvk.preload.a.d.b b2 = a2.f();
            if (b2 == com.bykv.vk.openvk.preload.a.d.b.i) {
                a2.k();
                return null;
            }
            Map<K, V> map = this.d.a();
            if (b2 == com.bykv.vk.openvk.preload.a.d.b.a) {
                a2.a();
                while (a2.e()) {
                    a2.a();
                    K k2 = this.b.a(a2);
                    if (map.put(k2, this.c.a(a2)) == null) {
                        a2.b();
                        continue;
                    }
                    throw new r("duplicate key: ".concat(String.valueOf(k2)));
                }
                a2.b();
                return map;
            }
            a2.c();
            while (a2.e()) {
                com.bykv.vk.openvk.preload.a.b.f.a.a(a2);
                K k3 = this.b.a(a2);
                if (map.put(k3, this.c.a(a2)) == null) continue;
                throw new r("duplicate key: ".concat(String.valueOf(k3)));
            }
            a2.d();
            return map;
        }

        @Override
        public final /* synthetic */ void a(com.bykv.vk.openvk.preload.a.d.c c2, Object object) throws IOException {
            Map map = (Map)object;
            if (map == null) {
                c2.e();
                return;
            }
            if (!g.this.a) {
                c2.c();
                for (Map.Entry entry : map.entrySet()) {
                    c2.a(String.valueOf((Object)entry.getKey()));
                    this.c.a(c2, entry.getValue());
                }
                c2.d();
                return;
            }
            ArrayList arrayList = new ArrayList(map.size());
            ArrayList arrayList2 = new ArrayList(map.size());
            Iterator iterator = map.entrySet().iterator();
            int n2 = 0;
            boolean bl = false;
            while (iterator.hasNext()) {
                Map.Entry entry = (Map.Entry)iterator.next();
                com.bykv.vk.openvk.preload.a.k k2 = this.b.a(entry.getKey());
                arrayList.add((Object)k2);
                arrayList2.add(entry.getValue());
                boolean bl2 = k2 instanceof com.bykv.vk.openvk.preload.a.i || k2 instanceof com.bykv.vk.openvk.preload.a.n;
                bl |= bl2;
            }
            if (bl) {
                c2.a();
                int n3 = arrayList.size();
                while (n2 < n3) {
                    c2.a();
                    k.a((com.bykv.vk.openvk.preload.a.k)arrayList.get(n2), c2);
                    this.c.a(c2, arrayList2.get(n2));
                    c2.b();
                    ++n2;
                }
                c2.b();
                return;
            }
            c2.c();
            int n4 = arrayList.size();
            while (n2 < n4) {
                block15 : {
                    String string2;
                    block12 : {
                        com.bykv.vk.openvk.preload.a.k k3;
                        block10 : {
                            block14 : {
                                p p2;
                                block13 : {
                                    block11 : {
                                        k3 = (com.bykv.vk.openvk.preload.a.k)arrayList.get(n2);
                                        if (!(k3 instanceof p)) break block10;
                                        p2 = k3.g();
                                        if (!(p2.a instanceof Number)) break block11;
                                        string2 = String.valueOf((Object)p2.a());
                                        break block12;
                                    }
                                    if (!(p2.a instanceof Boolean)) break block13;
                                    string2 = Boolean.toString((boolean)p2.f());
                                    break block12;
                                }
                                if (!(p2.a instanceof String)) break block14;
                                string2 = p2.b();
                                break block12;
                            }
                            throw new AssertionError();
                        }
                        if (!(k3 instanceof com.bykv.vk.openvk.preload.a.m)) break block15;
                        string2 = "null";
                    }
                    c2.a(string2);
                    this.c.a(c2, arrayList2.get(n2));
                    ++n2;
                    continue;
                }
                throw new AssertionError();
            }
            c2.d();
        }
    }

}

