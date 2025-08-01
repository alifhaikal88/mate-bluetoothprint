/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.Context
 *  android.graphics.Color
 *  android.graphics.drawable.AnimatedVectorDrawable
 *  android.graphics.drawable.Drawable
 *  android.net.Uri
 *  android.os.StrictMode
 *  android.os.StrictMode$ThreadPolicy
 *  android.os.SystemClock
 *  android.view.View
 *  android.view.View$OnClickListener
 *  android.view.ViewGroup
 *  android.widget.ImageView
 *  android.widget.ImageView$ScaleType
 *  com.applovin.adview.AppLovinAdView
 *  com.applovin.impl.adview.activity.b.a
 *  com.applovin.impl.adview.b
 *  com.applovin.impl.adview.j
 *  com.applovin.impl.adview.j$a
 *  com.applovin.impl.sdk.b.b
 *  com.applovin.impl.sdk.c.b
 *  com.applovin.impl.sdk.e.ac
 *  com.applovin.impl.sdk.e.d
 *  com.applovin.impl.sdk.e.r
 *  com.applovin.impl.sdk.e.r$b
 *  com.applovin.impl.sdk.o
 *  com.applovin.impl.sdk.utils.w
 *  com.applovin.sdk.AppLovinAdClickListener
 *  com.applovin.sdk.AppLovinAdDisplayListener
 *  com.applovin.sdk.R
 *  com.applovin.sdk.R$drawable
 *  com.safedk.android.internal.special.SpecialsBridge
 *  java.lang.Boolean
 *  java.lang.Double
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.ArrayList
 *  java.util.List
 *  java.util.Map
 *  java.util.concurrent.TimeUnit
 *  java.util.concurrent.atomic.AtomicBoolean
 */
package com.applovin.impl.adview.activity.b;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.StrictMode;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.applovin.adview.AppLovinAdView;
import com.applovin.impl.adview.b;
import com.applovin.impl.adview.j;
import com.applovin.impl.adview.n;
import com.applovin.impl.adview.v;
import com.applovin.impl.sdk.a.d;
import com.applovin.impl.sdk.ad.e;
import com.applovin.impl.sdk.e.ac;
import com.applovin.impl.sdk.e.r;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.h;
import com.applovin.impl.sdk.utils.w;
import com.applovin.impl.sdk.y;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdClickListener;
import com.applovin.sdk.AppLovinAdDisplayListener;
import com.applovin.sdk.AppLovinAdVideoPlaybackListener;
import com.applovin.sdk.R;
import com.iab.omid.library.applovin.adsession.FriendlyObstructionPurpose;
import com.safedk.android.internal.special.SpecialsBridge;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

