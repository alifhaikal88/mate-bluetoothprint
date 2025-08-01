/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.text.TextUtils
 *  com.bytedance.sdk.component.e.a.b.a
 *  com.bytedance.sdk.component.e.a.b.d
 *  com.bytedance.sdk.component.e.a.d.a
 *  com.bytedance.sdk.component.e.a.i
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.lang.Throwable
 *  java.util.Iterator
 *  java.util.List
 *  java.util.concurrent.atomic.AtomicLong
 */
package com.bytedance.sdk.component.e.a.a;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.component.e.a.a.a.a.a;
import com.bytedance.sdk.component.e.a.a.a.a.b;
import com.bytedance.sdk.component.e.a.a.a.a.d;
import com.bytedance.sdk.component.e.a.a.a.a.e;
import com.bytedance.sdk.component.e.a.a.a.a.f;
import com.bytedance.sdk.component.e.a.a.a.a.g;
import com.bytedance.sdk.component.e.a.i;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

public class c
implements com.bytedance.sdk.component.e.a.a.d {
    private d a;
    private a b;
    private b c;
    private g d;
    private f e;
    private e f;
    private com.bytedance.sdk.component.e.a.d.b.a g;
    private com.bytedance.sdk.component.e.a.d.b.a h;
    private com.bytedance.sdk.component.e.a.d.b.a i;
    private com.bytedance.sdk.component.e.a.d.b.a j;
    private com.bytedance.sdk.component.e.a.d.b.a k;
    private com.bytedance.sdk.component.e.a.d.b.a l;

    public c() {
        Context context = i.e().d();
        if (com.bytedance.sdk.component.e.a.b.a.a()) {
            com.bytedance.sdk.component.e.a.d.b.a a2;
            this.g = a2 = i.e().i();
            this.a = new d(context, a2);
        }
        if (com.bytedance.sdk.component.e.a.b.a.e()) {
            com.bytedance.sdk.component.e.a.d.b.a a3;
            this.i = a3 = i.e().j();
            this.c = new b(context, a3);
        }
        if (com.bytedance.sdk.component.e.a.b.a.b()) {
            com.bytedance.sdk.component.e.a.d.b.a a4;
            this.h = a4 = i.e().j();
            this.b = new a(context, a4);
        }
        if (com.bytedance.sdk.component.e.a.b.a.c()) {
            com.bytedance.sdk.component.e.a.d.b.a a5;
            this.j = a5 = i.e().j();
            this.d = new g(context, a5);
        }
        if (com.bytedance.sdk.component.e.a.b.a.d()) {
            com.bytedance.sdk.component.e.a.d.b.a a6;
            this.k = a6 = i.e().k();
            this.e = new f(context, a6);
        }
        if (com.bytedance.sdk.component.e.a.b.a.f()) {
            com.bytedance.sdk.component.e.a.d.b.a a7;
            this.l = a7 = i.e().l();
            this.f = new e(context, a7);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean a(List<com.bytedance.sdk.component.e.a.d.a> list, List<String> list2) {
        if (list == null || list.isEmpty() || list2 == null || list2.isEmpty()) return list != null && !list.isEmpty();
        {
            try {
                Iterator iterator = list.iterator();
                while (iterator.hasNext()) {
                    String string;
                    com.bytedance.sdk.component.e.a.d.a a2 = (com.bytedance.sdk.component.e.a.d.a)iterator.next();
                    if (a2 == null || TextUtils.isEmpty((CharSequence)(string = a2.c())) || !list2.contains((Object)string)) continue;
                    iterator.remove();
                }
                return list != null && !list.isEmpty();
            }
            catch (Throwable throwable) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("deleteMemList: ");
                stringBuilder.append(throwable.getMessage());
                com.bytedance.sdk.component.e.a.c.c.b("DBCacheStrategy", stringBuilder.toString());
            }
        }
        return list != null && !list.isEmpty();
    }

    @Override
    public List<com.bytedance.sdk.component.e.a.d.a> a(int n2, int n3, List<String> list) {
        List<com.bytedance.sdk.component.e.a.d.a> list2;
        List<com.bytedance.sdk.component.e.a.d.a> list3;
        List<com.bytedance.sdk.component.e.a.d.a> list4;
        List<com.bytedance.sdk.component.e.a.d.a> list5;
        List<com.bytedance.sdk.component.e.a.d.a> list6;
        List<com.bytedance.sdk.component.e.a.d.a> list7;
        if (com.bytedance.sdk.component.e.a.b.a.a() && this.a(list5 = this.a.a("_id"), list)) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("high db get size:");
            stringBuilder.append(list5.size());
            com.bytedance.sdk.component.e.a.c.c.a(stringBuilder.toString());
            com.bytedance.sdk.component.e.a.c.b.a(com.bytedance.sdk.component.e.a.b.d.d.w(), 1);
            return list5;
        }
        if (com.bytedance.sdk.component.e.a.b.a.e() && this.a(list4 = this.c.a("_id"), list)) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("v3ad db get :");
            stringBuilder.append(list4.size());
            com.bytedance.sdk.component.e.a.c.c.a(stringBuilder.toString());
            return list4;
        }
        if (com.bytedance.sdk.component.e.a.b.a.b() && this.a(list6 = this.b.a("_id"), list)) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("adevent db get :");
            stringBuilder.append(list6.size());
            com.bytedance.sdk.component.e.a.c.c.a(stringBuilder.toString());
            com.bytedance.sdk.component.e.a.c.b.a(com.bytedance.sdk.component.e.a.b.d.d.x(), 1);
            return list6;
        }
        if (com.bytedance.sdk.component.e.a.b.a.c() && this.a(list2 = this.d.a("_id"), list)) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("real stats db get :");
            stringBuilder.append(list2.size());
            com.bytedance.sdk.component.e.a.c.c.a(stringBuilder.toString());
            com.bytedance.sdk.component.e.a.c.b.a(com.bytedance.sdk.component.e.a.b.d.d.y(), 1);
            return list2;
        }
        if (com.bytedance.sdk.component.e.a.b.a.d() && this.a(list3 = this.e.a("_id"), list)) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("batch db get :");
            stringBuilder.append(list3.size());
            com.bytedance.sdk.component.e.a.c.c.a(stringBuilder.toString());
            com.bytedance.sdk.component.e.a.c.b.a(com.bytedance.sdk.component.e.a.b.d.d.z(), 1);
            return list3;
        }
        if (com.bytedance.sdk.component.e.a.b.a.f() && this.a(list7 = this.f.a("_id"), list)) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("other db get :");
            stringBuilder.append(list7.size());
            com.bytedance.sdk.component.e.a.c.c.a(stringBuilder.toString());
            return list7;
        }
        return null;
    }

    @Override
    public void a(int n2, List<com.bytedance.sdk.component.e.a.d.a> list) {
        com.bytedance.sdk.component.e.a.c.c.a("dbCache handleResult start");
        if (list != null && list.size() != 0 && list.get(0) != null) {
            com.bytedance.sdk.component.e.a.d.a a2 = (com.bytedance.sdk.component.e.a.d.a)list.get(0);
            if (n2 == 200 || n2 == -1) {
                com.bytedance.sdk.component.e.a.c.b.a(com.bytedance.sdk.component.e.a.b.d.d.X(), list.size());
                if (n2 != 200) {
                    com.bytedance.sdk.component.e.a.c.b.a(com.bytedance.sdk.component.e.a.b.d.d.Z(), list.size());
                }
                if (a2.d() == 0 && a2.e() == 1) {
                    if (com.bytedance.sdk.component.e.a.b.a.a()) {
                        this.a.b(list);
                    }
                } else if (a2.d() == 3 && a2.e() == 2) {
                    if (com.bytedance.sdk.component.e.a.b.a.e()) {
                        this.c.b(list);
                    }
                } else if (a2.d() == 0 && a2.e() == 2) {
                    if (com.bytedance.sdk.component.e.a.b.a.b()) {
                        this.b.b(list);
                    }
                } else if (a2.d() == 1 && a2.e() == 2) {
                    if (com.bytedance.sdk.component.e.a.b.a.c()) {
                        this.d.b(list);
                    }
                } else if (a2.d() == 1 && a2.e() == 3) {
                    if (com.bytedance.sdk.component.e.a.b.a.d()) {
                        this.e.b(list);
                    }
                } else if (a2.d() == 2 && a2.e() == 3 && com.bytedance.sdk.component.e.a.b.a.f()) {
                    this.f.b(list);
                }
            }
        }
        com.bytedance.sdk.component.e.a.c.c.a("dbCache handleResult end");
    }

    @Override
    public void a(com.bytedance.sdk.component.e.a.d.a a2, int n2) {
        if (a2 == null) {
            return;
        }
        try {
            a2.b(System.currentTimeMillis());
            if (a2.d() == 0 && a2.e() == 1) {
                if (com.bytedance.sdk.component.e.a.b.a.a()) {
                    this.a.a(a2);
                    return;
                }
            } else if (a2.d() == 3 && a2.e() == 2) {
                if (com.bytedance.sdk.component.e.a.b.a.e()) {
                    this.c.a(a2);
                    return;
                }
            } else if (a2.d() == 0 && a2.e() == 2) {
                if (com.bytedance.sdk.component.e.a.b.a.b()) {
                    this.b.a(a2);
                    return;
                }
            } else if (a2.d() == 1 && a2.e() == 2) {
                if (com.bytedance.sdk.component.e.a.b.a.c()) {
                    this.d.a(a2);
                    return;
                }
            } else if (a2.d() == 1 && a2.e() == 3) {
                if (com.bytedance.sdk.component.e.a.b.a.d()) {
                    this.e.a(a2);
                    return;
                }
            } else if (a2.d() == 2 && a2.e() == 3 && com.bytedance.sdk.component.e.a.b.a.f()) {
                this.f.a(a2);
                return;
            }
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
            com.bytedance.sdk.component.e.a.c.b.a(com.bytedance.sdk.component.e.a.b.d.d.G(), 1);
        }
    }

    @Override
    public boolean a(int n2, boolean bl) {
        a a2;
        d d2;
        f f2;
        g g2;
        b b2;
        e e2;
        if (com.bytedance.sdk.component.e.a.b.a.a() && (d2 = this.a) != null && d2.a(n2)) {
            com.bytedance.sdk.component.e.a.c.b.a(com.bytedance.sdk.component.e.a.b.d.d.n(), 1);
            return true;
        }
        if (com.bytedance.sdk.component.e.a.b.a.e() && (b2 = this.c) != null && b2.a(n2)) {
            return true;
        }
        if (com.bytedance.sdk.component.e.a.b.a.b() && (a2 = this.b) != null && a2.a(n2)) {
            com.bytedance.sdk.component.e.a.c.b.a(com.bytedance.sdk.component.e.a.b.d.d.o(), 1);
            return true;
        }
        if (com.bytedance.sdk.component.e.a.b.a.c() && (g2 = this.d) != null && g2.a(n2)) {
            com.bytedance.sdk.component.e.a.c.b.a(com.bytedance.sdk.component.e.a.b.d.d.p(), 1);
            return true;
        }
        if (com.bytedance.sdk.component.e.a.b.a.d() && (f2 = this.e) != null && f2.a(n2)) {
            com.bytedance.sdk.component.e.a.c.b.a(com.bytedance.sdk.component.e.a.b.d.d.q(), 1);
            return true;
        }
        return com.bytedance.sdk.component.e.a.b.a.f() && (e2 = this.f) != null && e2.a(n2);
    }

    public List<com.bytedance.sdk.component.e.a.d.a> b(com.bytedance.sdk.component.e.a.d.a a2, int n2) {
        if (a2.d() == 0 && a2.e() == 1 && com.bytedance.sdk.component.e.a.b.a.a()) {
            if (this.g.b() > n2) {
                int n3 = this.g.b() - n2;
                List<com.bytedance.sdk.component.e.a.d.a> list = this.a.a(n3, "_id");
                if (list != null && list.size() != 0) {
                    com.bytedance.sdk.component.e.a.c.b.a(com.bytedance.sdk.component.e.a.b.d.d.A(), 1);
                }
                return list;
            }
            return null;
        }
        if (a2.d() == 3 && a2.e() == 2 && com.bytedance.sdk.component.e.a.b.a.e()) {
            if (this.i.b() > n2) {
                int n4 = this.i.b() - n2;
                return this.c.a(n4, "_id");
            }
        } else if (a2.d() == 0 && a2.e() == 2 && com.bytedance.sdk.component.e.a.b.a.b()) {
            if (this.h.b() > n2) {
                int n5 = this.h.b() - n2;
                List<com.bytedance.sdk.component.e.a.d.a> list = this.b.a(n5, "_id");
                if (list != null && list.size() != 0) {
                    com.bytedance.sdk.component.e.a.c.b.a(com.bytedance.sdk.component.e.a.b.d.d.B(), 1);
                }
                return list;
            }
        } else if (a2.d() == 1 && a2.e() == 2 && com.bytedance.sdk.component.e.a.b.a.c()) {
            if (this.j.b() > n2) {
                int n6 = this.j.b() - n2;
                List<com.bytedance.sdk.component.e.a.d.a> list = this.d.a(n6, "_id");
                if (list != null && list.size() != 0) {
                    com.bytedance.sdk.component.e.a.c.b.a(com.bytedance.sdk.component.e.a.b.d.d.C(), 1);
                }
                return list;
            }
        } else if (a2.d() == 1 && a2.e() == 3 && com.bytedance.sdk.component.e.a.b.a.d()) {
            if (this.k.b() > n2) {
                int n7 = this.k.b() - n2;
                List<com.bytedance.sdk.component.e.a.d.a> list = this.e.a(n7, "_id");
                if (list != null && list.size() != 0) {
                    com.bytedance.sdk.component.e.a.c.b.a(com.bytedance.sdk.component.e.a.b.d.d.D(), 1);
                }
                return list;
            }
        } else if (a2.d() == 2 && a2.e() == 3 && com.bytedance.sdk.component.e.a.b.a.f() && this.l.b() > n2) {
            int n8 = this.l.b() - n2;
            return this.f.a(n8, "_id");
        }
        return null;
    }
}

