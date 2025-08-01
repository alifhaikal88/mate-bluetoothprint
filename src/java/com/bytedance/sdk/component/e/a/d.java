/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.os.Looper
 *  android.text.TextUtils
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Thread
 *  java.lang.Throwable
 *  java.util.List
 *  java.util.concurrent.Executor
 */
package com.bytedance.sdk.component.e.a;

import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import com.bytedance.sdk.component.e.a.a.a.e;
import com.bytedance.sdk.component.e.a.b.b.a;
import com.bytedance.sdk.component.e.a.b.b.b;
import com.bytedance.sdk.component.e.a.c;
import com.bytedance.sdk.component.e.a.f;
import com.bytedance.sdk.component.e.a.i;
import com.bytedance.sdk.component.utils.q;
import java.util.List;
import java.util.concurrent.Executor;

public class d {
    public static final d a = new d();

    private void a(int n2) {
        if (n2 == 0) {
            a.a();
            return;
        }
        if (n2 == 1) {
            b.a();
        }
    }

    private void a(com.bytedance.sdk.component.e.a.a a2) {
        Executor executor;
        if (Looper.myLooper() != Looper.getMainLooper()) {
            com.bytedance.sdk.component.e.a.c.a.a();
            return;
        }
        f f2 = a2.b();
        if (f2 != null && (executor = f2.f()) != null) {
            executor.execute(new Runnable(){

                public void run() {
                    com.bytedance.sdk.component.e.a.c.a.a();
                }
            });
        }
    }

    private void a(com.bytedance.sdk.component.e.a.d.a a2, int n2) {
        if (n2 == 0) {
            a.a(a2);
            return;
        }
        if (n2 == 1) {
            b.a(a2);
        }
    }

    private void a(String string2, int n2) {
        if (n2 == 0) {
            a.a(string2);
            return;
        }
        if (n2 == 1) {
            b.a(string2);
        }
    }

    private void a(String string2, List<String> list, boolean bl, int n2) {
        if (n2 == 0) {
            a.a(string2, list, bl);
            return;
        }
        if (n2 == 1) {
            b.a(string2, list, bl);
        }
    }

    private boolean a(Context context, f f2) {
        if (context != null && f2 != null) {
            if (f2.g() == 2) {
                return true;
            }
            if (f2.g() == 1) {
                return f2.o();
            }
            try {
                boolean bl = q.a(context);
                return bl;
            }
            catch (Throwable throwable) {
                com.bytedance.sdk.component.e.a.c.c.d(throwable.getMessage());
                return true;
            }
        }
        return false;
    }

    private void b(int n2) {
        if (n2 == 0) {
            a.b();
            return;
        }
        if (n2 == 1) {
            b.b();
        }
    }

    private void b(com.bytedance.sdk.component.e.a.a a2, Context context) {
        c.a((Object)context, "context == null");
        c.a(a2, "AdLogConfig == null");
        c.a(a2.b(), "AdLogDepend ==null");
    }

    private void b(final com.bytedance.sdk.component.e.a.d.a a2) {
        final f f2 = i.e().m();
        if (a2 != null && f2 != null && i.e().d() != null) {
            if (f2.e() == null) {
                return;
            }
            if (i.e().a()) {
                boolean bl = this.a(i.e().d(), f2);
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("dispatchEvent mainProcess:");
                stringBuilder.append(bl);
                com.bytedance.sdk.component.e.a.c.c.a(stringBuilder.toString());
                if (bl) {
                    i.e().a(a2);
                    return;
                }
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("sub thread dispatch:");
                stringBuilder2.append(this.d());
                com.bytedance.sdk.component.e.a.c.c.a(stringBuilder2.toString());
                if (this.d()) {
                    f2.e().execute((Runnable)new com.bytedance.sdk.component.e.a.e.e("dispatchEvent"){

                        public void run() {
                            d.this.a(a2, f2.g());
                        }
                    });
                    return;
                }
                this.a(a2, f2.g());
                return;
            }
            i.e().a(a2);
        }
    }

