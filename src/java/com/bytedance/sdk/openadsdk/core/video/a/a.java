/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.Context
 *  android.graphics.SurfaceTexture
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.os.Looper
 *  android.os.Message
 *  android.view.SurfaceHolder
 *  android.view.View
 *  android.view.ViewGroup
 *  com.bykv.vk.openvk.component.video.a.e.a
 *  com.bykv.vk.openvk.component.video.api.b.a
 *  com.bykv.vk.openvk.component.video.api.d.b
 *  com.bykv.vk.openvk.component.video.api.d.c
 *  com.bykv.vk.openvk.component.video.api.d.c$a
 *  com.bykv.vk.openvk.component.video.api.d.c$b
 *  com.bykv.vk.openvk.component.video.api.d.c$d
 *  com.bykv.vk.openvk.component.video.api.renderview.SSRenderTextureView
 *  com.bykv.vk.openvk.component.video.api.renderview.b
 *  com.bytedance.sdk.openadsdk.b.a.d
 *  com.bytedance.sdk.openadsdk.core.g.f
 *  com.bytedance.sdk.openadsdk.core.o
 *  com.bytedance.sdk.openadsdk.core.video.nativevideo.a
 *  com.bytedance.sdk.openadsdk.n.a
 *  com.bytedance.sdk.openadsdk.utils.v
 *  java.lang.Math
 *  java.lang.NoSuchFieldError
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.ref.WeakReference
 *  java.util.ArrayList
 *  java.util.Collection
 *  java.util.Iterator
 *  java.util.List
 *  java.util.Map
 *  java.util.concurrent.atomic.AtomicBoolean
 */
package com.bytedance.sdk.openadsdk.core.video.a;

import android.app.Activity;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Build;
import android.os.Looper;
import android.os.Message;
import android.view.SurfaceHolder;
import android.view.View;
import android.view.ViewGroup;
import com.bykv.vk.openvk.component.video.api.d.c;
import com.bykv.vk.openvk.component.video.api.renderview.SSRenderTextureView;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.component.utils.s;
import com.bytedance.sdk.component.utils.x;
import com.bytedance.sdk.openadsdk.b.d.b.o;
import com.bytedance.sdk.openadsdk.b.g;
import com.bytedance.sdk.openadsdk.core.g.f;
import com.bytedance.sdk.openadsdk.core.h;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.core.video.a.b;
import com.bytedance.sdk.openadsdk.core.video.c.d;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.e;
import com.bytedance.sdk.openadsdk.core.widget.e;
import com.bytedance.sdk.openadsdk.utils.t;
import com.bytedance.sdk.openadsdk.utils.v;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

