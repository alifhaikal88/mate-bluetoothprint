/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.app.AlertDialog
 *  android.content.Intent
 *  android.content.res.Configuration
 *  android.graphics.Rect
 *  android.media.MediaPlayer
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.os.Bundle
 *  android.view.MotionEvent
 *  android.view.View
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.view.ViewParent
 *  android.view.Window
 *  android.widget.FrameLayout
 *  android.widget.FrameLayout$LayoutParams
 *  com.adcolony.sdk.AdColonyAdView
 *  com.adcolony.sdk.AdColonyAdViewActivity
 *  com.adcolony.sdk.AdColonyAppOptions
 *  com.adcolony.sdk.AdColonyInterstitial
 *  com.adcolony.sdk.a1
 *  com.adcolony.sdk.c0
 *  com.adcolony.sdk.d
 *  com.adcolony.sdk.f1
 *  com.adcolony.sdk.h0
 *  com.adcolony.sdk.j0
 *  com.adcolony.sdk.k
 *  com.adcolony.sdk.p0
 *  com.adcolony.sdk.z0
 *  com.iab.omid.library.adcolony.adsession.AdSession
 *  com.safedk.android.analytics.brandsafety.DetectTouchUtils
 *  com.safedk.android.utils.Logger
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.String
 *  java.util.ArrayList
 *  java.util.HashMap
 *  java.util.Iterator
 *  java.util.Map
 *  java.util.Map$Entry
 *  java.util.Set
 *  java.util.concurrent.ConcurrentHashMap
 */
package com.adcolony.sdk;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.media.MediaPlayer;
import android.os.Build;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.widget.FrameLayout;
import com.adcolony.sdk.AdColonyAdView;
import com.adcolony.sdk.AdColonyAdViewActivity;
import com.adcolony.sdk.AdColonyAppOptions;
import com.adcolony.sdk.AdColonyInterstitial;
import com.adcolony.sdk.AdColonyInterstitialActivity;
import com.adcolony.sdk.a1;
import com.adcolony.sdk.c;
import com.adcolony.sdk.c0;
import com.adcolony.sdk.d;
import com.adcolony.sdk.f1;
import com.adcolony.sdk.h0;
import com.adcolony.sdk.j0;
import com.adcolony.sdk.k;
import com.adcolony.sdk.p0;
import com.adcolony.sdk.q;
import com.adcolony.sdk.r;
import com.adcolony.sdk.t0;
import com.adcolony.sdk.z0;
import com.iab.omid.library.adcolony.adsession.AdSession;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

