/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.os.SystemClock
 *  android.text.TextUtils
 *  android.util.SparseArray
 *  android.view.MotionEvent
 *  android.view.View
 *  android.view.ViewGroup
 *  android.view.ViewParent
 *  android.view.ViewTreeObserver
 *  android.view.ViewTreeObserver$OnScrollChangedListener
 *  android.widget.FrameLayout
 *  com.bykv.vk.openvk.component.video.api.c.b
 *  com.bytedance.sdk.component.adexpress.b.a
 *  com.bytedance.sdk.component.adexpress.b.b
 *  com.bytedance.sdk.component.adexpress.b.c
 *  com.bytedance.sdk.component.adexpress.b.d
 *  com.bytedance.sdk.component.adexpress.b.e
 *  com.bytedance.sdk.component.adexpress.b.f
 *  com.bytedance.sdk.component.adexpress.b.h
 *  com.bytedance.sdk.component.adexpress.b.i
 *  com.bytedance.sdk.component.adexpress.b.j
 *  com.bytedance.sdk.component.adexpress.b.j$a
 *  com.bytedance.sdk.component.adexpress.b.l
 *  com.bytedance.sdk.component.adexpress.b.m
 *  com.bytedance.sdk.component.adexpress.b.m$a
 *  com.bytedance.sdk.component.adexpress.b.n
 *  com.bytedance.sdk.component.adexpress.b.o
 *  com.bytedance.sdk.component.adexpress.b.p
 *  com.bytedance.sdk.component.adexpress.c
 *  com.bytedance.sdk.component.adexpress.d.a
 *  com.bytedance.sdk.component.adexpress.dynamic.a.a
 *  com.bytedance.sdk.component.adexpress.dynamic.c.g
 *  com.bytedance.sdk.component.adexpress.dynamic.d
 *  com.bytedance.sdk.component.adexpress.dynamic.d.a
 *  com.bytedance.sdk.component.adexpress.theme.ThemeStatusBroadcastReceiver
 *  com.bytedance.sdk.component.utils.l
 *  com.bytedance.sdk.component.widget.SSWebView
 *  com.bytedance.sdk.openadsdk.AdSlot
 *  com.bytedance.sdk.openadsdk.TTDislikeDialogAbstract
 *  com.bytedance.sdk.openadsdk.activity.TTDelegateActivity
 *  com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity
 *  com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdWrapperListener
 *  com.bytedance.sdk.openadsdk.core.b.a
 *  com.bytedance.sdk.openadsdk.core.b.a$a
 *  com.bytedance.sdk.openadsdk.core.b.c
 *  com.bytedance.sdk.openadsdk.core.b.c$a
 *  com.bytedance.sdk.openadsdk.core.bannerexpress.VastBannerBackupView
 *  com.bytedance.sdk.openadsdk.core.bannerexpress.a
 *  com.bytedance.sdk.openadsdk.core.bannerexpress.a$a
 *  com.bytedance.sdk.openadsdk.core.c.a.a
 *  com.bytedance.sdk.openadsdk.core.customview.PAGFrameLayout
 *  com.bytedance.sdk.openadsdk.core.g
 *  com.bytedance.sdk.openadsdk.core.g.d
 *  com.bytedance.sdk.openadsdk.core.h
 *  com.bytedance.sdk.openadsdk.core.nativeexpress.a.b
 *  com.bytedance.sdk.openadsdk.core.nativeexpress.b
 *  com.bytedance.sdk.openadsdk.core.nativeexpress.f
 *  com.bytedance.sdk.openadsdk.core.nativeexpress.g
 *  com.bytedance.sdk.openadsdk.core.nativeexpress.j
 *  com.bytedance.sdk.openadsdk.core.nativeexpress.k
 *  com.bytedance.sdk.openadsdk.core.nativeexpress.l
 *  com.bytedance.sdk.openadsdk.core.nativeexpress.n
 *  com.bytedance.sdk.openadsdk.core.nativeexpress.p
 *  com.bytedance.sdk.openadsdk.core.o
 *  com.bytedance.sdk.openadsdk.core.t
 *  com.bytedance.sdk.openadsdk.core.y
 *  com.bytedance.sdk.openadsdk.core.z
 *  com.bytedance.sdk.openadsdk.dislike.b
 *  com.bytedance.sdk.openadsdk.j.b
 *  com.bytedance.sdk.openadsdk.n.a.e
 *  java.lang.CharSequence
 *  java.lang.Double
 *  java.lang.Exception
 *  java.lang.Float
 *  java.lang.Integer
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.lang.Throwable
 *  java.util.ArrayList
 *  java.util.HashMap
 *  java.util.Iterator
 *  java.util.List
 *  java.util.Map
 *  java.util.concurrent.atomic.AtomicBoolean
 *  org.json.JSONObject
 */
package com.bytedance.sdk.openadsdk.core.nativeexpress;

