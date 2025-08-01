/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.bytedance.sdk.component.a.a
 *  com.bytedance.sdk.component.a.b
 *  com.bytedance.sdk.component.a.c
 *  com.bytedance.sdk.component.a.d
 *  com.bytedance.sdk.component.a.d$a
 *  com.bytedance.sdk.component.a.d$b
 *  com.bytedance.sdk.component.a.e
 *  com.bytedance.sdk.component.a.f
 *  com.bytedance.sdk.component.a.h
 *  com.bytedance.sdk.component.a.i
 *  com.bytedance.sdk.component.a.j
 *  com.bytedance.sdk.component.a.k
 *  com.bytedance.sdk.component.a.k$b
 *  com.bytedance.sdk.component.a.m
 *  com.bytedance.sdk.component.a.q
 *  com.bytedance.sdk.component.a.s
 *  com.bytedance.sdk.component.a.t
 *  com.bytedance.sdk.component.a.t$a
 *  com.bytedance.sdk.component.a.u
 *  com.bytedance.sdk.component.a.v
 *  com.bytedance.sdk.component.a.v$a
 *  com.bytedance.sdk.component.a.w
 *  com.bytedance.sdk.component.a.w$a
 *  com.bytedance.sdk.component.a.x
 *  com.bytedance.sdk.component.a.y
 *  java.lang.Class
 *  java.lang.Exception
 *  java.lang.IllegalStateException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.lang.reflect.ParameterizedType
 *  java.lang.reflect.Type
 *  java.util.ArrayList
 *  java.util.HashMap
 *  java.util.HashSet
 *  java.util.Iterator
 *  java.util.List
 *  java.util.Map
 *  java.util.Set
 *  org.json.JSONException
 */
package com.bytedance.sdk.component.a;

import com.bytedance.sdk.component.a.b;
import com.bytedance.sdk.component.a.c;
import com.bytedance.sdk.component.a.d;
import com.bytedance.sdk.component.a.e;
import com.bytedance.sdk.component.a.f;
import com.bytedance.sdk.component.a.h;
import com.bytedance.sdk.component.a.i;
import com.bytedance.sdk.component.a.j;
import com.bytedance.sdk.component.a.k;
import com.bytedance.sdk.component.a.m;
import com.bytedance.sdk.component.a.q;
import com.bytedance.sdk.component.a.s;
import com.bytedance.sdk.component.a.t;
import com.bytedance.sdk.component.a.u;
import com.bytedance.sdk.component.a.v;
import com.bytedance.sdk.component.a.w;
import com.bytedance.sdk.component.a.x;
import com.bytedance.sdk.component.a.y;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONException;

