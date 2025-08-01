/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.os.SystemClock
 *  android.view.View
 *  android.view.ViewGroup
 *  com.applovin.adview.AppLovinAdView
 *  com.applovin.impl.adview.activity.a.b
 *  com.applovin.impl.adview.activity.b.a
 *  com.applovin.impl.sdk.ad.a
 *  com.applovin.impl.sdk.e.ac
 *  com.applovin.impl.sdk.e.d
 *  com.applovin.impl.sdk.e.r
 *  com.applovin.impl.sdk.e.r$b
 *  com.applovin.impl.sdk.o
 *  com.applovin.impl.sdk.utils.f
 *  com.applovin.impl.sdk.utils.w
 *  com.applovin.sdk.AppLovinAdClickListener
 *  com.applovin.sdk.AppLovinAdDisplayListener
 *  com.applovin.sdk.AppLovinAdVideoPlaybackListener
 *  com.safedk.android.internal.special.SpecialsBridge
 *  java.lang.Double
 *  java.lang.Math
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
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import com.applovin.adview.AppLovinAdView;
import com.applovin.impl.adview.activity.b.a;
import com.applovin.impl.adview.n;
import com.applovin.impl.adview.v;
import com.applovin.impl.sdk.a.d;
import com.applovin.impl.sdk.ad.e;
import com.applovin.impl.sdk.e.ac;
import com.applovin.impl.sdk.e.r;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.f;
import com.applovin.impl.sdk.utils.w;
import com.applovin.impl.sdk.y;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdClickListener;
import com.applovin.sdk.AppLovinAdDisplayListener;
import com.applovin.sdk.AppLovinAdVideoPlaybackListener;
import com.iab.omid.library.applovin.adsession.FriendlyObstructionPurpose;
import com.safedk.android.internal.special.SpecialsBridge;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

public class b
extends a {
    private long A;
    private final AtomicBoolean B;
    private final com.applovin.impl.adview.activity.a.b y;
    private f z;

    public b(e e2, Activity activity, Map<String, Object> map, o o2, AppLovinAdClickListener appLovinAdClickListener, AppLovinAdDisplayListener appLovinAdDisplayListener, AppLovinAdVideoPlaybackListener appLovinAdVideoPlaybackListener) {
        super(e2, activity, map, o2, appLovinAdClickListener, appLovinAdDisplayListener, appLovinAdVideoPlaybackListener);
        this.y = new com.applovin.impl.adview.activity.a.b(this.a, this.e, this.b);
        this.B = new AtomicBoolean();
    }

    private long c() {
        if (this.a instanceof com.applovin.impl.sdk.ad.a) {
            float f2 = ((com.applovin.impl.sdk.ad.a)this.a).l();
            if (!(f2 > 0.0f)) {
                f2 = this.a.t();
            }
            double d2 = w.b((float)f2);
            double d3 = this.a.U();
            Double.isNaN((double)d3);
            double d4 = d3 / 100.0;
            Double.isNaN((double)d2);
            return (long)(d2 * d4);
        }
        return 0L;
    }

    public void a() {
    }

    public void a(long l2) {
    }

    public void a(ViewGroup viewGroup) {
        this.y.a(this.h, this.g, this.f, viewGroup);
        this.a(false);
        if (this.g != null) {
            this.g.a();
        }
        SpecialsBridge.appLovinAdViewRenderAd((AppLovinAdView)this.f, (AppLovinAd)this.a);
        this.a("javascript:al_onPoststitialShow();", (long)this.a.X());
        if (this.u()) {
            long l2;
            this.A = l2 = this.c();
            if (l2 > 0L) {
                if (y.a()) {
                    y y2 = this.c;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Scheduling timer for ad fully watched in ");
                    stringBuilder.append(this.A);
                    stringBuilder.append("ms...");
                    y2.b("AppLovinFullscreenActivity", stringBuilder.toString());
                }
                this.z = f.a((long)this.A, (o)this.b, (Runnable)new Runnable(){

                    public void run() {
                        if (y.a()) {
                            b.this.c.b("AppLovinFullscreenActivity", "Marking ad as fully watched");
                        }
                        b.this.B.set(true);
                    }
                });
            }
        }
        if (this.h != null) {
            if (this.a.t() >= 0L) {
                this.a(this.h, this.a.t(), new Runnable(){

                    public void run() {
                        b.this.k = SystemClock.elapsedRealtime();
                    }
                });
            } else {
                this.h.setVisibility(0);
            }
        }
        this.v();
        this.b.G().a((com.applovin.impl.sdk.e.d)new ac(this.b, "updateMainViewOM", new Runnable(){

            public void run() {
                ArrayList arrayList = new ArrayList();
                if (b.this.h != null) {
                    arrayList.add((Object)new d((View)b.this.h, FriendlyObstructionPurpose.CLOSE_AD, "close button"));
                }
                if (b.this.g != null && b.this.g.b()) {
                    arrayList.add((Object)new d(b.this.g, FriendlyObstructionPurpose.NOT_VISIBLE, b.this.g.getIdentifier()));
                }
                b.this.a.o().a((View)b.this.f, (List<d>)arrayList);
            }
        }), r.b.a, TimeUnit.SECONDS.toMillis(1L));
        this.w();
        super.b(w.c((o)this.b));
    }

    public void b() {
    }

    public void d() {
        this.a(null);
    }

    public void e() {
    }

    public void h() {
        this.n();
        f f2 = this.z;
        if (f2 != null) {
            f2.a();
            this.z = null;
        }
        super.h();
    }

    protected void n() {
        boolean bl = this.s();
        boolean bl2 = this.u();
        int n2 = 100;
        if (bl2) {
            f f2;
            if (!bl && (f2 = this.z) != null) {
                double d2 = this.A - f2.b();
                double d3 = this.A;
                Double.isNaN((double)d2);
                Double.isNaN((double)d3);
                n2 = (int)Math.min((double)100.0, (double)(100.0 * (d2 / d3)));
            }
            if (y.a()) {
                y y2 = this.c;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Ad engaged at ");
                stringBuilder.append(n2);
                stringBuilder.append("%");
                y2.b("AppLovinFullscreenActivity", stringBuilder.toString());
            }
        }
        super.a(n2, false, bl, -2L);
    }

    protected boolean s() {
        if (this.u()) {
            return this.B.get();
        }
        return true;
    }

    protected boolean t() {
        return false;
    }

    /*
     * Enabled aggressive block sorting
     */
    protected void v() {
        block2 : {
            long l2;
            block4 : {
                long l3;
                block5 : {
                    long l4;
                    block7 : {
                        block6 : {
                            block3 : {
                                long l5 = this.a.ai();
                                if (l5 < (l3 = 0L) && this.a.aj() < 0) break block2;
                                if (this.a.ai() < l3) break block3;
                                l2 = this.a.ai();
                                break block4;
                            }
                            if (!this.a.ak()) break block5;
                            int n2 = (int)((com.applovin.impl.sdk.ad.a)this.a).l();
                            if (n2 <= 0) break block6;
                            l4 = TimeUnit.SECONDS.toMillis((long)n2);
                            break block7;
                        }
                        int n3 = (int)this.a.t();
                        if (n3 <= 0) break block5;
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
        this.B.set(true);
    }

}

