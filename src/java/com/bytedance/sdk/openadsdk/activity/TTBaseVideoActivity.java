/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.content.Intent
 *  android.os.Bundle
 *  android.os.IBinder
 *  android.os.Looper
 *  android.os.Message
 *  android.os.SystemClock
 *  android.view.MotionEvent
 *  android.view.View
 *  android.view.Window
 *  android.widget.FrameLayout
 *  com.bytedance.sdk.openadsdk.component.reward.a.a
 *  com.bytedance.sdk.openadsdk.component.reward.a.b
 *  com.bytedance.sdk.openadsdk.component.reward.a.c
 *  com.bytedance.sdk.openadsdk.component.reward.a.f
 *  com.bytedance.sdk.openadsdk.component.reward.a.g
 *  com.bytedance.sdk.openadsdk.component.reward.a.j
 *  com.bytedance.sdk.openadsdk.component.reward.a.l
 *  com.bytedance.sdk.openadsdk.component.reward.b.b
 *  com.bytedance.sdk.openadsdk.component.reward.b.f
 *  com.bytedance.sdk.openadsdk.component.reward.view.RewardFullBaseLayout
 *  com.bytedance.sdk.openadsdk.component.reward.view.c
 *  com.bytedance.sdk.openadsdk.core.g.d
 *  com.bytedance.sdk.openadsdk.j.b
 *  com.bytedance.sdk.openadsdk.multipro.aidl.a.a
 *  com.bytedance.sdk.openadsdk.n.a.e
 *  com.bytedance.sdk.openadsdk.utils.b
 *  com.safedk.android.analytics.brandsafety.DetectTouchUtils
 *  com.safedk.android.utils.Logger
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.RuntimeException
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.concurrent.atomic.AtomicBoolean
 */
package com.bytedance.sdk.openadsdk.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.utils.x;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.IListenerManager;
import com.bytedance.sdk.openadsdk.activity.TTBaseActivity;
import com.bytedance.sdk.openadsdk.activity.TTFullScreenExpressVideoActivity;
import com.bytedance.sdk.openadsdk.activity.TTRewardExpressVideoActivity;
import com.bytedance.sdk.openadsdk.b.b;
import com.bytedance.sdk.openadsdk.b.c;
import com.bytedance.sdk.openadsdk.component.reward.a.f;
import com.bytedance.sdk.openadsdk.component.reward.a.g;
import com.bytedance.sdk.openadsdk.component.reward.a.h;
import com.bytedance.sdk.openadsdk.component.reward.a.i;
import com.bytedance.sdk.openadsdk.component.reward.a.j;
import com.bytedance.sdk.openadsdk.component.reward.a.l;
import com.bytedance.sdk.openadsdk.component.reward.a.m;
import com.bytedance.sdk.openadsdk.component.reward.view.RewardFullBaseLayout;
import com.bytedance.sdk.openadsdk.core.g.d;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.j.b;
import com.bytedance.sdk.openadsdk.multipro.aidl.a.a;
import com.bytedance.sdk.openadsdk.n.a.e;
import com.bytedance.sdk.openadsdk.utils.ad;
import com.bytedance.sdk.openadsdk.utils.t;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.utils.Logger;
import java.util.concurrent.atomic.AtomicBoolean;

