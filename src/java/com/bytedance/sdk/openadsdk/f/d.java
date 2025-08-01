/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  com.bytedance.sdk.component.b.a.b
 *  com.bytedance.sdk.component.b.a.f
 *  com.bytedance.sdk.component.b.a.j
 *  com.bytedance.sdk.component.b.a.l
 *  com.bytedance.sdk.component.b.a.l$a
 *  com.bytedance.sdk.component.b.a.n
 *  com.bytedance.sdk.component.b.a.o
 *  com.bytedance.sdk.component.d.b
 *  com.bytedance.sdk.component.d.b.d
 *  com.bytedance.sdk.component.d.b.e
 *  com.bytedance.sdk.component.d.c.a.a
 *  com.bytedance.sdk.component.d.c.b
 *  com.bytedance.sdk.component.d.c.c.b
 *  com.bytedance.sdk.component.d.c.e
 *  com.bytedance.sdk.component.d.c.e$a
 *  com.bytedance.sdk.component.d.d
 *  com.bytedance.sdk.component.d.e
 *  com.bytedance.sdk.component.d.f
 *  com.bytedance.sdk.component.d.g
 *  com.bytedance.sdk.component.d.j
 *  com.bytedance.sdk.component.d.m
 *  com.bytedance.sdk.component.d.n
 *  com.bytedance.sdk.component.d.s
 *  com.bytedance.sdk.component.f.a
 *  com.bytedance.sdk.component.utils.l
 *  com.bytedance.sdk.openadsdk.CacheDirFactory
 *  com.bytedance.sdk.openadsdk.core.model.n
 *  com.bytedance.sdk.openadsdk.core.o
 *  com.bytedance.sdk.openadsdk.k.c
 *  com.bytedance.sdk.openadsdk.utils.aa
 *  com.bytedance.sdk.openadsdk.utils.ad
 *  com.bytedance.sdk.openadsdk.utils.z
 *  java.io.Closeable
 *  java.io.File
 *  java.io.InputStream
 *  java.lang.Long
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.Runtime
 *  java.lang.String
 *  java.lang.System
 *  java.lang.Throwable
 *  java.util.HashMap
 *  java.util.Map
 *  java.util.concurrent.ExecutorService
 */
package com.bytedance.sdk.openadsdk.f;

import android.content.Context;
import com.bytedance.sdk.component.b.a.f;
import com.bytedance.sdk.component.b.a.j;
import com.bytedance.sdk.component.b.a.l;
import com.bytedance.sdk.component.b.a.o;
import com.bytedance.sdk.component.d.c.c.b;
import com.bytedance.sdk.component.d.c.e;
import com.bytedance.sdk.component.d.g;
import com.bytedance.sdk.component.d.m;
import com.bytedance.sdk.component.d.s;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.core.model.n;
import com.bytedance.sdk.openadsdk.f.e;
import com.bytedance.sdk.openadsdk.k.c;
import com.bytedance.sdk.openadsdk.utils.aa;
import com.bytedance.sdk.openadsdk.utils.ad;
import com.bytedance.sdk.openadsdk.utils.z;
import java.io.Closeable;
import java.io.File;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;

public class d {
    public static com.bytedance.sdk.component.d.j a(n n2) {
        return a.b(n2);
    }

    public static com.bytedance.sdk.component.d.j a(String string2) {
        return a.b(string2);
    }

    public static com.bytedance.sdk.component.d.n a() {
        return a.a;
    }

    public static InputStream a(String string2, String string3) {
        return a.b(string2, string3);
    }

    public static boolean a(String string2, String string3, String string4) {
        return a.b(string2, string3, string4);
    }

    private static final class a {
        private static final com.bytedance.sdk.component.d.n a = a.a(com.bytedance.sdk.openadsdk.core.o.a());

        private static com.bytedance.sdk.component.d.j a(com.bytedance.sdk.component.d.j j2) {
            if (z.a()) {
                j2 = j2.a((s)new e());
            }
            return j2;
        }

