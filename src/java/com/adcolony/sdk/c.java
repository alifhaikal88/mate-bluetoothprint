/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.graphics.Rect
 *  android.media.AudioManager
 *  android.view.MotionEvent
 *  android.view.View
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.view.ViewParent
 *  android.widget.FrameLayout
 *  android.widget.FrameLayout$LayoutParams
 *  android.widget.TextView
 *  android.widget.VideoView
 *  com.adcolony.sdk.AdColonyAdView
 *  com.adcolony.sdk.a0
 *  com.adcolony.sdk.a1
 *  com.adcolony.sdk.c0
 *  com.adcolony.sdk.d
 *  com.adcolony.sdk.e0
 *  com.adcolony.sdk.e0$a
 *  com.adcolony.sdk.f1
 *  com.adcolony.sdk.g1
 *  com.adcolony.sdk.h0
 *  com.adcolony.sdk.j0
 *  com.adcolony.sdk.k
 *  com.adcolony.sdk.k0
 *  com.adcolony.sdk.l0
 *  com.adcolony.sdk.y0
 *  com.adcolony.sdk.z0
 *  com.iab.omid.library.adcolony.adsession.AdSession
 *  com.iab.omid.library.adcolony.adsession.FriendlyObstructionPurpose
 *  java.lang.Boolean
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.RuntimeException
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.ArrayList
 *  java.util.HashMap
 *  java.util.Iterator
 *  java.util.Map
 *  java.util.Map$Entry
 *  java.util.Set
 */
package com.adcolony.sdk;

import android.content.Context;
import android.graphics.Rect;
import android.media.AudioManager;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.TextView;
import android.widget.VideoView;
import com.adcolony.sdk.AdColony;
import com.adcolony.sdk.AdColonyAdView;
import com.adcolony.sdk.a0;
import com.adcolony.sdk.a1;
import com.adcolony.sdk.b1;
import com.adcolony.sdk.c0;
import com.adcolony.sdk.e0;
import com.adcolony.sdk.f1;
import com.adcolony.sdk.g1;
import com.adcolony.sdk.h0;
import com.adcolony.sdk.i0;
import com.adcolony.sdk.j0;
import com.adcolony.sdk.k;
import com.adcolony.sdk.k0;
import com.adcolony.sdk.l0;
import com.adcolony.sdk.q;
import com.adcolony.sdk.u;
import com.adcolony.sdk.y0;
import com.adcolony.sdk.z0;
import com.iab.omid.library.adcolony.adsession.AdSession;
import com.iab.omid.library.adcolony.adsession.FriendlyObstructionPurpose;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

