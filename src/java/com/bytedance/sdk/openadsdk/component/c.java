/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.Context
 *  android.graphics.Bitmap
 *  android.graphics.drawable.Drawable
 *  android.text.TextUtils
 *  android.view.View
 *  android.view.View$OnClickListener
 *  android.view.View$OnTouchListener
 *  android.view.ViewGroup
 *  android.widget.FrameLayout
 *  android.widget.ImageView
 *  android.widget.ImageView$ScaleType
 *  android.widget.RelativeLayout
 *  android.widget.TextView
 *  com.bykv.vk.openvk.component.video.api.d.c
 *  com.bykv.vk.openvk.component.video.api.d.c$a
 *  com.bytedance.sdk.component.utils.e
 *  com.bytedance.sdk.component.utils.l
 *  com.bytedance.sdk.component.utils.s
 *  com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity
 *  com.bytedance.sdk.openadsdk.component.a
 *  com.bytedance.sdk.openadsdk.component.a.a
 *  com.bytedance.sdk.openadsdk.component.a.b
 *  com.bytedance.sdk.openadsdk.component.f
 *  com.bytedance.sdk.openadsdk.component.f$d
 *  com.bytedance.sdk.openadsdk.component.h.a
 *  com.bytedance.sdk.openadsdk.component.h.c
 *  com.bytedance.sdk.openadsdk.component.view.PAGAppOpenBaseLayout
 *  com.bytedance.sdk.openadsdk.component.view.PAGAppOpenIconOnlyLayout
 *  com.bytedance.sdk.openadsdk.component.view.PAGAppOpenOneLayout
 *  com.bytedance.sdk.openadsdk.component.view.PAGAppOpenThreeLayout
 *  com.bytedance.sdk.openadsdk.component.view.a
 *  com.bytedance.sdk.openadsdk.core.b.a
 *  com.bytedance.sdk.openadsdk.core.b.a$a
 *  com.bytedance.sdk.openadsdk.core.b.b
 *  com.bytedance.sdk.openadsdk.core.b.b$a
 *  com.bytedance.sdk.openadsdk.core.customview.PAGFrameLayout
 *  com.bytedance.sdk.openadsdk.core.customview.PAGImageView
 *  com.bytedance.sdk.openadsdk.core.customview.PAGTextView
 *  com.bytedance.sdk.openadsdk.core.o
 *  com.bytedance.sdk.openadsdk.core.widget.DSPAdChoice
 *  com.bytedance.sdk.openadsdk.core.widget.TTRoundRectImageView
 *  com.bytedance.sdk.openadsdk.k.a
 *  com.bytedance.sdk.openadsdk.k.a.b
 *  com.bytedance.sdk.openadsdk.k.c
 *  com.bytedance.sdk.openadsdk.utils.ad
 *  com.bytedance.sdk.openadsdk.utils.j
 *  com.bytedance.sdk.openadsdk.utils.j$a
 *  java.io.File
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.lang.ref.WeakReference
 *  java.util.List
 */
package com.bytedance.sdk.openadsdk.component;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bykv.vk.openvk.component.video.api.d.c;
import com.bytedance.sdk.component.utils.e;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.component.utils.s;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.component.a.b;
import com.bytedance.sdk.openadsdk.component.f;
import com.bytedance.sdk.openadsdk.component.view.ButtonFlash;
import com.bytedance.sdk.openadsdk.component.view.PAGAppOpenBaseLayout;
import com.bytedance.sdk.openadsdk.component.view.PAGAppOpenHtmlLayout;
import com.bytedance.sdk.openadsdk.component.view.PAGAppOpenIconOnlyLayout;
import com.bytedance.sdk.openadsdk.component.view.PAGAppOpenOneLayout;
import com.bytedance.sdk.openadsdk.component.view.PAGAppOpenThreeLayout;
import com.bytedance.sdk.openadsdk.component.view.PAGAppOpenTwoLayout;
import com.bytedance.sdk.openadsdk.core.b.a;
import com.bytedance.sdk.openadsdk.core.b.b;
import com.bytedance.sdk.openadsdk.core.customview.PAGFrameLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGImageView;
import com.bytedance.sdk.openadsdk.core.customview.PAGTextView;
import com.bytedance.sdk.openadsdk.core.model.n;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.settings.o;
import com.bytedance.sdk.openadsdk.core.widget.DSPAdChoice;
import com.bytedance.sdk.openadsdk.core.widget.TTRoundRectImageView;
import com.bytedance.sdk.openadsdk.utils.ad;
import com.bytedance.sdk.openadsdk.utils.j;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.List;