public class g
extends com.applovin.impl.adview.activity.b.a
implements com.applovin.impl.adview.g {
    private final ImageView A;
    private final com.applovin.impl.adview.a B;
    private final boolean C;
    private double D;
    private double E;
    private final AtomicBoolean F;
    private final AtomicBoolean G;
    private boolean H;
    private long I;
    private long J;
    private final com.applovin.impl.adview.activity.a.d y;
    private final n z;

    public g(e e2, Activity activity, Map<String, Object> map, o o2, AppLovinAdClickListener appLovinAdClickListener, AppLovinAdDisplayListener appLovinAdDisplayListener, AppLovinAdVideoPlaybackListener appLovinAdVideoPlaybackListener) {
        boolean bl;
        super(e2, activity, map, o2, appLovinAdClickListener, appLovinAdDisplayListener, appLovinAdVideoPlaybackListener);
        this.y = new com.applovin.impl.adview.activity.a.d(this.a, this.e, this.b);
        this.C = bl = this.a.f();
        this.F = new AtomicBoolean();
        this.G = new AtomicBoolean();
        this.H = w.c((o)this.b);
        this.I = -2L;
        this.J = 0L;
        a a2 = new a();
        if (e2.r() >= 0L) {
            n n2;
            this.z = n2 = new n(e2.x(), activity);
            n2.setVisibility(8);
            n2.setOnClickListener((View.OnClickListener)a2);
        } else {
            this.z = null;
        }
        if (g.a(this.H, o2)) {
            ImageView imageView;
            this.A = imageView = new ImageView((Context)activity);
            imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            imageView.setClickable(true);
            imageView.setOnClickListener((View.OnClickListener)a2);
            this.d(this.H);
        } else {
            this.A = null;
        }
        if (bl) {
            com.applovin.impl.adview.a a3;
            this.B = a3 = new com.applovin.impl.adview.a((Context)activity, (Integer)o2.a(com.applovin.impl.sdk.c.b.cY), 16842874);
            a3.setColor(Color.parseColor((String)"#75FFFFFF"));
            a3.setBackgroundColor(Color.parseColor((String)"#00000000"));
            a3.setVisibility(8);
            return;
        }
        this.B = null;
    }

    private void B() {
        if (this.G.compareAndSet(false, true)) {
            this.a(this.z, this.a.r(), new Runnable(){

                public void run() {
                    g.this.I = -1L;
                    g.this.J = SystemClock.elapsedRealtime();
                }
            });
        }
    }

    private static boolean a(boolean bl, o o2) {
        if (!((Boolean)o2.a(com.applovin.impl.sdk.c.b.cN)).booleanValue()) {
            return false;
        }
        if (((Boolean)o2.a(com.applovin.impl.sdk.c.b.cO)).booleanValue()) {
            if (bl) {
                return true;
            }
            return (Boolean)o2.a(com.applovin.impl.sdk.c.b.cQ);
        }
        return true;
    }

    private void d(boolean bl) {
        int n2;
        Activity activity;
        AnimatedVectorDrawable animatedVectorDrawable;
        if (h.d() && (animatedVectorDrawable = (AnimatedVectorDrawable)(activity = this.e).getDrawable(n2 = bl ? R.drawable.applovin_ic_unmute_to_mute : R.drawable.applovin_ic_mute_to_unmute)) != null) {
            this.A.setScaleType(ImageView.ScaleType.FIT_XY);
            this.A.setImageDrawable((Drawable)animatedVectorDrawable);
            animatedVectorDrawable.start();
            return;
        }
        Uri uri = bl ? this.a.aJ() : this.a.aK();
        StrictMode.ThreadPolicy threadPolicy = StrictMode.allowThreadDiskReads();
        this.A.setImageURI(uri);
        StrictMode.setThreadPolicy((StrictMode.ThreadPolicy)threadPolicy);
    }

    protected void A() {
        this.H = true ^ this.H;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("javascript:al_setVideoMuted(");
        stringBuilder.append(this.H);
        stringBuilder.append(");");
        this.b(stringBuilder.toString());
        this.d(this.H);
        this.a(this.H, 0L);
    }

    public void a() {
        if (y.a()) {
            this.c.b("AppLovinFullscreenActivity", "Continue video from prompt - will resume in onWindowFocusChanged(true) when alert dismisses");
        }
    }

    @Override
    public void a(double d2) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("javascript:al_setVideoMuted(");
        stringBuilder.append(this.H);
        stringBuilder.append(");");
        this.b(stringBuilder.toString());
        com.applovin.impl.adview.a a2 = this.B;
        if (a2 != null) {
            a2.b();
        }
        if (this.z != null) {
            this.B();
        }
        this.f.getController().m();
        this.E = d2;
        this.v();
        if (this.a.ar()) {
            this.w.a(this.a, null);
        }
    }

    public void a(long l2) {
    }

    public void a(ViewGroup viewGroup) {
        this.y.a(this.A, this.z, this.h, this.B, this.g, this.f, viewGroup);
        this.f.getController().a((com.applovin.impl.adview.g)this);
        this.a(false);
        com.applovin.impl.adview.a a2 = this.B;
        if (a2 != null) {
            a2.a();
        }
        if (this.g != null) {
            this.g.a();
        }
        SpecialsBridge.appLovinAdViewRenderAd((AppLovinAdView)this.f, (AppLovinAd)this.a);
        if (this.z != null) {
            this.b.G().a((com.applovin.impl.sdk.e.d)new ac(this.b, "scheduleSkipButton", new Runnable(){

                public void run() {
                    g.this.B();
                }
            }), r.b.a, this.a.s(), true);
        }
        this.b.G().a((com.applovin.impl.sdk.e.d)new ac(this.b, "updateMainViewOM", new Runnable(){

            public void run() {
                ArrayList arrayList = new ArrayList();
                if (g.this.h != null) {
                    arrayList.add((Object)new d((View)g.this.h, FriendlyObstructionPurpose.CLOSE_AD, "close button"));
                }
                if (g.this.g != null && g.this.g.b()) {
                    arrayList.add((Object)new d(g.this.g, FriendlyObstructionPurpose.NOT_VISIBLE, g.this.g.getIdentifier()));
                }
                g.this.a.o().a((View)g.this.f, (List<d>)arrayList);
            }
        }), r.b.a, 500L);
        super.b(this.H);
    }

    public void b() {
        if (y.a()) {
            this.c.b("AppLovinFullscreenActivity", "Skipping video from prompt");
        }
        this.y();
    }

    @Override
    public void b(double d2) {
        this.D = d2;
    }

    @Override
    public void c() {
        com.applovin.impl.adview.a a2 = this.B;
        if (a2 != null) {
            a2.b();
        }
    }

    public void d() {
        this.a(null);
    }

    public void e() {
    }

    @Override
    public void g_() {
        this.z();
    }

    public void h() {
        this.n();
        super.h();
    }

    @Override
    public void h_() {
        com.applovin.impl.adview.a a2 = this.B;
        if (a2 != null) {
            a2.a();
        }
    }

    protected void n() {
        super.a((int)this.D, this.C, this.s(), this.I);
    }

    protected boolean s() {
        return this.D >= (double)this.a.T();
    }

    protected boolean t() {
        return this.u() && !this.s();
    }

    /*
     * Enabled aggressive block sorting
     */
    protected void v() {
        block4 : {
            long l2;
            block6 : {
                long l3;
                block7 : {
                    long l4;
                    block9 : {
                        com.applovin.impl.sdk.ad.a a2;
                        block8 : {
                            block5 : {
                                long l5 = this.a.ai();
                                if (l5 < (l3 = 0L) && this.a.aj() < 0) break block4;
                                if (this.a.ai() < l3) break block5;
                                l2 = this.a.ai();
                                break block6;
                            }
                            a2 = (com.applovin.impl.sdk.ad.a)this.a;
                            if (this.E > 0.0) {
                                l3 += TimeUnit.SECONDS.toMillis((long)this.E);
                            }
                            if (!a2.ak()) break block7;
                            int n2 = (int)((com.applovin.impl.sdk.ad.a)this.a).l();
                            if (n2 <= 0) break block8;
                            l4 = TimeUnit.SECONDS.toMillis((long)n2);
                            break block9;
                        }
                        int n3 = (int)a2.t();
                        if (n3 <= 0) break block7;
                        l4 = TimeUnit.SECONDS.toMillis((long)n3);
                    }
                    l3 += l4;
                }
                double d2 = l3;
                double d3 = this.a.aj();
                Double.isNaN((double)d3);
                double d4 = d3 / 100.0;
                Double.isNaN((double)d2);
                l2 = (long)(d2 * d4);
            }
            this.b(l2);
        }
    }

    public void x() {
        super.x();
        this.y.a(this.i);
        this.k = SystemClock.elapsedRealtime();
        this.D = 100.0;
    }

    public void y() {
        this.I = SystemClock.elapsedRealtime() - this.J;
        if (y.a()) {
            y y2 = this.c;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Skipping video with skip time: ");
            stringBuilder.append(this.I);
            stringBuilder.append("ms");
            y2.b("AppLovinFullscreenActivity", stringBuilder.toString());
        }
        this.d.f();
        this.p = 1 + this.p;
        if (this.a.y()) {
            this.h();
            return;
        }
        this.z();
    }

    public void z() {
        if (this.F.compareAndSet(false, true)) {
            com.applovin.impl.adview.a a2;
            ImageView imageView;
            if (y.a()) {
                this.c.b("AppLovinFullscreenActivity", "Showing postitial...");
            }
            this.b("javascript:al_showPostitial();");
            n n2 = this.z;
            if (n2 != null) {
                n2.setVisibility(8);
            }
            if ((imageView = this.A) != null) {
                imageView.setVisibility(8);
            }
            if ((a2 = this.B) != null) {
                a2.b();
            }
            if (this.h != null) {
                if (this.a.t() >= 0L) {
                    this.a(this.h, this.a.t(), new Runnable(){

                        public void run() {
                            g.this.k = SystemClock.elapsedRealtime();
                        }
                    });
                } else {
                    this.h.setVisibility(0);
                }
            }
            this.f.getController().n();
            this.w();
        }
    }

    private class a
    implements View.OnClickListener {
        private a() {
        }

        public void onClick(View view) {
            if (view == g.this.z) {
                if (g.this.t()) {
                    g.this.q();
                    g.this.w.b();
                    return;
                }
                g.this.y();
                return;
            }
            if (view == g.this.A) {
                g.this.A();
                return;
            }
            if (y.a()) {
                y y2 = g.this.c;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unhandled click on widget: ");
                stringBuilder.append((Object)view);
                y2.e("AppLovinFullscreenActivity", stringBuilder.toString());
            }
        }
    }

}

