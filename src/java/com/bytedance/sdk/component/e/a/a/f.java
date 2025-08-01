/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.bytedance.sdk.component.e.a.b.a
 *  com.bytedance.sdk.component.e.a.b.d
 *  com.bytedance.sdk.component.e.a.d.a
 *  com.bytedance.sdk.component.e.a.i
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 *  java.util.List
 *  java.util.Queue
 *  java.util.concurrent.atomic.AtomicLong
 */
package com.bytedance.sdk.component.e.a.a;

import com.bytedance.sdk.component.e.a.a.b.a;
import com.bytedance.sdk.component.e.a.a.b.b;
import com.bytedance.sdk.component.e.a.a.b.c;
import com.bytedance.sdk.component.e.a.a.b.e;
import com.bytedance.sdk.component.e.a.a.b.g;
import com.bytedance.sdk.component.e.a.a.d;
import com.bytedance.sdk.component.e.a.i;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicLong;

public class f
implements d {
    com.bytedance.sdk.component.e.a.a.e a;
    private e b;
    private a c;
    private b d;
    private g e;
    private c f;
    private com.bytedance.sdk.component.e.a.a.b.f g;
    private com.bytedance.sdk.component.e.a.d.b.a h;
    private com.bytedance.sdk.component.e.a.d.b.a i;
    private com.bytedance.sdk.component.e.a.d.b.a j;
    private com.bytedance.sdk.component.e.a.d.b.a k;
    private com.bytedance.sdk.component.e.a.d.b.a l;
    private com.bytedance.sdk.component.e.a.d.b.a m;
    private Queue<String> n;

    public f(Queue<String> queue) {
        this.n = queue;
        this.a = i.e().b();
        if (com.bytedance.sdk.component.e.a.b.a.a()) {
            com.bytedance.sdk.component.e.a.d.b.a a2;
            this.h = a2 = i.e().i();
            this.b = new e(a2, queue);
        }
        if (com.bytedance.sdk.component.e.a.b.a.e()) {
            com.bytedance.sdk.component.e.a.d.b.a a3;
            this.j = a3 = i.e().j();
            this.d = new b(a3, queue);
        }
        if (com.bytedance.sdk.component.e.a.b.a.b()) {
            com.bytedance.sdk.component.e.a.d.b.a a4;
            this.i = a4 = i.e().j();
            this.c = new a(a4, queue);
        }
        if (com.bytedance.sdk.component.e.a.b.a.c()) {
            com.bytedance.sdk.component.e.a.d.b.a a5;
            this.k = a5 = i.e().j();
            this.e = new g(a5, queue);
        }
        if (com.bytedance.sdk.component.e.a.b.a.d()) {
            com.bytedance.sdk.component.e.a.d.b.a a6;
            this.l = a6 = i.e().k();
            this.f = new c(a6, queue);
        }
        if (com.bytedance.sdk.component.e.a.b.a.f()) {
            com.bytedance.sdk.component.e.a.d.b.a a7;
            this.m = a7 = i.e().l();
            this.g = new com.bytedance.sdk.component.e.a.a.b.f(a7, queue);
        }
    }

    @Override
    public List<com.bytedance.sdk.component.e.a.d.a> a(int n2, int n3, List<String> list) {
        List<com.bytedance.sdk.component.e.a.d.a> list2;
        List<com.bytedance.sdk.component.e.a.d.a> list3;
        List<com.bytedance.sdk.component.e.a.d.a> list4;
        List<com.bytedance.sdk.component.e.a.d.a> list5;
        List<com.bytedance.sdk.component.e.a.d.a> list6;
        List<com.bytedance.sdk.component.e.a.d.a> list7;
        if (com.bytedance.sdk.component.e.a.b.a.a() && this.b.b(n2, n3) && (list2 = this.b.a(n2, n3)) != null && list2.size() != 0) {
            com.bytedance.sdk.component.e.a.c.b.a(com.bytedance.sdk.component.e.a.b.d.d.r(), 1);
            return list2;
        }
        if (com.bytedance.sdk.component.e.a.b.a.e() && this.d.b(n2, n3) && (list6 = this.d.a(n2, n3)) != null && list6.size() != 0) {
            return list6;
        }
        if (com.bytedance.sdk.component.e.a.b.a.b() && this.c.b(n2, n3) && (list7 = this.c.a(n2, n3)) != null && list7.size() != 0) {
            com.bytedance.sdk.component.e.a.c.b.a(com.bytedance.sdk.component.e.a.b.d.d.s(), 1);
            return list7;
        }
        if (com.bytedance.sdk.component.e.a.b.a.c() && this.e.b(n2, n3) && (list4 = this.e.a(n2, n3)) != null && list4.size() != 0) {
            com.bytedance.sdk.component.e.a.c.b.a(com.bytedance.sdk.component.e.a.b.d.d.t(), 1);
            return list4;
        }
        if (com.bytedance.sdk.component.e.a.b.a.d() && this.f.b(n2, n3) && (list5 = this.f.a(n2, n3)) != null && list5.size() != 0) {
            com.bytedance.sdk.component.e.a.c.b.a(com.bytedance.sdk.component.e.a.b.d.d.u(), 1);
            return list5;
        }
        if (com.bytedance.sdk.component.e.a.b.a.f() && this.g.b(n2, n3) && (list3 = this.g.a(n2, n3)) != null && list3.size() != 0) {
            return list3;
        }
        return null;
    }

    @Override
    public void a(int n2, List<com.bytedance.sdk.component.e.a.d.a> list) {
        if (list != null && list.size() != 0 && list.get(0) != null) {
            com.bytedance.sdk.component.e.a.d.a a2 = (com.bytedance.sdk.component.e.a.d.a)list.get(0);
            byte by = a2.e();
            byte by2 = a2.d();
            if (by2 == 0 && by == 1 && com.bytedance.sdk.component.e.a.b.a.a()) {
                this.b.a(n2, list);
                return;
            }
            if (by2 == 3 && by == 2 && com.bytedance.sdk.component.e.a.b.a.e()) {
                this.d.a(n2, list);
                return;
            }
            if (by2 == 0 && by == 2 && com.bytedance.sdk.component.e.a.b.a.b()) {
                this.c.a(n2, list);
                return;
            }
            if (by2 == 1 && by == 2 && com.bytedance.sdk.component.e.a.b.a.c()) {
                this.e.a(n2, list);
                return;
            }
            if (by2 == 1 && by == 3 && com.bytedance.sdk.component.e.a.b.a.d()) {
                this.f.a(n2, list);
                return;
            }
            if (by2 == 2 && by == 3 && com.bytedance.sdk.component.e.a.b.a.f()) {
                this.g.a(n2, list);
            }
        }
    }

    @Override
    public void a(com.bytedance.sdk.component.e.a.d.a a2, int n2) {
        byte by;
        byte by2;
        block18 : {
            block17 : {
                block16 : {
                    block15 : {
                        block14 : {
                            by = a2.d();
                            by2 = a2.e();
                            if (by != 0 || by2 != 1) break block14;
                            try {
                                if (!com.bytedance.sdk.component.e.a.b.a.a()) break block14;
                                this.b.a(a2);
                                return;
                            }
                            catch (Throwable throwable) {
                                throwable.printStackTrace();
                            }
                        }
                        if (by == 3 && by2 == 2) {
                            if (!com.bytedance.sdk.component.e.a.b.a.e()) break block15;
                            this.d.a(a2);
                            return;
                        }
                    }
                    if (by == 0 && by2 == 2) {
                        if (!com.bytedance.sdk.component.e.a.b.a.b()) break block16;
                        this.c.a(a2);
                        return;
                    }
                }
                if (by == 1 && by2 == 2) {
                    if (!com.bytedance.sdk.component.e.a.b.a.c()) break block17;
                    this.e.a(a2);
                    return;
                }
            }
            if (by == 1 && by2 == 3) {
                if (!com.bytedance.sdk.component.e.a.b.a.d()) break block18;
                this.f.a(a2);
                return;
            }
        }
        if (by == 2 && by2 == 3) {
            if (com.bytedance.sdk.component.e.a.b.a.f()) {
                this.g.a(a2);
                return;
            }
        }
    }

    @Override
    public boolean a(int n2, boolean bl) {
        a a2;
        com.bytedance.sdk.component.e.a.d.b.a a3;
        com.bytedance.sdk.component.e.a.a.b.f f2;
        com.bytedance.sdk.component.e.a.d.b.a a4;
        com.bytedance.sdk.component.e.a.d.b.a a5;
        c c2;
        b b2;
        com.bytedance.sdk.component.e.a.d.b.a a6;
        e e2;
        g g2;
        com.bytedance.sdk.component.e.a.d.b.a a7;
        com.bytedance.sdk.component.e.a.d.b.a a8;
        return com.bytedance.sdk.component.e.a.b.a.a() && (e2 = this.b) != null && (a6 = this.h) != null && e2.b(n2, a6.a()) || com.bytedance.sdk.component.e.a.b.a.e() && (b2 = this.d) != null && (a7 = this.j) != null && b2.b(n2, a7.a()) || com.bytedance.sdk.component.e.a.b.a.b() && (a2 = this.c) != null && (a8 = this.i) != null && a2.b(n2, a8.a()) || com.bytedance.sdk.component.e.a.b.a.c() && (g2 = this.e) != null && (a5 = this.k) != null && g2.b(n2, a5.a()) || com.bytedance.sdk.component.e.a.b.a.d() && (c2 = this.f) != null && (a4 = this.l) != null && c2.b(n2, a4.a()) || com.bytedance.sdk.component.e.a.b.a.f() && (f2 = this.g) != null && (a3 = this.m) != null && f2.b(n2, a3.a());
    }
}

