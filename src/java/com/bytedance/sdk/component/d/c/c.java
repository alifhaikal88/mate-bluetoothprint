/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.graphics.Bitmap
 *  android.graphics.Bitmap$Config
 *  android.os.Handler
 *  android.os.Looper
 *  android.text.TextUtils
 *  android.util.Log
 *  android.widget.ImageView
 *  android.widget.ImageView$ScaleType
 *  com.bytedance.sdk.component.d.b
 *  com.bytedance.sdk.component.d.c.a
 *  com.bytedance.sdk.component.d.c.f
 *  com.bytedance.sdk.component.d.d.h
 *  com.bytedance.sdk.component.d.g
 *  com.bytedance.sdk.component.d.h
 *  com.bytedance.sdk.component.d.i
 *  com.bytedance.sdk.component.d.j
 *  com.bytedance.sdk.component.d.k
 *  com.bytedance.sdk.component.d.o
 *  com.bytedance.sdk.component.d.s
 *  com.bytedance.sdk.component.d.t
 *  com.bytedance.sdk.component.d.u
 *  java.io.File
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.lang.ref.WeakReference
 *  java.util.Queue
 *  java.util.concurrent.ExecutorService
 *  java.util.concurrent.Future
 *  java.util.concurrent.LinkedBlockingQueue
 */
package com.bytedance.sdk.component.d.c;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.widget.ImageView;
import com.bytedance.sdk.component.d.c.f;
import com.bytedance.sdk.component.d.g;
import com.bytedance.sdk.component.d.h;
import com.bytedance.sdk.component.d.i;
import com.bytedance.sdk.component.d.j;
import com.bytedance.sdk.component.d.k;
import com.bytedance.sdk.component.d.o;
import com.bytedance.sdk.component.d.s;
import com.bytedance.sdk.component.d.t;
import com.bytedance.sdk.component.d.u;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.Queue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;

