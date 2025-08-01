/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.Context
 *  android.text.TextUtils
 *  android.view.View
 *  android.view.View$OnClickListener
 *  android.view.View$OnTouchListener
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.view.ViewParent
 *  android.view.Window
 *  android.widget.FrameLayout
 *  android.widget.FrameLayout$LayoutParams
 *  android.widget.ImageView
 *  android.widget.TextView
 *  com.bytedance.sdk.component.d.i
 *  com.bytedance.sdk.component.d.j
 *  com.bytedance.sdk.component.d.o
 *  com.bytedance.sdk.component.d.u
 *  com.bytedance.sdk.openadsdk.core.b.a
 *  com.bytedance.sdk.openadsdk.core.b.e
 *  com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView
 *  com.bytedance.sdk.openadsdk.core.widget.TTRoundRectImageView
 *  com.bytedance.sdk.openadsdk.layout.TTInteractionStyle001001Layout
 *  com.bytedance.sdk.openadsdk.layout.TTInteractionStyle003002HLayout
 *  com.bytedance.sdk.openadsdk.layout.TTInteractionStyle003002Layout
 *  com.bytedance.sdk.openadsdk.layout.TTInteractionStyle009016VLayout
 *  com.bytedance.sdk.openadsdk.layout.TTInteractionStyle016009VLayout
 *  com.bytedance.sdk.openadsdk.utils.i
 *  com.com.bytedance.overseas.sdk.a.b
 *  com.com.bytedance.overseas.sdk.a.c
 *  java.lang.CharSequence
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 *  java.util.List
 */
package com.bytedance.sdk.openadsdk.component.reward.view;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.bytedance.sdk.component.d.i;
import com.bytedance.sdk.component.d.j;
import com.bytedance.sdk.component.d.o;
import com.bytedance.sdk.component.d.u;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.core.b.a;
import com.bytedance.sdk.openadsdk.core.b.e;
import com.bytedance.sdk.openadsdk.core.model.m;
import com.bytedance.sdk.openadsdk.core.model.n;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.nativeexpress.BackupView;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView;
import com.bytedance.sdk.openadsdk.core.widget.TTRoundRectImageView;
import com.bytedance.sdk.openadsdk.f.c;
import com.bytedance.sdk.openadsdk.f.d;
import com.bytedance.sdk.openadsdk.layout.TTInteractionStyle001001Layout;
import com.bytedance.sdk.openadsdk.layout.TTInteractionStyle002003HLayout;
import com.bytedance.sdk.openadsdk.layout.TTInteractionStyle002003Layout;
import com.bytedance.sdk.openadsdk.layout.TTInteractionStyle003002HLayout;
import com.bytedance.sdk.openadsdk.layout.TTInteractionStyle003002Layout;
import com.bytedance.sdk.openadsdk.layout.TTInteractionStyle009016HLayout;
import com.bytedance.sdk.openadsdk.layout.TTInteractionStyle009016VLayout;
import com.bytedance.sdk.openadsdk.layout.TTInteractionStyle016009HLayout;
import com.bytedance.sdk.openadsdk.layout.TTInteractionStyle016009VLayout;
import com.bytedance.sdk.openadsdk.utils.ac;
import com.bytedance.sdk.openadsdk.utils.ad;
import com.com.bytedance.overseas.sdk.a.b;
import java.util.List;