public abstract class a
implements c,
x.a,
com.bytedance.sdk.openadsdk.core.video.nativevideo.a {
    protected f A;
    protected long B;
    protected Runnable C = new Runnable(){

        public void run() {
            String string = a.this.a;
            Object[] arrobject = new Object[]{"resumeVideo: run ", a.this.l};
            l.b(string, arrobject);
            a.this.u();
        }
    };
    private long D;
    private long E = 0L;
    private boolean F = true;
    private int G = 1;
    protected String a = "TTAD.VideoController";
    protected final x b = new x(Looper.getMainLooper(), this);
    protected SurfaceHolder c;
    protected SurfaceTexture d;
    protected d e;
    protected e f;
    protected final q g;
    protected long h = 0L;
    protected long i = 0L;
    protected final Context j;
    protected final List<Runnable> k = new ArrayList();
    protected boolean l = false;
    protected boolean m = false;
    protected boolean n = true;
    protected boolean o;
    protected boolean p = false;
    protected boolean q = false;
    protected boolean r = false;
    protected AtomicBoolean s = new AtomicBoolean(false);
    protected boolean t;
    protected boolean u = true;
    protected b v;
    protected boolean w;
    protected final ViewGroup x;
    protected WeakReference<c.b> y;
    protected c.a z;

    public a(Context context, q q2, ViewGroup viewGroup) {
        this.g = q2;
        this.j = context;
        this.x = viewGroup;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.a);
        stringBuilder.append(this.hashCode());
        this.a = stringBuilder.toString();
    }

    private void F() {
        e e2 = this.f;
        if (e2 != null) {
            e2.d(0);
            this.f.a(false, false);
            this.f.c(false);
            this.f.e();
            this.f.g();
        }
    }

    private void a(long l2, boolean bl) {
        if (this.e == null) {
            return;
        }
        if (bl) {
            this.F();
        }
        this.e.a(l2);
    }

    private boolean d(int n2) {
        return this.f.b(n2);
    }

    private boolean r() {
        e e2 = this.f;
        if (e2 != null) {
            return e2.m() instanceof SSRenderTextureView;
        }
        return false;
    }

    protected final void A() {
        o.a a2 = new o.a();
        a2.a(this.e());
        a2.c(this.h() / (long)this.D());
        a2.b(this.f());
        com.bytedance.sdk.openadsdk.b.d.a.a.b((com.bykv.vk.openvk.component.video.api.b.a)this.v(), a2);
    }

    protected final void B() {
        o.a a2 = new o.a();
        a2.a(this.e());
        a2.c(this.h() / (long)this.D());
        a2.b(this.f());
        com.bytedance.sdk.openadsdk.b.d.a.a.a((com.bykv.vk.openvk.component.video.api.b.a)this.f, a2);
    }

    protected final void C() {
        com.bytedance.sdk.openadsdk.b.d.a.a.a(this.g, (com.bykv.vk.openvk.component.video.api.b.a)this.f, this.v);
    }

    public int D() {
        return this.G;
    }

    protected final void E() {
        com.bytedance.sdk.openadsdk.b.a.d.a((List)com.bytedance.sdk.openadsdk.n.a.a(this.g.U(), (boolean)true, (q)this.g));
    }

    public final void a() {
        d d2 = this.e;
        if (d2 != null) {
            d2.k();
        }
        if (!this.t && this.s.get()) {
            this.B();
        }
    }

    /*
     * Exception decompiling
     */
    public final void a(int var1) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl29.1 : ILOAD_3 : trying to set 1 previously set to 0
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

    public void a(long l2) {
        this.h = l2;
        this.i = Math.max((long)this.i, (long)l2);
    }

    @Override
    public void a(Message message) {
    }

    protected final void a(com.bykv.vk.openvk.component.video.api.c.a a2) {
        o.a a3 = new o.a();
        a3.b(this.f());
        a3.c(this.h() / (long)this.D());
        a3.a(this.e());
        a3.a(a2);
        com.bytedance.sdk.openadsdk.b.d.a.a.c((com.bykv.vk.openvk.component.video.api.b.a)this.v(), a3);
    }

    public final void a(com.bykv.vk.openvk.component.video.api.d.b b2, int n2) {
        if (this.e == null) {
            return;
        }
        this.a(this.D, this.d(n2));
    }

    public final void a(com.bykv.vk.openvk.component.video.api.d.b b2, int n2, boolean bl) {
        Context context = this.j;
        if (context == null) {
            return;
        }
        long l2 = (long)(1.0f * (float)((long)n2 * this.B) / (float)s.l(context, "tt_video_progress_max"));
        this.D = this.B > 0L ? (long)((int)l2) : 0L;
        e e2 = this.f;
        if (e2 != null) {
            e2.a(this.D);
        }
    }

    public void a(com.bykv.vk.openvk.component.video.api.d.b b2, SurfaceTexture surfaceTexture) {
        this.l = true;
        this.d = surfaceTexture;
        d d2 = this.e;
        if (d2 != null) {
            d2.a(surfaceTexture);
            this.e.a(this.l);
        }
        l.c(this.a, "surfaceTextureCreated: ");
        this.t();
    }

    public void a(com.bykv.vk.openvk.component.video.api.d.b b2, SurfaceHolder surfaceHolder) {
        this.l = true;
        this.c = surfaceHolder;
        d d2 = this.e;
        if (d2 == null) {
            return;
        }
        d2.a(surfaceHolder);
        l.c(this.a, "surfaceCreated: ");
        this.t();
    }

    public void a(com.bykv.vk.openvk.component.video.api.d.b b2, SurfaceHolder surfaceHolder, int n2, int n3, int n4) {
    }

    public void a(com.bykv.vk.openvk.component.video.api.d.b b2, View view, boolean bl) {
    }

    public final void a(com.bykv.vk.openvk.component.video.api.d.b b2, View view, boolean bl, boolean bl2) {
        d d2;
        if (this.n) {
            this.a();
        }
        if (bl && !this.n && !this.y()) {
            this.f.b(true ^ this.z(), false);
            this.f.a(bl2, true, false);
        }
        if ((d2 = this.e) != null && d2.f()) {
            this.f.f();
            this.f.e();
            return;
        }
        this.f.f();
    }

    public final void a(c.a a2) {
        this.z = a2;
    }

    public final void a(c.b b2) {
        this.y = new WeakReference((Object)b2);
    }

    public void a(c.d d2) {
    }

    protected final void a(g g2) {
        if (!this.s.compareAndSet(false, true)) {
            return;
        }
        o.a a2 = new o.a();
        a2.a(this.x());
        a2.c(this.h());
        com.bytedance.sdk.openadsdk.b.d.a.a.a(o.a(), (com.bykv.vk.openvk.component.video.api.b.a)this.f, a2, g2);
    }

    public final void a(e.a a2, String string) {
        int n2 = 4.a[a2.ordinal()];
        if (n2 != 1) {
            if (n2 != 2) {
                if (n2 != 3) {
                    return;
                }
                this.b();
                this.p = false;
                this.q = true;
                return;
            }
            this.c();
            return;
        }
        this.a();
    }

    protected void a(Runnable runnable) {
        if (this.f.v() && this.l) {
            runnable.run();
            return;
        }
        this.b(runnable);
    }

    public final void a(Map<String, Object> map) {
    }

    public void a(boolean bl) {
        this.n = bl;
        e e2 = this.f;
        if (e2 != null) {
            e2.d(bl);
        }
    }

    public void b(int n2) {
        this.G = n2;
    }

    public void b(long l2) {
        this.E = l2;
    }

    public void b(com.bykv.vk.openvk.component.video.api.c.c c2) {
        b b2;
        this.v = b2 = (b)c2;
        this.o = b2.h();
        c2.d(String.valueOf((int)this.g.aZ()));
    }

    public final void b(com.bykv.vk.openvk.component.video.api.d.b b2, int n2) {
        e e2 = this.f;
        if (e2 != null) {
            e2.f();
        }
    }

    public void b(com.bykv.vk.openvk.component.video.api.d.b b2, SurfaceTexture surfaceTexture) {
        this.l = false;
        l.c(this.a, "surfaceTextureDestroyed: ");
        d d2 = this.e;
        if (d2 != null) {
            d2.a(false);
        }
        this.d = null;
        this.t();
    }

    public void b(com.bykv.vk.openvk.component.video.api.d.b b2, SurfaceHolder surfaceHolder) {
        this.l = false;
        this.c = null;
        d d2 = this.e;
        if (d2 != null) {
            d2.a(false);
        }
    }

    public final void b(com.bykv.vk.openvk.component.video.api.d.b b2, View view) {
        this.b(b2, view, false, false);
    }

    public final void b(com.bykv.vk.openvk.component.video.api.d.b b2, View view, boolean bl, boolean bl2) {
        WeakReference<c.b> weakReference;
        c.b b3;
        this.f(true ^ this.r);
        Context context = this.j;
        if (context == null) {
            return;
        }
        if (!(context instanceof Activity)) {
            l.b(this.a, "context is not activity, not support this function.");
            return;
        }
        if (this.r) {
            int n2 = bl ? 8 : 0;
            this.a(n2);
            e e2 = this.f;
            if (e2 != null) {
                e2.a(this.x);
                this.f.c(false);
            }
        } else {
            this.a(1);
            e e3 = this.f;
            if (e3 != null) {
                e3.b(this.x);
                this.f.c(false);
            }
        }
        if ((b3 = (weakReference = this.y) != null ? (c.b)weakReference.get() : null) != null) {
            b3.a(this.r);
        }
    }

    protected final void b(g g2) {
        o.a a2 = new o.a();
        a2.a(this.e());
        a2.c(this.h() / (long)this.D());
        a2.b(this.f());
        a2.d(this.g());
        com.bytedance.sdk.openadsdk.b.d.a.a.b((com.bykv.vk.openvk.component.video.api.b.a)this.f, a2, g2);
    }

    protected void b(Runnable runnable) {
        this.k.add((Object)runnable);
    }

    public final void b(final boolean bl) {
        this.o = bl;
        d d2 = this.e;
        if (d2 != null) {
            d2.b(bl);
        }
        if (this.A != null) {
            if (com.bykv.vk.openvk.component.video.a.c.a.b()) {
                this.A.a(bl);
                return;
            }
            this.b.post(new Runnable(){

                public void run() {
                    a.this.A.a(bl);
                }
            });
        }
    }

    public final void c(int n2) {
    }

    public void c(long l2) {
        this.B = l2;
    }

    public final void c(com.bykv.vk.openvk.component.video.api.d.b b2, View view) {
        e e2 = this.f;
        if (e2 != null) {
            e2.i();
        }
        this.a(true, 3);
    }

    public final void c(boolean bl) {
        this.m = bl;
    }

    public final void d(long l2) {
        d d2;
        this.h = l2;
        this.i = Math.max((long)this.i, (long)l2);
        e e2 = this.f;
        if (e2 != null) {
            e2.a();
        }
        if ((d2 = this.e) != null) {
            d2.a(true, this.h, this.o);
        }
    }

    public final void d(com.bykv.vk.openvk.component.video.api.d.b b2, View view) {
        if (this.r) {
            this.f(false);
            e e2 = this.f;
            if (e2 != null) {
                e2.b(this.x);
            }
            this.a(1);
            return;
        }
        this.a(true, 3);
    }

    public final void d(boolean bl) {
        this.F = bl;
    }

    public long e() {
        return this.h;
    }

    public final void e(com.bykv.vk.openvk.component.video.api.d.b b2, View view) {
        this.a(b2, view, false);
    }

    public void e(boolean bl) {
        this.u = bl;
    }

    public final long f() {
        d d2 = this.e;
        if (d2 == null) {
            return 0L;
        }
        return d2.n();
    }

    public void f(com.bykv.vk.openvk.component.video.api.d.b b2, View view) {
    }

    protected void f(boolean bl) {
        this.r = bl;
    }

    public final int g() {
        d d2 = this.e;
        if (d2 == null) {
            return 0;
        }
        return d2.o();
    }

    public final long h() {
        d d2 = this.e;
        if (d2 == null) {
            return 0L;
        }
        return d2.p();
    }

    public final long i() {
        return this.e() + this.f();
    }

    public final int j() {
        return com.bykv.vk.openvk.component.video.a.e.a.a((long)this.i, (long)this.B);
    }

    public boolean k() {
        return this.p;
    }

    public com.bykv.vk.openvk.component.video.api.a l() {
        return this.e;
    }

    public /* synthetic */ com.bykv.vk.openvk.component.video.api.d.b m() {
        return this.v();
    }

    public boolean n() {
        return this.o;
    }

    public boolean o() {
        return this.m;
    }

    public final boolean p() {
        return this.w;
    }

    public boolean q() {
        if (Build.VERSION.SDK_INT < 14) {
            return false;
        }
        q q2 = this.g;
        if (q2 != null && q2.aK() == 1 && Build.VERSION.SDK_INT < 23) {
            return true;
        }
        if (t.e() && Build.VERSION.SDK_INT >= 30) {
            return true;
        }
        if (v.a((q)this.g)) {
            return true;
        }
        if (h.v()) {
            return true;
        }
        if ("Pixel 4".equals((Object)Build.MODEL)) {
            return true;
        }
        return h.b().o();
    }

    protected void s() {
        if (this.e == null) {
            return;
        }
        if (this.r()) {
            SurfaceTexture surfaceTexture = this.d;
            if (surfaceTexture != null && surfaceTexture != this.e.s()) {
                this.e.a(this.d);
                return;
            }
        } else {
            SurfaceHolder surfaceHolder = this.c;
            if (surfaceHolder != null && surfaceHolder != this.e.r()) {
                this.e.a(this.c);
            }
        }
    }

    protected void t() {
        l.c(this.a, "execPendingActions: before ");
        if (this.k.isEmpty()) {
            return;
        }
        l.c(this.a, "execPendingActions:  exec");
        Iterator iterator = new ArrayList(this.k).iterator();
        while (iterator.hasNext()) {
            ((Runnable)iterator.next()).run();
        }
        this.k.clear();
    }

    protected void u() {
        this.b.postAtFrontOfQueue(new Runnable(){

            public void run() {
                if (a.this.e != null) {
                    String string = a.this.a;
                    Object[] arrobject = new Object[]{"resumeVideo: execResumePlay", a.this.l};
                    l.b(string, arrobject);
                    a.this.e.j();
                }
            }
        });
    }

    public final e v() {
        return this.f;
    }

    public boolean w() {
        return this.n;
    }

    public boolean x() {
        return this.F;
    }

    public final boolean y() {
        d d2 = this.e;
        return d2 == null || d2.b();
        {
        }
    }

    public final boolean z() {
        d d2 = this.e;
        return d2 != null && d2.f();
    }

}