import android.content.Context;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.b.c;
import com.bytedance.sdk.component.adexpress.b.e;
import com.bytedance.sdk.component.adexpress.b.i;
import com.bytedance.sdk.component.adexpress.b.j;
import com.bytedance.sdk.component.adexpress.b.m;
import com.bytedance.sdk.component.adexpress.theme.ThemeStatusBroadcastReceiver;
import com.bytedance.sdk.component.widget.SSWebView;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.TTDislikeDialogAbstract;
import com.bytedance.sdk.openadsdk.activity.TTDelegateActivity;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdWrapperListener;
import com.bytedance.sdk.openadsdk.core.b.a;
import com.bytedance.sdk.openadsdk.core.b.c;
import com.bytedance.sdk.openadsdk.core.bannerexpress.VastBannerBackupView;
import com.bytedance.sdk.openadsdk.core.bannerexpress.a;
import com.bytedance.sdk.openadsdk.core.customview.PAGFrameLayout;
import com.bytedance.sdk.openadsdk.core.g;
import com.bytedance.sdk.openadsdk.core.h;
import com.bytedance.sdk.openadsdk.core.l;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.nativeexpress.BackupView;
import com.bytedance.sdk.openadsdk.core.nativeexpress.a.b;
import com.bytedance.sdk.openadsdk.core.nativeexpress.d;
import com.bytedance.sdk.openadsdk.core.nativeexpress.f;
import com.bytedance.sdk.openadsdk.core.nativeexpress.j;
import com.bytedance.sdk.openadsdk.core.nativeexpress.k;
import com.bytedance.sdk.openadsdk.core.nativeexpress.n;
import com.bytedance.sdk.openadsdk.core.nativeexpress.p;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.core.t;
import com.bytedance.sdk.openadsdk.core.x;
import com.bytedance.sdk.openadsdk.core.y;
import com.bytedance.sdk.openadsdk.core.z;
import com.bytedance.sdk.openadsdk.utils.ac;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