public class FullInteractionStyleView
extends BackupView {
    private float a;
    private boolean m;
    private int n;
    private int o;
    private int p = 1;
    private View q;
    private View r;
    private FrameLayout s;
    private e t;

    public FullInteractionStyleView(Context context, String string) {
        super(context, string);
        this.b = context;
    }

    private com.com.bytedance.overseas.sdk.a.c a(q q2, Context context) {
        if (q2 == null) {
            return null;
        }
        int n2 = q2.M();
        b b2 = null;
        if (n2 == 4) {
            b2 = new b(context, q2, this.f);
        }
        return b2;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Lifted jumps to return sites
     */
    private void a(float var1_1) {
        block6 : {
            block5 : {
                var2_2 = this.getHeightDp();
                var3_3 = this.getWidthDp();
                if (this.p == 2) {
                    var4_4 = Math.max((float)var2_2, (float)var3_3);
                    var5_5 = Math.min((float)var2_2, (float)var3_3);
                } else {
                    var4_4 = Math.min((float)var2_2, (float)var3_3);
                    var5_5 = Math.max((float)var2_2, (float)var3_3);
                }
                if (this.p != 2 && ad.c((Activity)this.b)) {
                    var5_5 -= (float)ad.c(this.b, ad.a());
                }
                var6_6 = this.p;
                var7_7 = 20;
                var8_8 = 0;
                if (var6_6 == 2) break block5;
                if (var1_1 == 0.0f || var1_1 == 100.0f) ** GOTO lbl-1000
                var16_9 = var7_7;
                var7_7 = var9_10 = (int)Math.max((float)((var5_5 - (var4_4 - var16_9 - var16_9) / var1_1) / 2.0f), (float)0.0f);
                var10_11 = 20;
                var8_8 = 20;
                break block6;
            }
            if (var1_1 != 0.0f && var1_1 != 100.0f) {
                var15_12 = var7_7;
                var8_8 = var10_11 = (int)Math.max((float)((var4_4 - var1_1 * (var5_5 - var15_12 - var15_12)) / 2.0f), (float)0.0f);
                var9_10 = 20;
            } else lbl-1000: // 2 sources:
            {
                var9_10 = 0;
                var10_11 = 0;
                var7_7 = 0;
            }
        }
        var11_13 = ad.b(this.b, (float)var7_7);
        var12_14 = ad.b(this.b, (float)var9_10);
        var13_15 = ad.b(this.b, (float)var8_8);
        var14_16 = ad.b(this.b, (float)var10_11);
        ((Activity)this.b).getWindow().getDecorView().setPadding(var13_15, var11_13, var14_16, var12_14);
    }

    private void a(FrameLayout frameLayout, ImageView imageView) {
        if (this.c == null) {
            return;
        }
        boolean bl = q.c(this.c);
        if (this.c.K() != null && bl) {
            ad.a((View)imageView, 8);
            ad.a((View)frameLayout, 0);
            return;
        }
        this.a(imageView);
        ad.a((View)imageView, 0);
        ad.a((View)frameLayout, 8);
    }

    private void a(ImageView imageView) {
        n n2;
        if (this.c == null) {
            return;
        }
        List<n> list = this.c.Q();
        if (list != null && list.size() > 0 && (n2 = (n)list.get(0)) != null) {
            d.a(n2).a(u.b).a(c.a(this.c, n2.a(), imageView));
        }
    }

    private void b() {
        this.g = ad.b(this.b, (float)this.n);
        this.h = ad.b(this.b, (float)this.o);
        int n2 = (int)(1000.0f * this.a);
        if (this.p == 1) {
            if (n2 != 666) {
                if (n2 != 1000) {
                    if (n2 != 1500) {
                        if (n2 != 1777) {
                            this.a(0.562f);
                            this.l();
                            return;
                        }
                        this.m();
                        return;
                    }
                    this.k();
                    return;
                }
                this.c();
                return;
            }
            this.e();
            return;
        }
        if (n2 != 562) {
            if (n2 != 666) {
                if (n2 != 1000) {
                    if (n2 != 1500) {
                        this.a(1.777f);
                        this.j();
                        return;
                    }
                    this.h();
                    return;
                }
                this.c();
                return;
            }
            this.g();
            return;
        }
        this.i();
    }

    private void b(View view) {
        if (view.getParent() == null) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            view.setLayoutParams((ViewGroup.LayoutParams)layoutParams);
            layoutParams.gravity = 17;
            this.addView(view);
        }
    }

    private void c() {
        TTInteractionStyle001001Layout tTInteractionStyle001001Layout = new TTInteractionStyle001001Layout(this.b);
        this.q = tTInteractionStyle001001Layout;
        this.b((View)tTInteractionStyle001001Layout);
        this.d();
        this.f();
    }

    private void c(View view) {
        if (view == null) {
            return;
        }
        e e2 = this.t;
        if (e2 == null) {
            e2 = new a(this.b, this.c, this.f, ac.a(this.f));
            e2.a(this.a(this.c, this.b));
        }
        view.setOnTouchListener((View.OnTouchListener)e2);
        view.setOnClickListener((View.OnClickListener)e2);
    }

    private void d() {
        this.s = (FrameLayout)this.q.findViewById(com.bytedance.sdk.openadsdk.utils.i.aA);
        ImageView imageView = (ImageView)this.q.findViewById(com.bytedance.sdk.openadsdk.utils.i.az);
        TTRoundRectImageView tTRoundRectImageView = (TTRoundRectImageView)this.q.findViewById(com.bytedance.sdk.openadsdk.utils.i.as);
        TextView textView = (TextView)this.q.findViewById(com.bytedance.sdk.openadsdk.utils.i.ax);
        TextView textView2 = (TextView)this.q.findViewById(com.bytedance.sdk.openadsdk.utils.i.at);
        ImageView imageView2 = (ImageView)this.q.findViewById(520093739);
        if (!TextUtils.isEmpty((CharSequence)this.c.X())) {
            textView2.setText((CharSequence)this.c.X());
        }
        this.a(this.s, imageView);
        if (this.c.N() != null && !TextUtils.isEmpty((CharSequence)this.c.N().a())) {
            com.bytedance.sdk.openadsdk.k.c.a().a(this.c.N().a(), this.c.N().b(), this.c.N().c(), (ImageView)tTRoundRectImageView, this.c);
        }
        textView.setText((CharSequence)this.getTitle());
        this.c((View)this.s);
        this.c((View)imageView);
        this.c((View)tTRoundRectImageView);
        this.c((View)textView);
        this.c((View)textView2);
        imageView2.setOnClickListener(new View.OnClickListener(){

            public void onClick(View view) {
                try {
                    TTWebsiteActivity.a(FullInteractionStyleView.this.b, FullInteractionStyleView.this.c, FullInteractionStyleView.this.f);
                    return;
                }
                catch (Throwable throwable) {
                    l.e("FullInteractionStyleView", throwable.getMessage());
                    return;
                }
            }
        });
    }

    private void e() {
        TTInteractionStyle002003Layout tTInteractionStyle002003Layout = new TTInteractionStyle002003Layout(this.b);
        this.q = tTInteractionStyle002003Layout;
        this.b((View)tTInteractionStyle002003Layout);
        this.d();
        this.f();
    }

    private void f() {
        TextView textView = (TextView)this.q.findViewById(com.bytedance.sdk.openadsdk.utils.i.ay);
        if (textView != null) {
            textView.setText((CharSequence)this.getDescription());
            this.c((View)textView);
        }
    }

    private void g() {
        TTInteractionStyle002003HLayout tTInteractionStyle002003HLayout = new TTInteractionStyle002003HLayout(this.b);
        this.q = tTInteractionStyle002003HLayout;
        this.b((View)tTInteractionStyle002003HLayout);
        this.d();
        this.f();
    }

    private float getHeightDp() {
        int n2 = ad.i(this.b);
        return ad.c(this.b, n2);
    }

    private float getWidthDp() {
        int n2 = ad.j(this.b);
        return ad.c(this.b, n2);
    }

    private void h() {
        TTInteractionStyle003002HLayout tTInteractionStyle003002HLayout = new TTInteractionStyle003002HLayout(this.b);
        this.q = tTInteractionStyle003002HLayout;
        this.b((View)tTInteractionStyle003002HLayout);
        this.d();
    }

    private void i() {
        TTInteractionStyle009016HLayout tTInteractionStyle009016HLayout = new TTInteractionStyle009016HLayout(this.b);
        this.q = tTInteractionStyle009016HLayout;
        this.b((View)tTInteractionStyle009016HLayout);
        this.d();
        this.f();
    }

    private void j() {
        TTInteractionStyle016009HLayout tTInteractionStyle016009HLayout = new TTInteractionStyle016009HLayout(this.b);
        this.q = tTInteractionStyle016009HLayout;
        this.b((View)tTInteractionStyle016009HLayout);
        this.d();
    }

    private void k() {
        TTInteractionStyle003002Layout tTInteractionStyle003002Layout = new TTInteractionStyle003002Layout(this.b);
        this.q = tTInteractionStyle003002Layout;
        this.b((View)tTInteractionStyle003002Layout);
        this.s = (FrameLayout)this.q.findViewById(com.bytedance.sdk.openadsdk.utils.i.aA);
        ImageView imageView = (ImageView)this.q.findViewById(com.bytedance.sdk.openadsdk.utils.i.aB);
        TextView textView = (TextView)this.q.findViewById(com.bytedance.sdk.openadsdk.utils.i.aC);
        ImageView imageView2 = (ImageView)this.q.findViewById(520093739);
        this.a(this.s, imageView);
        textView.setText((CharSequence)this.getDescription());
        this.c((View)this.s);
        this.c((View)imageView);
        this.c((View)textView);
        imageView2.setOnClickListener(new View.OnClickListener(){

            public void onClick(View view) {
                try {
                    TTWebsiteActivity.a(FullInteractionStyleView.this.b, FullInteractionStyleView.this.c, FullInteractionStyleView.this.f);
                    return;
                }
                catch (Throwable throwable) {
                    l.e("FullInteractionStyleView", throwable.getMessage());
                    return;
                }
            }
        });
    }

    private void l() {
        TTInteractionStyle009016VLayout tTInteractionStyle009016VLayout = new TTInteractionStyle009016VLayout(this.b);
        this.q = tTInteractionStyle009016VLayout;
        this.b((View)tTInteractionStyle009016VLayout);
        this.d();
    }

    private void m() {
        TTInteractionStyle016009VLayout tTInteractionStyle016009VLayout = new TTInteractionStyle016009VLayout(this.b);
        this.q = tTInteractionStyle016009VLayout;
        this.b((View)tTInteractionStyle016009VLayout);
        this.d();
        this.f();
    }

    @Override
    protected void a(View view, int n2, m m2) {
    }

    public void a(q q2, float f2, int n2, int n3, int n4) {
        this.a = f2;
        this.p = n2;
        this.c = q2;
        this.f = "fullscreen_interstitial_ad";
        this.n = n3;
        this.o = n4;
        this.a(this.i);
        this.b();
    }

    public View getInteractionStyleRootView() {
        return this;
    }

    public FrameLayout getVideoContainer() {
        return this.s;
    }

    @Override
    protected void onMeasure(int n2, int n3) {
        if (!true) {
            this.setMeasuredDimension(0, 0);
            return;
        }
        super.onMeasure(n2, n3);
    }

    public void setDownloadListener(e e2) {
        this.t = e2;
    }

    public void setIsMute(boolean bl) {
        this.m = bl;
        View view = this.r;
        if (view == null) {
            return;
        }
        if (view instanceof NativeVideoTsView) {
            ((NativeVideoTsView)view).setIsQuiet(bl);
        }
    }

}

