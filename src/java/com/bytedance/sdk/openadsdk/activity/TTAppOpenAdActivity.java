/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.animation.ValueAnimator
 *  android.app.Activity
 *  android.content.Context
 *  android.content.Intent
 *  android.content.res.Configuration
 *  android.content.res.Resources
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.os.Bundle
 *  android.os.IBinder
 *  android.os.Looper
 *  android.os.Message
 *  android.util.Log
 *  android.util.Pair
 *  android.view.MotionEvent
 *  android.view.View
 *  android.view.View$OnSystemUiVisibilityChangeListener
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.view.Window
 *  android.widget.FrameLayout
 *  com.bykv.vk.openvk.component.video.api.c.b
 *  com.bytedance.sdk.component.g.h
 *  com.bytedance.sdk.component.utils.l
 *  com.bytedance.sdk.component.utils.x
 *  com.bytedance.sdk.component.utils.x$a
 *  com.bytedance.sdk.openadsdk.AdSlot
 *  com.bytedance.sdk.openadsdk.AdSlot$Builder
 *  com.bytedance.sdk.openadsdk.FilterWord
 *  com.bytedance.sdk.openadsdk.IListenerManager
 *  com.bytedance.sdk.openadsdk.activity.TTBaseActivity
 *  com.bytedance.sdk.openadsdk.apiImpl.c.b
 *  com.bytedance.sdk.openadsdk.b.g
 *  com.bytedance.sdk.openadsdk.common.TTAdDislikeDialog
 *  com.bytedance.sdk.openadsdk.common.TTAdDislikeDialog$a
 *  com.bytedance.sdk.openadsdk.common.TTAdDislikeToast
 *  com.bytedance.sdk.openadsdk.component.a
 *  com.bytedance.sdk.openadsdk.component.b
 *  com.bytedance.sdk.openadsdk.component.c
 *  com.bytedance.sdk.openadsdk.component.d.a
 *  com.bytedance.sdk.openadsdk.component.f
 *  com.bytedance.sdk.openadsdk.component.f.a
 *  com.bytedance.sdk.openadsdk.component.f.b
 *  com.bytedance.sdk.openadsdk.component.h.a
 *  com.bytedance.sdk.openadsdk.component.h.c
 *  com.bytedance.sdk.openadsdk.component.view.a
 *  com.bytedance.sdk.openadsdk.core.b
 *  com.bytedance.sdk.openadsdk.core.g.a
 *  com.bytedance.sdk.openadsdk.core.g.d
 *  com.bytedance.sdk.openadsdk.core.l
 *  com.bytedance.sdk.openadsdk.core.model.q
 *  com.bytedance.sdk.openadsdk.core.o
 *  com.bytedance.sdk.openadsdk.core.r
 *  com.bytedance.sdk.openadsdk.core.s
 *  com.bytedance.sdk.openadsdk.multipro.aidl.a
 *  com.bytedance.sdk.openadsdk.multipro.aidl.a.a
 *  com.bytedance.sdk.openadsdk.multipro.b
 *  com.bytedance.sdk.openadsdk.n.a.e
 *  com.bytedance.sdk.openadsdk.utils.aa
 *  com.bytedance.sdk.openadsdk.utils.ab
 *  com.bytedance.sdk.openadsdk.utils.ad
 *  com.bytedance.sdk.openadsdk.utils.b
 *  com.bytedance.sdk.openadsdk.utils.c
 *  com.safedk.android.analytics.brandsafety.DetectTouchUtils
 *  com.safedk.android.utils.Logger
 *  java.lang.Exception
 *  java.lang.Integer
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.lang.Throwable
 *  java.util.concurrent.atomic.AtomicBoolean
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.bytedance.sdk.openadsdk.activity;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.util.Pair;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.g.h;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.component.utils.x;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.IListenerManager;
import com.bytedance.sdk.openadsdk.activity.TTBaseActivity;
import com.bytedance.sdk.openadsdk.b.c;
import com.bytedance.sdk.openadsdk.b.g;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeDialog;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeToast;
import com.bytedance.sdk.openadsdk.component.f;
import com.bytedance.sdk.openadsdk.core.b;
import com.bytedance.sdk.openadsdk.core.g.d;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.r;
import com.bytedance.sdk.openadsdk.core.s;
import com.bytedance.sdk.openadsdk.core.settings.o;
import com.bytedance.sdk.openadsdk.multipro.aidl.a.a;
import com.bytedance.sdk.openadsdk.n.a.e;
import com.bytedance.sdk.openadsdk.utils.aa;
import com.bytedance.sdk.openadsdk.utils.ab;
import com.bytedance.sdk.openadsdk.utils.ad;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.utils.Logger;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

