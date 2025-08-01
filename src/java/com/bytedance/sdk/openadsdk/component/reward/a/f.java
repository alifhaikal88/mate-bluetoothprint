/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.os.Handler
 *  android.util.SparseArray
 *  android.view.View
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.widget.FrameLayout
 *  android.widget.FrameLayout$LayoutParams
 *  com.bytedance.sdk.openadsdk.component.reward.b.b
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.Arrays
 *  java.util.HashMap
 *  java.util.Map
 */
package com.bytedance.sdk.openadsdk.component.reward.a;

import android.content.Context;
import android.os.Handler;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.dynamic.d;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdWrapperListener;
import com.bytedance.sdk.openadsdk.component.reward.a.a;
import com.bytedance.sdk.openadsdk.component.reward.a.c;
import com.bytedance.sdk.openadsdk.component.reward.a.j;
import com.bytedance.sdk.openadsdk.component.reward.a.l;
import com.bytedance.sdk.openadsdk.component.reward.a.m;
import com.bytedance.sdk.openadsdk.component.reward.b.b;
import com.bytedance.sdk.openadsdk.component.reward.view.FullRewardExpressView;
import com.bytedance.sdk.openadsdk.component.reward.view.e;
import com.bytedance.sdk.openadsdk.core.b.c;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.model.t;
import com.bytedance.sdk.openadsdk.core.nativeexpress.g;
import com.bytedance.sdk.openadsdk.utils.ac;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class f {
    private final a a;

    public f(a a2) {
        this.a = a2;
    }

    public void a(float[] arrf, final com.bytedance.sdk.openadsdk.core.video.c.b b2, final b b3) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("initExpressView() called with: size = [");
        stringBuilder.append(Arrays.toString((float[])arrf));
        stringBuilder.append("]");
        com.bytedance.sdk.component.utils.l.b("TTAD.RFExpressM", stringBuilder.toString());
        int n2 = this.a.a.aZ();
        AdSlot.Builder builder = new AdSlot.Builder().setCodeId(String.valueOf((int)n2));
        float f2 = arrf[0];
        Integer n3 = 1;
        AdSlot adSlot = builder.setExpressViewAcceptedSize(f2, arrf[1]).build();
        this.a.J.a(adSlot);
        if (this.a.R != null && this.a.J != null) {
            this.a.R.a(this.a.J.a());
        }
        this.a.J.a(new com.bytedance.sdk.openadsdk.core.nativeexpress.l(){

            @Override
            public void a() {
                f.a((f)f.this).R.d();
            }

            /*
             * Enabled aggressive block sorting
             */
            @Override
            public void a(int n2) {
                if (n2 != 1) {
                    if (n2 == 2) {
                        f.a((f)f.this).G.y();
                        return;
                    }
                    if (n2 == 3) {
                        f.a((f)f.this).G.a(b2);
                        return;
                    }
                    if (n2 == 4) {
                        f.a((f)f.this).G.l();
                        return;
                    }
                    if (n2 != 5) {
                        return;
                    }
                }
                if (!f.a((f)f.this).G.b()) {
                    if (f.a((f)f.this).G.d()) {
                        return;
                    }
                    b2.a(0L, false);
                }
            }

            @Override
            public void a(boolean bl) {
                if (f.a((f)f.this).d != bl) {
                    f.a((f)f.this).R.e();
                }
            }

            @Override
            public void b() {
                if (f.a((f)f.this).T != null && f.a((f)f.this).T.j() != null) {
                    f.a((f)f.this).T.j().performClick();
                }
            }

            @Override
            public void b(int n2) {
                f.a((f)f.this).h = n2;
            }

            @Override
            public long c() {
                return f.a((f)f.this).G.h();
            }

            @Override
            public int d() {
                if (f.a((f)f.this).J.c()) {
                    return 4;
                }
                if (f.a((f)f.this).J.d()) {
                    return 5;
                }
                if (f.a((f)f.this).G.e()) {
                    return 1;
                }
                if (f.a((f)f.this).G.b()) {
                    return 2;
                }
                f.a((f)f.this).G.d();
                return 3;
            }

            @Override
            public void e() {
                f.a((f)f.this).N.a(b3);
            }
        });
        this.a.J.a(new PAGBannerAdWrapperListener(){

            @Override
            public void onAdClicked(View view, int n2) {
                if (f.this.a != null && f.a((f)f.this).a != null && f.a((f)f.this).a.av()) {
                    b2.onRewardBarClick(view);
                }
            }

            @Override
            public void onAdDismissed() {
            }

            @Override
            public void onAdShow(View view, int n2) {
            }

            @Override
            public void onRenderFail(View view, String string, int n2) {
                if (!f.a((f)f.this).a.bd()) {
                    f.a((f)f.this).Q.a(true);
                    f.a((f)f.this).Q.e();
                }
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("onRenderFail\u3001\u3001\u3001code:");
                stringBuilder.append(n2);
                com.bytedance.sdk.component.utils.l.b("TTAD.RFExpressM", stringBuilder.toString());
                f.a((f)f.this).J.e().post(new Runnable(){

                    public void run() {
                        b3.a(false, false, false, 90);
                    }
                });
                f.a((f)f.this).T.m();
            }

            @Override
            public void onRenderSuccess(View view, float f2, float f3) {
                if (t.k(f.a((f)f.this).a)) {
                    return;
                }
                if (!f.a((f)f.this).a.bd()) {
                    if (f.a((f)f.this).J.h()) {
                        b3.a(true);
                        f.a((f)f.this).G.e(false);
                    } else {
                        f.a((f)f.this).G.e(true);
                    }
                    f.a((f)f.this).T.b(8);
                    f.a((f)f.this).Q.a(true);
                    f.a((f)f.this).Q.e();
                    if (f.a((f)f.this).J.h()) {
                        f.a((f)f.this).J.b().setBackgroundColor(-16777216);
                        b3.a(f.a((f)f.this).T.f());
                    } else if (f.a((f)f.this).a.K() != null && b3.a()) {
                        f.a((f)f.this).i = true;
                    }
                }
                b3.z();
                if (b3 instanceof com.bytedance.sdk.openadsdk.component.reward.b.e) {
                    com.bytedance.sdk.openadsdk.component.reward.b.e.a(f.a((f)f.this).a, f.a((f)f.this).J.h(), f.a((f)f.this).g);
                    if (!f.a((f)f.this).J.h()) {
                        f.a((f)f.this).V.g();
                    }
                }
                f.a((f)f.this).T.m();
            }

        });
        g g2 = new g((Context)this.a.V, this.a.a, this.a.g, ac.a(this.a.g)){

            @Override
            public void a(View view, float f2, float f3, float f4, float f5, SparseArray<c.a> sparseArray, boolean bl) {
                super.a(view, f2, f3, f4, f5, sparseArray, bl);
                b2.onRewardBarClick(view);
            }
        };
        HashMap hashMap = new HashMap();
        if (t.k(this.a.a)) {
            hashMap.put((Object)"click_scence", (Object)3);
        } else {
            hashMap.put((Object)"click_scence", (Object)n3);
        }
        g2.a((Map<String, Object>)hashMap);
        com.bytedance.sdk.openadsdk.core.nativeexpress.f f3 = new com.bytedance.sdk.openadsdk.core.nativeexpress.f((Context)this.a.V, this.a.a, this.a.g, ac.a(this.a.g)){

            @Override
            public void a(View view, float f2, float f3, float f4, float f5, SparseArray<c.a> sparseArray, boolean bl) {
                HashMap hashMap = new HashMap();
                hashMap.put((Object)"duration", (Object)f.a((f)f.this).G.g());
                this.a((Map<String, Object>)hashMap);
                super.a(view, f2, f3, f4, f5, sparseArray, bl);
                if (!this.a(view, bl)) {
                    return;
                }
                b2.onRewardBarClick(view);
            }
        };
        HashMap hashMap2 = new HashMap();
        if (t.k(this.a.a)) {
            hashMap2.put((Object)"click_scence", (Object)3);
        } else {
            hashMap2.put((Object)"click_scence", (Object)n3);
        }
        f3.a((Map<String, Object>)hashMap2);
        this.a.J.a(g2, f3);
        FrameLayout.LayoutParams layoutParams = this.a.a.bd() ? new FrameLayout.LayoutParams(-1, -1) : new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        this.a.T.f().addView((View)this.a.J.a(), (ViewGroup.LayoutParams)layoutParams);
        if (!this.a.J.h()) {
            b3.a(false);
        }
        this.a.J.k();
    }

}

