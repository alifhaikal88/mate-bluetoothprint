/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.graphics.Bitmap
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.text.TextUtils
 *  com.bykv.vk.openvk.component.video.api.c
 *  com.bytedance.sdk.component.d.h
 *  com.bytedance.sdk.component.d.i
 *  com.bytedance.sdk.component.d.j
 *  com.bytedance.sdk.component.d.k
 *  com.bytedance.sdk.component.d.o
 *  com.bytedance.sdk.component.d.u
 *  com.bytedance.sdk.component.g.h
 *  com.bytedance.sdk.openadsdk.CacheDirFactory
 *  com.bytedance.sdk.openadsdk.a.b
 *  com.bytedance.sdk.openadsdk.component.d.a
 *  com.bytedance.sdk.openadsdk.core.p
 *  com.bytedance.sdk.openadsdk.core.p$a
 *  com.bytedance.sdk.openadsdk.multipro.b
 *  com.bytedance.sdk.openadsdk.multipro.d.d
 *  com.bytedance.sdk.openadsdk.utils.aa
 *  com.bytedance.sdk.openadsdk.utils.ab
 *  com.bytedance.sdk.openadsdk.utils.j
 *  com.bytedance.sdk.openadsdk.utils.j$a
 *  java.io.File
 *  java.io.FileFilter
 *  java.io.IOException
 *  java.io.InputStream
 *  java.lang.Boolean
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.Exception
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.lang.Throwable
 *  java.util.List
 *  java.util.Map
 *  java.util.concurrent.ConcurrentHashMap
 *  java.util.concurrent.atomic.AtomicInteger
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.bytedance.sdk.openadsdk.component;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import android.text.TextUtils;
import com.bykv.vk.openvk.component.video.api.e.a;
import com.bytedance.sdk.component.d.i;
import com.bytedance.sdk.component.d.j;
import com.bytedance.sdk.component.d.k;
import com.bytedance.sdk.component.d.u;
import com.bytedance.sdk.component.g.h;
import com.bytedance.sdk.component.utils.e;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.component.utils.o;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.core.model.n;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.model.s;
import com.bytedance.sdk.openadsdk.core.model.v;
import com.bytedance.sdk.openadsdk.core.p;
import com.bytedance.sdk.openadsdk.utils.aa;
import com.bytedance.sdk.openadsdk.utils.ab;
import com.bytedance.sdk.openadsdk.utils.ad;
import com.bytedance.sdk.openadsdk.utils.j;
import java.io.File;
import java.io.FileFilter;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;
import org.json.JSONObject;

public class f {
    private static volatile f a;
    private final com.bytedance.sdk.openadsdk.a.b b;
    private final p<com.bytedance.sdk.openadsdk.b.a> c;
    private final Context d;
    private final Map<String, AtomicInteger> e = new ConcurrentHashMap();