public class NativeExpressView
extends PAGFrameLayout
implements com.bytedance.sdk.component.adexpress.b.h,
com.bytedance.sdk.component.adexpress.b.o,
com.bytedance.sdk.component.adexpress.dynamic.d,
a.a,
com.bytedance.sdk.openadsdk.core.nativeexpress.l {
    public static int p = 500;
    private float A;
    private com.bytedance.sdk.openadsdk.b.c.e B;
    private String C;
    private a.a D;
    private final AtomicBoolean E = new AtomicBoolean(false);
    private com.bytedance.sdk.openadsdk.core.nativeexpress.b F;
    private final ViewTreeObserver.OnScrollChangedListener G = new ViewTreeObserver.OnScrollChangedListener(){

        public void onScrollChanged() {
            NativeExpressView.this.v();
            NativeExpressView nativeExpressView = NativeExpressView.this;
            nativeExpressView.removeCallbacks(nativeExpressView.H);
            NativeExpressView nativeExpressView2 = NativeExpressView.this;
            nativeExpressView2.postDelayed(nativeExpressView2.H, 500L);
        }
    };
    private final Runnable H = new Runnable(){

        public void run() {
            if (y.a((View)NativeExpressView.this, (int)0, (int)5)) {
                NativeExpressView nativeExpressView = NativeExpressView.this;
                nativeExpressView.d(nativeExpressView.getVisibility());
                return;
            }
            NativeExpressView.this.d(8);
        }
    };
    private final Runnable I = new Runnable(){

        public void run() {
            NativeExpressView.this.d(0);
        }
    };
    private final Runnable J = new Runnable(){

        public void run() {
            NativeExpressView.this.d(8);
        }
    };
    private ThemeStatusBroadcastReceiver K;
    private p L;
    private j.a M;
    private List<com.bytedance.sdk.component.adexpress.b.j> N;
    private com.bytedance.sdk.component.adexpress.b.p O;
    private com.bytedance.sdk.component.adexpress.b.f P;
    private i Q;
    private m R;
    private int S = 8;
    private final SparseArray<c.a> T = new SparseArray();
    private float U = -1.0f;
    private float V = -1.0f;
    private float W = -1.0f;
    private boolean a = true;
    private float aa = -1.0f;
    private long ab = 0L;
    private VastBannerBackupView ac;
    private int b = 0;
    private com.bytedance.sdk.openadsdk.dislike.b c;
    private TTDislikeDialogAbstract d;
    private PAGBannerAdWrapperListener e;
    private f f;
    protected final Context g;
    protected String h = "embeded_ad";
    protected AdSlot i;
    protected q j;
    public FrameLayout k;
    protected boolean l;
    protected boolean m = false;
    protected c n;
    protected boolean o = false;
    public boolean q = false;
    int r = -1;
    boolean s;
    public com.bytedance.sdk.openadsdk.b.g t = new com.bytedance.sdk.openadsdk.b.g();
    long u = 0L;
    protected com.bytedance.sdk.component.adexpress.b.b v;
    public com.bytedance.sdk.component.adexpress.b.d<? extends View> w;
    private com.bytedance.sdk.openadsdk.core.nativeexpress.g x;
    private String y = null;
    private float z;

    public NativeExpressView(Context context, q q2, AdSlot adSlot, String string) {
        super(context);
        this.h = string;
        this.g = context;
        this.j = q2;
        this.i = adSlot;
        this.q = false;
        this.g();
    }

    public NativeExpressView(Context context, q q2, AdSlot adSlot, String string, boolean bl) {
        super(context);
        this.h = string;
        this.g = context;
        this.j = q2;
        this.i = adSlot;
        this.q = bl;
        this.g();
    }

    public static JSONObject a(View view) {
        try {
            int[] arrn = new int[2];
            view.getLocationOnScreen(arrn);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("width", view.getWidth());
            jSONObject.put("height", view.getHeight());
            jSONObject.put("left", arrn[0]);
            jSONObject.put("top", arrn[1]);
            return jSONObject;
        }
        catch (Exception exception) {
            return null;
        }
    }

    private int getAdSlotType() {
        String string = this.h;
        string.hashCode();
        int n2 = string.hashCode();
        int n3 = -1;
        switch (n2) {
            default: {
                break;
            }
            case 1844104722: {
                if (!string.equals((Object)"interaction")) break;
                n3 = 4;
                break;
            }
            case -764631662: {
                if (!string.equals((Object)"fullscreen_interstitial_ad")) break;
                n3 = 3;
                break;
            }
            case -1263194568: {
                if (!string.equals((Object)"open_ad")) break;
                n3 = 2;
                break;
            }
            case -1364000502: {
                if (!string.equals((Object)"rewarded_video")) break;
                n3 = 1;
                break;
            }
            case -1695837674: {
                if (!string.equals((Object)"banner_ad")) break;
                n3 = 0;
            }
        }
        switch (n3) {
            default: {
                return 5;
            }
            case 4: {
                return 2;
            }
            case 3: {
                return 8;
            }
            case 2: {
                return 3;
            }
            case 1: {
                return 7;
            }
            case 0: 
        }
        return 1;
    }

    /*
     * Exception decompiling
     */
    private void h() {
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
    private void q() {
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

    private void r() {
        com.bytedance.sdk.component.adexpress.b.f f2;
        if (this.j.aS() == 1 && this.j.at()) {
            com.bytedance.sdk.component.adexpress.b.f f3;
            n n2 = new n((View)this, this.K, this.R);
            this.P = f3 = new com.bytedance.sdk.component.adexpress.b.f(this.g, this.R, (com.bytedance.sdk.component.adexpress.b.a)n2);
            this.N.add((Object)f3);
            this.M = new com.bytedance.sdk.component.adexpress.b.l(this.N, this.Q);
            return;
        }
        if (this.z()) {
            this.s();
            return;
        }
        try {
            p p2;
            com.bytedance.sdk.component.adexpress.b.p p3;
            this.t();
            this.L = p2 = new p(this.g, this.R, this.K, this.B, this.j);
            this.O = p3 = new com.bytedance.sdk.component.adexpress.b.p(this.g, this.R, (com.bytedance.sdk.component.adexpress.d.a)p2, (com.bytedance.sdk.component.adexpress.b.h)this);
            this.N.add((Object)p3);
        }
        catch (Exception exception) {
            com.bytedance.sdk.component.utils.l.c((String)"NativeExpressView", (String)"NativeExpressView dynamicRender fail", (Throwable)exception);
        }
        n n3 = new n((View)this, this.K, this.R);
        this.P = f2 = new com.bytedance.sdk.component.adexpress.b.f(this.g, this.R, (com.bytedance.sdk.component.adexpress.b.a)n3);
        this.N.add((Object)f2);
        this.M = new com.bytedance.sdk.component.adexpress.b.l(this.N, this.Q);
    }

    private void s() {
        this.b = this.j.x();
        try {
            this.t();
            this.u();
        }
        catch (Exception exception) {
            com.bytedance.sdk.component.utils.l.c((String)"NativeExpressView", (String)"NativeExpressView dynamicRender fail", (Throwable)exception);
        }
        int n2 = this.j.y();
        int n3 = 1;
        if (n2 != n3) {
            n3 = 0;
        }
        this.a = n3;
        if (n3 != 0) {
            com.bytedance.sdk.component.adexpress.b.f f2;
            n n4 = new n((View)this, this.K, this.R);
            this.P = f2 = new com.bytedance.sdk.component.adexpress.b.f(this.g, this.R, (com.bytedance.sdk.component.adexpress.b.a)n4);
            this.N.add((Object)f2);
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("initRender: mRenderSequenceType is ");
        stringBuilder.append(this.b);
        stringBuilder.append(", mInterceptors is ");
        stringBuilder.append(this.N);
        com.bytedance.sdk.component.utils.l.b((String)"NativeExpressView", (String)stringBuilder.toString());
        this.M = new com.bytedance.sdk.component.adexpress.b.l(this.N, this.Q);
    }

    private void t() {
        if (!l.e()) {
            j.a();
        }
    }

    private void u() {
        com.bytedance.sdk.component.adexpress.b.b b2;
        com.bytedance.sdk.openadsdk.core.c.a.a a2 = new com.bytedance.sdk.openadsdk.core.c.a.a();
        if (this.b != 3) {
            p p2;
            com.bytedance.sdk.component.adexpress.b.p p3;
            this.L = p2 = new p(this.g, this.R, this.K, this.B, this.j);
            this.O = p3 = new com.bytedance.sdk.component.adexpress.b.p(this.g, this.R, (com.bytedance.sdk.component.adexpress.d.a)p2, (com.bytedance.sdk.component.adexpress.b.h)this);
            this.N.add((Object)p3);
            return;
        }
        com.bytedance.sdk.component.adexpress.dynamic.c.f f2 = new com.bytedance.sdk.component.adexpress.dynamic.c.f();
        Context context = this.g.getApplicationContext();
        m m2 = this.R;
        ThemeStatusBroadcastReceiver themeStatusBroadcastReceiver = this.K;
        boolean bl = this.q;
        d d2 = new d(this.g, themeStatusBroadcastReceiver, bl, f2, m2, (com.bytedance.sdk.component.adexpress.dynamic.d.a)a2);
        this.v = b2 = new com.bytedance.sdk.component.adexpress.b.b(context, m2, themeStatusBroadcastReceiver, bl, (com.bytedance.sdk.component.adexpress.dynamic.c.g)f2, (com.bytedance.sdk.component.adexpress.b.h)this, (com.bytedance.sdk.component.adexpress.dynamic.d.a)a2, (com.bytedance.sdk.component.adexpress.dynamic.a.a)d2);
        this.N.add((Object)b2);
    }

    private void v() {
        if (this.E.get()) {
            this.t.a(System.currentTimeMillis(), y.a((View)this));
        }
    }

    private boolean w() {
        return q.c(this.j);
    }

    private void x() {
        List<com.bytedance.sdk.component.adexpress.b.j> list = this.N;
        if (list == null) {
            return;
        }
        for (com.bytedance.sdk.component.adexpress.b.j j2 : list) {
            if (j2 == null) continue;
            j2.b();
        }
    }

    private void y() {
        List<com.bytedance.sdk.component.adexpress.b.j> list = this.N;
        if (list == null) {
            return;
        }
        for (com.bytedance.sdk.component.adexpress.b.j j2 : list) {
            if (j2 == null) continue;
            j2.c();
        }
    }

    private boolean z() {
        return TextUtils.equals((CharSequence)this.h, (CharSequence)"fullscreen_interstitial_ad") || TextUtils.equals((CharSequence)this.h, (CharSequence)"rewarded_video") || TextUtils.equals((CharSequence)"open_ad", (CharSequence)this.h) || p.b((String)this.h) || TextUtils.equals((CharSequence)this.h, (CharSequence)"embeded_ad");
        {
        }
    }

    public void a() {
    }

    public void a(int n2) {
    }

    public void a(View view, int n2, com.bytedance.sdk.component.adexpress.c c2) {
        if (n2 != -1) {
            JSONObject jSONObject;
            com.bytedance.sdk.openadsdk.core.nativeexpress.g g2;
            NativeExpressView nativeExpressView;
            if (c2 == null) {
                return;
            }
            HashMap hashMap = new HashMap();
            if (com.bytedance.sdk.openadsdk.core.model.t.k(this.j)) {
                hashMap.put((Object)"click_scence", (Object)3);
            } else {
                hashMap.put((Object)"click_scence", (Object)1);
            }
            com.bytedance.sdk.openadsdk.core.model.m m2 = (com.bytedance.sdk.openadsdk.core.model.m)c2;
            f f2 = this.f;
            if (f2 != null) {
                f2.d(this.getDynamicShowType());
                this.f.a((Map)hashMap);
            }
            if ((g2 = this.x) != null) {
                g2.d(this.getDynamicShowType());
                this.x.a((Map)hashMap);
            }
            float f3 = m2.a;
            float f4 = m2.b;
            float f5 = m2.c;
            float f6 = m2.d;
            boolean bl = m2.o;
            SparseArray<c.a> sparseArray = m2.n;
            if (sparseArray == null || sparseArray.size() == 0) {
                sparseArray = this.T;
            }
            SparseArray<c.a> sparseArray2 = sparseArray;
            String string = m2.k;
            if (view == null) {
                nativeExpressView = this;
                jSONObject = null;
            } else {
                jSONObject = null;
                if (view != this) {
                    jSONObject = NativeExpressView.a(view);
                }
                nativeExpressView = view;
            }
            if (m2 != null) {
                m2.l = n2;
                if (jSONObject != null && m2.m == null) {
                    m2.m = jSONObject;
                }
            }
            switch (n2) {
                default: {
                    return;
                }
                case 7: {
                    TTWebsiteActivity.a((Context)this.g, (q)this.j, (String)this.h);
                    return;
                }
                case 6: {
                    this.a();
                    return;
                }
                case 5: {
                    this.a(true ^ this.q);
                    return;
                }
                case 4: {
                    PAGBannerAdWrapperListener pAGBannerAdWrapperListener;
                    q q2;
                    FrameLayout frameLayout = this.k;
                    if (frameLayout != null) {
                        frameLayout.dispatchTouchEvent(MotionEvent.obtain((long)0L, (long)0L, (int)0, (float)0.0f, (float)0.0f, (int)0));
                    }
                    if ((q2 = this.j) != null && q2.q() == 1 && !bl) {
                        return;
                    }
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Creativity....mAdType=");
                    stringBuilder.append(this.h);
                    stringBuilder.append(",!mVideoPause=");
                    stringBuilder.append(true ^ this.l);
                    stringBuilder.append("\uff0cisAutoPlay=");
                    stringBuilder.append(ac.b(this.j));
                    com.bytedance.sdk.component.utils.l.b((String)"ClickCreativeListener", (String)stringBuilder.toString());
                    if ("embeded_ad".equals((Object)this.h) && this.w() && !this.l && ac.b(this.j)) {
                        com.bytedance.sdk.component.utils.l.b((String)"ClickCreativeListener", (String)"Creative....");
                        f f7 = this.f;
                        if (f7 != null) {
                            f7.a(m2);
                            this.f.a(string);
                            this.f.a((View)nativeExpressView, f3, f4, f5, f6, sparseArray2, bl);
                        }
                    } else {
                        com.bytedance.sdk.component.utils.l.b((String)"ClickCreativeListener", (String)"normal....");
                        com.bytedance.sdk.openadsdk.core.nativeexpress.g g3 = this.x;
                        if (g3 != null) {
                            g3.a(m2);
                            this.x.a(string);
                            this.x.a((View)nativeExpressView, f3, f4, f5, f6, sparseArray2, bl);
                        }
                    }
                    if ((pAGBannerAdWrapperListener = this.e) == null) break;
                    pAGBannerAdWrapperListener.onAdClicked((View)this, this.j.M());
                    return;
                }
                case 3: {
                    TTDislikeDialogAbstract tTDislikeDialogAbstract = this.d;
                    if (tTDislikeDialogAbstract != null) {
                        tTDislikeDialogAbstract.show();
                        return;
                    }
                    com.bytedance.sdk.openadsdk.dislike.b b2 = this.c;
                    if (b2 != null) {
                        b2.a();
                        return;
                    }
                    TTDelegateActivity.a((q)this.j, (String)this.C);
                    return;
                }
                case 2: {
                    f f8;
                    PAGBannerAdWrapperListener pAGBannerAdWrapperListener;
                    if (m2.p > 0) {
                        z.a((boolean)true);
                    }
                    if ((f8 = this.f) != null) {
                        f8.a(m2);
                        this.f.a(string);
                        this.f.a((View)nativeExpressView, f3, f4, f5, f6, sparseArray2, bl);
                    }
                    if ((pAGBannerAdWrapperListener = this.e) != null) {
                        pAGBannerAdWrapperListener.onAdClicked((View)this, this.j.M());
                    }
                    z.a((boolean)false);
                    com.bytedance.sdk.openadsdk.n.a.e.a((q)this.j, (int)9);
                    return;
                }
                case 1: {
                    PAGBannerAdWrapperListener pAGBannerAdWrapperListener;
                    q q3;
                    FrameLayout frameLayout = this.k;
                    if (frameLayout != null) {
                        frameLayout.dispatchTouchEvent(MotionEvent.obtain((long)0L, (long)0L, (int)0, (float)0.0f, (float)0.0f, (int)0));
                    }
                    if ((q3 = this.j) != null && q3.q() == 1 && !bl) {
                        return;
                    }
                    com.bytedance.sdk.openadsdk.core.nativeexpress.g g4 = this.x;
                    if (g4 != null) {
                        g4.a(m2);
                        this.x.a(string);
                        this.x.a((View)nativeExpressView, f3, f4, f5, f6, sparseArray2, bl);
                    }
                    if ((pAGBannerAdWrapperListener = this.e) == null) break;
                    pAGBannerAdWrapperListener.onAdClicked((View)this, this.j.M());
                }
            }
        }
    }

    public void a(com.bytedance.sdk.component.adexpress.b.d<? extends View> d2, com.bytedance.sdk.component.adexpress.b.n n2) {
        i i2;
        q q2;
        q q3;
        PAGBannerAdWrapperListener pAGBannerAdWrapperListener;
        this.E.set(true);
        this.w = d2;
        if (this.S != this.getWindowVisibility()) {
            this.d(this.getWindowVisibility());
        }
        Object[] arrobject = new Object[]{"render type is  ", d2.c()};
        com.bytedance.sdk.component.utils.l.a((String)"NativeExpressView", (Object[])arrobject);
        if (d2.c() == 3 && (q2 = this.j) != null && q2.o() == 1) {
            this.j.b(0);
        }
        if (d2.c() == 2 || d2.c() == 0 || d2.c() == 3) {
            View view = d2.e();
            if (view.getParent() != null) {
                ((ViewGroup)view.getParent()).removeView(view);
            }
            ArrayList arrayList = new ArrayList();
            int n3 = 0;
            do {
                int n4 = this.getChildCount();
                if (n3 >= n4) break;
                arrayList.add((Object)this.getChildAt(n3));
                ++n3;
            } while (true);
            for (int i3 = 0; i3 < arrayList.size(); ++i3) {
                if (!(arrayList.get(i3) instanceof SSWebView)) continue;
                this.removeView((View)arrayList.get(i3));
            }
            this.addView(d2.e());
        }
        if ((q3 = this.j) != null) {
            com.bytedance.sdk.openadsdk.j.b.a((long)q3.a(), (long)this.u, (String)this.h, (int)d2.c());
        }
        if ((i2 = this.Q) != null) {
            ((k)i2).i();
        }
        if ((pAGBannerAdWrapperListener = this.e) != null) {
            pAGBannerAdWrapperListener.onRenderSuccess((View)this, (float)n2.d(), (float)n2.e());
        }
        if (this.a(n2)) {
            com.bytedance.sdk.openadsdk.n.a.e.a((View)this, (q)this.j, (int)this.getDynamicShowType());
        }
    }

    protected void a(m.a a2) {
    }

    public void a(CharSequence charSequence, int n2, int n3, boolean bl) {
        this.b(Integer.parseInt((String)String.valueOf((Object)charSequence)), n2);
    }

    protected void a(JSONObject jSONObject) {
    }

    public void a(boolean bl) {
    }

    protected boolean a(com.bytedance.sdk.component.adexpress.b.n n2) {
        return true;
    }

    public void a_(int n2) {
        PAGBannerAdWrapperListener pAGBannerAdWrapperListener;
        i i2 = this.Q;
        if (i2 != null) {
            if (!this.a) {
                i2.f();
            }
            this.Q.g();
            ((k)this.Q).i();
        }
        if ((pAGBannerAdWrapperListener = this.e) != null) {
            pAGBannerAdWrapperListener.onRenderFail((View)this, g.a((int)n2), n2);
        }
    }

    public void b() {
    }

    public void b(int n2) {
    }

    protected void b(int n2, int n3) {
        int n4;
        if (TextUtils.equals((CharSequence)this.h, (CharSequence)"banner_ad")) {
            return;
        }
        int n5 = this.r;
        int n6 = n3 >= n5 && n5 >= 0 && (this.s || TextUtils.equals((CharSequence)this.h, (CharSequence)"open_ad")) || this.d() == 5 ? 1 : 0;
        if (n3 <= this.r) {
            if (this.j.K() != null) {
                double d2 = this.r;
                double d3 = this.j.K().f();
                double d4 = this.j.K().w();
                Double.isNaN((double)d4);
                double d5 = Math.min((double)d2, (double)(d3 * d4));
                double d6 = n3;
                Double.isNaN((double)d6);
                n4 = (int)(d5 - d6);
            } else {
                n4 = this.r - n3;
            }
        } else {
            n4 = 0;
        }
        com.bytedance.sdk.component.adexpress.b.b b2 = this.v;
        if (b2 != null && b2.d() != null) {
            this.v.d().a((CharSequence)String.valueOf((int)n2), n6, n4, false);
        }
    }

    public long c() {
        return 0L;
    }

    public int d() {
        return 0;
    }

    public void d(int n2) {
        com.bytedance.sdk.component.adexpress.b.d<? extends View> d2 = this.w;
        if (d2 != null && d2 instanceof p) {
            ((p)d2).a(n2);
            this.S = n2;
        }
    }

    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int n2;
        int n3;
        com.bytedance.sdk.openadsdk.core.nativeexpress.g g2;
        f f2 = this.f;
        if (f2 != null) {
            f2.b(motionEvent.getDeviceId());
            this.f.a(motionEvent.getSource());
            this.f.c(motionEvent.getToolType(0));
        }
        if ((g2 = this.x) != null) {
            g2.b(motionEvent.getDeviceId());
            this.x.a(motionEvent.getSource());
            this.x.c(motionEvent.getToolType(0));
        }
        if ((n3 = motionEvent.getActionMasked()) != 0) {
            if (n3 != 1) {
                if (n3 != 2) {
                    n2 = n3 != 3 ? -1 : 4;
                } else {
                    this.W += Math.abs((float)(motionEvent.getX() - this.U));
                    this.aa += Math.abs((float)(motionEvent.getY() - this.V));
                    this.U = motionEvent.getX();
                    this.V = motionEvent.getY();
                    n2 = System.currentTimeMillis() - this.ab > 200L && (this.W > 8.0f || this.aa > 8.0f) ? 1 : 2;
                }
            } else {
                n2 = 3;
            }
        } else {
            this.U = motionEvent.getRawX();
            this.V = motionEvent.getRawY();
            this.ab = System.currentTimeMillis();
            n2 = 0;
        }
        SparseArray<c.a> sparseArray = this.T;
        if (sparseArray != null) {
            int n4 = motionEvent.getActionMasked();
            c.a a2 = new c.a(n2, (double)motionEvent.getSize(), (double)motionEvent.getPressure(), System.currentTimeMillis());
            sparseArray.put(n4, (Object)a2);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public void e() {
    }

    public void f() {
    }

    protected void g() {
        x x2;
        this.K = new ThemeStatusBroadcastReceiver();
        AdSlot adSlot = this.i;
        if (adSlot != null) {
            this.z = adSlot.getExpressViewAcceptedWidth();
            this.A = this.i.getExpressViewAcceptedHeight();
            this.h();
            this.y = this.i.getCodeId();
            if (TextUtils.equals((CharSequence)this.h, (CharSequence)"fullscreen_interstitial_ad")) {
                this.r = o.d().q(this.y);
            } else if (TextUtils.equals((CharSequence)this.h, (CharSequence)"rewarded_video")) {
                this.r = o.d().j(this.y);
            } else if (TextUtils.equals((CharSequence)this.h, (CharSequence)"open_ad")) {
                int n2;
                this.r = n2 = o.d().t(this.y);
                if (n2 < 0) {
                    this.r = 5;
                }
            }
        }
        this.setBackgroundColor(0);
        if (this.j.av()) {
            this.F = new com.bytedance.sdk.openadsdk.core.nativeexpress.b(this.g, this, this.j, this.h);
            return;
        }
        this.q();
        this.N = new ArrayList();
        this.r();
        com.bytedance.sdk.component.adexpress.b.p p2 = this.O;
        if (p2 != null) {
            this.L = (p)p2.d();
        }
        if ((x2 = this.getJsObject()) != null) {
            x2.g(this.h);
        }
    }

    public com.bytedance.sdk.openadsdk.b.g getAdShowTime() {
        return this.t;
    }

    public f getClickCreativeListener() {
        return this.f;
    }

    public com.bytedance.sdk.openadsdk.core.nativeexpress.g getClickListener() {
        return this.x;
    }

    public String getClosedListenerKey() {
        return this.C;
    }

    public int getDynamicShowType() {
        com.bytedance.sdk.component.adexpress.b.d<? extends View> d2 = this.w;
        if (d2 != null) {
            return d2.c();
        }
        return 0;
    }

    public int getExpectExpressHeight() {
        return Float.valueOf((float)this.A).intValue();
    }

    public int getExpectExpressWidth() {
        return Float.valueOf((float)this.z).intValue();
    }

    public x getJsObject() {
        p p2 = this.L;
        if (p2 != null) {
            return p2.q();
        }
        return null;
    }

    protected int getRenderTimeout() {
        return o.d().B();
    }

    public long getVideoProgress() {
        VastBannerBackupView vastBannerBackupView = this.ac;
        if (vastBannerBackupView != null) {
            return vastBannerBackupView.getVideoProgress();
        }
        return 0L;
    }

    public SSWebView getWebView() {
        p p2 = this.L;
        if (p2 == null) {
            return null;
        }
        return p2.a();
    }

    public void i() {
        q q2;
        com.bytedance.sdk.component.adexpress.b.d<? extends View> d2 = this.w;
        if (d2 instanceof p) {
            if (d2 == null) {
                return;
            }
            ((p)d2).j();
        }
        if ((q2 = this.j) != null && q2.au() != null && this.j.au().a() != null) {
            this.j.au().a().a(0L);
        }
    }

    public void j() {
        this.u = SystemClock.elapsedRealtime();
        if (this.j.av()) {
            com.bytedance.sdk.openadsdk.core.nativeexpress.b b2 = this.F;
            if (b2 == null) {
                this.a_(106);
                return;
            }
            b2.a((com.bytedance.sdk.component.adexpress.b.o)this);
            this.F.a();
            return;
        }
        this.B.a();
        j.a a2 = this.M;
        if (a2 != null) {
            a2.a((com.bytedance.sdk.component.adexpress.b.o)this);
        }
        try {
            this.M.a();
        }
        catch (Throwable throwable) {}
    }

    public void k() {
        p p2 = this.L;
        if (p2 != null && p2.b() != null) {
            this.L.f();
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void l() {
        try {
            List<com.bytedance.sdk.component.adexpress.b.j> list;
            com.bytedance.sdk.openadsdk.core.nativeexpress.b b2 = this.F;
            if (b2 != null) {
                b2.b();
            }
            this.o();
            this.removeAllViews();
            if (this.getParent() != null) {
                ((ViewGroup)this.getParent()).removeView((View)this);
            }
            if ((list = this.N) != null) {
                Iterator iterator = list.iterator();
                while (iterator.hasNext()) {
                    ((com.bytedance.sdk.component.adexpress.b.j)iterator.next()).a();
                }
            }
            com.bytedance.sdk.openadsdk.n.a.e.a((q)this.j);
            this.c = null;
            this.d = null;
            this.i = null;
            this.j = null;
            this.e = null;
            this.f = null;
            this.n = null;
            this.x = null;
            return;
        }
        catch (Throwable throwable) {
            com.bytedance.sdk.component.utils.l.c((String)"NativeExpressView", (String)"detach error", (Throwable)throwable);
            return;
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public void m() {
        FrameLayout frameLayout = this.k;
        if (frameLayout == null) return;
        try {
            if (frameLayout.getParent() == null) return;
            this.removeView((View)this.k);
            return;
        }
        catch (Throwable throwable) {
            com.bytedance.sdk.component.utils.l.a((String)"NativeExpressView", (String)"backupDestroy remove video container error", (Throwable)throwable);
        }
    }

    public boolean n() {
        com.bytedance.sdk.component.adexpress.b.d<? extends View> d2 = this.w;
        return d2 != null && d2.c() == 1;
    }

    public void o() {
        q q2 = this.j;
        if (q2 != null && q2.au() != null && this.j.au().a() != null) {
            this.j.au().a().e(this.getVideoProgress());
        }
    }

    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.v();
        this.x();
        com.bytedance.sdk.component.utils.l.e((String)"webviewpool", (String)"onAttachedToWindow+++");
        this.getViewTreeObserver().addOnScrollChangedListener(this.G);
        h.b().a(this.C, this.D);
    }

    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.getViewTreeObserver().removeOnScrollChangedListener(this.G);
        h.b().d(this.C);
        this.y();
        com.bytedance.sdk.component.utils.l.e((String)"webviewpool", (String)"onDetachedFromWindow===");
    }

    public void onFinishTemporaryDetach() {
        super.onFinishTemporaryDetach();
        com.bytedance.sdk.component.utils.l.e((String)"webviewpool", (String)"onFinishTemporaryDetach+++");
    }

    protected void onLayout(boolean bl, int n2, int n3, int n4, int n5) {
        super.onLayout(bl, n2, n3, n4, n5);
        this.v();
    }

    protected void onMeasure(int n2, int n3) {
        if (!true) {
            this.setMeasuredDimension(0, 0);
            return;
        }
        super.onMeasure(n2, n3);
    }

    public void onStartTemporaryDetach() {
        super.onStartTemporaryDetach();
        com.bytedance.sdk.component.utils.l.e((String)"webviewpool", (String)"onStartTemporaryDetach===");
    }

    public void onWindowFocusChanged(boolean bl) {
        super.onWindowFocusChanged(bl);
        if (Build.VERSION.SDK_INT < 28) {
            int n2 = bl ? this.getVisibility() : 8;
            this.onWindowVisibilityChanged(n2);
        }
        this.v();
        if (bl) {
            com.bytedance.sdk.openadsdk.n.a.e.a((q)this.j, (int)4);
            return;
        }
        com.bytedance.sdk.openadsdk.n.a.e.a((q)this.j, (int)8);
    }

    protected void onWindowVisibilityChanged(int n2) {
        super.onWindowVisibilityChanged(n2);
        this.removeCallbacks(this.J);
        this.removeCallbacks(this.I);
        if (n2 == 0) {
            this.postDelayed(this.I, 50L);
            return;
        }
        this.postDelayed(this.J, 50L);
    }

    public boolean p() {
        return this.E.get();
    }

    public void setBackupListener(c c2) {
        this.n = c2;
        com.bytedance.sdk.component.adexpress.b.f f2 = this.P;
        if (f2 != null) {
            f2.a(c2);
        }
    }

    public void setBannerClickClosedListener(a.a a2) {
        this.D = a2;
    }

    public void setClickCreativeListener(f f2) {
        this.f = f2;
        if (f2 != null) {
            f2.a((a.a)this);
        }
    }

    public void setClickListener(com.bytedance.sdk.openadsdk.core.nativeexpress.g g2) {
        this.x = g2;
    }

    public void setClosedListenerKey(String string) {
        this.C = string;
        com.bytedance.sdk.openadsdk.core.nativeexpress.b b2 = this.F;
        if (b2 != null) {
            b2.a(string);
        }
    }

    public void setDislike(com.bytedance.sdk.openadsdk.dislike.b b2) {
        BackupView backupView;
        com.bytedance.sdk.openadsdk.core.nativeexpress.b b3;
        com.bytedance.sdk.component.adexpress.b.d<? extends View> d2 = this.w;
        if (d2 != null && d2 instanceof n && (backupView = (BackupView)d2.e()) != null) {
            backupView.setDislikeInner((t)b2);
        }
        if ((b3 = this.F) != null) {
            b3.a((t)b2);
        }
        this.c = b2;
    }

    public void setExpressInteractionListener(PAGBannerAdWrapperListener pAGBannerAdWrapperListener) {
        this.e = pAGBannerAdWrapperListener;
        com.bytedance.sdk.openadsdk.core.nativeexpress.b b2 = this.F;
        if (b2 != null) {
            b2.a(pAGBannerAdWrapperListener);
        }
    }

    public void setOuterDislike(TTDislikeDialogAbstract tTDislikeDialogAbstract) {
        BackupView backupView;
        com.bytedance.sdk.openadsdk.core.nativeexpress.b b2;
        com.bytedance.sdk.component.adexpress.b.d<? extends View> d2 = this.w;
        if (d2 != null && d2 instanceof n && (backupView = (BackupView)d2.e()) != null) {
            backupView.setDislikeOuter(tTDislikeDialogAbstract);
        }
        if ((b2 = this.F) != null) {
            b2.a(tTDislikeDialogAbstract);
        }
        this.d = tTDislikeDialogAbstract;
    }

    public void setSoundMute(boolean bl) {
        this.q = bl;
        com.bytedance.sdk.component.adexpress.b.b b2 = this.v;
        if (b2 != null && b2.d() != null) {
            this.v.d().setSoundMute(bl);
        }
    }

    public void setTimeUpdate(int n2) {
    }

    public void setVastVideoHelper(VastBannerBackupView vastBannerBackupView) {
        this.ac = vastBannerBackupView;
    }

}