public class c {
    private static String w = "Skip";
    protected final Activity a;
    protected final q b;
    protected final boolean c;
    protected final FrameLayout d;
    protected final com.bytedance.sdk.openadsdk.component.a e;
    protected final int f;
    protected int g;
    protected FrameLayout h;
    protected final com.bytedance.sdk.openadsdk.component.h.a i;
    private RelativeLayout j;
    private ImageView k;
    private TextView l;
    private ButtonFlash m;
    private ImageView n;
    private TTRoundRectImageView o;
    private PAGTextView p;
    private PAGTextView q;
    private float r;
    private float s;
    private final com.bytedance.sdk.openadsdk.component.view.a t = new com.bytedance.sdk.openadsdk.component.view.a();
    private TextView u;
    private TextView v;
    private boolean x = false;
    private boolean y;
    private com.bytedance.sdk.openadsdk.component.h.c z;

    public c(Activity activity, q q2, FrameLayout frameLayout, com.bytedance.sdk.openadsdk.component.a a2, int n2, boolean bl, com.bytedance.sdk.openadsdk.component.h.a a3) {
        this.a = activity;
        this.b = q2;
        this.d = frameLayout;
        this.g = n2;
        this.c = bl;
        this.e = a2;
        this.f = q2.aZ();
        this.i = a3;
    }

    /*
     * Exception decompiling
     */
    private void a(Bitmap var1) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl27 : RETURN : trying to set 0 previously set to 1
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

    private void b(int n2) {
        ad.a((View)this.h, (int)n2);
    }

    private void f() {
        this.t.a();
        this.m.setText((CharSequence)this.b.X());
        if (this.b.br()) {
            this.g();
            return;
        }
        if (this.c) {
            this.b(0);
            this.a(8);
            if (this.a(this.h)) {
                this.e.c();
            } else {
                this.e.d();
            }
            f.a((q)this.b, (f.d)new a(this.a), (int)25);
            return;
        }
        this.b(8);
        this.a(0);
        this.h();
        this.e.c();
    }

    private void g() {
        PAGTextView pAGTextView;
        PAGTextView pAGTextView2 = this.p;
        if (pAGTextView2 != null) {
            pAGTextView2.setText((CharSequence)this.b.V());
        }
        if ((pAGTextView = this.q) != null) {
            pAGTextView.setText((CharSequence)this.b.W());
        }
        if (this.o != null && this.b.N() != null && !TextUtils.isEmpty((CharSequence)this.b.N().a())) {
            com.bytedance.sdk.openadsdk.k.c.a().a(this.b.N().a(), this.b.N().b(), this.b.N().c(), (ImageView)this.o, this.b);
        }
        this.e.c();
    }

    private void h() {
        n n2 = (n)this.b.Q().get(0);
        String string = TextUtils.isEmpty((CharSequence)n2.g()) ? e.a((String)n2.a()) : n2.g();
        File file = com.bytedance.sdk.openadsdk.component.g.a.b(string);
        j.a((com.bytedance.sdk.openadsdk.k.a)new com.bytedance.sdk.openadsdk.k.a(n2.a(), n2.g()), (int)n2.b(), (int)n2.c(), (j.a)new j.a(){

            public void a() {
            }

            public void a(com.bytedance.sdk.openadsdk.k.a.b b2) {
                if (b2.d()) {
                    c.this.a(b2);
                    if (b2.b() != null) {
                        c.this.a(b2.a());
                    }
                }
            }

            public void b() {
            }
        }, (String)file.getParent(), (int)25);
    }

