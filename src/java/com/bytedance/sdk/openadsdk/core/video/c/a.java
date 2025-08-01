/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.view.SurfaceView
 *  android.view.TextureView
 *  android.view.View
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.widget.RelativeLayout
 *  android.widget.RelativeLayout$LayoutParams
 *  com.bykv.vk.openvk.component.video.a.e.a
 *  com.bykv.vk.openvk.component.video.api.d.a
 *  com.bykv.vk.openvk.component.video.api.d.b
 *  com.bykv.vk.openvk.component.video.api.d.c
 *  com.bykv.vk.openvk.component.video.api.d.c$a
 *  com.bykv.vk.openvk.component.video.api.renderview.b
 *  com.bytedance.sdk.component.adexpress.c.b
 *  com.bytedance.sdk.openadsdk.core.g.d
 *  com.bytedance.sdk.openadsdk.core.g.f
 *  com.bytedance.sdk.openadsdk.core.g.j
 *  com.bytedance.sdk.openadsdk.core.o
 *  com.bytedance.sdk.openadsdk.n.a.e
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.lang.Throwable
 *  java.util.Set
 *  java.util.concurrent.atomic.AtomicBoolean
 */
package com.bytedance.sdk.openadsdk.core.video.c;

import android.content.Context;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.bykv.vk.openvk.component.video.api.d.c;
import com.bytedance.sdk.component.adexpress.c.b;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.component.utils.x;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.b.g;
import com.bytedance.sdk.openadsdk.core.g.f;
import com.bytedance.sdk.openadsdk.core.g.j;
import com.bytedance.sdk.openadsdk.core.h;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.core.video.c.d;
import com.bytedance.sdk.openadsdk.layout.TTVideoPlayLayoutForLiveLayout;
import com.bytedance.sdk.openadsdk.n.a.e;
import com.bytedance.sdk.openadsdk.utils.ad;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