    private f(Context context) {
        this.d = context != null ? context.getApplicationContext() : com.bytedance.sdk.openadsdk.core.o.a();
        this.b = new com.bytedance.sdk.openadsdk.a.b(10, 8, true);
        this.c = com.bytedance.sdk.openadsdk.core.o.c();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static f a(Context context) {
        if (a != null) return a;
        Class<f> class_ = f.class;
        synchronized (f.class) {
            if (a != null) return a;
            a = new f(context);
            // ** MonitorExit[var2_1] (shouldn't be in output)
            return a;
        }
    }

    private void a(final q q2, final AdSlot adSlot, final v v2) {
        final int n2 = q2.aZ();
        c c2 = new c(){

            @Override
            public void a() {
                com.bytedance.sdk.openadsdk.component.e.a a2 = new com.bytedance.sdk.openadsdk.component.e.a(n2, q2);
                f.this.a(a2);
                com.bytedance.sdk.openadsdk.component.d.a.a((q)a2.b(), (int)1, (v)v2);
                f.this.b(adSlot);
            }

            @Override
            public void a(int n22, String string) {
                f.this.b(adSlot);
            }
        };
        this.a(q2, adSlot, v2, c2);
    }

    public static void a(q q2, d d2) {
        f.a(q2, d2, 0);
    }

    public static void a(q q2, final d d2, final int n2) {
        String string = q2.K().j();
        if (TextUtils.isEmpty((CharSequence)string)) {
            return;
        }
        com.bytedance.sdk.openadsdk.f.d.a(string).a(q2.K().c()).b(q2.K().b()).d(ad.d(com.bytedance.sdk.openadsdk.core.o.a())).c(ad.c(com.bytedance.sdk.openadsdk.core.o.a())).a(u.b).a(new com.bytedance.sdk.component.d.h(){

            public Bitmap a(Bitmap bitmap) {
                if (n2 <= 0) {
                    return bitmap;
                }
                if (Build.VERSION.SDK_INT >= 17) {
                    return com.bytedance.sdk.component.adexpress.c.a.a(com.bytedance.sdk.openadsdk.core.o.a(), bitmap, n2);
                }
                return null;
            }
        }).a(new com.bytedance.sdk.openadsdk.f.b<Bitmap>(q2, string, new com.bytedance.sdk.component.d.o<Bitmap>(){

            public void a(int n2, String string, Throwable throwable) {
                d d22 = d2;
                if (d22 != null) {
                    d22.a();
                }
            }

            public void a(k<Bitmap> k2) {
                if (k2 != null && k2.b() != null && k2.c() != null) {
                    d d22 = d2;
                    if (d22 != null) {
                        d22.a((Bitmap)k2.b());
                    }
                    return;
                }
                d d3 = d2;
                if (d3 != null) {
                    d3.a();
                }
            }
        }));
    }

    private void b(AdSlot adSlot) {
        AtomicInteger atomicInteger = (AtomicInteger)this.e.get((Object)adSlot.getCodeId());
        if (atomicInteger == null) {
            atomicInteger = new AtomicInteger(0);
        } else {
            atomicInteger.decrementAndGet();
        }
        this.e.put((Object)adSlot.getCodeId(), (Object)atomicInteger);
    }

    private void b(com.bytedance.sdk.openadsdk.component.e.a a2) {
        aa.a((h)new a(a2), (int)5);
    }

    private void b(final q q2, final AdSlot adSlot, final v v2) {
        final int n2 = q2.aZ();
        b b2 = new b(){

            @Override
            public void a() {
                f.this.b(adSlot);
            }

            @Override
            public void a(com.bytedance.sdk.openadsdk.k.a.b b2) {
                com.bytedance.sdk.openadsdk.component.e.a a2 = new com.bytedance.sdk.openadsdk.component.e.a(n2, q2);
                f.this.a(a2);
                com.bytedance.sdk.openadsdk.component.d.a.a((q)a2.b(), (int)1, (v)v2);
                f.this.b(adSlot);
            }
        };
        this.a(q2, v2, b2);
    }

    private int c(AdSlot adSlot) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("material_expiration_time");
        stringBuilder.append(adSlot.getCodeId());
        long l2 = com.bytedance.sdk.openadsdk.multipro.d.d.a((String)"tt_openad", (String)stringBuilder.toString(), (long)-1L);
        Object[] arrobject = new Object[2];
        arrobject[0] = "local cache number : ";
        int n2 = l2 == -1L ? 0 : 1;
        arrobject[1] = n2;
        l.a("TTAppOpenAdCacheManager", arrobject);
        return l2 != -1L;
    }

    public String a(q q2) {
        if (q2 != null && q2.K() != null) {
            File file;
            if (TextUtils.isEmpty((CharSequence)q2.K().k())) {
                return null;
            }
            String string = q2.K().k();
            String string2 = q2.K().n();
            if (TextUtils.isEmpty((CharSequence)string2)) {
                string2 = e.a(string);
            }
            if ((file = com.bytedance.sdk.openadsdk.component.g.a.a(string2)).exists() && file.isFile()) {
                return file.getAbsolutePath();
            }
        }
        return null;
    }