    private boolean d() {
        return Thread.currentThread() == Looper.getMainLooper().getThread();
    }

    public void a() {
        com.bytedance.sdk.component.e.a.c.c.a("EventMultiUtils start");
        final f f2 = i.e().m();
        if (f2 != null && i.e().d() != null) {
            if (f2.e() == null) {
                return;
            }
            if (i.e().a()) {
                if (this.a(i.e().d(), f2)) {
                    i.e().g();
                    return;
                }
                if (this.d()) {
                    f2.e().execute((Runnable)new com.bytedance.sdk.component.e.a.e.e("start"){

                        public void run() {
                            com.bytedance.sdk.component.e.a.c.c.a("TTExecutor start");
                            d.this.a(f2.g());
                        }
                    });
                    return;
                }
                this.a(f2.g());
                return;
            }
            i.e().g();
        }
    }

    public void a(com.bytedance.sdk.component.e.a.a a2, Context context) {
        this.b(a2, context);
        i.e().a(context);
        i.e().a(a2.g());
        i.e().a(a2.d());
        i.e().b(a2.e());
        i.e().c(a2.f());
        i.e().d(a2.c());
        i i2 = i.e();
        com.bytedance.sdk.component.e.a.a.e e2 = a2.a() == null ? e.a : a2.a();
        i2.a(e2);
        i.e().a(a2.h());
        i.e().a(a2.b());
        com.bytedance.sdk.component.e.a.b.c.c.a(a2.j());
        com.bytedance.sdk.component.e.a.b.c.c.b(a2.i());
        this.a(a2);
    }

    public void a(com.bytedance.sdk.component.e.a.d.a a2) {
        this.b(a2);
    }

    public void a(final String string2) {
        final f f2 = i.e().m();
        if (f2 != null && i.e().d() != null) {
            if (f2.e() == null) {
                return;
            }
            if (!f2.i()) {
                return;
            }
            if (f2.g() == 0 && TextUtils.isEmpty((CharSequence)string2)) {
                return;
            }
            if (i.e().a() && !this.a(i.e().d(), f2)) {
                if (this.d()) {
                    f2.e().execute((Runnable)new com.bytedance.sdk.component.e.a.e.e("trackFailed"){

                        public void run() {
                            d.this.a(string2, f2.g());
                        }
                    });
                    return;
                }
                this.a(string2, f2.g());
                return;
            }
            i.e().a(string2);
        }
    }

    public void a(final String string2, final List<String> list, final boolean bl) {
        final f f2 = i.e().m();
        if (f2 != null && i.e().d() != null) {
            if (f2.e() == null) {
                return;
            }
            if (!f2.i()) {
                return;
            }
            if (f2.g() == 1 ? list == null || list.isEmpty() : f2.g() == 0 && (TextUtils.isEmpty((CharSequence)string2) || list == null || list.isEmpty())) {
                return;
            }
            if (i.e().a() && !this.a(i.e().d(), f2)) {
                if (this.d()) {
                    Executor executor = f2.e();
                    com.bytedance.sdk.component.e.a.e.e e2 = new com.bytedance.sdk.component.e.a.e.e("trackFailed"){

                        public void run() {
                            d.this.a(string2, (List<String>)list, bl, f2.g());
                        }
                    };
                    executor.execute((Runnable)e2);
                    return;
                }
                this.a(string2, list, bl, f2.g());
                return;
            }
            i.e().a(string2, list, bl);
        }
    }

    public void b() {
        final f f2 = i.e().m();
        if (f2 != null && i.e().d() != null) {
            if (f2.e() == null) {
                return;
            }
            if (i.e().a()) {
                if (this.a(i.e().d(), f2)) {
                    i.e().h();
                    return;
                }
                if (this.d()) {
                    f2.e().execute((Runnable)new com.bytedance.sdk.component.e.a.e.e("stop"){

                        public void run() {
                            d.this.b(f2.g());
                        }
                    });
                    return;
                }
                this.b(f2.g());
                return;
            }
            i.e().h();
        }
    }

    public void c() {
    }

}