        private static com.bytedance.sdk.component.d.n a(Context context) {
            com.bytedance.sdk.component.d.c.a.a a2 = new com.bytedance.sdk.component.d.c.a.a(Math.max((int)Math.min((int)(Long.valueOf((long)Runtime.getRuntime().maxMemory()).intValue() / 16), (int)83886080), (int)10485760), 41943040L, new File(CacheDirFactory.getImageCacheDir()));
            return com.bytedance.sdk.component.d.c.b.a((Context)context, (m)new e.a().a((com.bytedance.sdk.component.d.b)a2).a(aa.b()).a(new com.bytedance.sdk.component.d.d(){

                private com.bytedance.sdk.component.d.b.d a(com.bytedance.sdk.component.d.b.e e2, Throwable throwable) {
                    com.bytedance.sdk.component.utils.l.d((String)"ImageLoaderWrapper", (String)throwable.getMessage());
                    if (e2 != null) {
                        e2.c(System.currentTimeMillis());
                    }
                    com.bytedance.sdk.component.d.b.d d2 = new com.bytedance.sdk.component.d.b.d(98765, (Object)throwable, "net failed");
                    d2.a((g)e2);
                    return d2;
                }

                private Map<String, String> a(com.bytedance.sdk.component.d.e e2, com.bytedance.sdk.component.b.a.n n2) {
                    if (e2.b()) {
                        f f2 = n2.g();
                        HashMap hashMap = new HashMap();
                        int n3 = f2.a();
                        for (int i2 = 0; i2 < n3; ++i2) {
                            String string2 = f2.a(i2);
                            String string3 = f2.b(i2);
                            if (string2 == null) continue;
                            hashMap.put((Object)string2, (Object)string3);
                        }
                        return hashMap;
                    }
                    return null;
                }

                public /* synthetic */ com.bytedance.sdk.component.d.f a(com.bytedance.sdk.component.d.e e2) {
                    return this.b(e2);
                }

                /*
                 * Enabled aggressive block sorting
                 * Enabled unnecessary exception pruning
                 * Enabled aggressive exception aggregation
                 */
                public com.bytedance.sdk.component.d.b.d b(com.bytedance.sdk.component.d.e e2) {
                    com.bytedance.sdk.component.d.b.d d2;
                    j j2 = c.a().b().e();
                    l l2 = new l.a().a(e2.a()).a().b();
                    boolean bl = e2.c();
                    com.bytedance.sdk.component.b.a.n n2 = null;
                    com.bytedance.sdk.component.d.b.e e3 = bl ? new com.bytedance.sdk.component.d.b.e() : null;
                    if (e3 != null) {
                        e3.a(System.currentTimeMillis());
                    }
                    try {
                        n2 = j2.a(l2).a();
                        if (e3 != null) {
                            e3.b(System.currentTimeMillis());
                        }
                        Map<String, String> map = this.a(e2, n2);
                        byte[] arrby = n2.f().d();
                        if (e3 != null) {
                            e3.c(System.currentTimeMillis());
                        }
                        d2 = new com.bytedance.sdk.component.d.b.d(n2.c(), (Object)arrby, "", map);
                        d2.a((g)e3);
                    }
                    catch (Throwable throwable) {
                        try {
                            com.bytedance.sdk.component.d.b.d d3 = this.a(e3, throwable);
                            return d3;
                        }
                        finally {
                            b.a((Closeable)n2);
                        }
                    }
                    b.a((Closeable)n2);
                    return d2;
                }
            }).a());
        }

        private static com.bytedance.sdk.component.d.j b(n n2) {
            return a.a(a.a(n2.a()).a(n2.b()).b(n2.c()).d(ad.d((Context)com.bytedance.sdk.openadsdk.core.o.a())).c(ad.c((Context)com.bytedance.sdk.openadsdk.core.o.a())).a(n2.g()));
        }

        private static com.bytedance.sdk.component.d.j b(String string2) {
            return a.a(a.a(string2).d(ad.d((Context)com.bytedance.sdk.openadsdk.core.o.a())).c(ad.c((Context)com.bytedance.sdk.openadsdk.core.o.a())));
        }

        private static InputStream b(String string2, String string3) {
            return a.a(string2, string3);
        }

        private static boolean b(String string2, String string3, String string4) {
            return a.a(string2, string3, string4);
        }

    }

}