public class c
implements i {
    private int A;
    Future<?> a;
    private String b;
    private String c;
    private String d;
    private o e;
    private ImageView.ScaleType f;
    private Bitmap.Config g;
    private int h;
    private int i;
    private h j;
    private u k;
    private WeakReference<ImageView> l;
    private volatile boolean m;
    private boolean n;
    private boolean o;
    private s p;
    private t q;
    private Queue<com.bytedance.sdk.component.d.d.i> r = new LinkedBlockingQueue();
    private final Handler s = new Handler(Looper.getMainLooper());
    private boolean t = true;
    private g u;
    private int v;
    private f w;
    private com.bytedance.sdk.component.d.c.a x;
    private com.bytedance.sdk.component.d.b y;
    private int z;

    private c(b b2) {
        this.b = b2.d;
        this.e = new a(b2.a);
        this.l = new WeakReference((Object)b2.b);
        this.f = b2.e;
        this.g = b2.f;
        this.h = b2.g;
        this.i = b2.h;
        u u2 = b2.i == null ? u.a : b2.i;
        this.k = u2;
        t t2 = b2.j == null ? t.b : b2.j;
        this.q = t2;
        this.p = b2.k;
        this.y = this.a(b2);
        if (!TextUtils.isEmpty((CharSequence)b2.c)) {
            this.b(b2.c);
            this.a(b2.c);
        }
        this.n = b2.l;
        this.o = b2.m;
        this.w = b2.p;
        this.j = b2.q;
        this.A = b2.s;
        this.z = b2.r;
        this.r.add((Object)new com.bytedance.sdk.component.d.d.c());
    }

    private com.bytedance.sdk.component.d.b a(b b2) {
        if (b2.o != null) {
            return b2.o;
        }
        if (!TextUtils.isEmpty((CharSequence)b2.n)) {
            return com.bytedance.sdk.component.d.c.a.a.a(new File(b2.n));
        }
        return com.bytedance.sdk.component.d.c.a.a.f();
    }

    private void a(int n2, String string2, Throwable throwable) {
        new com.bytedance.sdk.component.d.d.h(n2, string2, throwable).a(this);
        this.r.clear();
    }

    static /* synthetic */ WeakReference e(c c2) {
        return c2.l;
    }

    static /* synthetic */ u f(c c2) {
        return c2.k;
    }

    static /* synthetic */ h h(c c2) {
        return c2.j;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private i u() {
        f f2;
        block6 : {
            f2 = this.w;
            if (f2 != null) break block6;
            o o2 = this.e;
            if (o2 == null) return this;
            o2.a(1005, "not init !", null);
            return this;
        }
        ExecutorService executorService = f2.e();
        if (executorService == null) return this;
        try {
            this.a = executorService.submit(new Runnable(){

                /*
                 * Enabled aggressive block sorting
                 * Enabled unnecessary exception pruning
                 * Enabled aggressive exception aggregation
                 */
                public void run() {
                    try {
                        com.bytedance.sdk.component.d.d.i i2;
                        while (!c.this.m && (i2 = (com.bytedance.sdk.component.d.d.i)c.this.r.poll()) != null) {
                            if (c.this.p != null) {
                                c.this.p.a(i2.a(), (i)c.this);
                            }
                            i2.a(c.this);
                            if (c.this.p == null) continue;
                            c.this.p.b(i2.a(), (i)c.this);
                        }
                        if (!c.this.m) return;
                        c.this.a(1003, "canceled", null);
                        return;
                    }
                    catch (Throwable throwable) {
                        c.this.a(2000, throwable.getMessage(), throwable);
                        if (c.this.p == null) return;
                        c.this.p.b("exception", (i)c.this);
                    }
                }
            });
            return this;
        }
        catch (Exception exception) {
            Log.e((String)"ImageRequest", (String)exception.getMessage());
        }
        return this;
    }

    public String a() {
        return this.b;
    }

    public void a(int n2) {
        this.v = n2;
    }

    public void a(com.bytedance.sdk.component.d.c.a a2) {
        this.x = a2;
    }

    public void a(g g2) {
        this.u = g2;
    }

    public void a(String string2) {
        this.d = string2;
    }

    public void a(boolean bl) {
        this.t = bl;
    }

    public boolean a(com.bytedance.sdk.component.d.d.i i2) {
        if (this.m) {
            return false;
        }
        return this.r.add((Object)i2);
    }

    public int b() {
        return this.h;
    }

    public void b(String string2) {
        WeakReference<ImageView> weakReference = this.l;
        if (weakReference != null && weakReference.get() != null) {
            ((ImageView)this.l.get()).setTag(1094453505, (Object)string2);
        }
        this.c = string2;
    }

    public int c() {
        return this.i;
    }

    public ImageView.ScaleType d() {
        return this.f;
    }

    public String e() {
        return this.c;
    }

    public int f() {
        return this.z;
    }

    public int g() {
        return this.A;
    }

    public o h() {
        return this.e;
    }

    public String i() {
        return this.d;
    }

    public Bitmap.Config j() {
        return this.g;
    }

    public u k() {
        return this.k;
    }

    public boolean l() {
        return this.n;
    }

    public boolean m() {
        return this.o;
    }

    public boolean n() {
        return this.t;
    }

    public g o() {
        return this.u;
    }

    public int p() {
        return this.v;
    }

    public com.bytedance.sdk.component.d.c.a q() {
        return this.x;
    }

    public f r() {
        return this.w;
    }

    public com.bytedance.sdk.component.d.b s() {
        return this.y;
    }

    public String t() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.e());
        stringBuilder.append((Object)this.k());
        return stringBuilder.toString();
    }

    private class a
    implements o {
        private o b;

        public a(o o2) {
            this.b = o2;
        }

        private boolean a(ImageView imageView) {
            boolean bl = false;
            if (imageView != null) {
                Object object = imageView.getTag(1094453505);
                bl = false;
                if (object != null) {
                    boolean bl2 = object.equals((Object)c.this.c);
                    bl = false;
                    if (bl2) {
                        bl = true;
                    }
                }
            }
            return bl;
        }

        public void a(final int n2, final String string2, final Throwable throwable) {
            if (c.this.q == t.b) {
                c.this.s.post(new Runnable(){

                    public void run() {
                        if (a.this.b != null) {
                            a.this.b.a(n2, string2, throwable);
                        }
                    }
                });
                return;
            }
            o o2 = this.b;
            if (o2 != null) {
                o2.a(n2, string2, throwable);
            }
        }

        /*
         * Exception decompiling
         */
        public void a(k var1) {
            // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
            // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl60.1 : ALOAD_0 : trying to set 1 previously set to 0
            // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:203)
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

    }

    public static class b
    implements j {
        private o a;
        private ImageView b;
        private String c;
        private String d;
        private ImageView.ScaleType e;
        private Bitmap.Config f;
        private int g;
        private int h;
        private u i;
        private t j;
        private s k;
        private boolean l;
        private boolean m;
        private String n;
        private com.bytedance.sdk.component.d.b o;
        private f p;
        private h q;
        private int r;
        private int s;

        public b(f f2) {
            this.p = f2;
        }

        public i a(ImageView imageView) {
            this.b = imageView;
            return new c(this).u();
        }

        public i a(o o2) {
            this.a = o2;
            return new c(this).u();
        }

        public i a(o o2, t t2) {
            this.j = t2;
            return this.a(o2);
        }

        public j a(int n2) {
            this.g = n2;
            return this;
        }

        public j a(Bitmap.Config config) {
            this.f = config;
            return this;
        }

        public j a(ImageView.ScaleType scaleType) {
            this.e = scaleType;
            return this;
        }

        public j a(h h2) {
            this.q = h2;
            return this;
        }

        public j a(s s2) {
            this.k = s2;
            return this;
        }

        public j a(u u2) {
            this.i = u2;
            return this;
        }

        public j a(String string2) {
            this.c = string2;
            return this;
        }

        public j a(boolean bl) {
            this.m = bl;
            return this;
        }

        public j b(int n2) {
            this.h = n2;
            return this;
        }

        public j b(String string2) {
            this.n = string2;
            return this;
        }

        public j c(int n2) {
            this.r = n2;
            return this;
        }

        public j c(String string2) {
            this.d = string2;
            return this;
        }

        public j d(int n2) {
            this.s = n2;
            return this;
        }
    }

}