class b
extends Activity {
    c a;
    int b = -1;
    int c;
    boolean d;
    boolean e;
    boolean f;
    boolean g;
    boolean h;
    boolean i;

    b() {
    }

    void a() {
        Rect rect;
        c c2;
        k k2 = com.adcolony.sdk.a.b();
        if (this.a == null) {
            this.a = k2.l();
        }
        if ((c2 = this.a) == null) {
            return;
        }
        c2.d(false);
        if (z0.g()) {
            this.a.d(true);
        }
        if ((rect = this.g ? k2.n().x() : k2.n().w()).width() > 0 && rect.height() > 0) {
            f1 f12 = c0.b();
            f1 f13 = c0.b();
            float f2 = k2.n().s();
            c0.b((f1)f13, (String)"width", (int)((int)((float)rect.width() / f2)));
            c0.b((f1)f13, (String)"height", (int)((int)((float)rect.height() / f2)));
            c0.b((f1)f13, (String)"app_orientation", (int)z0.d((String)z0.f()));
            c0.b((f1)f13, (String)"x", (int)0);
            c0.b((f1)f13, (String)"y", (int)0);
            c0.a((f1)f13, (String)"ad_session_id", (String)this.a.a());
            c0.b((f1)f12, (String)"screen_width", (int)rect.width());
            c0.b((f1)f12, (String)"screen_height", (int)rect.height());
            c0.a((f1)f12, (String)"ad_session_id", (String)this.a.a());
            c0.b((f1)f12, (String)"id", (int)this.a.c());
            this.a.setLayoutParams((ViewGroup.LayoutParams)new FrameLayout.LayoutParams(rect.width(), rect.height()));
            this.a.b(rect.width());
            this.a.a(rect.height());
            new h0("MRAID.on_size_change", this.a.k(), f13).c();
            new h0("AdContainer.on_orientation_change", this.a.k(), f12).c();
        }
    }

    void a(int n2) {
        if (n2 != 0) {
            if (n2 != 1) {
                this.setRequestedOrientation(4);
            } else {
                this.setRequestedOrientation(6);
            }
        } else {
            this.setRequestedOrientation(7);
        }
        this.b = n2;
    }

    void a(h0 h02) {
        int n2 = c0.d((f1)h02.a(), (String)"status");
        if (n2 != 5 && n2 != 0 && n2 != 6 && n2 != 1 || this.d) {
            return;
        }
        k k2 = com.adcolony.sdk.a.b();
        r r2 = k2.o();
        k2.d(h02);
        if (r2.a() != null) {
            r2.a().dismiss();
            r2.a((AlertDialog)null);
        }
        if (!this.f) {
            this.finish();
        }
        this.d = true;
        ((ViewGroup)this.getWindow().getDecorView()).removeAllViews();
        k2.e(false);
        f1 f12 = c0.b();
        c0.a((f1)f12, (String)"id", (String)this.a.a());
        new h0("AdSession.on_close", this.a.k(), f12).c();
        k2.a(null);
        k2.a(null);
        k2.a(null);
        com.adcolony.sdk.a.b().c().f().remove((Object)this.a.a());
    }

    void a(boolean bl) {
        Iterator iterator = this.a.m().entrySet().iterator();
        while (iterator.hasNext() && !this.isFinishing()) {
            a1 a12 = (a1)((Map.Entry)iterator.next()).getValue();
            if (a12.f() || !a12.b().isPlaying()) continue;
            a12.h();
        }
        AdColonyInterstitial adColonyInterstitial = com.adcolony.sdk.a.b().j();
        if (adColonyInterstitial != null && adColonyInterstitial.i() && adColonyInterstitial.e().c() != null && bl && this.h) {
            adColonyInterstitial.e().a("pause");
        }
    }

    void b(boolean bl) {
        Iterator iterator = this.a.m().entrySet().iterator();
        while (iterator.hasNext()) {
            a1 a12 = (a1)((Map.Entry)iterator.next()).getValue();
            if (a12.f() || a12.b().isPlaying() || com.adcolony.sdk.a.b().o().b()) continue;
            a12.i();
        }
        AdColonyInterstitial adColonyInterstitial = com.adcolony.sdk.a.b().j();
        if (adColonyInterstitial != null && adColonyInterstitial.i() && adColonyInterstitial.e().c() != null && (!bl || !this.h) && this.i) {
            adColonyInterstitial.e().a("resume");
        }
    }

    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        DetectTouchUtils.activityOnTouch((String)"com.jirbo.adcolony", (MotionEvent)motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    public void onBackPressed() {
        f1 f12 = c0.b();
        c0.a((f1)f12, (String)"id", (String)this.a.a());
        new h0("AdSession.on_back_button", this.a.k(), f12).c();
    }

    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (this instanceof AdColonyInterstitialActivity) {
            this.a();
            return;
        }
        ((AdColonyAdViewActivity)this).c();
    }

    public void onCreate(Bundle bundle) {
        Logger.d((String)"AdColony|SafeDK: Execution> Lcom/adcolony/sdk/b;->onCreate(Landroid/os/Bundle;)V");
        this.getIntent();
        this.safedk_b_onCreate_db57db6e23623f26941a80927eadd85f(bundle);
    }

    public void onDestroy() {
        super.onDestroy();
        if (com.adcolony.sdk.a.d()) {
            if (this.a == null) {
                return;
            }
            if (!(this.d || Build.VERSION.SDK_INT >= 24 && z0.g() || this.a.q())) {
                f1 f12 = c0.b();
                c0.a((f1)f12, (String)"id", (String)this.a.a());
                new h0("AdSession.on_error", this.a.k(), f12).c();
                this.f = true;
            }
        }
    }

    public void onPause() {
        super.onPause();
        this.a(this.e);
        this.e = false;
    }

    public void onResume() {
        super.onResume();
        this.a();
        this.b(this.e);
        this.e = true;
        this.i = true;
    }

    public void onWindowFocusChanged(boolean bl) {
        if (bl && this.e) {
            com.adcolony.sdk.a.b().x().b(true);
            this.b(this.e);
            this.h = true;
            return;
        }
        if (!bl && this.e) {
            com.adcolony.sdk.a.b().x().a(true);
            this.a(this.e);
            this.h = false;
        }
    }

    public void safedk_b_onCreate_db57db6e23623f26941a80927eadd85f(Bundle bundle) {
        super.onCreate(bundle);
        if (com.adcolony.sdk.a.d() && com.adcolony.sdk.a.b().l() != null) {
            ViewParent viewParent;
            c c2;
            boolean bl;
            k k2 = com.adcolony.sdk.a.b();
            this.f = false;
            this.a = c2 = k2.l();
            c2.d(false);
            if (z0.g()) {
                this.a.d(true);
            }
            this.a.a();
            this.c = this.a.k();
            this.g = bl = k2.u().getMultiWindowEnabled();
            if (bl) {
                this.getWindow().addFlags(2048);
                this.getWindow().clearFlags(1024);
            } else {
                this.getWindow().addFlags(1024);
                this.getWindow().clearFlags(2048);
            }
            this.requestWindowFeature(1);
            this.getWindow().getDecorView().setBackgroundColor(-16777216);
            if (k2.u().getKeepScreenOn()) {
                this.getWindow().addFlags(128);
            }
            if ((viewParent = this.a.getParent()) != null) {
                ((ViewGroup)viewParent).removeView((View)this.a);
            }
            this.setContentView((View)this.a);
            this.a.i().add((Object)com.adcolony.sdk.a.a("AdSession.finish_fullscreen_ad", new j0(){

                public void a(h0 h02) {
                    b.this.a(h02);
                }
            }, true));
            this.a.j().add((Object)"AdSession.finish_fullscreen_ad");
            this.a(this.b);
            if (!this.a.o()) {
                f1 f12 = c0.b();
                c0.a((f1)f12, (String)"id", (String)this.a.a());
                c0.b((f1)f12, (String)"screen_width", (int)this.a.d());
                c0.b((f1)f12, (String)"screen_height", (int)this.a.b());
                new h0("AdSession.on_fullscreen_ad_started", this.a.k(), f12).c();
                this.a.e(true);
                return;
            }
            this.a();
            return;
        }
        this.finish();
    }

}