class c
extends FrameLayout {
    private HashMap<Integer, a1> a;
    private HashMap<Integer, y0> b;
    private HashMap<Integer, b1> c;
    private HashMap<Integer, u> d;
    private HashMap<Integer, a0> e;
    private HashMap<Integer, Boolean> f;
    private HashMap<Integer, View> g;
    private int h;
    private int i;
    private int j;
    private int k;
    private String l;
    boolean m;
    boolean n;
    private float o = 0.0f;
    private double p = 0.0;
    private int q = 0;
    private int r = 0;
    private ArrayList<j0> s;
    private ArrayList<String> t;
    private boolean u;
    private boolean v;
    private boolean w;
    private AdSession x;
    Context y;
    VideoView z;

    c(Context context, String string2) {
        super(context);
        this.y = context;
        this.l = string2;
        this.setBackgroundColor(-16777216);
    }

    private void a(float f2, double d2) {
        f1 f12 = c0.b();
        c0.b((f1)f12, (String)"id", (int)this.j);
        c0.a((f1)f12, (String)"ad_session_id", (String)this.l);
        c0.a((f1)f12, (String)"exposure", (double)f2);
        c0.a((f1)f12, (String)"volume", (double)d2);
        new h0("AdContainer.on_exposure_change", this.k, f12).c();
    }

    private void a(int n2, int n3, b1 b12) {
        float f2 = com.adcolony.sdk.a.b().n().s();
        if (b12 != null) {
            f1 f12 = c0.b();
            c0.b((f1)f12, (String)"app_orientation", (int)z0.d((String)z0.f()));
            c0.b((f1)f12, (String)"width", (int)((int)((float)b12.getCurrentWidth() / f2)));
            c0.b((f1)f12, (String)"height", (int)((int)((float)b12.getCurrentHeight() / f2)));
            c0.b((f1)f12, (String)"x", (int)n2);
            c0.b((f1)f12, (String)"y", (int)n3);
            c0.a((f1)f12, (String)"ad_session_id", (String)this.l);
            new h0("MRAID.on_size_change", this.k, f12).c();
        }
    }

    private void a(boolean bl) {
        View view = (View)this.getParent();
        AdColonyAdView adColonyAdView = (AdColonyAdView)com.adcolony.sdk.a.b().c().d().get((Object)this.l);
        b1 b12 = adColonyAdView == null ? null : adColonyAdView.getWebView();
        b1 b13 = b12;
        Context context = com.adcolony.sdk.a.a();
        boolean bl2 = true;
        boolean bl3 = adColonyAdView != null;
        float f2 = g1.a((View)view, (Context)context, (boolean)true, (boolean)bl, (boolean)true, (boolean)bl3);
        double d2 = context == null ? 0.0 : z0.a((AudioManager)z0.a((Context)context));
        int n2 = z0.a((View)b13);
        int n3 = z0.b((View)b13);
        if (n2 == this.q && n3 == this.r) {
            bl2 = false;
        }
        if (bl2) {
            this.q = n2;
            this.r = n3;
            this.a(n2, n3, b13);
        }
        if (this.o != f2 || this.p != d2 || bl2) {
            this.a(f2, d2);
        }
        this.o = f2;
        this.p = d2;
    }

    private void b(final boolean bl) {
        z0.a((Runnable)new Runnable(){

            public void run() {
                c c2 = c.this;
                if (!c2.m) {
                    c2.a(bl);
                    c.this.b(bl);
                }
            }
        }, (long)200L);
    }

    a0 a(h0 h02) {
        int n2 = c0.d((f1)h02.a(), (String)"id");
        a0 a02 = new a0(this.y, h02, n2, this);
        a02.a();
        this.e.put((Object)n2, (Object)a02);
        this.g.put((Object)n2, (Object)a02);
        return a02;
    }

    String a() {
        return this.l;
    }

    void a(int n2) {
        this.i = n2;
    }

    /*
     * Exception decompiling
     */
    void a(View var1) {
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

    /*
     * Exception decompiling
     */
    void a(View var1, FriendlyObstructionPurpose var2) {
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

    void a(AdSession adSession) {
        this.x = adSession;
        this.a((Map)this.g);
    }

    void a(Map map) {
        if (this.x != null) {
            if (map == null) {
                return;
            }
            Iterator iterator = map.entrySet().iterator();
            while (iterator.hasNext()) {
                this.a((View)((Map.Entry)iterator.next()).getValue(), FriendlyObstructionPurpose.OTHER);
            }
        }
    }

    int b() {
        return this.i;
    }

    View b(h0 h02) {
        f1 f12 = h02.a();
        int n2 = c0.d((f1)f12, (String)"id");
        if (c0.b((f1)f12, (String)"editable")) {
            u u2 = new u(this.y, h02, n2, this);
            u2.a();
            this.d.put((Object)n2, (Object)u2);
            this.g.put((Object)n2, (Object)u2);
            this.f.put((Object)n2, (Object)Boolean.TRUE);
            return u2;
        }
        if (!c0.b((f1)f12, (String)"button")) {
            y0 y02 = new y0(this.y, h02, n2, this);
            y02.a();
            this.b.put((Object)n2, (Object)y02);
            this.g.put((Object)n2, (Object)y02);
            this.f.put((Object)n2, (Object)Boolean.FALSE);
            return y02;
        }
        y0 y03 = new y0(this.y, 16974145, h02, n2, this);
        y03.a();
        this.b.put((Object)n2, (Object)y03);
        this.g.put((Object)n2, (Object)y03);
        this.f.put((Object)n2, (Object)Boolean.FALSE);
        return y03;
    }

    void b(int n2) {
        this.h = n2;
    }

    int c() {
        return this.j;
    }

    a1 c(h0 h02) {
        int n2 = c0.d((f1)h02.a(), (String)"id");
        a1 a12 = new a1(this.y, h02, n2, this);
        a12.d();
        this.a.put((Object)n2, (Object)a12);
        this.g.put((Object)n2, (Object)a12);
        return a12;
    }

    void c(boolean bl) {
        this.u = bl;
    }

    int d() {
        return this.h;
    }

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    b1 d(h0 h02) {
        b1 b12;
        f1 f12 = h02.a();
        int n2 = c0.d((f1)f12, (String)"id");
        boolean bl = c0.b((f1)f12, (String)"is_module");
        k k2 = com.adcolony.sdk.a.b();
        if (bl) {
            b12 = (b1)((Object)k2.B().get((Object)c0.d((f1)f12, (String)"module_id")));
            if (b12 == null) {
                new e0.a().a("Module WebView created with invalid id").a(e0.h);
                return null;
            }
            b12.b(h02, n2, this);
        } else {
            b12 = b1.a(this.y, h02, n2, this);
        }
        this.c.put((Object)n2, (Object)b12);
        this.g.put((Object)n2, (Object)b12);
        f1 f13 = c0.b();
        c0.b((f1)f13, (String)"module_id", (int)b12.getWebViewModuleId());
        if (b12 instanceof l0) {
            c0.b((f1)f13, (String)"mraid_module_id", (int)((l0)b12).getAdcModuleId());
        }
        h02.a(f13).c();
        return b12;
        catch (RuntimeException runtimeException) {
            e0.a a2 = new e0.a();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(runtimeException.toString());
            stringBuilder.append(": during WebView initialization.");
            a2.a(stringBuilder.toString()).a(" Disabling AdColony.").a(e0.h);
            AdColony.disable();
            return null;
        }
    }

    void d(boolean bl) {
        this.w = bl;
    }

    HashMap<Integer, View> e() {
        return this.g;
    }

    void e(boolean bl) {
        this.v = bl;
    }

    boolean e(h0 h02) {
        int n2 = c0.d((f1)h02.a(), (String)"id");
        View view = (View)this.g.remove((Object)n2);
        a0 a02 = (a0)this.e.remove((Object)n2);
        if (view != null && a02 != null) {
            this.removeView((View)a02);
            return true;
        }
        com.adcolony.sdk.d d2 = com.adcolony.sdk.a.b().c();
        String string2 = h02.b();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("");
        stringBuilder.append(n2);
        d2.a(string2, stringBuilder.toString());
        return false;
    }

    HashMap<Integer, u> f() {
        return this.d;
    }

    boolean f(h0 h02) {
        int n2 = c0.d((f1)h02.a(), (String)"id");
        View view = (View)this.g.remove((Object)n2);
        TextView textView = (Boolean)this.f.remove((Object)n2) != false ? (TextView)this.d.remove((Object)n2) : (TextView)this.b.remove((Object)n2);
        if (view != null && textView != null) {
            this.removeView((View)textView);
            return true;
        }
        com.adcolony.sdk.d d2 = com.adcolony.sdk.a.b().c();
        String string2 = h02.b();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("");
        stringBuilder.append(n2);
        d2.a(string2, stringBuilder.toString());
        return false;
    }

    HashMap<Integer, Boolean> g() {
        return this.f;
    }

    boolean g(h0 h02) {
        int n2 = c0.d((f1)h02.a(), (String)"id");
        View view = (View)this.g.remove((Object)n2);
        a1 a12 = (a1)this.a.remove((Object)n2);
        if (view != null && a12 != null) {
            if (a12.c()) {
                a12.j();
            }
            a12.a();
            this.removeView((View)a12);
            return true;
        }
        com.adcolony.sdk.d d2 = com.adcolony.sdk.a.b().c();
        String string2 = h02.b();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("");
        stringBuilder.append(n2);
        d2.a(string2, stringBuilder.toString());
        return false;
    }

    HashMap<Integer, a0> h() {
        return this.e;
    }

    boolean h(h0 h02) {
        int n2 = c0.d((f1)h02.a(), (String)"id");
        k k2 = com.adcolony.sdk.a.b();
        View view = (View)this.g.remove((Object)n2);
        b1 b12 = (b1)((Object)this.c.remove((Object)n2));
        if (b12 != null && view != null) {
            if (b12 instanceof k0) {
                k2.r().b((k0)b12);
            }
            this.removeView((View)b12);
            return true;
        }
        com.adcolony.sdk.d d2 = k2.c();
        String string2 = h02.b();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("");
        stringBuilder.append(n2);
        d2.a(string2, stringBuilder.toString());
        return false;
    }

    ArrayList<j0> i() {
        return this.s;
    }

    boolean i(h0 h02) {
        f1 f12 = h02.a();
        return c0.d((f1)f12, (String)"container_id") == this.j && c0.h((f1)f12, (String)"ad_session_id").equals((Object)this.l);
    }

    ArrayList<String> j() {
        return this.t;
    }

    void j(h0 h02) {
        VideoView videoView;
        this.a = new HashMap();
        this.b = new HashMap();
        this.c = new HashMap();
        this.d = new HashMap();
        this.e = new HashMap();
        this.f = new HashMap();
        this.g = new HashMap();
        this.s = new ArrayList();
        this.t = new ArrayList();
        f1 f12 = h02.a();
        if (c0.b((f1)f12, (String)"transparent")) {
            this.setBackgroundColor(0);
        }
        this.j = c0.d((f1)f12, (String)"id");
        this.h = c0.d((f1)f12, (String)"width");
        this.i = c0.d((f1)f12, (String)"height");
        this.k = c0.d((f1)f12, (String)"module_id");
        this.n = c0.b((f1)f12, (String)"viewability_enabled");
        boolean bl = this.j == 1;
        this.u = bl;
        k k2 = com.adcolony.sdk.a.b();
        if (this.h == 0 && this.i == 0) {
            Rect rect = this.w ? k2.n().x() : k2.n().w();
            this.h = rect.width();
            this.i = rect.height();
        } else {
            this.setLayoutParams((ViewGroup.LayoutParams)new FrameLayout.LayoutParams(this.h, this.i));
        }
        this.s.add((Object)com.adcolony.sdk.a.a("VideoView.create", new j0(){

            public void a(h0 h02) {
                if (c.this.i(h02)) {
                    c c2 = c.this;
                    c2.a((View)c2.c(h02), FriendlyObstructionPurpose.OTHER);
                }
            }
        }, true));
        this.s.add((Object)com.adcolony.sdk.a.a("VideoView.destroy", new j0(){

            public void a(h0 h02) {
                if (c.this.i(h02)) {
                    c.this.g(h02);
                }
            }
        }, true));
        this.s.add((Object)com.adcolony.sdk.a.a("WebView.create", new j0(){

            public void a(final h0 h02) {
                if (c.this.i(h02)) {
                    z0.b((Runnable)new Runnable(){

                        public void run() {
                            c c2 = c.this;
                            c2.a((View)c2.d(h02), FriendlyObstructionPurpose.OTHER);
                        }
                    });
                }
            }

        }, true));
        this.s.add((Object)com.adcolony.sdk.a.a("WebView.destroy", new j0(){

            public void a(final h0 h02) {
                if (c.this.i(h02)) {
                    z0.b((Runnable)new Runnable(){

                        public void run() {
                            c.this.h(h02);
                        }
                    });
                }
            }

        }, true));
        this.s.add((Object)com.adcolony.sdk.a.a("TextView.create", new j0(){

            public void a(h0 h02) {
                if (c.this.i(h02)) {
                    c c2 = c.this;
                    c2.a(c2.b(h02), FriendlyObstructionPurpose.OTHER);
                }
            }
        }, true));
        this.s.add((Object)com.adcolony.sdk.a.a("TextView.destroy", new j0(){

            public void a(h0 h02) {
                if (c.this.i(h02)) {
                    c.this.f(h02);
                }
            }
        }, true));
        this.s.add((Object)com.adcolony.sdk.a.a("ImageView.create", new j0(){

            public void a(h0 h02) {
                if (c.this.i(h02)) {
                    c c2 = c.this;
                    c2.a((View)c2.a(h02), FriendlyObstructionPurpose.OTHER);
                }
            }
        }, true));
        this.s.add((Object)com.adcolony.sdk.a.a("ImageView.destroy", new j0(){

            public void a(h0 h02) {
                if (c.this.i(h02)) {
                    c.this.e(h02);
                }
            }
        }, true));
        this.t.add((Object)"VideoView.create");
        this.t.add((Object)"VideoView.destroy");
        this.t.add((Object)"WebView.create");
        this.t.add((Object)"WebView.destroy");
        this.t.add((Object)"TextView.create");
        this.t.add((Object)"TextView.destroy");
        this.t.add((Object)"ImageView.create");
        this.t.add((Object)"ImageView.destroy");
        this.z = videoView = new VideoView(this.y);
        videoView.setVisibility(8);
        this.addView((View)this.z);
        this.setClipToPadding(false);
        if (this.n) {
            this.b(c0.b((f1)h02.a(), (String)"advanced_viewability"));
        }
    }

    int k() {
        return this.k;
    }

    HashMap<Integer, y0> l() {
        return this.b;
    }

    HashMap<Integer, a1> m() {
        return this.a;
    }

    HashMap<Integer, b1> n() {
        return this.c;
    }

    boolean o() {
        return this.v;
    }

    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    protected void onMeasure(int n2, int n3) {
        if (!true) {
            this.setMeasuredDimension(0, 0);
            return;
        }
        super.onMeasure(n2, n3);
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        int n2 = 255 & motionEvent.getAction();
        if (n2 != 0 && n2 != 1 && n2 != 3 && n2 != 2 && n2 != 5 && n2 != 6) {
            return false;
        }
        k k2 = com.adcolony.sdk.a.b();
        com.adcolony.sdk.d d2 = k2.c();
        int n3 = (int)motionEvent.getX();
        int n4 = (int)motionEvent.getY();
        f1 f12 = c0.b();
        c0.b((f1)f12, (String)"view_id", (int)-1);
        c0.a((f1)f12, (String)"ad_session_id", (String)this.l);
        c0.b((f1)f12, (String)"container_x", (int)n3);
        c0.b((f1)f12, (String)"container_y", (int)n4);
        c0.b((f1)f12, (String)"view_x", (int)n3);
        c0.b((f1)f12, (String)"view_y", (int)n4);
        c0.b((f1)f12, (String)"id", (int)this.j);
        if (n2 != 0) {
            if (n2 != 1) {
                if (n2 != 2) {
                    if (n2 != 3) {
                        if (n2 != 5) {
                            if (n2 != 6) {
                                return true;
                            }
                            int n5 = (65280 & motionEvent.getAction()) >> 8;
                            c0.b((f1)f12, (String)"container_x", (int)((int)motionEvent.getX(n5)));
                            c0.b((f1)f12, (String)"container_y", (int)((int)motionEvent.getY(n5)));
                            c0.b((f1)f12, (String)"view_x", (int)((int)motionEvent.getX(n5)));
                            c0.b((f1)f12, (String)"view_y", (int)((int)motionEvent.getY(n5)));
                            c0.b((f1)f12, (String)"x", (int)((int)motionEvent.getX(n5)));
                            c0.b((f1)f12, (String)"y", (int)((int)motionEvent.getY(n5)));
                            if (!this.u) {
                                k2.a((AdColonyAdView)d2.d().get((Object)this.l));
                            }
                            new h0("AdContainer.on_touch_ended", this.k, f12).c();
                            return true;
                        }
                        int n6 = (65280 & motionEvent.getAction()) >> 8;
                        c0.b((f1)f12, (String)"container_x", (int)((int)motionEvent.getX(n6)));
                        c0.b((f1)f12, (String)"container_y", (int)((int)motionEvent.getY(n6)));
                        c0.b((f1)f12, (String)"view_x", (int)((int)motionEvent.getX(n6)));
                        c0.b((f1)f12, (String)"view_y", (int)((int)motionEvent.getY(n6)));
                        new h0("AdContainer.on_touch_began", this.k, f12).c();
                        return true;
                    }
                    new h0("AdContainer.on_touch_cancelled", this.k, f12).c();
                    return true;
                }
                new h0("AdContainer.on_touch_moved", this.k, f12).c();
                return true;
            }
            if (!this.u) {
                k2.a((AdColonyAdView)d2.d().get((Object)this.l));
            }
            new h0("AdContainer.on_touch_ended", this.k, f12).c();
            return true;
        }
        new h0("AdContainer.on_touch_began", this.k, f12).c();
        return true;
    }

    boolean p() {
        return this.u;
    }

    boolean q() {
        return this.w;
    }

}

