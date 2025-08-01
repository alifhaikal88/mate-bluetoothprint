/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.graphics.Bitmap
 *  android.graphics.Bitmap$Config
 *  android.graphics.drawable.BitmapDrawable
 *  android.graphics.drawable.Drawable
 *  android.graphics.drawable.GradientDrawable
 *  android.graphics.drawable.GradientDrawable$Orientation
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.text.TextUtils
 *  android.view.View
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.view.ViewParent
 *  android.widget.FrameLayout
 *  android.widget.FrameLayout$LayoutParams
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.Throwable
 *  java.util.ArrayList
 *  java.util.List
 *  org.json.JSONArray
 */
package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.b.m;
import com.bytedance.sdk.component.adexpress.c.a;
import com.bytedance.sdk.component.adexpress.c.e;
import com.bytedance.sdk.component.adexpress.dynamic.b.f;
import com.bytedance.sdk.component.adexpress.dynamic.b.g;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidget;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicRootView;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.b;
import com.bytedance.sdk.component.adexpress.dynamic.interact.InteractViewContainer;
import com.bytedance.sdk.component.d.i;
import com.bytedance.sdk.component.d.j;
import com.bytedance.sdk.component.d.k;
import com.bytedance.sdk.component.d.n;
import com.bytedance.sdk.component.d.o;
import com.bytedance.sdk.component.d.u;
import com.bytedance.sdk.component.utils.h;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;