public class TTAppOpenAdActivity
extends TTBaseActivity
implements x.a {
    private static com.bytedance.sdk.openadsdk.apiImpl.c.b g;
    private FrameLayout A;
    private boolean B;
    private com.bytedance.sdk.openadsdk.component.c C;
    private final com.bytedance.sdk.openadsdk.component.a D = new com.bytedance.sdk.openadsdk.component.a(){

        public void a() {
            l.a((String)"TTAppOpenAdActivity", (Object[])new Object[]{"open_ad", "onTimeOut"});
            TTAppOpenAdActivity.this.s();
            TTAppOpenAdActivity.this.finish();
        }

        public void a(int n2, int n3, boolean bl) {
            if (TTAppOpenAdActivity.this.C != null) {
                TTAppOpenAdActivity.this.C.a(n2, n3, bl);
            }
        }

        public void a(long l2, long l3) {
            TTAppOpenAdActivity.this.h.a(l2);
            if (!TTAppOpenAdActivity.this.e && TTAppOpenAdActivity.this.C != null && TTAppOpenAdActivity.this.C.e() != null && TTAppOpenAdActivity.this.C.e().b()) {
                TTAppOpenAdActivity.this.C.e().d();
            }
            TTAppOpenAdActivity.this.l();
        }

        public void a(View view) {
            TTAppOpenAdActivity.this.t();
        }

        public void b() {
            l.a((String)"TTAppOpenAdActivity", (Object[])new Object[]{"open_ad", "onCountDownFinish() called"});
            if (com.bytedance.sdk.openadsdk.multipro.b.c()) {
                TTAppOpenAdActivity.this.a("onAdTimeOver");
            } else if (TTAppOpenAdActivity.this.w != null) {
                TTAppOpenAdActivity.this.w.d();
            }
            TTAppOpenAdActivity.this.finish();
        }

        public void b(long l2, int n2) {
            Object[] arrobject = new Object[2];
            arrobject[0] = "open_ad";
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("onError() called with: totalPlayTime = [");
            stringBuilder.append(l2);
            stringBuilder.append("], percent = [");
            stringBuilder.append(n2);
            stringBuilder.append("]");
            arrobject[1] = stringBuilder.toString();
            l.a((String)"TTAppOpenAdActivity", (Object[])arrobject);
            TTAppOpenAdActivity.this.s();
            TTAppOpenAdActivity.this.finish();
        }

        public void b(View view) {
            TTAppOpenAdActivity.this.a();
        }

        public void c() {
            TTAppOpenAdActivity.this.f();
            TTAppOpenAdActivity.this.n.d();
            TTAppOpenAdActivity.this.p();
            if (TTAppOpenAdActivity.this.r) {
                TTAppOpenAdActivity.this.k();
            }
        }

        public void d() {
            TTAppOpenAdActivity.this.finish();
        }

        public void e() {
            TTAppOpenAdActivity.this.r();
        }

        public void f() {
            TTAppOpenAdActivity.this.h();
        }
    };
    private final Runnable E = new Runnable(){

        /*
         * Enabled aggressive block sorting
         * Enabled unnecessary exception pruning
         * Enabled aggressive exception aggregation
         */
        public void run() {
            if (TTAppOpenAdActivity.this.m.get()) {
                return;
            }
            if (TTAppOpenAdActivity.this.u != null && TTAppOpenAdActivity.this.u.at() && TTAppOpenAdActivity.this.u.au() != null && TTAppOpenAdActivity.this.u.au().a() != null) {
                TTAppOpenAdActivity.this.u.au().a().a(0L);
            }
            TTAppOpenAdActivity.this.o = new g();
            TTAppOpenAdActivity.this.o.a(System.currentTimeMillis(), 1.0f);
            TTAppOpenAdActivity.this.n.d();
            if (TTAppOpenAdActivity.this.j != null && !TTAppOpenAdActivity.this.j.isStarted()) {
                TTAppOpenAdActivity.this.j.start();
            }
            TTAppOpenAdActivity.this.q();
            View view = TTAppOpenAdActivity.this.findViewById(16908290);
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("width", view.getWidth());
                jSONObject.put("height", view.getHeight());
                jSONObject.put("alpha", (double)view.getAlpha());
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("root_view", (Object)jSONObject.toString());
                jSONObject2.put("ad_root", TTAppOpenAdActivity.this.y);
                String string2 = TTAppOpenAdActivity.this.r ? "video_normal_ad" : "image_normal_ad";
                jSONObject2.put("openad_creative_type", (Object)string2);
                if (com.bytedance.sdk.openadsdk.component.view.a.c() == null) {
                    jSONObject2.put("appicon_acquirefail", (Object)"1");
                }
                if (TTAppOpenAdActivity.this.B || TTAppOpenAdActivity.this.u.av()) {
                    jSONObject2.put("dynamic_show_type", TTAppOpenAdActivity.this.o());
                }
                int n2 = TTAppOpenAdActivity.this.u.br() ? 1 : 0;
                jSONObject2.put("is_icon_only", n2);
                c.a(TTAppOpenAdActivity.this.u, "open_ad", jSONObject2);
                e.a((View)TTAppOpenAdActivity.this.findViewById(16908290), (q)TTAppOpenAdActivity.this.u, (int)TTAppOpenAdActivity.this.o());
                TTAppOpenAdActivity.this.m.set(true);
                return;
            }
            catch (JSONException jSONException) {
                Log.e((String)"TTAppOpenAdActivity", (String)"run: ", (Throwable)jSONException);
                TTAppOpenAdActivity.this.finish();
                return;
            }
        }
    };
    protected final AtomicBoolean a = new AtomicBoolean(false);
    protected final x b = new x(Looper.getMainLooper(), (x.a)this);
    final AtomicBoolean c = new AtomicBoolean(false);
    final AtomicBoolean d = new AtomicBoolean(false);
    protected boolean e = false;
    long f = 0L;
    private final com.bytedance.sdk.openadsdk.component.h.a h = new com.bytedance.sdk.openadsdk.component.h.a();
    private com.bytedance.sdk.openadsdk.component.f.b i;
    private ValueAnimator j;
    private TTAdDislikeDialog k;
    private TTAdDislikeToast l;
    private final AtomicBoolean m = new AtomicBoolean(false);
    private ab n = ab.b();
    private g o;
    private float p;
    private float q;
    private boolean r;
    private int s;
    private String t;
    private q u;
    private IListenerManager v;
    private com.bytedance.sdk.openadsdk.apiImpl.c.b w;
    private final AtomicBoolean x = new AtomicBoolean(false);
    private int y;
    private int z;

    private void a(final String string2) {
        aa.c((h)new h("AppOpenAd_executeMultiProcessCallback"){

            public void run() {
                try {
                    TTAppOpenAdActivity.this.d().executeAppOpenAdCallback(TTAppOpenAdActivity.this.t, string2);
                    return;
                }
                catch (Throwable throwable) {
                    l.a((String)"TTAppOpenAdActivity", (String)"open_ad", (String)"executeAppOpenAdCallback execute throw Exception : ", (Throwable)throwable);
                    return;
                }
            }
        }, (int)5);
    }

    private boolean b(Bundle bundle) {
        if (com.bytedance.sdk.openadsdk.multipro.b.c()) {
            Intent intent = this.getIntent();
            if (intent != null) {
                String string2 = intent.getStringExtra("multi_process_materialmeta");
                if (string2 != null) {
                    try {
                        this.u = b.a((JSONObject)new JSONObject(string2));
                    }
                    catch (Exception exception) {
                        l.a((String)"TTAppOpenAdActivity", (String)"open_ad", (String)"initData MultiGlobalInfo throws ", (Throwable)exception);
                    }
                }
                this.t = intent.getStringExtra("multi_process_meta_md5");
            }
        } else {
            this.u = s.a().b();
            this.w = s.a().e();
            s.a().f();
        }
        this.a(this.getIntent());
        this.a(bundle);
        q q2 = this.u;
        if (q2 == null) {
            l.a((String)"TTAppOpenAdActivity", (Object[])new Object[]{"open_ad", "mMaterialMeta is null , no data to display ,the TTOpenAdActivity finished !!"});
            this.finish();
            return false;
        }
        q2.a(this.f);
        this.s = this.u.aZ();
        com.bytedance.sdk.openadsdk.utils.b.a((q)this.u);
        return true;
    }

    private void f() {
        Log.d((String)"TTAppOpenAdActivity", (String)"startCountDownTimer() called");
        int n2 = com.bytedance.sdk.openadsdk.core.o.d().t(String.valueOf((int)this.s));
        this.i.b(n2);
        this.i.a(this.h.a());
        this.j = this.i.b();
        this.i.a(0);
    }

    private void g() {
        this.z = 26 == Build.VERSION.SDK_INT ? (this.getResources().getConfiguration().orientation == 1 ? 1 : 2) : this.u.ak();
        this.h();
    }

    private void h() {
        com.bytedance.sdk.openadsdk.component.c c2;
        int n2;
        int n3;
        Object[] arrobject = new Object[2];
        arrobject[0] = "open_ad";
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("changeScreenOrientation: mOrientation=");
        stringBuilder.append(this.z);
        arrobject[1] = stringBuilder.toString();
        l.a((String)"TTAppOpenAdActivity", (Object[])arrobject);
        if (Build.VERSION.SDK_INT != 26) {
            if (Build.VERSION.SDK_INT == 27) {
                try {
                    this.i();
                }
                catch (Throwable throwable) {
                    l.e((String)"TTAppOpenAdActivity", (String)throwable.getMessage());
                    return;
                }
            } else {
                this.i();
            }
        }
        Pair pair = ad.h((Context)this.getApplicationContext());
        if (this.z == 2) {
            n3 = Math.max((int)((Integer)pair.first), (int)((Integer)pair.second));
            n2 = Math.min((int)((Integer)pair.first), (int)((Integer)pair.second));
        } else {
            n3 = Math.min((int)((Integer)pair.first), (int)((Integer)pair.second));
            n2 = Math.max((int)((Integer)pair.first), (int)((Integer)pair.second));
        }
        this.p = n2;
        this.q = n3;
        float f2 = ad.a();
        if (ad.c((Activity)this)) {
            int n4 = this.z;
            if (n4 == 1) {
                this.p -= f2;
            } else if (n4 == 2) {
                this.q -= f2;
            }
        }
        if ((c2 = this.C) != null) {
            c2.a(this.q, this.p);
        }
    }

    private void i() {
        if (this.z == 2) {
            if (this.e()) {
                this.setRequestedOrientation(8);
            } else {
                this.setRequestedOrientation(0);
            }
        } else {
            this.setRequestedOrientation(1);
        }
        if (this.z == 2 || !ad.c((Activity)this)) {
            this.getWindow().addFlags(1024);
        }
    }

    private void j() {
        if (this.k == null) {
            TTAdDislikeDialog tTAdDislikeDialog;
            this.k = tTAdDislikeDialog = new TTAdDislikeDialog((Context)this, this.u);
            tTAdDislikeDialog.setCallback(new TTAdDislikeDialog.a(){

                public void a(int n2, FilterWord filterWord) {
                    if (!TTAppOpenAdActivity.this.d.get() && filterWord != null && !filterWord.hasSecondOptions()) {
                        TTAppOpenAdActivity.this.d.set(true);
                        TTAppOpenAdActivity.this.n();
                    }
                }

                public void a(View view) {
                    TTAppOpenAdActivity.this.c.set(true);
                    TTAppOpenAdActivity.this.c();
                }

                public void b(View view) {
                    TTAppOpenAdActivity.this.c.set(false);
                    TTAppOpenAdActivity.this.b();
                }

                public void c(View view) {
                }
            });
        }
        FrameLayout frameLayout = (FrameLayout)this.findViewById(16908290);
        frameLayout.addView((View)this.k);
        if (this.l == null) {
            TTAdDislikeToast tTAdDislikeToast;
            this.l = tTAdDislikeToast = new TTAdDislikeToast((Context)this);
            frameLayout.addView((View)tTAdDislikeToast);
        }
    }

    private void k() {
        if (this.r && !this.u.br()) {
            this.b.sendEmptyMessageDelayed(100, 5000L);
        }
    }

    private void l() {
        if (this.r && !this.u.br()) {
            this.b.removeMessages(100);
        }
    }

    private void m() {
        this.l.a(TTAdDislikeToast.getDislikeTip());
    }

    private void n() {
        this.l.a(TTAdDislikeToast.getDislikeSendTip());
    }

    private int o() {
        if (this.u.av()) {
            return 5;
        }
        if (this.B) {
            return this.C.d();
        }
        return -1;
    }

    private void p() {
        if (this.m.get()) {
            return;
        }
        try {
            this.getWindow().getDecorView().post(this.E);
            return;
        }
        catch (Throwable throwable) {
            this.finish();
            return;
        }
    }

    private void q() {
        l.a((String)"TTAppOpenAdActivity", (Object[])new Object[]{"open_ad", "callbackAdShow() called"});
        if (com.bytedance.sdk.openadsdk.multipro.b.c()) {
            this.a("onAdShow");
            return;
        }
        com.bytedance.sdk.openadsdk.apiImpl.c.b b2 = this.w;
        if (b2 != null) {
            b2.a();
        }
    }

    private void r() {
        l.a((String)"TTAppOpenAdActivity", (Object[])new Object[]{"open_ad", "callbackAdClick() called"});
        if (com.bytedance.sdk.openadsdk.multipro.b.c()) {
            this.a("onAdClicked");
        } else {
            com.bytedance.sdk.openadsdk.apiImpl.c.b b2 = this.w;
            if (b2 != null) {
                b2.b();
            }
        }
        if (o.ai().w(String.valueOf((int)this.s))) {
            this.x.set(true);
        }
    }

    private void s() {
        if (com.bytedance.sdk.openadsdk.multipro.b.c()) {
            this.a("onAdSkip");
            return;
        }
        com.bytedance.sdk.openadsdk.apiImpl.c.b b2 = this.w;
        if (b2 != null) {
            b2.c();
        }
    }

    private void t() {
        com.bytedance.sdk.openadsdk.component.c c2;
        l.a((String)"TTAppOpenAdActivity", (Object[])new Object[]{"open_ad", "onUserWantSkip() called"});
        r.c((int)this.s);
        this.s();
        if (this.r && (c2 = this.C) != null && c2.e() != null) {
            this.C.e().a(4);
        }
        com.bytedance.sdk.openadsdk.component.d.a.a((q)this.u, (int)((int)this.h.b()), (int)this.i.c(), (float)this.h.a());
        q q2 = this.u;
        if (q2 != null && q2.at() && this.u.au() != null && this.u.au().a() != null) {
            d d2 = this.u.au().a();
            long l2 = 0L;
            com.bytedance.sdk.openadsdk.component.c c3 = this.C;
            if (c3 != null && c3.e() != null) {
                l2 = this.C.e().g();
            }
            d2.f(l2);
            d2.e(l2);
        }
        this.finish();
    }

    protected void a() {
        if (this.isFinishing()) {
            return;
        }
        if (this.d.get()) {
            this.m();
            return;
        }
        if (this.k == null) {
            this.j();
        }
        this.k.a();
    }

    protected void a(Intent intent) {
        if (intent != null) {
            this.y = intent.getIntExtra("ad_source", 0);
            this.f = intent.getLongExtra("start_show_time", 0L);
        }
    }

    protected void a(Bundle bundle) {
        if (bundle != null) {
            if (this.w == null) {
                this.w = g;
                g = null;
            }
            try {
                String string2 = bundle.getString("material_meta");
                this.t = bundle.getString("multi_process_meta_md5");
                this.y = bundle.getInt("ad_source", 0);
                this.f = bundle.getLong("start_show_time", 0L);
                this.u = b.a((JSONObject)new JSONObject(string2));
                return;
            }
            catch (Throwable throwable) {
                l.e((String)"TTAppOpenAdActivity", (String)throwable.getMessage());
            }
        }
    }

    public void a(Message message) {
        if (message.what == 100) {
            com.bytedance.sdk.openadsdk.component.c c2;
            if (this.r && (c2 = this.C) != null && c2.e() != null) {
                this.C.e().a(1);
            }
            this.s();
            this.finish();
        }
    }

    void b() {
        if (!this.c.get()) {
            if (this.r) {
                com.bytedance.sdk.openadsdk.component.c c2 = this.C;
                if (c2 != null && c2.e() != null && this.C.e().c()) {
                    this.C.e().e();
                }
                this.k();
            }
            if (this.j != null && Build.VERSION.SDK_INT >= 19) {
                this.j.resume();
            }
        }
    }

    void c() {
        if (this.r) {
            com.bytedance.sdk.openadsdk.component.c c2 = this.C;
            if (c2 != null && c2.e() != null && this.C.e().b()) {
                this.C.e().d();
            }
            this.l();
        }
        if (this.j != null && Build.VERSION.SDK_INT >= 19) {
            this.j.pause();
        }
    }

    protected IListenerManager d() {
        if (this.v == null) {
            this.v = a.asInterface((IBinder)com.bytedance.sdk.openadsdk.multipro.aidl.a.a().a(7));
        }
        return this.v;
    }

    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        DetectTouchUtils.activityOnTouch((String)"com.bytedance.sdk.openadsdk", (MotionEvent)motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    protected boolean e() {
        try {
            int n2 = this.getIntent().getIntExtra("orientation_angle", 0);
            boolean bl = false;
            if (n2 == 3) {
                bl = true;
            }
            return bl;
        }
        catch (Exception exception) {
            l.e((String)"TTAppOpenAdActivity", (String)exception.getMessage());
            return false;
        }
    }

    public void finish() {
        super.finish();
        this.overridePendingTransition(0, 0);
    }

    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        ad.a((Activity)this);
        this.getWindow().getDecorView().setOnSystemUiVisibilityChangeListener(new View.OnSystemUiVisibilityChangeListener(){

            public void onSystemUiVisibilityChange(int n2) {
                if (n2 == 0) {
                    try {
                        if (TTAppOpenAdActivity.this.isFinishing()) {
                            return;
                        }
                        TTAppOpenAdActivity.this.getWindow().getDecorView().postDelayed(new Runnable(){

                            public void run() {
                                ad.a((Activity)TTAppOpenAdActivity.this);
                            }
                        }, 2500L);
                        return;
                    }
                    catch (Exception exception) {
                        l.e((String)"TTAppOpenAdActivity", (String)exception.getMessage());
                    }
                }
            }

        });
    }

    public void onBackPressed() {
        if (com.bytedance.sdk.openadsdk.core.o.d().s(String.valueOf((int)this.s)) == 1) {
            int n2 = com.bytedance.sdk.openadsdk.core.o.d().t(String.valueOf((int)this.s));
            if (this.h.b() >= 1000L * (long)n2) {
                this.t();
            }
        }
    }

    protected void onCreate(Bundle bundle) {
        Logger.d((String)"Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/activity/TTAppOpenAdActivity;->onCreate(Landroid/os/Bundle;)V");
        this.getIntent();
        this.safedk_TTAppOpenAdActivity_onCreate_241b2916cf441a9a3f03bc3c7538ce51(bundle);
    }

    protected void onDestroy() {
        com.bytedance.sdk.openadsdk.component.c c2;
        ValueAnimator valueAnimator;
        super.onDestroy();
        this.b.removeCallbacksAndMessages(null);
        e.a((q)this.u);
        if (this.r) {
            com.bytedance.sdk.openadsdk.component.d.a.a((q)this.u, (long)this.h.b(), (float)this.h.a(), (boolean)true);
        } else {
            com.bytedance.sdk.openadsdk.component.d.a.a((q)this.u, (long)-1L, (float)this.h.a(), (boolean)false);
        }
        if (this.n.e() && this.m.get()) {
            c.a(String.valueOf((long)this.n.c()), this.u, "open_ad", this.o);
            this.n = ab.b();
        }
        if ((c2 = this.C) != null) {
            c2.c();
        }
        if (com.bytedance.sdk.openadsdk.multipro.b.c()) {
            this.a("recycleRes");
        }
        if ((valueAnimator = this.j) != null) {
            valueAnimator.cancel();
            this.j.removeAllUpdateListeners();
        }
        g = null;
        this.w = null;
        TTAdDislikeDialog tTAdDislikeDialog = this.k;
        if (tTAdDislikeDialog != null) {
            tTAdDislikeDialog.setCallback(null);
        }
        if (o.ai().x(String.valueOf((int)this.s)) == 1) {
            f.a((Context)com.bytedance.sdk.openadsdk.core.o.a()).a(new AdSlot.Builder().setCodeId(String.valueOf((int)this.s)).build());
        }
    }

    protected void onPause() {
        super.onPause();
        this.e = false;
        this.c();
    }

    protected void onResume() {
        super.onResume();
        this.e = true;
        if (this.a.getAndSet(true)) {
            if (this.x.get()) {
                com.bytedance.sdk.openadsdk.component.c c2;
                this.s();
                if (this.r && (c2 = this.C) != null && c2.e() != null) {
                    this.C.e().a(3);
                }
                this.finish();
                return;
            }
            this.b();
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    protected void onSaveInstanceState(Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        try {
            q q2 = this.u;
            String string2 = q2 != null ? q2.ao().toString() : null;
            bundle.putString("material_meta", string2);
            bundle.putString("multi_process_meta_md5", this.t);
            bundle.putInt("ad_source", this.y);
            bundle.putLong("start_show_time", this.f);
        }
        catch (Throwable throwable) {
            l.e((String)"TTAppOpenAdActivity", (String)throwable.getMessage());
        }
        g = this.w;
        super.onSaveInstanceState(bundle);
    }

    protected void onStart() {
        super.onStart();
        com.bytedance.sdk.openadsdk.utils.c.a((Activity)this, (q)this.u);
    }

    public void onWindowFocusChanged(boolean bl) {
        super.onWindowFocusChanged(bl);
        if (bl) {
            q q2;
            if (!this.B) {
                this.n.d();
            }
            if ((q2 = this.u) != null && q2.bj() && !this.u.bo()) {
                this.u.f(true);
                q q3 = this.u;
                c.a(q3, "open_ad", q3.bk());
            }
        } else if (this.m.get()) {
            if (this.n.e()) {
                c.a(String.valueOf((long)this.n.c()), this.u, "open_ad", this.o);
            }
            this.n = ab.b();
        }
        q q4 = this.u;
        int n2 = bl ? 4 : 8;
        e.a((q)q4, (int)n2);
    }

    protected void safedk_TTAppOpenAdActivity_onCreate_241b2916cf441a9a3f03bc3c7538ce51(Bundle bundle) {
        FrameLayout frameLayout;
        com.bytedance.sdk.openadsdk.component.f.b b2;
        super.onCreate(bundle);
        com.bytedance.sdk.openadsdk.core.o.a((Context)this.getApplicationContext());
        if (!this.b(bundle)) {
            this.finish();
            return;
        }
        if (!com.bytedance.sdk.openadsdk.core.l.e()) {
            this.finish();
            return;
        }
        this.r = q.c((q)this.u);
        Object[] arrobject = new Object[2];
        arrobject[0] = "open_ad";
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("onCreate: isVideo is ");
        stringBuilder.append(this.r);
        arrobject[1] = stringBuilder.toString();
        l.a((String)"TTAppOpenAdActivity", (Object[])arrobject);
        if (this.r) {
            this.h.a((float)this.u.K().f());
        } else {
            this.h.a((float)com.bytedance.sdk.openadsdk.core.o.d().u(String.valueOf((int)this.s)));
        }
        this.i = b2 = new com.bytedance.sdk.openadsdk.component.f.b(this.h);
        b2.a((com.bytedance.sdk.openadsdk.component.f.a)this.D);
        this.g();
        this.A = frameLayout = new FrameLayout((Context)this);
        frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        try {
            this.setContentView((View)this.A);
        }
        catch (Throwable throwable) {
            c.b();
            this.finish();
            return;
        }
        this.A.post(new Runnable(){

            /*
             * Enabled aggressive block sorting
             * Enabled unnecessary exception pruning
             * Enabled aggressive exception aggregation
             */
            public void run() {
                TTAppOpenAdActivity tTAppOpenAdActivity;
                boolean bl;
                try {
                    int n2 = TTAppOpenAdActivity.this.u.x();
                    tTAppOpenAdActivity = TTAppOpenAdActivity.this;
                    bl = tTAppOpenAdActivity.u != null && TTAppOpenAdActivity.this.u.u() == 2 && n2 == 3;
                }
                catch (Throwable throwable) {
                    TTAppOpenAdActivity.this.finish();
                    l.e((String)"TTAppOpenAdActivity", (String)throwable.getMessage());
                    return;
                }
                tTAppOpenAdActivity.B = bl;
                if (TTAppOpenAdActivity.this.B) {
                    TTAppOpenAdActivity tTAppOpenAdActivity2 = TTAppOpenAdActivity.this;
                    TTAppOpenAdActivity tTAppOpenAdActivity3 = TTAppOpenAdActivity.this;
                    com.bytedance.sdk.openadsdk.component.b b2 = new com.bytedance.sdk.openadsdk.component.b((Activity)tTAppOpenAdActivity3, tTAppOpenAdActivity3.u, TTAppOpenAdActivity.this.A, TTAppOpenAdActivity.this.D, TTAppOpenAdActivity.this.z, TTAppOpenAdActivity.this.r, TTAppOpenAdActivity.this.h);
                    tTAppOpenAdActivity2.C = (com.bytedance.sdk.openadsdk.component.c)b2;
                } else {
                    TTAppOpenAdActivity tTAppOpenAdActivity4 = TTAppOpenAdActivity.this;
                    TTAppOpenAdActivity tTAppOpenAdActivity5 = TTAppOpenAdActivity.this;
                    com.bytedance.sdk.openadsdk.component.c c2 = new com.bytedance.sdk.openadsdk.component.c((Activity)tTAppOpenAdActivity5, tTAppOpenAdActivity5.u, TTAppOpenAdActivity.this.A, TTAppOpenAdActivity.this.D, TTAppOpenAdActivity.this.z, TTAppOpenAdActivity.this.r, TTAppOpenAdActivity.this.h);
                    tTAppOpenAdActivity4.C = c2;
                    TTAppOpenAdActivity.this.C.a(TTAppOpenAdActivity.this.q, TTAppOpenAdActivity.this.p);
                }
                TTAppOpenAdActivity.this.C.a((ViewGroup)TTAppOpenAdActivity.this.A);
                TTAppOpenAdActivity.this.C.a();
                TTAppOpenAdActivity.this.C.b();
            }
        });
    }

}