    /*
     * Exception decompiling
     */
    public void a() {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl46.1 : RETURN : trying to set 1 previously set to 0
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:203)
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:1489)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:308)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:182)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:127)
        // org.benf.cfr.reader.entities.attributes.f.c(AttributeCode.java:96)
        // org.benf.cfr.reader.entities.g.p(Method.java:396)
        // org.benf.cfr.reader.entities.d.e(ClassFile.java:890)
        // org.benf.cfr.reader.entities.d.b(ClassFile.java:792)
        // org.benf.cfr.reader.b.a(Driver.java:128)
        // org.benf.cfr.reader.a.a(CfrDriverImpl.java:63)
        // com.njlabs.showjava.decompilers.JavaExtractionWorker.decompileWithCFR(JavaExtractionWorker.kt:61)
        // com.njlabs.showjava.decompilers.JavaExtractionWorker.doWork(JavaExtractionWorker.kt:130)
        // com.njlabs.showjava.decompilers.BaseDecompiler.withAttempt(BaseDecompiler.kt:108)
        // com.njlabs.showjava.workers.DecompilerWorker$b.run(DecompilerWorker.kt:118)
        // java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1167)
        // java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:641)
        // java.lang.Thread.run(Thread.java:929)
        throw new IllegalStateException("Decompilation failed");
    }

    public void a(int n2) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("video_has_cached");
        stringBuilder.append(n2);
        com.bytedance.sdk.openadsdk.multipro.d.d.a((String)"tt_openad", (String)stringBuilder.toString(), (Boolean)true);
    }

    public void a(final AdSlot adSlot) {
        if (adSlot != null) {
            if (!TextUtils.isEmpty((CharSequence)adSlot.getBidAdm())) {
                return;
            }
            AtomicInteger atomicInteger = (AtomicInteger)this.e.get((Object)adSlot.getCodeId());
            if (atomicInteger == null) {
                atomicInteger = new AtomicInteger(0);
            }
            l.a("TTAppOpenAdCacheManager", new Object[]{"local Requesting:", atomicInteger});
            int n2 = atomicInteger.get() + this.c(adSlot);
            if (n2 >= 1) {
                Object[] arrobject = new Object[]{n2, ",The number of preloads exceeds the limit ", 1};
                l.a("TTAppOpenAdCacheManager", arrobject);
                return;
            }
            atomicInteger.incrementAndGet();
            this.e.put((Object)adSlot.getCodeId(), (Object)atomicInteger);
            final v v2 = new v();
            v2.a(ab.a());
            s s2 = new s();
            s2.h = v2;
            s2.d = 2;
            s2.f = 2;
            this.c.a(adSlot, s2, 3, new p.a(){

                public void a(int n2, String string) {
                    l.b("TTAppOpenAdCacheManager", "cache Load App OpenAd From Network fail");
                    f.this.b(adSlot);
                }

                public void a(com.bytedance.sdk.openadsdk.core.model.a a2, com.bytedance.sdk.openadsdk.core.model.b b2) {
                    l.b("TTAppOpenAdCacheManager", "cache Load App Open Ad From Network success");
                    if (a2 != null && a2.c() != null && a2.c().size() != 0) {
                        q q2 = (q)a2.c().get(0);
                        if (q2 != null && q2.br()) {
                            com.bytedance.sdk.openadsdk.component.e.a a3 = new com.bytedance.sdk.openadsdk.component.e.a(q2.aZ(), q2);
                            f.this.a(a3);
                            com.bytedance.sdk.openadsdk.component.d.a.a((q)a3.b(), (int)1, (v)v2);
                            f.this.b(adSlot);
                            return;
                        }
                        if (q.c(q2)) {
                            f.this.a(q2, adSlot, v2);
                            return;
                        }
                        f.this.b(q2, adSlot, v2);
                        return;
                    }
                    l.b("TTAppOpenAdCacheManager", "material is null");
                    b2.a(-3);
                    com.bytedance.sdk.openadsdk.core.model.b.a(b2);
                }
            });
        }
    }

    public void a(com.bytedance.sdk.openadsdk.component.e.a a2) {
        if (a2.b() != null) {
            long l2 = a2.b().ag();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("material_expiration_time");
            stringBuilder.append(a2.a());
            com.bytedance.sdk.openadsdk.multipro.d.d.a((String)"tt_openad", (String)stringBuilder.toString(), (Long)l2);
            this.b(a2);
        }
    }

    public void a(final q q2, AdSlot adSlot, final v v2, final c c2) {
        File file;
        final ab ab2 = ab.a();
        final int n2 = q2.aZ();
        com.bykv.vk.openvk.component.video.api.c.b b2 = q2.K();
        String string = b2.k();
        String string2 = b2.n();
        if (TextUtils.isEmpty((CharSequence)string2)) {
            string2 = e.a(string);
        }
        if ((file = com.bytedance.sdk.openadsdk.component.g.a.a(string2)).exists()) {
            l.b("TTAppOpenAdCacheManager", "The video cache exists locally, use the cache directly");
            com.bytedance.sdk.openadsdk.component.g.a.a(file);
            this.a(n2);
            long l2 = ab2.c();
            if (v2 != null) {
                v2.a(l2);
                v2.a(1);
            }
            c2.a();
            f.a(q2, null);
            return;
        }
        if (com.bytedance.sdk.openadsdk.core.o.d().y(String.valueOf((int)n2)) && !o.d(com.bytedance.sdk.openadsdk.core.o.a())) {
            c2.a(100, "OnlyWifi");
            return;
        }
        com.bytedance.sdk.openadsdk.core.video.a.b b3 = q.a(file.getParent(), q2);
        b3.a("material_meta", q2);
        b3.a("ad_slot", adSlot);
        a.a a2 = new a.a(){

            @Override
            public void a(com.bykv.vk.openvk.component.video.api.c.c c22, int n22) {
                l.b("TTAppOpenAdCacheManager", "Video file caching success");
                f.this.a(n2);
                long l2 = ab2.c();
                com.bytedance.sdk.openadsdk.component.d.a.b((q)q2, (long)l2, (boolean)true);
                v v22 = v2;
                if (v22 != null) {
                    v22.a(l2);
                    v2.a(2);
                }
                c2.a();
                f.a(q2, null);
            }

            /*
             * Exception decompiling
             */
            @Override
            public void a(com.bykv.vk.openvk.component.video.api.c.c var1, int var2, String var3) {
                // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
                // org.benf.cfr.reader.util.ConfusedCFRException: Underrun type stack
                // org.benf.cfr.reader.b.a.c.e.a(StackSim.java:35)
                // org.benf.cfr.reader.b.b.af.a(OperationFactoryPop.java:20)
                // org.benf.cfr.reader.b.b.e.a(JVMInstr.java:315)
                // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:195)
                // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:1489)
                // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:308)
                // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:182)
                // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:127)
                // org.benf.cfr.reader.entities.attributes.f.c(AttributeCode.java:96)
                // org.benf.cfr.reader.entities.g.p(Method.java:396)
                // org.benf.cfr.reader.entities.d.e(ClassFile.java:890)
                // org.benf.cfr.reader.entities.d.c(ClassFile.java:773)
                // org.benf.cfr.reader.entities.d.e(ClassFile.java:870)
                // org.benf.cfr.reader.entities.d.b(ClassFile.java:792)
                // org.benf.cfr.reader.b.a(Driver.java:128)
                // org.benf.cfr.reader.a.a(CfrDriverImpl.java:63)
                // com.njlabs.showjava.decompilers.JavaExtractionWorker.decompileWithCFR(JavaExtractionWorker.kt:61)
                // com.njlabs.showjava.decompilers.JavaExtractionWorker.doWork(JavaExtractionWorker.kt:130)
                // com.njlabs.showjava.decompilers.BaseDecompiler.withAttempt(BaseDecompiler.kt:108)
                // com.njlabs.showjava.workers.DecompilerWorker$b.run(DecompilerWorker.kt:118)
                // java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1167)
                // java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:641)
                // java.lang.Thread.run(Thread.java:929)
                throw new IllegalStateException("Decompilation failed");
            }

            @Override
            public void b(com.bykv.vk.openvk.component.video.api.c.c c22, int n22) {
            }
        };
        com.bytedance.sdk.openadsdk.core.video.d.a.a(b3, a2);
        if (Build.VERSION.SDK_INT < 23) {
            this.a(new File(com.bykv.vk.openvk.component.video.api.c.a().getCacheDir(), "proxy_cache"));
            this.a(n2);
            long l3 = ab2.c();
            com.bytedance.sdk.openadsdk.component.d.a.b((q)q2, (long)l3, (boolean)true);
            if (v2 != null) {
                v2.a(l3);
                v2.a(2);
            }
            c2.a();
            f.a(q2, null);
        }
    }

    public void a(final q q2, final v v2, final b b2) {
        final ab ab2 = ab.a();
        final int n2 = q2.aZ();
        n n3 = (n)q2.Q().get(0);
        String string = n3.g();
        String string2 = n3.a();
        int n4 = n3.b();
        int n5 = n3.c();
        String string3 = TextUtils.isEmpty((CharSequence)string) ? e.a(string2) : string;
        File file = com.bytedance.sdk.openadsdk.component.g.a.b(string3);
        if (this.a(string2, string)) {
            l.b("TTAppOpenAdCacheManager", "The image cache exists locally, directly use the cache");
            this.c(n2);
            long l2 = ab2.c();
            if (v2 != null) {
                v2.a(l2);
                v2.a(1);
            }
            b2.a(null);
            return;
        }
        com.bytedance.sdk.openadsdk.k.a a2 = new com.bytedance.sdk.openadsdk.k.a(string2, n3.g());
        j.a a3 = new j.a(){

            public void a() {
                l.b("TTAppOpenAdCacheManager", "Image loading failed");
                com.bytedance.sdk.openadsdk.component.d.a.a((q)q2, (long)ab2.c(), (boolean)false);
                b2.a();
            }

            public void a(com.bytedance.sdk.openadsdk.k.a.b b22) {
                if (b22.d()) {
                    l.b("TTAppOpenAdCacheManager", "Image loaded successfully");
                    f.this.c(n2);
                    long l2 = ab2.c();
                    com.bytedance.sdk.openadsdk.component.d.a.a((q)q2, (long)l2, (boolean)true);
                    v v22 = v2;
                    if (v22 != null) {
                        v22.a(l2);
                        v2.a(2);
                    }
                    b2.a(b22);
                    return;
                }
                com.bytedance.sdk.openadsdk.component.d.a.a((q)q2, (long)ab2.c(), (boolean)false);
                b2.a();
            }

            public void b() {
                l.b("TTAppOpenAdCacheManager", "Image caching success");
            }
        };
        com.bytedance.sdk.openadsdk.utils.j.a((com.bytedance.sdk.openadsdk.k.a)a2, (int)n4, (int)n5, (j.a)a3, (String)file.getParent());
    }

    public void a(File file) {
        try {
            this.b.a(file);
            return;
        }
        catch (IOException iOException) {
            l.c("TTAppOpenAdCacheManager", "trimFileCache fail", iOException);
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean a(String string, String string2) {
        File file;
        block6 : {
            try {
                if (TextUtils.isEmpty((CharSequence)string2)) {
                    string2 = e.a(string);
                }
                file = com.bytedance.sdk.openadsdk.component.g.a.b(string2);
                InputStream inputStream = com.bytedance.sdk.openadsdk.f.d.a(string, string2);
                if (inputStream == null) break block6;
                try {
                    inputStream.close();
                    return true;
                }
                catch (IOException iOException) {
                    l.e("TTAppOpenAdCacheManager", iOException.getMessage());
                }
                return true;
            }
            catch (Exception exception) {
                l.e("TTAppOpenAdCacheManager", exception.getMessage());
                return false;
            }
        }
        boolean bl = false;
        if (bl) return bl;
        if (com.bytedance.sdk.openadsdk.f.d.a(string, string2, file.getParent())) {
            return true;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(file.getPath());
        stringBuilder.append(".0");
        boolean bl2 = new File(stringBuilder.toString()).exists();
        if (!bl2) return bl;
        return true;
    }

    public String b() {
        String string = new File(CacheDirFactory.getRootDir()).getName();
        if (com.bytedance.sdk.openadsdk.multipro.b.c()) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string);
            stringBuilder.append("/");
            stringBuilder.append("openad_image_cache");
            stringBuilder.append("/");
            return stringBuilder.toString();
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string);
        stringBuilder.append("/");
        stringBuilder.append("/openad_image_cache");
        stringBuilder.append("/");
        return stringBuilder.toString();
    }

    public boolean b(int n2) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("video_has_cached");
        stringBuilder.append(n2);
        return com.bytedance.sdk.openadsdk.multipro.d.d.a((String)"tt_openad", (String)stringBuilder.toString(), (boolean)false);
    }

    public boolean b(q q2) {
        if (q2 != null && q2.Q() != null && q2.Q().size() != 0) {
            if (TextUtils.isEmpty((CharSequence)((n)q2.Q().get(0)).a())) {
                return false;
            }
            n n2 = (n)q2.Q().get(0);
            String string = n2.g();
            return this.a(n2.a(), string);
        }
        return false;
    }

    public void c(int n2) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("image_has_cached");
        stringBuilder.append(n2);
        com.bytedance.sdk.openadsdk.multipro.d.d.a((String)"tt_openad", (String)stringBuilder.toString(), (Boolean)true);
    }

    public boolean d(int n2) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("image_has_cached");
        stringBuilder.append(n2);
        return com.bytedance.sdk.openadsdk.multipro.d.d.a((String)"tt_openad", (String)stringBuilder.toString(), (boolean)false);
    }

    public q e(int n2) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("material_expiration_time");
        stringBuilder.append(n2);
        long l2 = com.bytedance.sdk.openadsdk.multipro.d.d.a((String)"tt_openad", (String)stringBuilder.toString(), (long)-1L);
        q q2 = this.f(n2);
        if (System.currentTimeMillis() / 1000L < l2 && q2 != null) {
            return q2;
        }
        if (q2 != null || l2 != -1L) {
            this.g(n2);
            if (q2 != null) {
                com.bytedance.sdk.openadsdk.component.d.a.a((q)q2);
            }
        }
        return null;
    }

    public q f(int n2) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("material");
        stringBuilder.append(n2);
        String string = com.bytedance.sdk.openadsdk.multipro.d.d.b((String)"tt_openad_materialMeta", (String)stringBuilder.toString(), null);
        if (!TextUtils.isEmpty((CharSequence)string)) {
            String string2;
            try {
                string2 = com.bytedance.sdk.component.utils.a.c(new JSONObject(string).optString("message"));
            }
            catch (JSONException jSONException) {
                l.e("TTAppOpenAdCacheManager", jSONException.getMessage());
                string2 = null;
            }
            if (!TextUtils.isEmpty((CharSequence)string2)) {
                try {
                    q q2 = com.bytedance.sdk.openadsdk.core.b.a(new JSONObject(string2));
                    if (q2 != null) {
                        return q2;
                    }
                }
                catch (JSONException jSONException) {
                    l.e("TTAppOpenAdCacheManager", jSONException.getMessage());
                }
            }
        }
        return null;
    }

    public void g(int n2) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("material");
        stringBuilder.append(n2);
        com.bytedance.sdk.openadsdk.multipro.d.d.a((String)"tt_openad_materialMeta", (String)stringBuilder.toString());
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("material_expiration_time");
        stringBuilder2.append(n2);
        com.bytedance.sdk.openadsdk.multipro.d.d.a((String)"tt_openad", (String)stringBuilder2.toString());
        StringBuilder stringBuilder3 = new StringBuilder();
        stringBuilder3.append("video_has_cached");
        stringBuilder3.append(n2);
        com.bytedance.sdk.openadsdk.multipro.d.d.a((String)"tt_openad", (String)stringBuilder3.toString());
        StringBuilder stringBuilder4 = new StringBuilder();
        stringBuilder4.append("image_has_cached");
        stringBuilder4.append(n2);
        com.bytedance.sdk.openadsdk.multipro.d.d.a((String)"tt_openad", (String)stringBuilder4.toString());
    }

    private class a
    extends h {
        private final com.bytedance.sdk.openadsdk.component.e.a b;

        public a(com.bytedance.sdk.openadsdk.component.e.a a2) {
            super("App Open Ad Write Cache");
            this.b = a2;
        }

        public void run() {
            try {
                String string = com.bytedance.sdk.component.utils.a.a(this.b.b().ao()).toString();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("material");
                stringBuilder.append(this.b.a());
                com.bytedance.sdk.openadsdk.multipro.d.d.a((String)"tt_openad_materialMeta", (String)stringBuilder.toString(), (String)string);
            }
            catch (Throwable throwable) {}
        }
    }

    public static interface b {
        public void a();

        public void a(com.bytedance.sdk.openadsdk.k.a.b var1);
    }

    static interface c {
        public void a();

        public void a(int var1, String var2);
    }

    public static interface d {
        public void a();

        public void a(Bitmap var1);
    }

}