    public void a() {
        this.l.setOnClickListener(new View.OnClickListener(){

            public void onClick(View view) {
                try {
                    TTWebsiteActivity.a((Context)c.this.a, (q)c.this.b, (String)"open_ad");
                    return;
                }
                catch (Throwable throwable) {
                    l.e((String)"AppOpenAdNativeManager", (String)throwable.getMessage());
                    return;
                }
            }
        });
        this.u.setOnClickListener(new View.OnClickListener(){

            public void onClick(View view) {
                if (c.this.e != null) {
                    c.this.e.b(view);
                }
            }
        });
        this.v.setOnClickListener(new View.OnClickListener(){

            public void onClick(View view) {
                if (c.this.e != null && c.this.x) {
                    c.this.e.a(view);
                }
            }
        });
        if (this.b.av()) {
            return;
        }
        com.bytedance.sdk.openadsdk.component.a.a a2 = b.a((q)this.b, (Activity)this.a, (com.bytedance.sdk.openadsdk.component.h.a)this.i);
        a2.a(new b.a(){

            public void a(View view, int n2) {
                c.this.e.e();
            }
        });
        a2.a((a.a)this.z);
        if (this.b.k() == 1) {
            this.j.setOnClickListener((View.OnClickListener)a2);
            this.j.setOnTouchListener((View.OnTouchListener)a2);
        }
        this.m.setOnClickListener((View.OnClickListener)a2);
        this.m.setOnTouchListener((View.OnTouchListener)a2);
    }

    public void a(float f2, float f3) {
        this.s = f2;
        this.r = f3;
    }

    void a(int n2) {
        ad.a((View)this.k, (int)n2);
    }

    public void a(int n2, int n3, boolean bl) {
        if (this.v != null) {
            String string = String.valueOf((int)n2);
            if (bl) {
                this.x = bl;
                if (this.y) {
                    string = w;
                } else {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append((Object)string);
                    stringBuilder.append(" | ");
                    stringBuilder.append(w);
                    string = stringBuilder.toString();
                }
            }
            this.v.setText((CharSequence)string);
        }
    }