public class a
extends com.bytedance.sdk.openadsdk.core.video.a.a {
    protected long D = 0L;
    protected boolean E = false;
    f F;
    final d.b G = new d.b(){
        private boolean b = true;

        @Override
        public void a(int n2, int n3) {
            a a2 = a.this;
            a2.b(a2.H);
            a.an((a)a.this).d = a.this.e.t();
            a.this.C();
            a.this.s.set(false);
            a a3 = a.this;
            a3.a(a3.H);
        }

        @Override
        public void a(com.bykv.vk.openvk.component.video.api.a a2) {
            l.c(a.this.a, "onCompletion: ");
            a.this.b.post(new Runnable(){

                public void run() {
                    a.this.L();
                }
            });
            com.bytedance.sdk.openadsdk.core.g.a a3 = a.this.g.au();
            if (a3 != null && a3.a() != null) {
                long l2 = a.this.e();
                a3.a().d(l2);
                a3.a().e(l2);
            }
            e.a((q)a.this.g, (int)5);
            if (a.this.F != null) {
                a.this.F.a(9);
            }
        }

        @Override
        public void a(com.bykv.vk.openvk.component.video.api.a a2, int n2) {
            String string = a.this.a;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("IVideoPlayerCallback onBufferEnd: ");
            stringBuilder.append(n2);
            l.c(string, stringBuilder.toString());
            a.this.w = false;
            a.this.b.removeCallbacks(a.this.M);
            a.this.b.post(new Runnable(){

                public void run() {
                    if (a.this.f != null) {
                        a.this.f.b();
                    }
                }
            });
            e.a((q)a.this.g, (int)0);
            if (a.this.F != null) {
                a.this.F.a(5);
            }
        }

        @Override
        public void a(com.bykv.vk.openvk.component.video.api.a a2, int n2, int n3) {
            String string = a.this.a;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("IVideoPlayerCallback onVideoSizeChanged: ");
            stringBuilder.append(n2);
            stringBuilder.append("x");
            stringBuilder.append(n3);
            l.c(string, stringBuilder.toString());
            a.this.b.post(new Runnable(){

                public void run() {
                    if (a.this.M()) {
                        if (!com.bytedance.sdk.openadsdk.core.model.o.b(a.this.g) && a.O((a)a.this).e != 4) {
                            if (a.this.g.A() == 3) {
                                a.this.g(true);
                                return;
                            }
                            if (a.this.g.A() == 0) {
                                a.this.Q();
                                return;
                            }
                            a.this.P();
                            return;
                        }
                        a.this.g(true);
                        return;
                    }
                    a.this.N();
                }
            });
        }

        @Override
        public void a(com.bykv.vk.openvk.component.video.api.a a2, int n2, int n3, int n4) {
            String string = a.this.a;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("IVideoPlayerCallback onBufferStart: ");
            stringBuilder.append(n2);
            stringBuilder.append(", ");
            stringBuilder.append(n3);
            stringBuilder.append(", ");
            stringBuilder.append(n4);
            l.c(string, stringBuilder.toString());
            a.this.w = true;
            a.this.K();
            a.this.b.post(new Runnable(){

                public void run() {
                    if (a.this.f != null) {
                        a.this.f.q();
                    }
                }
            });
            e.a((q)a.this.g, (int)3);
            if (a.this.F != null) {
                a.this.F.a(4);
            }
        }

        @Override
        public void a(com.bykv.vk.openvk.component.video.api.a a2, long l2) {
            l.c(a.this.a, "onRenderStart: ");
            a.this.w = false;
            a.this.b.removeCallbacks(a.this.M);
            a.this.b.post(new Runnable(){

                public void run() {
                    if (a.this.f != null) {
                        a.this.f.b();
                    }
                }
            });
            if (!a.this.s.get()) {
                a.this.D = l2;
                a a3 = a.this;
                a3.a(a3.H);
                a.this.E();
            }
            if (a.this.F != null) {
                a.this.F.c();
            }
            e.a((q)a.this.g, (int)0);
        }

        @Override
        public void a(com.bykv.vk.openvk.component.video.api.a a2, long l2, long l3) {
            if (Math.abs((long)(l2 - a.this.h)) < 50L) {
                return;
            }
            a a3 = a.this;
            a3.a(a3.H);
            a.this.a(l2, l3);
            com.bytedance.sdk.openadsdk.core.g.a a4 = a.this.g.au();
            if (a4 != null && a4.a() != null) {
                a4.a().a(l2, l3, a.this.F);
            }
            if (this.b && l3 - l2 < 500L) {
                this.b = false;
                this.a(a2);
            }
        }

        @Override
        public void a(com.bykv.vk.openvk.component.video.api.a a2, com.bykv.vk.openvk.component.video.api.c.a a3) {
            String string = a.this.a;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("onError: ");
            stringBuilder.append(a3.a());
            stringBuilder.append(",");
            stringBuilder.append(a3.b());
            stringBuilder.append(",");
            stringBuilder.append(a3.c());
            l.e(string, stringBuilder.toString());
            a.this.b.removeCallbacks(a.this.M);
            a.this.b.post(new Runnable(){

                public void run() {
                    if (a.this.f != null) {
                        a.this.f.b();
                    }
                    if (a.this.z != null) {
                        a.this.z.b(a.this.J, com.bykv.vk.openvk.component.video.a.e.a.a((long)a.this.h, (long)a.this.B));
                    }
                }
            });
            a.this.a(a3);
            e.a((q)a.this.g, (int)6);
            if (a.this.F != null) {
                a.this.F.a(14);
            }
        }

        @Override
        public void a(com.bykv.vk.openvk.component.video.api.a a2, boolean bl) {
            String string = a.this.a;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("onSeekCompletion: ");
            stringBuilder.append(bl);
            l.c(string, stringBuilder.toString());
            a.this.b.removeCallbacks(a.this.M);
            a.this.b.post(new Runnable(){

                public void run() {
                    if (a.this.f != null) {
                        a.this.f.b();
                    }
                }
            });
        }

        @Override
        public void b(com.bykv.vk.openvk.component.video.api.a a2) {
            l.c(a.this.a, "onPrepared: ");
            a.this.b.removeCallbacks(a.this.M);
            a.this.b.post(new Runnable(){

                public void run() {
                    if (a.this.f != null) {
                        a.this.f.b();
                    }
                }
            });
            if (a.this.F != null) {
                a.this.F.a(a.this.h(), a.this.n());
            }
        }

        @Override
        public void b(com.bykv.vk.openvk.component.video.api.a a2, int n2) {
        }

        @Override
        public void c(com.bykv.vk.openvk.component.video.api.a a2) {
            l.c(a.this.a, "IVideoPlayerCallback onRelease: ");
        }

        @Override
        public void d(com.bykv.vk.openvk.component.video.api.a a2) {
            com.bytedance.sdk.openadsdk.core.g.a a3 = a.this.g.au();
            if (a3 != null && a3.a() != null) {
                a3.a().b(a.this.h);
            }
            e.a((q)a.this.g, (int)3);
            if (a.this.F != null) {
                a.this.F.a(0);
            }
        }

        @Override
        public void e(com.bykv.vk.openvk.component.video.api.a a2) {
            e.a((q)a.this.g, (int)0);
            if (a.this.F != null) {
                a.this.F.a(1);
            }
        }

    };
    private final g H;
    private long I = 0L;
    private long J = 0L;
    private boolean K = false;
    private final int L;
    private final Runnable M = new Runnable(){

        public void run() {
            if (a.this.z != null) {
                a.this.r();
                a.this.z.a();
            }
        }
    };

    public a(Context context, ViewGroup viewGroup, q q2, g g2) {
        com.bytedance.sdk.openadsdk.core.video.nativevideo.e e2;
        super(context, q2, viewGroup);
        this.H = g2;
        this.L = q2.aZ();
        if (q2.at() && q2.au() != null && this.x != null) {
            if (this.F == null) {
                this.F = f.a();
            }
            this.F.a((View)this.x, q2.au().n());
        }
        this.f = e2 = new com.bytedance.sdk.openadsdk.core.video.nativevideo.e(context.getApplicationContext(), (ViewGroup)new TTVideoPlayLayoutForLiveLayout(context), true, 17, this.g, this);
        this.f.a((com.bykv.vk.openvk.component.video.api.d.a)this);
    }

    private void J() {
        this.e.c(this.D());
        this.e.a((com.bykv.vk.openvk.component.video.api.c.c)this.v);
        this.I = System.currentTimeMillis();
        this.f.c(8);
        this.f.c(0);
        this.a(new Runnable(){

            public void run() {
                if (a.this.e == null) {
                    return;
                }
                a.this.I = System.currentTimeMillis();
                a.this.f.d(0);
                a.this.e.a(true, a.this.h, a.this.o);
            }
        });
    }

    private void K() {
        int n2 = this.v.e;
        int n3 = n2 != 2 && n2 != 1 ? (n2 == 4 ? o.d().i(String.valueOf((int)this.L)) : 5000) : 1000 * o.d().O();
        this.b.removeCallbacks(this.M);
        this.b.postDelayed(this.M, (long)n3);
    }

    private void L() {
        if (this.f == null) {
            return;
        }
        this.b.removeCallbacks(this.M);
        this.f.b();
        this.J = System.currentTimeMillis() - this.I;
        if (!this.K) {
            long l2;
            this.K = true;
            this.a(this.B, this.B);
            this.h = l2 = this.B;
            this.i = l2;
            this.b(this.H);
        }
        if (this.z != null) {
            this.z.a(this.J, com.bykv.vk.openvk.component.video.a.e.a.a((long)this.h, (long)this.B));
        }
        this.m = true;
    }

    private boolean M() {
        return this.g.al() == 100.0f;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private void N() {
        if (this.H() == null || this.e == null) return;
        if (this.x == null) {
            return;
        }
        int n2 = this.x.getWidth();
        int n3 = this.x.getHeight();
        float f2 = this.e.d();
        float f3 = this.e.e();
        float f4 = n2;
        float f5 = f2 / (f4 * 1.0f);
        float f6 = n3;
        try {
            if (f5 <= f3 / (1.0f * f6)) {
                f4 = f2 * (f6 / f3);
            } else {
                f6 = f3 * (f4 / f2);
            }
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams((int)f4, (int)f6);
            layoutParams.addRule(13);
            if (this.H() instanceof TextureView) {
                ((TextureView)this.H()).setLayoutParams((ViewGroup.LayoutParams)layoutParams);
                return;
            }
            if (!(this.H() instanceof SurfaceView)) return;
            ((SurfaceView)this.H()).setLayoutParams((ViewGroup.LayoutParams)layoutParams);
            return;
        }
        catch (Throwable throwable) {
            l.c(this.a, "changeVideoSizeSupportInteraction error", throwable);
        }
    }

    static /* synthetic */ com.bytedance.sdk.openadsdk.core.video.a.b O(a a2) {
        return a2.v;
    }

    private boolean O() {
        com.bykv.vk.openvk.component.video.api.renderview.b b2 = this.H();
        int n2 = 1;
        if (b2 != null && this.e != null && this.g.I() == null) {
            if (this.g.B() == n2) {
                return n2;
            }
            n2 = 0;
        }
        return n2;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    private void P() {
        block17 : {
            block16 : {
                block15 : {
                    try {
                        var2_1 = this.a;
                        var3_2 = new StringBuilder();
                        var3_2.append("changeVideoSize start.......slot=");
                        var3_2.append((Object)this.g.D());
                        l.c(var2_1, var3_2.toString());
                        if (this.O()) {
                            return;
                        }
                        l.c(this.a, "changeVideoSize start check condition complete ... go ..");
                        var6_3 = ad.b(o.a());
                        var7_4 = this.g.ak() == 1;
                        var8_5 = var6_3[0];
                        var9_6 = var6_3[1];
                        var10_7 = this.e.d();
                        var11_8 = this.e.e();
                        if (!var7_4) break block15;
                    }
                    catch (Throwable var1_30) {
                        l.c(this.a, "changeSize error", var1_30);
                        return;
                    }
                    if (var10_7 > var11_8) {
                        l.b(this.a, "Separate adaptation for landscape to portrait .....");
                        this.a(var8_5, var9_6, var10_7, var11_8, true);
                        return;
                    }
                    ** GOTO lbl32
                }
                if (!(var10_7 < var11_8)) ** GOTO lbl32
                l.b(this.a, "Separate adaptation for portrait to landscape.....");
                this.a(var8_5, var9_6, var10_7, var11_8, false);
                return;
lbl32: // 2 sources:
                var12_9 = var10_7 / var11_8;
                var13_10 = var8_5 / var9_6;
                var14_11 = this.a;
                var15_12 = new StringBuilder();
                var15_12.append("screenHeight=");
                var15_12.append(var9_6);
                var15_12.append(",screenWidth=");
                var15_12.append(var8_5);
                l.b(var14_11, var15_12.toString());
                var20_13 = this.a;
                var21_14 = new StringBuilder();
                var21_14.append("videoHeight=");
                var21_14.append(var11_8);
                var21_14.append(",videoWidth=");
                var21_14.append(var10_7);
                l.b(var20_13, var21_14.toString());
                var26_15 = this.a;
                var27_16 = new StringBuilder();
                var27_16.append("video w/h,videoScale=");
                var27_16.append(var12_9);
                var27_16.append(",screen  w/h .screenScale=");
                var27_16.append(var13_10);
                var27_16.append(",VERTICAL_SCALE(9:16)=");
                var27_16.append(0.5625f);
                var27_16.append(",HORIZONTAL_SCALE(16:9) =");
                var27_16.append(1.7777778f);
                l.b(var26_15, var27_16.toString());
                if (!var7_4) break block16;
                var55_17 = var13_10 FCMPG 0.5625f;
                var37_18 = false;
                if (var55_17 >= 0) ** GOTO lbl81
                var56_19 = var12_9 FCMPL 0.5625f;
                var37_18 = false;
                if (var56_19 != false) ** GOTO lbl81
                var10_7 = 9.0f * var9_6 / 16.0f;
                var11_8 = var9_6;
                ** GOTO lbl80
            }
            var36_20 = var13_10 FCMPL 1.7777778f;
            var37_18 = false;
            if (var36_20 <= 0) ** GOTO lbl81
            var54_21 = var12_9 FCMPL 1.7777778f;
            var37_18 = false;
            if (var54_21 != false) ** GOTO lbl81
            var11_8 = 9.0f * var8_5 / 16.0f;
            var10_7 = var8_5;
lbl80: // 2 sources:
            var37_18 = true;
lbl81: // 5 sources:
            var38_22 = this.a;
            var39_23 = new StringBuilder();
            var39_23.append("Width and height after adaptation\uff1avideoHeight=");
            var39_23.append(var11_8);
            var39_23.append(",videoWidth=");
            var39_23.append(var10_7);
            l.c(var38_22, var39_23.toString());
            if (!var37_18) {
                var44_24 = this.a;
                var45_25 = new StringBuilder();
                var45_25.append(" Screen w/h == Video w/h and in other cases\uff0cuse screen width and height\uff0cvideoHeight=");
                var45_25.append(var9_6);
                var45_25.append("\uff0cvideoWidth=");
                var45_25.append(var8_5);
                l.c(var44_24, var45_25.toString());
                break block17;
            }
            var8_5 = var10_7;
            var9_6 = var11_8;
        }
        var50_26 = (int)var8_5;
        var51_27 = (int)var9_6;
        var52_28 = new RelativeLayout.LayoutParams(var50_26, var51_27);
        var52_28.addRule(13);
        if (this.H() != null) {
            if (this.H() instanceof TextureView) {
                ((TextureView)this.H()).setLayoutParams((ViewGroup.LayoutParams)var52_28);
            } else if (this.H() instanceof SurfaceView) {
                ((SurfaceView)this.H()).setLayoutParams((ViewGroup.LayoutParams)var52_28);
            }
            var53_29 = this.x.getLayoutParams();
            if (var53_29 != null) {
                var53_29.height = var51_27;
                var53_29.width = var50_26;
                this.x.setLayoutParams(var53_29);
            }
        }
        l.b(this.a, "changeVideoSize .... complete ... end !!!");
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void Q() {
        boolean bl;
        try {
            if (this.H() == null) {
                return;
            }
            if (this.e == null) {
                return;
            }
            bl = this.g.ak() == 1;
        }
        catch (Throwable throwable) {
            l.a(this.a, "changeSize error", throwable);
            return;
        }
        int[] arrn = ad.b(o.a());
        this.a(arrn[0], arrn[1], this.e.d(), this.e.e(), bl);
        l.b(this.a, "changeSize=end");
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    private void a(float var1_1, float var2_2, float var3_3, float var4_4, boolean var5_5) {
        block12 : {
            try {
                var7_6 = this.a;
                var8_7 = new StringBuilder();
                var8_7.append("sWh=");
                var8_7.append(var1_1);
                var8_7.append("x");
                var8_7.append(var2_2);
                var8_7.append(", vWH=");
                var8_7.append(var3_3);
                var8_7.append("x");
                var8_7.append(var4_4);
                var8_7.append(", ");
                var8_7.append(var5_5);
                l.b(var7_6, var8_7.toString());
            }
            catch (Throwable var6_11) {
                l.a(this.a, "changeSize error", var6_11);
            }
            if (var3_3 <= 0.0f || var4_4 <= 0.0f) {
                var3_3 = this.g.K().c();
                var4_4 = this.g.K().b();
            }
            break block12;
            return;
        }
        if (var4_4 <= 0.0f) return;
        if (var3_3 <= 0.0f) {
            return;
        }
        if (var5_5) {
            if (var3_3 < var4_4) {
                return;
            }
            l.b(this.a, "Vertical screen mode use video width compute scale value");
            var21_8 = var4_4 * var1_1 / var3_3;
            var19_9 = new RelativeLayout.LayoutParams((int)var1_1, (int)var21_8);
lbl33: // 2 sources:
            do {
                var19_9.addRule(13);
                if (this.H() == null) return;
                if (this.H() instanceof TextureView) {
                    ((TextureView)this.H()).setLayoutParams((ViewGroup.LayoutParams)var19_9);
                } else if (this.H() instanceof SurfaceView) {
                    ((SurfaceView)this.H()).setLayoutParams((ViewGroup.LayoutParams)var19_9);
                }
                var20_10 = this.x.getLayoutParams();
                if (b.a((Context)o.a()) == false) return;
                if (this.x.getHeight() <= 0) return;
                if (var20_10 == null) return;
                var20_10.width = var19_9.width;
                var20_10.height = var19_9.height;
                this.x.setLayoutParams(var20_10);
                return;
                break;
            } while (true);
        }
        if (var3_3 > var4_4) {
            return;
        }
        l.b(this.a, "Landscape screen mode use video height compute scale value");
        var19_9 = new RelativeLayout.LayoutParams((int)(var3_3 * var2_2 / var4_4), (int)var2_2);
        ** while (true)
    }

    private void a(final long l2, final long l3) {
        this.g.c(l2);
        this.h = l2;
        this.B = l3;
        final int n2 = com.bykv.vk.openvk.component.video.a.e.a.a((long)l2, (long)l3);
        x x2 = this.b;
        Runnable runnable = new Runnable(){

            public void run() {
                a.this.f.a(l2, l3);
                a.this.f.a(n2);
                try {
                    if (a.this.z != null) {
                        a.this.z.a(l2, l3);
                        return;
                    }
                }
                catch (Throwable throwable) {
                    l.c(a.this.a, "onProgressUpdate error: ", throwable);
                }
            }
        };
        x2.post(runnable);
    }

    static /* synthetic */ com.bytedance.sdk.openadsdk.core.video.a.b an(a a2) {
        return a2.v;
    }

    public void F() {
        this.G.a(null, 0, 0);
    }

    public void G() {
        if (!this.K && this.s.get()) {
            this.A();
            com.bytedance.sdk.openadsdk.core.g.a a2 = this.g.au();
            if (a2 != null && a2.a() != null) {
                a2.a().c(this.e());
            }
        }
    }

    public com.bykv.vk.openvk.component.video.api.renderview.b H() {
        if (this.f != null) {
            return this.f.m();
        }
        return null;
    }

    public void I() {
        f f2 = this.F;
        if (f2 != null) {
            f2.a(2);
        }
    }

    public void a(com.bykv.vk.openvk.component.video.api.d.b b2, View view) {
        if (this.e == null) {
            return;
        }
        if (this.e.f()) {
            this.a();
            this.f.b(true, false);
            this.f.f();
            return;
        }
        if (!this.e.g()) {
            if (this.f != null) {
                this.f.c(this.x);
            }
            this.d(this.h);
            if (this.f != null) {
                this.f.b(false, false);
                return;
            }
        } else {
            this.b();
            if (this.f != null) {
                this.f.b(false, false);
            }
        }
    }

    public void a(boolean bl, int n2) {
        this.c();
    }

    /*
     * Exception decompiling
     */
    public boolean a(com.bykv.vk.openvk.component.video.api.c.c var1) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl113.1 : ALOAD_0 : trying to set 1 previously set to 0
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

    public void b() {
        if (this.f != null) {
            this.f.a();
            this.f.o();
            this.f.r();
        }
        String string = this.a;
        Object[] arrobject = new Object[]{"resumeVideo:  mIsSurfaceValid = ", this.l};
        l.b(string, arrobject);
        if (this.e != null) {
            if (this.e.g()) {
                if (this.l) {
                    if (h.v()) {
                        this.e.b(3);
                        this.e.a(false, this.e.q(), this.o);
                    } else {
                        this.u();
                    }
                } else {
                    this.b(this.C);
                }
                String string2 = this.a;
                Object[] arrobject2 = new Object[]{"resumeVideo: isPaused = true , mIsSurfaceValid = ", this.l};
                l.b(string2, arrobject2);
            } else {
                this.e.a(false, this.h, this.o);
            }
        }
        if (!this.K && this.s.get()) {
            this.A();
            com.bytedance.sdk.openadsdk.core.g.a a2 = this.g.au();
            if (a2 != null && a2.a() != null) {
                a2.a().c(this.e());
            }
        }
    }

    public void c() {
        if (this.e == null) {
            return;
        }
        this.e.l();
        this.e = null;
        if (this.f != null) {
            this.f.i();
        }
        this.b.removeCallbacks(this.M);
        this.b.removeCallbacksAndMessages(null);
        f f2 = this.F;
        if (f2 != null) {
            f2.d();
        }
    }

    public void d() {
        this.c();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    protected void g(boolean bl) {
        try {
            String string = this.a;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("landingPageChangeVideoSize start.......");
            stringBuilder.append((Object)this.g.D());
            l.c(string, stringBuilder.toString());
            if (this.O() && !bl) {
                return;
            }
            l.c(this.a, "landingPageChangeVideoSize start check condition complete ... go ..");
            float f2 = this.e.d();
            float f3 = this.e.e();
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams((int)f2, (int)f3);
            layoutParams.addRule(13);
            if (this.H() != null) {
                if (this.H() instanceof TextureView) {
                    ((TextureView)this.H()).setLayoutParams((ViewGroup.LayoutParams)layoutParams);
                } else if (this.H() instanceof SurfaceView) {
                    ((SurfaceView)this.H()).setLayoutParams((ViewGroup.LayoutParams)layoutParams);
                }
                ViewGroup.LayoutParams layoutParams2 = this.x.getLayoutParams();
                if (this.x.getHeight() > 0) {
                    float f4 = Math.min((float)((float)this.x.getWidth() / f2), (float)((float)this.x.getHeight() / f3));
                    if (layoutParams2 != null) {
                        layoutParams.width = (int)(f2 * f4);
                        layoutParams.height = (int)(f3 * f4);
                        if (this.H() instanceof TextureView) {
                            ((TextureView)this.H()).setLayoutParams((ViewGroup.LayoutParams)layoutParams);
                        } else if (this.H() instanceof SurfaceView) {
                            ((SurfaceView)this.H()).setLayoutParams((ViewGroup.LayoutParams)layoutParams);
                        }
                        if (this.v.e == 4) {
                            layoutParams2.width = layoutParams.width;
                            layoutParams2.height = layoutParams.height;
                            this.x.setLayoutParams(layoutParams2);
                        }
                    }
                }
            }
            l.b(this.a, "changeVideoSize .... complete ... end !!!");
            return;
        }
        catch (Throwable throwable) {
            l.c(this.a, "changeSize error", throwable);
            return;
        }
    }

    protected void r() {
    }

    @Override
    public boolean x() {
        return true;
    }

}

