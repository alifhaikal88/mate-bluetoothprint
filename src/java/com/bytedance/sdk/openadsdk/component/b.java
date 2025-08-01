/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.Context
 *  android.util.Log
 *  android.util.Pair
 *  android.view.View
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.view.Window
 *  android.widget.FrameLayout
 *  android.widget.FrameLayout$LayoutParams
 *  com.bykv.vk.openvk.component.video.api.d.c
 *  com.bykv.vk.openvk.component.video.api.d.c$a
 *  com.bytedance.sdk.openadsdk.component.a.b
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Float
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 */
package com.bytedance.sdk.openadsdk.component;

import android.app.Activity;
import android.content.Context;
import android.util.Log;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import com.bykv.vk.openvk.component.video.api.d.c;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdWrapperListener;
import com.bytedance.sdk.openadsdk.component.a;
import com.bytedance.sdk.openadsdk.component.c;
import com.bytedance.sdk.openadsdk.component.view.OpenScreenAdBackupView;
import com.bytedance.sdk.openadsdk.component.view.PAGAppOpenAdExpressView;
import com.bytedance.sdk.openadsdk.core.b.b;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView;
import com.bytedance.sdk.openadsdk.core.nativeexpress.f;
import com.bytedance.sdk.openadsdk.core.nativeexpress.g;

public class b
extends c {
    private PAGAppOpenAdExpressView j;
    private boolean k;

    public b(Activity activity, q q2, FrameLayout frameLayout, a a2, int n2, boolean bl, com.bytedance.sdk.openadsdk.component.h.a a3) {
        super(activity, q2, frameLayout, a2, n2, bl, a3);
    }

    @Override
    public void a() {
        g g2 = com.bytedance.sdk.openadsdk.component.a.b.a((q)this.b, (Activity)this.a, (com.bytedance.sdk.openadsdk.component.h.a)this.i, (PAGAppOpenAdExpressView)this.j);
        this.j.setClickListener(g2);
        f f2 = com.bytedance.sdk.openadsdk.component.a.b.b((q)this.b, (Activity)this.a, (com.bytedance.sdk.openadsdk.component.h.a)this.i, (PAGAppOpenAdExpressView)this.j);
        this.j.setClickCreativeListener(f2);
        f2.a(new b.a(){

            @Override
            public void a(View view, int n2) {
                b.this.e.e();
            }
        });
        this.j.setBackupListener(new com.bytedance.sdk.component.adexpress.b.c(){

            @Override
            public boolean a(ViewGroup viewGroup, int n2) {
                Object[] arrobject = new Object[2];
                arrobject[0] = "open_ad";
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("isUseBackup() called with: view = [");
                stringBuilder.append((Object)viewGroup);
                stringBuilder.append("], errCode = [");
                stringBuilder.append(n2);
                stringBuilder.append("]");
                arrobject[1] = stringBuilder.toString();
                l.a("AppOpenAdExpressManager", arrobject);
                try {
                    ((NativeExpressView)viewGroup).m();
                    new OpenScreenAdBackupView((Context)b.this.a).a(b.this.j);
                    return true;
                }
                catch (Exception exception) {
                    Log.e((String)"AppOpenAdExpressManager", (String)"", (Throwable)exception);
                    return false;
                }
            }
        });
    }

    @Override
    public void a(int n2, int n3, boolean bl) {
        if (this.k) {
            super.a(n2, n3, bl);
            return;
        }
        this.j.a(String.valueOf((int)n2), n3, 0, bl);
    }

    @Override
    public void a(ViewGroup viewGroup) {
        PAGAppOpenAdExpressView pAGAppOpenAdExpressView;
        q.a a2;
        Pair<Float, Float> pair = com.bytedance.sdk.openadsdk.core.nativeexpress.a.a.a(this.a.getWindow(), this.g);
        AdSlot adSlot = new AdSlot.Builder().setCodeId(String.valueOf((int)this.b.aZ())).setExpressViewAcceptedSize(((Float)pair.first).floatValue(), ((Float)pair.second).floatValue()).build();
        if (l.d() && (a2 = this.b.I()) != null) {
            Object[] arrobject = new Object[2];
            arrobject[0] = "open_ad";
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("tryDynamicNative: id is ");
            stringBuilder.append(a2.e());
            arrobject[1] = stringBuilder.toString();
            l.a("AppOpenAdExpressManager", arrobject);
        }
        this.j = pAGAppOpenAdExpressView = new PAGAppOpenAdExpressView((Context)this.a, this.b, adSlot, "open_ad");
        pAGAppOpenAdExpressView.setTopListener(this.e);
        this.j.setExpressVideoListenerProxy(this.e);
        this.j.setExpressInteractionListener(new PAGBannerAdWrapperListener(){

            @Override
            public void onAdClicked(View view, int n2) {
            }

            @Override
            public void onAdDismissed() {
            }

            @Override
            public void onAdShow(View view, int n2) {
            }

            @Override
            public void onRenderFail(View view, String string, int n2) {
                b.this.e.d();
            }

            @Override
            public void onRenderSuccess(View view, float f2, float f3) {
                if (!b.this.j.n()) {
                    if (b.this.b.br()) {
                        b.this.e.c();
                        return;
                    }
                    if (b.this.c) {
                        b b2 = b.this;
                        if (b2.a(b2.j.getVideoFrameLayout())) {
                            b.this.e.c();
                            return;
                        }
                        b.this.e.d();
                        return;
                    }
                    b.this.e.c();
                    return;
                }
                b.this.k = true;
                b b3 = b.this;
                b.super.a((ViewGroup)b3.d);
                b.super.a();
                b.super.b();
            }
        });
        this.b.h(1);
        this.d.addView((View)this.j, (ViewGroup.LayoutParams)new FrameLayout.LayoutParams(-1, -1));
    }

    @Override
    public void b() {
        this.j.j();
    }

    @Override
    public void c() {
        super.c();
        PAGAppOpenAdExpressView pAGAppOpenAdExpressView = this.j;
        if (pAGAppOpenAdExpressView != null) {
            pAGAppOpenAdExpressView.l();
        }
    }

    @Override
    public int d() {
        return this.j.getDynamicShowType();
    }

}

