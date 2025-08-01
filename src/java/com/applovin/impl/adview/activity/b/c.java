/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.graphics.PointF
 *  android.net.Uri
 *  android.view.View
 *  android.view.ViewGroup
 *  android.widget.ImageView
 *  android.widget.ProgressBar
 *  com.applovin.exoplayer2.aw
 *  com.applovin.impl.c.f
 *  com.applovin.impl.c.k
 *  com.applovin.impl.c.l
 *  com.applovin.impl.c.m
 *  com.applovin.impl.c.n
 *  com.applovin.impl.sdk.a.g
 *  com.applovin.impl.sdk.o
 *  com.applovin.impl.sdk.utils.w
 *  com.applovin.sdk.AppLovinAdClickListener
 *  com.applovin.sdk.AppLovinAdDisplayListener
 *  java.lang.Double
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.ArrayList
 *  java.util.Collection
 *  java.util.HashSet
 *  java.util.List
 *  java.util.Map
 *  java.util.Set
 *  java.util.concurrent.TimeUnit
 */
package com.applovin.impl.adview.activity.b;

import android.app.Activity;
import android.graphics.PointF;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import com.applovin.exoplayer2.aw;
import com.applovin.exoplayer2.ui.g;
import com.applovin.impl.adview.a;
import com.applovin.impl.adview.activity.b.e;
import com.applovin.impl.adview.h;
import com.applovin.impl.adview.k;
import com.applovin.impl.adview.n;
import com.applovin.impl.adview.v;
import com.applovin.impl.adview.w;
import com.applovin.impl.c.a;
import com.applovin.impl.c.f;
import com.applovin.impl.c.l;
import com.applovin.impl.c.m;
import com.applovin.impl.c.o;
import com.applovin.impl.sdk.a.d;
import com.applovin.impl.sdk.y;
import com.applovin.sdk.AppLovinAdClickListener;
import com.applovin.sdk.AppLovinAdDisplayListener;
import com.applovin.sdk.AppLovinAdVideoPlaybackListener;
import com.iab.omid.library.applovin.adsession.FriendlyObstructionPurpose;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;