public abstract class TTBaseVideoActivity
extends TTBaseActivity
implements x.a,
com.bytedance.sdk.openadsdk.core.video.c.b,
com.bytedance.sdk.openadsdk.core.video.c.c {
    public final String a;
    com.bytedance.sdk.openadsdk.component.reward.a.a b;
    protected com.bytedance.sdk.openadsdk.component.reward.b.b c;
    final x d;
    protected IListenerManager e;
    int f;
    boolean g;
    int h;
    public boolean i;
    protected com.bytedance.sdk.openadsdk.i.e j;
    private boolean k;
    private int l;
    private long m;
    private final AtomicBoolean n;

    public TTBaseVideoActivity() {
        String string = this.o() ? "rewarded_video" : "fullscreen_interstitial_ad";
        this.a = string;
        this.d = new x(Looper.getMainLooper(), this);
        this.k = false;
        this.l = 0;
        this.h = 1;
        this.i = true;
        this.n = new AtomicBoolean(false);
        this.j = new com.bytedance.sdk.openadsdk.i.e(){

            @Override
            public void a() {
                TTBaseVideoActivity.this.j();
            }
        };
    }

    private void a(q q2, Bundle bundle) {
        com.bytedance.sdk.openadsdk.component.reward.b.b b2;
        com.bytedance.sdk.openadsdk.component.reward.a.a a2;
        this.b = a2 = new com.bytedance.sdk.openadsdk.component.reward.a.a(this, this.d, q2);
        com.bytedance.sdk.openadsdk.component.reward.a.b.a((com.bytedance.sdk.openadsdk.component.reward.a.a)a2, (Intent)this.getIntent(), (Bundle)bundle);
        Intent intent = this.getIntent();
        if (intent != null) {
            this.a(intent);
            q2.a(intent.getLongExtra("start_show_time", 0L));
        }
        if (bundle != null && this.b.p) {
            this.a();
        }
        this.c = b2 = com.bytedance.sdk.openadsdk.component.reward.b.f.a((com.bytedance.sdk.openadsdk.component.reward.a.a)this.b);
        this.b.Y = b2;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("init: mAdType = ");
        stringBuilder.append((Object)this.c);
        com.bytedance.sdk.component.utils.l.b("TTAD.BVA", stringBuilder.toString());
    }

    private void s() {
        this.setContentView((View)this.b.U);
        this.b.U.a(this.c);
        this.c.a((com.bytedance.sdk.openadsdk.core.video.c.b)this, this.d);
        this.c.l();
    }

    private void t() {
        this.c.a(this.j);
        this.f = (int)this.b.G.A();
        this.n();
        this.f();
        if (this.b.a.au() != null && this.b.a.au().a() != null) {
            this.b.a.au().a().a(0L);
        }
    }

    private boolean u() {
        if (this.b.u.get() && this.b.s) {
            return false;
        }
        if (!(this instanceof TTFullScreenExpressVideoActivity) && !(this instanceof TTRewardExpressVideoActivity)) {
            return true;
        }
        return this.b.u.get();
    }

    protected IListenerManager a(int n2) {
        if (this.e == null) {
            this.e = a.asInterface((IBinder)com.bytedance.sdk.openadsdk.multipro.aidl.a.a().a(n2));
        }
        return this.e;
    }

    protected abstract void a();

    protected void a(Intent intent) {
    }

    @Override
    public void a(Bundle bundle) {
    }

    @Override
    public void a(Message message) {
        com.bytedance.sdk.openadsdk.component.reward.b.b b2 = this.c;
        if (b2 == null) {
            return;
        }
        b2.a(message);
    }

    public void a(boolean bl, int n2) {
        this.a(bl, false, n2);
    }

    public void a(boolean bl, boolean bl2, int n2) {
        com.bytedance.sdk.openadsdk.component.reward.b.b b2 = this.c;
        if (b2 == null) {
            return;
        }
        b2.a(bl, bl2, false, n2);
    }

    @Override
    public void b() {
        if (this.b.y.getAndSet(true) && !com.bytedance.sdk.openadsdk.core.model.t.k(this.b.a)) {
            return;
        }
        this.b.L.a();
    }

    @Override
    public void c() {
        com.bytedance.sdk.openadsdk.component.reward.b.b b2 = this.c;
        if (b2 == null) {
            return;
        }
        b2.n();
    }

    @Override
    public void d() {
        this.b.G.B();
    }

    @Override
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        DetectTouchUtils.activityOnTouch((String)"com.bytedance.sdk.openadsdk", (MotionEvent)motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public View e() {
        return this.b.G.C();
    }

    protected void f() {
        if (com.bytedance.sdk.openadsdk.core.model.t.k(this.b.a)) {
            this.a(false, b.a.c);
            return;
        }
        com.bytedance.sdk.openadsdk.component.reward.b.b b2 = this.c;
        if (b2 != null) {
            b2.a(this.b.T.f());
            this.c.z();
        }
    }

    public void finish() {
        super.finish();
        if (this.m > 0L) {
            b.a().a(SystemClock.elapsedRealtime() - this.m, this.getLocalClassName());
        }
        if (this.b == null) {
            return;
        }
        if (t.e()) {
            ad.b(this);
        }
        if (com.bytedance.sdk.openadsdk.core.model.t.b(this.b.a) && !this.b.u.get()) {
            ApmHelper.reportCustomError("invalid finish", "playable", (Throwable)new RuntimeException());
        }
    }

    @Override
    public final void g() {
        if (!this.n.compareAndSet(false, true)) {
            return;
        }
        this.h();
    }

    protected abstract void h();

    @Override
    public void i() {
    }

    public void j() {
    }

    protected void k() {
        if (!this.p()) {
            return;
        }
        if (this.k) {
            return;
        }
        this.k = true;
        this.getWindow().getDecorView().post(new Runnable(){

            public void run() {
                f f2 = TTBaseVideoActivity.this.b.M;
                float[] arrf = TTBaseVideoActivity.this.b.K.a(TTBaseVideoActivity.this.h);
                TTBaseVideoActivity tTBaseVideoActivity = TTBaseVideoActivity.this;
                f2.a(arrf, (com.bytedance.sdk.openadsdk.core.video.c.b)tTBaseVideoActivity, tTBaseVideoActivity.c);
            }
        });
    }

    protected void l() {
        Message message = new Message();
        message.what = 400;
        if (this.o()) {
            this.c(10000);
        }
        this.d.sendMessageDelayed(message, 2000L);
    }

    protected void m() {
        this.d.removeMessages(400);
    }

    protected abstract void n();

    public abstract boolean o();

    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        com.bytedance.sdk.openadsdk.component.reward.a.a a2 = this.b;
        if (a2 == null) {
            return;
        }
        a2.K.a();
    }

    public void onBackPressed() {
        com.bytedance.sdk.openadsdk.component.reward.b.b b2;
        if (this.b != null && (b2 = this.c) != null) {
            b2.w();
            return;
        }
        super.onBackPressed();
    }

    protected void onCreate(Bundle bundle) {
        Logger.d((String)"Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/activity/TTBaseVideoActivity;->onCreate(Landroid/os/Bundle;)V");
        this.getIntent();
        this.safedk_TTBaseVideoActivity_onCreate_c202a34178f2f7890561d378fd4a5a95(bundle);
    }

    protected void onDestroy() {
        super.onDestroy();
        com.bytedance.sdk.openadsdk.component.reward.a.a a2 = this.b;
        if (a2 != null) {
            if (this.c == null) {
                return;
            }
            if (a2.r > 0L && this.b.x.get()) {
                c.a(String.valueOf((long)(SystemClock.elapsedRealtime() - this.b.r)), this.b.a, this.a, this.b.G.a());
                this.b.r = 0L;
            }
            this.b.N.b();
            this.d.removeCallbacksAndMessages(null);
            this.c.v();
            e.a((q)this.b.a);
        }
    }

    protected void onPause() {
        super.onPause();
        com.bytedance.sdk.openadsdk.component.reward.b.b b2 = this.c;
        if (b2 == null) {
            return;
        }
        b2.t();
    }

    @Override
    protected void onResume() {
        com.bytedance.sdk.component.utils.l.b("TTAD.BVA", "onResume: ");
        super.onResume();
        if (this.b != null) {
            com.bytedance.sdk.openadsdk.component.reward.b.b b2 = this.c;
            if (b2 == null) {
                return;
            }
            b2.r();
            this.b.e = true;
            this.b.K.b(this.d);
            if (this.u()) {
                this.b.R.a(this.b.a.an());
            }
            this.b.T.o();
            this.b.Q.s();
            this.b.I.l();
            if (this.c.b()) {
                this.b.G.a(this.c);
                l l2 = this.b.G;
                boolean bl = this.l != 0;
                l2.a(false, (com.bytedance.sdk.openadsdk.core.video.c.b)this, bl);
            }
            this.l = 1 + this.l;
            this.k();
            if (this.b.J != null) {
                this.b.J.g();
            }
            this.b.K.a(this.d);
            this.c.s();
        }
    }

    protected void onSaveInstanceState(Bundle bundle) {
        com.bytedance.sdk.openadsdk.component.reward.a.a a2 = this.b;
        if (a2 == null) {
            super.onSaveInstanceState(bundle);
            return;
        }
        com.bytedance.sdk.openadsdk.component.reward.a.b.a((com.bytedance.sdk.openadsdk.component.reward.a.a)a2, (Bundle)bundle);
        super.onSaveInstanceState(bundle);
    }

    protected void onStart() {
        super.onStart();
        com.bytedance.sdk.openadsdk.component.reward.a.a a2 = this.b;
        if (a2 == null) {
            return;
        }
        a2.Q.D();
        com.bytedance.sdk.openadsdk.utils.c.a(this, this.b.a);
    }

    protected void onStop() {
        super.onStop();
        com.bytedance.sdk.openadsdk.component.reward.b.b b2 = this.c;
        if (b2 == null) {
            return;
        }
        b2.u();
    }

    public void onWindowFocusChanged(boolean bl) {
        com.bytedance.sdk.openadsdk.component.reward.a.a a2;
        super.onWindowFocusChanged(bl);
        com.bytedance.sdk.openadsdk.component.reward.a.a a3 = this.b;
        if (a3 != null && a3.L != null) {
            this.b.L.b(bl);
            this.b.L.c(bl);
        }
        if ((a2 = this.b) != null && a2.Y instanceof com.bytedance.sdk.openadsdk.component.reward.b.e) {
            ((com.bytedance.sdk.openadsdk.component.reward.b.e)this.b.Y).b(bl);
        }
    }

    public boolean p() {
        return false;
    }

    public boolean q() {
        return false;
    }

    protected void safedk_TTBaseVideoActivity_onCreate_c202a34178f2f7890561d378fd4a5a95(Bundle bundle) {
        super.onCreate(bundle);
        o.a(this.getApplicationContext());
        if (!com.bytedance.sdk.openadsdk.core.l.e()) {
            this.finish();
            return;
        }
        q q2 = com.bytedance.sdk.openadsdk.component.reward.a.b.a((Intent)this.getIntent(), (Bundle)bundle, (com.bytedance.sdk.openadsdk.core.video.c.b)this);
        if (q2 == null) {
            this.finish();
            return;
        }
        com.bytedance.sdk.openadsdk.utils.b.a((q)q2);
        this.h = q2.ak();
        this.a(q2, bundle);
        try {
            this.s();
        }
        catch (Throwable throwable) {
            com.bytedance.sdk.component.utils.l.c("TTAD.BVA", "onCreate: ", throwable);
            this.i = false;
            c.b();
            this.finish();
            return;
        }
        this.t();
        this.m = SystemClock.elapsedRealtime();
    }

}