class g
implements w.a {
    private final h a;
    private final u b;
    private final Map<String, b> c = new HashMap();
    private final Map<String, d.b> d = new HashMap();
    private final List<q> e = new ArrayList();
    private final Set<d> f = new HashSet();
    private final m g;
    private final boolean h;
    private final boolean i;
    private final com.bytedance.sdk.component.a.a j;

    g(j j2, com.bytedance.sdk.component.a.a a2, v v2) {
        u u2;
        this.j = a2;
        this.a = j2.d;
        this.b = u2 = new u(v2, j2.l, j2.m);
        u2.a((w.a)this);
        u2.a(j2.p);
        this.g = j2.i;
        this.h = j2.h;
        this.i = j2.o;
    }

    private a a(final q q2, c c2, x x2) throws Exception {
        c2.a(q2, new t(q2.d, x2, new t.a(){}));
        return new a(false, y.a());
    }

    private a a(final q q2, final d d2, f f2) throws Exception {
        this.f.add((Object)d2);
        d2.a(this.a(q2.e, (b)d2), f2, new d.a(){

            public void a(Throwable throwable) {
                if (g.this.j == null) {
                    return;
                }
                g.this.j.b(y.a((Throwable)throwable), q2);
                g.this.f.remove((Object)d2);
            }
        });
        return new a(false, y.a());
    }

    private a a(q q2, e e2, f f2) throws Exception {
        Object object = e2.a(this.a(q2.e, (b)e2), f2);
        return new a(true, y.a((String)this.a.a(object)));
    }

    private Object a(String string, b b2) throws JSONException {
        return this.a.a(string, g.a((Object)b2)[0]);
    }

    private static Type[] a(Object object) {
        Type type = object.getClass().getGenericSuperclass();
        if (type != null) {
            return ((ParameterizedType)type).getActualTypeArguments();
        }
        throw new IllegalStateException("Method is not parameterized?!");
    }

    private x b(String string, b b2) {
        if (this.i) {
            return x.c;
        }
        return this.b.a(this.h, string, b2);
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    a a(q var1_1, f var2_2) throws Exception {
        block8 : {
            var3_3 = (b)this.c.get((Object)var1_1.d);
            if (var3_3 == null) ** GOTO lbl26
            try {
                var2_2.d = var23_4 = this.b(var2_2.b, var3_3);
                if (var23_4 == null) {
                    var24_5 = this.g;
                    if (var24_5 != null) {
                        var24_5.a(var2_2.b, var1_1.d, 1);
                    }
                    var25_6 = new StringBuilder();
                    var25_6.append("Permission denied, call: ");
                    var25_6.append((Object)var1_1);
                    i.a((String)var25_6.toString());
                    throw new s(-1);
                }
                if (var3_3 instanceof e) {
                    var28_7 = new StringBuilder();
                    var28_7.append("Processing stateless call: ");
                    var28_7.append((Object)var1_1);
                    i.a((String)var28_7.toString());
                    return this.a(var1_1, (e)var3_3, var2_2);
                }
                if (var3_3 instanceof c) {
                    var31_8 = new StringBuilder();
                    var31_8.append("Processing raw call: ");
                    var31_8.append((Object)var1_1);
                    i.a((String)var31_8.toString());
                    return this.a(var1_1, (c)var3_3, var23_4);
                }
lbl26: // 3 sources:
                if ((var9_9 = (d.b)this.d.get((Object)var1_1.d)) != null) {
                    var10_10 = var9_9.a();
                    var10_10.a(var1_1.d);
                    var2_2.d = var11_11 = this.b(var2_2.b, (b)var10_10);
                    if (var11_11 != null) {
                        var12_12 = new StringBuilder();
                        var12_12.append("Processing stateful call: ");
                        var12_12.append((Object)var1_1);
                        i.a((String)var12_12.toString());
                        return this.a(var1_1, var10_10, var2_2);
                    }
                    var15_13 = new StringBuilder();
                    var15_13.append("Permission denied, call: ");
                    var15_13.append((Object)var1_1);
                    i.a((String)var15_13.toString());
                    var10_10.e();
                    throw new s(-1);
                }
                var18_14 = this.g;
                if (var18_14 == null) break block8;
            }
            catch (v.a var4_16) {
                var5_17 = new StringBuilder();
                var5_17.append("No remote permission config fetched, call pending: ");
                var5_17.append((Object)var1_1);
                i.a((String)var5_17.toString(), (Throwable)var4_16);
                this.e.add((Object)var1_1);
                return new a(false, y.a());
            }
            var18_14.a(var2_2.b, var1_1.d, 2);
        }
        var19_15 = new StringBuilder();
        var19_15.append("Received call: ");
        var19_15.append((Object)var1_1);
        var19_15.append(", but not registered.");
        i.b((String)var19_15.toString());
        return null;
    }

    void a() {
        Iterator iterator = this.f.iterator();
        while (iterator.hasNext()) {
            ((d)iterator.next()).f();
        }
        this.f.clear();
        this.c.clear();
        this.d.clear();
        this.b.b((w.a)this);
    }

    void a(String string, d.b b2) {
        this.d.put((Object)string, (Object)b2);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("JsBridge stateful method registered: ");
        stringBuilder.append(string);
        i.a((String)stringBuilder.toString());
    }

    void a(String string, e<?, ?> e2) {
        e2.a(string);
        this.c.put((Object)string, e2);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("JsBridge stateless method registered: ");
        stringBuilder.append(string);
        i.a((String)stringBuilder.toString());
    }

    static final class a {
        boolean a;
        String b;

        private a(boolean bl, String string) {
            this.a = bl;
            this.b = string;
        }
    }

}