public class c
extends e {
    private final com.applovin.impl.c.a O;
    private final Set<com.applovin.impl.c.k> P;

    public c(com.applovin.impl.sdk.ad.e e2, Activity activity, Map<String, Object> map, com.applovin.impl.sdk.o o2, AppLovinAdClickListener appLovinAdClickListener, AppLovinAdDisplayListener appLovinAdDisplayListener, AppLovinAdVideoPlaybackListener appLovinAdVideoPlaybackListener) {
        com.applovin.impl.c.a a2;
        HashSet hashSet;
        super(e2, activity, map, o2, appLovinAdClickListener, appLovinAdDisplayListener, appLovinAdVideoPlaybackListener);
        this.P = hashSet = new HashSet();
        this.O = a2 = (com.applovin.impl.c.a)e2;
        hashSet.addAll(a2.a(a.c.d, l.a));
        this.a(a.c.a);
        this.a(a.c.d, "creativeView");
        a2.g().d();
    }

    private void I() {
        if (this.s() && !this.P.isEmpty()) {
            if (y.a()) {
                y y2 = this.c;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Firing ");
                stringBuilder.append(this.P.size());
                stringBuilder.append(" un-fired video progress trackers when video was completed.");
                y2.d("AppLovinFullscreenActivity", stringBuilder.toString());
            }
            this.a(this.P);
        }
    }

    private void a(a.c c2) {
        this.a(c2, f.a);
    }

    private void a(a.c c2, f f2) {
        this.a(c2, "", f2);
    }

    private void a(a.c c2, String string) {
        this.a(c2, string, f.a);
    }

    private void a(a.c c2, String string, f f2) {
        this.a(this.O.a(c2, string), f2);
    }

    private void a(Set<com.applovin.impl.c.k> set) {
        this.a(set, f.a);
    }

    private void a(Set<com.applovin.impl.c.k> set, f f2) {
        if (set != null && !set.isEmpty()) {
            long l2 = TimeUnit.MILLISECONDS.toSeconds(this.z.I());
            o o2 = this.O.aU();
            Uri uri = o2 != null ? o2.a() : null;
            Uri uri2 = uri;
            if (y.a()) {
                y y2 = this.c;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Firing ");
                stringBuilder.append(set.size());
                stringBuilder.append(" tracker(s): ");
                stringBuilder.append(set);
                y2.b("AppLovinFullscreenActivity", stringBuilder.toString());
            }
            m.a(set, (long)l2, (Uri)uri2, (f)f2, (com.applovin.impl.sdk.o)this.b);
        }
    }

    @Override
    public void A() {
        super.A();
        a.c c2 = a.c.d;
        String string = this.J ? "mute" : "unmute";
        this.a(c2, string);
        this.O.g().a(this.J);
    }

    @Override
    public void B() {
        this.I();
        if (m.c((com.applovin.impl.c.a)this.O)) {
            if (!this.M) {
                this.a(a.c.e, "creativeView");
                this.O.g().i();
                super.B();
                return;
            }
        } else {
            if (y.a()) {
                this.c.b("AppLovinFullscreenActivity", "VAST ad does not have valid companion ad - dismissing...");
            }
            this.h();
        }
    }

    @Override
    public void a(PointF pointF, boolean bl) {
        this.a(a.c.b);
        this.O.g().o();
        super.a(pointF, bl);
    }

    @Override
    public void a(ViewGroup viewGroup) {
        super.a(viewGroup);
        this.H.a("PROGRESS_TRACKING", TimeUnit.SECONDS.toMillis(1L), new k.a(){

            @Override
            public void a() {
                long l2 = c.this.z.H() - c.this.z.I();
                long l3 = TimeUnit.MILLISECONDS.toSeconds(c.this.K - l2);
                int n2 = c.this.H();
                HashSet hashSet = new HashSet();
                for (com.applovin.impl.c.k k2 : new HashSet((Collection)c.this.P)) {
                    if (!k2.a(l3, n2)) continue;
                    hashSet.add((Object)k2);
                    c.this.P.remove((Object)k2);
                }
                c.this.a((Set<com.applovin.impl.c.k>)((Set)hashSet));
                if (n2 >= 25 && n2 < 50) {
                    c.this.O.g().f();
                    return;
                }
                if (n2 >= 50 && n2 < 75) {
                    c.this.O.g().g();
                    return;
                }
                if (n2 >= 75) {
                    c.this.O.g().h();
                }
            }

            @Override
            public boolean b() {
                return true ^ c.this.M;
            }
        });
        ArrayList arrayList = new ArrayList();
        if (this.A != null) {
            arrayList.add((Object)new d((View)this.A, FriendlyObstructionPurpose.OTHER, "video stream buffering indicator"));
        }
        if (this.B != null) {
            arrayList.add((Object)new d((View)this.B, FriendlyObstructionPurpose.CLOSE_AD, "skip button"));
        }
        if (this.C != null) {
            arrayList.add((Object)new d(this.C, FriendlyObstructionPurpose.OTHER, "countdown clock"));
        }
        if (this.F != null) {
            arrayList.add((Object)new d((View)this.F, FriendlyObstructionPurpose.OTHER, "progress bar"));
        }
        if (this.G != null) {
            arrayList.add((Object)new d((View)this.G, FriendlyObstructionPurpose.OTHER, "postitial progress bar"));
        }
        if (this.D != null) {
            arrayList.add((Object)new d((View)this.D, FriendlyObstructionPurpose.VIDEO_CONTROLS, "mute button"));
        }
        if (this.E != null) {
            arrayList.add((Object)new d((View)this.E, FriendlyObstructionPurpose.VIDEO_CONTROLS, "generic webview overlay containing HTML controls"));
        }
        if (this.g != null && this.g.b()) {
            arrayList.add((Object)new d(this.g, FriendlyObstructionPurpose.NOT_VISIBLE, this.g.getIdentifier()));
        }
        this.O.g().a((View)this.y, (List)arrayList);
    }

    @Override
    public void c() {
        this.a(a.c.d, "skip");
        this.O.g().n();
        super.c();
    }

    @Override
    protected void c(long l2) {
        super.c(l2);
        this.O.g().a((float)TimeUnit.MILLISECONDS.toSeconds(l2), com.applovin.impl.sdk.utils.w.c((com.applovin.impl.sdk.o)this.b));
    }

    @Override
    public void c(String string) {
        this.a(a.c.h, f.m);
        this.O.g().a(string);
        super.c(string);
    }

    @Override
    public void d() {
        this.a((ViewGroup)null);
    }

    @Override
    public void e() {
        this.H.c();
        super.e();
    }

    public void f() {
        super.f();
        a.c c2 = this.M ? a.c.e : a.c.d;
        this.a(c2, "resume");
        this.O.g().k();
    }

    public void g() {
        super.g();
        a.c c2 = this.M ? a.c.e : a.c.d;
        this.a(c2, "pause");
        this.O.g().j();
    }

    @Override
    public void h() {
        if (this.O != null) {
            this.a(a.c.d, "close");
            this.a(a.c.e, "close");
        }
        super.h();
    }

    @Override
    protected void v() {
        long l2;
        long l3 = this.O.ai();
        if (l3 >= (l2 = 0L) || this.O.aj() >= 0) {
            long l4;
            if (this.O.ai() >= l2) {
                l4 = this.O.ai();
            } else {
                int n2;
                com.applovin.impl.c.a a2 = this.O;
                com.applovin.impl.c.n n3 = a2.aT();
                if (n3 != null && n3.b() > 0) {
                    l2 += TimeUnit.SECONDS.toMillis((long)n3.b());
                } else if (this.K > l2) {
                    l2 += this.K;
                }
                if (a2.ak() && (n2 = (int)a2.t()) > 0) {
                    l2 += TimeUnit.SECONDS.toMillis((long)n2);
                }
                double d2 = l2;
                double d3 = this.O.aj();
                Double.isNaN((double)d3);
                double d4 = d3 / 100.0;
                Double.isNaN((double)d2);
                l4 = (long)(d2 * d4);
            }
            this.b(l4);
        }
    }

    @Override
    protected void y() {
        super.y();
        com.applovin.impl.c.a a2 = this.O;
        if (a2 != null) {
            a2.g().l();
        }
    }

    @Override
    protected void z() {
        super.z();
        com.applovin.impl.c.a a2 = this.O;
        if (a2 != null) {
            a2.g().m();
        }
    }

}

