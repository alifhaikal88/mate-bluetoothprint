/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.os.Handler
 *  android.os.Looper
 *  android.os.Message
 *  android.view.View
 *  android.view.View$OnClickListener
 *  android.view.View$OnTouchListener
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.view.ViewTreeObserver
 *  android.view.ViewTreeObserver$OnGlobalLayoutListener
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.util.List
 *  java.util.concurrent.atomic.AtomicBoolean
 */
package com.bytedance.sdk.openadsdk.core;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.bytedance.sdk.component.utils.h;
import com.bytedance.sdk.component.utils.j;
import com.bytedance.sdk.component.utils.x;
import com.bytedance.sdk.openadsdk.core.b.c;
import com.bytedance.sdk.openadsdk.core.l;
import com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.core.y;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

public class EmptyView
extends View
implements x.a {
    private boolean a;
    private boolean b;
    private a c;
    private View d;
    private List<View> e;
    private List<View> f;
    private boolean g;
    private int h;
    private final Handler i = new x(l.b().getLooper(), this);
    private final AtomicBoolean j = new AtomicBoolean(true);
    private ViewTreeObserver.OnGlobalLayoutListener k;
    private boolean l;
    private boolean m = false;
    private final Runnable n = new Runnable(){

        public void run() {
            if (!EmptyView.this.l) {
                if (EmptyView.this.c != null) {
                    EmptyView.this.c.a(EmptyView.this.d);
                }
                EmptyView.this.l = true;
            }
        }
    };

    public EmptyView(Context context, View view) {
        super(o.a());
        this.d = view;
        this.setLayoutParams(new ViewGroup.LayoutParams(0, 0));
        this.k = new ViewTreeObserver.OnGlobalLayoutListener(){

            public void onGlobalLayout() {
                if (EmptyView.this.m) {
                    return;
                }
                EmptyView.this.e();
                EmptyView.this.d();
            }
        };
    }

    static /* synthetic */ ViewTreeObserver.OnGlobalLayoutListener a(EmptyView emptyView, ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
        emptyView.k = onGlobalLayoutListener;
        return onGlobalLayoutListener;
    }

    private void a(final boolean bl) {
        final ViewTreeObserver viewTreeObserver = this.getViewTreeObserver();
        h.b().post(new Runnable(){

            /*
             * Exception decompiling
             */
            public void run() {
                // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
                // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl16.1 : ALOAD_0 : trying to set 1 previously set to 0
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
        });
    }

    private void b() {
        a a2;
        if (this.j.getAndSet(false) && (a2 = this.c) != null) {
            a2.a();
        }
    }

    private void c() {
        a a2;
        if (!this.j.getAndSet(true) && (a2 = this.c) != null) {
            a2.b();
        }
    }

    static /* synthetic */ ViewTreeObserver.OnGlobalLayoutListener d(EmptyView emptyView) {
        return emptyView.k;
    }

    private void d() {
        if (this.b) {
            if (this.a) {
                return;
            }
            this.a = true;
            this.i.sendEmptyMessage(1);
        }
    }

    private void e() {
        if (!this.a) {
            return;
        }
        this.i.removeCallbacksAndMessages(null);
        this.a = false;
    }

    private boolean f() {
        View view = this.d;
        if (view instanceof NativeExpressView) {
            return ((NativeExpressView)view).p();
        }
        return true;
    }

    public void a() {
        this.a(this.e, null);
        this.a(this.f, null);
    }

    @Override
    public void a(Message message) {
        if (message.what == 1 && this.a) {
            if (this.f() && y.a(this.d, 20, this.h)) {
                this.e();
                this.m = true;
                l.c().post(this.n);
                this.a(true);
                return;
            }
            this.i.sendEmptyMessageDelayed(1, 1000L);
        }
    }

    public void a(List<View> list, c c2) {
        if (j.b(list)) {
            for (View view : list) {
                if (view == null) continue;
                view.setOnClickListener((View.OnClickListener)c2);
                view.setOnTouchListener((View.OnTouchListener)c2);
            }
        }
    }

    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.g = false;
        this.b();
        if (this.k != null) {
            this.getViewTreeObserver().addOnGlobalLayoutListener(this.k);
        }
    }

    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.e();
        this.g = true;
        this.c();
        this.a(false);
    }

    public void onFinishTemporaryDetach() {
        super.onFinishTemporaryDetach();
        this.b();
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
        this.c();
    }

    public void onWindowFocusChanged(boolean bl) {
        super.onWindowFocusChanged(bl);
        a a2 = this.c;
        if (a2 != null) {
            a2.a(bl);
        }
    }

    public void setAdType(int n2) {
        this.h = n2;
    }

    public void setCallback(a a2) {
        this.c = a2;
    }

    public void setNeedCheckingShow(boolean bl) {
        this.b = bl;
        if (!bl && this.a) {
            this.e();
            return;
        }
        if (bl && !this.a) {
            this.d();
        }
    }

    public void setRefClickViews(List<View> list) {
        this.e = list;
    }

    public void setRefCreativeViews(List<View> list) {
        this.f = list;
    }

    public static interface a {
        public void a();

        public void a(View var1);

        public void a(boolean var1);

        public void b();
    }

}