    public void a(ViewGroup viewGroup) {
        try {
            w = s.a((Context)com.bytedance.sdk.openadsdk.core.o.a(), (String)"tt_txt_skip");
        }
        catch (Throwable throwable) {
            l.e((String)"AppOpenAdNativeManager", (String)throwable.getMessage());
        }
        PAGAppOpenBaseLayout pAGAppOpenBaseLayout = new PAGAppOpenTwoLayout((Context)this.a);
        int n2 = this.b.l();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("attachExpressView: splashLayoutId=");
        stringBuilder.append(n2);
        l.b((String)"AppOpenAdNativeManager", (String)stringBuilder.toString());
        if (this.b.br()) {
            pAGAppOpenBaseLayout = new PAGAppOpenIconOnlyLayout((Context)this.a);
        } else if (n2 == 1) {
            pAGAppOpenBaseLayout = new PAGAppOpenOneLayout((Context)this.a);
        } else if (n2 == 3) {
            pAGAppOpenBaseLayout = new PAGAppOpenThreeLayout((Context)this.a);
        } else if (n2 == 4) {
            pAGAppOpenBaseLayout = new PAGAppOpenHtmlLayout((Context)this.a, this.b);
        }
        if (this.b.l() == 3 && this.g != 2) {
            this.g = 2;
            this.e.f();
        }
        this.j = pAGAppOpenBaseLayout;
        viewGroup.addView((View)pAGAppOpenBaseLayout);
        this.n = pAGAppOpenBaseLayout.getBackImage();
        this.h = pAGAppOpenBaseLayout.getVideoContainer();
        this.k = pAGAppOpenBaseLayout.getImageView();
        this.m = pAGAppOpenBaseLayout.getClickButton();
        this.l = pAGAppOpenBaseLayout.getAdLogo();
        if (this.b.br()) {
            this.o = pAGAppOpenBaseLayout.getIconOnlyView();
            this.p = pAGAppOpenBaseLayout.getTitle();
            this.q = pAGAppOpenBaseLayout.getContent();
        }
        if (pAGAppOpenBaseLayout.getDspAdChoice() != null) {
            pAGAppOpenBaseLayout.getDspAdChoice().a(14, this.b);
        }
        if (!this.b.av()) {
            com.bytedance.sdk.openadsdk.component.view.a a2 = this.t;
            q q2 = this.b;
            float f2 = this.s;
            float f3 = this.r;
            boolean bl = this.c;
            a2.a(pAGAppOpenBaseLayout, q2, f2, f3, bl);
        }
        this.u = pAGAppOpenBaseLayout.getTopDisLike();
        this.v = pAGAppOpenBaseLayout.getTopSkip();
        if (pAGAppOpenBaseLayout instanceof PAGAppOpenHtmlLayout) {
            ((PAGAppOpenHtmlLayout)pAGAppOpenBaseLayout).setRenderListener(new PAGAppOpenHtmlLayout.a(){

                @Override
                public void a() {
                }

                @Override
                public void a(View view, int n2) {
                    c.this.e.e();
                }

                @Override
                public void b() {
                }
            });
        }
    }

    void a(com.bytedance.sdk.openadsdk.k.a.b b2) {
        if (b2.b() != null) {
            this.k.setImageBitmap(b2.b());
            return;
        }
        if (this.b.Q() != null && this.b.Q().get(0) != null) {
            int n2 = ((n)this.b.Q().get(0)).b();
            Drawable drawable = j.a((byte[])b2.c(), (int)n2);
            this.k.setScaleType(ImageView.ScaleType.FIT_CENTER);
            this.k.setImageDrawable(drawable);
        }
    }

    protected boolean a(FrameLayout frameLayout) {
        com.bytedance.sdk.openadsdk.component.h.c c2;
        this.z = c2 = new com.bytedance.sdk.openadsdk.component.h.c((Context)this.a);
        c2.a(frameLayout, this.b);
        this.z.a((c.a)this.e);
        try {
            boolean bl = this.z.a();
            return bl;
        }
        catch (Throwable throwable) {
            Object[] arrobject = new Object[2];
            arrobject[0] = "open_ad";
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("ttAppOpenAd playVideo error: ");
            stringBuilder.append(throwable.getMessage());
            arrobject[1] = stringBuilder.toString();
            l.d((String)"AppOpenAdNativeManager", (Object[])arrobject);
            return false;
        }
    }

    public void b() {
        this.y = o.ai().v(String.valueOf((int)this.f));
        if (!this.b.av()) {
            this.f();
            return;
        }
        this.e.c();
    }

    public void c() {
        com.bytedance.sdk.openadsdk.component.h.c c2;
        ButtonFlash buttonFlash = this.m;
        if (buttonFlash != null) {
            buttonFlash.a();
        }
        if ((c2 = this.z) != null) {
            c2.f();
        }
    }

    public int d() {
        return -1;
    }

    public com.bytedance.sdk.openadsdk.component.h.c e() {
        return this.z;
    }

    public class a
    implements f.d {
        WeakReference<Activity> a;

        a(Activity activity) {
            this.a = new WeakReference((Object)activity);
        }

        public void a() {
        }

        public void a(Bitmap bitmap) {
            if (this.a.get() != null && !((Activity)this.a.get()).isFinishing()) {
                c.this.a(bitmap);
            }
        }
    }

}