public class DynamicBaseWidgetImp
extends DynamicBaseWidget {
    private static String b = "";
    private Runnable a;
    protected InteractViewContainer s;

    public DynamicBaseWidgetImp(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.b.h h2) {
        super(context, dynamicRootView, h2);
        this.setTag((Object)this.getClickArea());
        String string2 = h2.j().b();
        if ("logo-union".equals((Object)string2)) {
            dynamicRootView.setLogoUnionHeight(this.h - (int)e.a(context, this.l.b() + this.l.a()));
            return;
        }
        if ("scoreCountWithIcon".equals((Object)string2)) {
            dynamicRootView.setScoreCountWithIcon(this.h - (int)e.a(context, this.l.b() + this.l.a()));
        }
    }

    static /* synthetic */ Drawable a(DynamicBaseWidgetImp dynamicBaseWidgetImp, String string2) {
        return dynamicBaseWidgetImp.b(string2);
    }

    private void a() {
        Runnable runnable;
        int n2 = this.l.O();
        int n3 = this.l.P();
        this.a = runnable = new Runnable(){

            public void run() {
                if (DynamicBaseWidgetImp.this.n != null && DynamicBaseWidgetImp.this.n.getRenderRequest() != null) {
                    InteractViewContainer interactViewContainer;
                    m m2 = DynamicBaseWidgetImp.this.n.getRenderRequest();
                    int n2 = m2.o();
                    int n3 = m2.p();
                    int n4 = m2.q();
                    int n5 = m2.r();
                    DynamicBaseWidgetImp dynamicBaseWidgetImp = DynamicBaseWidgetImp.this;
                    Context context = DynamicBaseWidgetImp.this.k;
                    DynamicBaseWidgetImp dynamicBaseWidgetImp2 = DynamicBaseWidgetImp.this;
                    dynamicBaseWidgetImp.s = interactViewContainer = new InteractViewContainer(context, dynamicBaseWidgetImp2, dynamicBaseWidgetImp2.l, n2, n3, n4, n5);
                } else {
                    DynamicBaseWidgetImp dynamicBaseWidgetImp = DynamicBaseWidgetImp.this;
                    Context context = DynamicBaseWidgetImp.this.k;
                    DynamicBaseWidgetImp dynamicBaseWidgetImp3 = DynamicBaseWidgetImp.this;
                    dynamicBaseWidgetImp.s = new InteractViewContainer(context, dynamicBaseWidgetImp3, dynamicBaseWidgetImp3.l);
                }
                DynamicBaseWidgetImp dynamicBaseWidgetImp = DynamicBaseWidgetImp.this;
                dynamicBaseWidgetImp.b((View)dynamicBaseWidgetImp.s);
                if (DynamicBaseWidgetImp.this.getParent() instanceof ViewGroup) {
                    ((ViewGroup)DynamicBaseWidgetImp.this.getParent()).setClipChildren(false);
                }
                DynamicBaseWidgetImp.this.setClipChildren(false);
                DynamicBaseWidgetImp.this.s.setTag((Object)2);
                DynamicBaseWidgetImp dynamicBaseWidgetImp4 = DynamicBaseWidgetImp.this;
                dynamicBaseWidgetImp4.addView((View)dynamicBaseWidgetImp4.s, (ViewGroup.LayoutParams)new FrameLayout.LayoutParams(-1, -1));
                DynamicBaseWidgetImp.this.s.b();
            }
        };
        this.postDelayed(runnable, 1000L * (long)n2);
        if (!this.l.Q() && n3 < Integer.MAX_VALUE) {
            if (n2 >= n3) {
                return;
            }
            this.postDelayed(new Runnable(){

                public void run() {
                    if (DynamicBaseWidgetImp.this.s != null) {
                        DynamicBaseWidgetImp.this.s.c();
                        DynamicBaseWidgetImp.this.s.setVisibility(4);
                        DynamicBaseWidgetImp dynamicBaseWidgetImp = DynamicBaseWidgetImp.this;
                        dynamicBaseWidgetImp.removeView((View)dynamicBaseWidgetImp.s);
                    }
                }
            }, 1000L * (long)n3);
        }
    }

    private static void a(j j2) {
        if ("SMARTISAN".equals((Object)Build.BRAND) && "SM901".equals((Object)DynamicBaseWidgetImp.getBuildModel())) {
            j2.a(Bitmap.Config.ARGB_8888);
        }
    }

    private Drawable b(String string2) {
        JSONArray jSONArray = new JSONArray(string2);
        ArrayList arrayList = new ArrayList();
        String string3 = "";
        int n2 = 0;
        do {
            block12 : {
                block13 : {
                    if (n2 < jSONArray.length()) {
                        if (jSONArray.getString(n2).startsWith("#")) {
                            arrayList.add((Object)jSONArray.getString(n2));
                        } else if (jSONArray.getString(n2).endsWith("deg")) {
                            string3 = jSONArray.getString(n2);
                        }
                        break block12;
                    }
                    if (arrayList.size() > 0) break block13;
                    return null;
                }
                int[] arrn = new int[arrayList.size()];
                int n3 = 0;
                do {
                    if (n3 >= arrayList.size()) break;
                    arrn[n3] = g.a(((String)arrayList.get(n3)).substring(0, 7));
                    ++n3;
                } while (true);
                try {
                    GradientDrawable gradientDrawable = this.a(this.a(string3), arrn);
                    gradientDrawable.setShape(0);
                    gradientDrawable.setCornerRadius(e.a(this.k, this.l.o()));
                    return gradientDrawable;
                }
                catch (Throwable throwable) {
                    return null;
                }
            }
            ++n2;
        } while (true);
    }

    /*
     * Exception decompiling
     */
    private static String getBuildModel() {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl6 : GETSTATIC : trying to set 1 previously set to 0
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

    protected FrameLayout.LayoutParams getWidgetLayoutParams() {
        return new FrameLayout.LayoutParams(this.g, this.h);
    }

    @Override
    public boolean i() {
        Drawable drawable2;
        DynamicBaseWidgetImp dynamicBaseWidgetImp = this.o == null ? this : this.o;
        this.setContentDescription((CharSequence)this.m.a(this.l.x()));
        String string2 = this.l.u();
        if (this.l.t() && Build.VERSION.SDK_INT >= 17) {
            final int n2 = this.l.s();
            String string3 = this.l.b;
            com.bytedance.sdk.component.adexpress.a.a.a.a().e().a(string3).a(u.b).a(new com.bytedance.sdk.component.d.h(){

                @Override
                public Bitmap a(Bitmap bitmap) {
                    return a.a(DynamicBaseWidgetImp.this.k, bitmap, n2);
                }
            }).a(new o<Bitmap>((View)dynamicBaseWidgetImp){
                final /* synthetic */ View a;
                {
                    this.a = view;
                }

                @Override
                public void a(int n2, String string2, Throwable throwable) {
                }

                @Override
                public void a(k<Bitmap> k2) {
                    Bitmap bitmap = k2.b();
                    if (bitmap != null) {
                        if (k2.c() == null) {
                            return;
                        }
                        b b2 = DynamicBaseWidgetImp.this.a(bitmap);
                        this.a.setBackground((Drawable)b2);
                    }
                }
            });
        } else if (!TextUtils.isEmpty((CharSequence)string2)) {
            if (!string2.startsWith("http:")) {
                string2 = com.bytedance.sdk.component.adexpress.dynamic.c.h.b(string2);
            }
            j j2 = com.bytedance.sdk.component.adexpress.a.a.a.a().e().a(string2).a(u.b);
            DynamicBaseWidgetImp.a(j2);
            j2.a(new o<Bitmap>((View)dynamicBaseWidgetImp){
                final /* synthetic */ View a;
                {
                    this.a = view;
                }

                @Override
                public void a(int n2, String string2, Throwable throwable) {
                }

                @Override
                public void a(k<Bitmap> k2) {
                    this.a.setBackground((Drawable)new BitmapDrawable(k2.b()));
                    if (DynamicBaseWidgetImp.this.m != null && DynamicBaseWidgetImp.this.m.j() != null && 6 == DynamicBaseWidgetImp.this.m.j().a() && Build.VERSION.SDK_INT >= 19 && this.a.getBackground() != null) {
                        this.a.getBackground().setAutoMirrored(true);
                    }
                }
            });
        }
        if (this.getBackground() == null && (drawable2 = this.getBackgroundDrawable()) != null) {
            dynamicBaseWidgetImp.setBackground(drawable2);
        }
        if (this.l.z() > 0.0) {
            this.postDelayed(new Runnable((View)dynamicBaseWidgetImp){
                final /* synthetic */ View a;
                {
                    this.a = view;
                }

                /*
                 * Exception decompiling
                 */
                public void run() {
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
            }, (long)(1000.0 * this.l.z()));
        }
        if (this.o != null) {
            this.o.setPadding((int)e.a(this.k, this.l.c()), (int)e.a(this.k, this.l.b()), (int)e.a(this.k, this.l.d()), (int)e.a(this.k, this.l.a()));
        }
        if (this.p || this.l.n() > 0.0) {
            this.setShouldInvisible(true);
            dynamicBaseWidgetImp.setVisibility(4);
            this.setVisibility(4);
        }
        return true;
    }

    @Override
    protected void onAttachedToWindow() {
        double d2;
        DynamicBaseWidgetImp dynamicBaseWidgetImp = this.o == null ? this : this.o;
        double d3 = this.m.j().e().t();
        if (d3 < 90.0 && d3 > 0.0) {
            h.b().postDelayed(new Runnable(){

                public void run() {
                    DynamicBaseWidgetImp.this.setVisibility(8);
                }
            }, (long)(d3 * 1000.0));
        }
        if ((d2 = this.m.j().e().s()) > 0.0) {
            h.b().postDelayed(new Runnable((View)dynamicBaseWidgetImp){
                final /* synthetic */ View a;
                {
                    this.a = view;
                }

                public void run() {
                    if (DynamicBaseWidgetImp.this.m.j().e().ar() != null) {
                        return;
                    }
                    this.a.setVisibility(0);
                    DynamicBaseWidgetImp.this.setVisibility(0);
                }
            }, (long)(d2 * 1000.0));
        }
        if (!TextUtils.isEmpty((CharSequence)this.l.K())) {
            this.a();
        }
        super.onAttachedToWindow();
    }

    @Override
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.removeCallbacks(this.a);
    }

}

