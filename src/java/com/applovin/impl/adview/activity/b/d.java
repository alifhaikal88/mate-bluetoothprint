/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.Context
 *  android.graphics.PointF
 *  android.net.Uri
 *  android.view.View
 *  android.view.View$OnClickListener
 *  android.view.ViewGroup
 *  android.widget.ImageView
 *  android.widget.ProgressBar
 *  com.applovin.impl.adview.AppLovinVideoView
 *  com.applovin.impl.c.f
 *  com.applovin.impl.c.g
 *  com.applovin.impl.c.k
 *  com.applovin.impl.c.l
 *  com.applovin.impl.c.m
 *  com.applovin.impl.c.n
 *  com.applovin.impl.sdk.a.g
 *  com.applovin.impl.sdk.o
 *  com.applovin.impl.sdk.utils.u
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
import android.content.Context;
import android.graphics.PointF;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import com.applovin.impl.adview.AppLovinVideoView;
import com.applovin.impl.adview.a;
import com.applovin.impl.adview.activity.b.f;
import com.applovin.impl.adview.h;
import com.applovin.impl.adview.k;
import com.applovin.impl.adview.n;
import com.applovin.impl.adview.v;
import com.applovin.impl.adview.w;
import com.applovin.impl.c.a;
import com.applovin.impl.c.g;
import com.applovin.impl.c.l;
import com.applovin.impl.c.m;
import com.applovin.impl.c.o;
import com.applovin.impl.sdk.ad.e;
import com.applovin.impl.sdk.utils.u;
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

public class d
extends f {
    private final com.applovin.impl.c.a M;
    private final Set<com.applovin.impl.c.k> N;

    public d(e e2, final Activity activity, Map<String, Object> map, final com.applovin.impl.sdk.o o2, AppLovinAdClickListener appLovinAdClickListener, AppLovinAdDisplayListener appLovinAdDisplayListener, AppLovinAdVideoPlaybackListener appLovinAdVideoPlaybackListener) {
        com.applovin.impl.c.a a2;
        HashSet hashSet;
        super(e2, activity, map, o2, appLovinAdClickListener, appLovinAdDisplayListener, appLovinAdVideoPlaybackListener);
        this.N = hashSet = new HashSet();
        this.M = a2 = (com.applovin.impl.c.a)e2;
        if (a2.aX()) {
            this.G = g.a((Uri)a2.aW().a(), (Context)activity, (com.applovin.impl.sdk.o)o2);
            this.G.setOnClickListener(new View.OnClickListener(){

                public void onClick(View view) {
                    Uri uri = d.this.M.aW().b();
                    if (uri != null) {
                        if (y.a()) {
                            y y2 = d.this.c;
                            StringBuilder stringBuilder = new StringBuilder();
                            stringBuilder.append("Industry Icon clicked, opening URL: ");
                            stringBuilder.append((Object)uri);
                            y2.b("AppLovinFullscreenActivity", stringBuilder.toString());
                        }
                        d.this.a(a.c.g);
                        u.a((Uri)uri, (Context)activity, (com.applovin.impl.sdk.o)o2);
                    }
                }
            });
        }
        hashSet.addAll(a2.a(a.c.d, l.a));
        this.a(a.c.a);
        this.a(a.c.d, "creativeView");
        a2.g().d();
    }

    private void E() {
        if (this.s() && !this.N.isEmpty()) {
            if (y.a()) {
                y y2 = this.c;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Firing ");
                stringBuilder.append(this.N.size());
                stringBuilder.append(" un-fired video progress trackers when video was completed.");
                y2.d("AppLovinFullscreenActivity", stringBuilder.toString());
            }
            this.a(this.N);
        }
    }

    private boolean F() {
        return this.G != null && this.M.aX();
    }

    private void a(a.c c2) {
        this.a(c2, com.applovin.impl.c.f.a);
    }

    private void a(a.c c2, com.applovin.impl.c.f f2) {
        this.a(c2, "", f2);
    }

    private void a(a.c c2, String string) {
        this.a(c2, string, com.applovin.impl.c.f.a);
    }

    private void a(a.c c2, String string, com.applovin.impl.c.f f2) {
        this.a(this.M.a(c2, string), f2);
    }

    private void a(Set<com.applovin.impl.c.k> set) {
        this.a(set, com.applovin.impl.c.f.a);
    }

    private void a(Set<com.applovin.impl.c.k> set, com.applovin.impl.c.f f2) {
        if (set != null && !set.isEmpty()) {
            long l2 = TimeUnit.MILLISECONDS.toSeconds((long)this.y.getCurrentPosition());
            o o2 = this.M.aU();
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
            m.a(set, (long)l2, (Uri)uri2, (com.applovin.impl.c.f)f2, (com.applovin.impl.sdk.o)this.b);
        }
    }

    @Override
    public void A() {
        super.A();
        a.c c2 = a.c.d;
        String string = this.J ? "mute" : "unmute";
        this.a(c2, string);
        this.M.g().a(this.J);
    }

    @Override
    public void B() {
        this.E();
        if (m.c((com.applovin.impl.c.a)this.M)) {
            if (!this.L) {
                this.a(a.c.e, "creativeView");
                this.M.g().i();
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
        this.M.g().o();
        super.a(pointF, bl);
    }

    @Override
    public void a(ViewGroup viewGroup) {
        super.a(viewGroup);
        if (this.F()) {
            this.a(a.c.f);
            this.G.setVisibility(0);
        }
        this.H.a("PROGRESS_TRACKING", TimeUnit.SECONDS.toMillis(1L), new k.a(){

            @Override
            public void a() {
                long l2 = d.this.y.getDuration() - d.this.y.getCurrentPosition();
                long l3 = TimeUnit.MILLISECONDS.toSeconds(d.this.K - l2);
                int n2 = d.this.D();
                HashSet hashSet = new HashSet();
                for (com.applovin.impl.c.k k2 : new HashSet((Collection)d.this.N)) {
                    if (!k2.a(l3, n2)) continue;
                    hashSet.add((Object)k2);
                    d.this.N.remove((Object)k2);
                }
                d.this.a((Set<com.applovin.impl.c.k>)((Set)hashSet));
                if (n2 >= 25 && n2 < 50) {
                    d.this.M.g().f();
                    return;
                }
                if (n2 >= 50 && n2 < 75) {
                    d.this.M.g().g();
                    return;
                }
                if (n2 >= 75) {
                    d.this.M.g().h();
                }
            }

            @Override
            public boolean b() {
                return true ^ d.this.L;
            }
        });
        ArrayList arrayList = new ArrayList();
        if (this.z != null) {
            arrayList.add((Object)new com.applovin.impl.sdk.a.d((View)this.z, FriendlyObstructionPurpose.OTHER, "video stream buffering indicator"));
        }
        if (this.A != null) {
            arrayList.add((Object)new com.applovin.impl.sdk.a.d((View)this.A, FriendlyObstructionPurpose.CLOSE_AD, "skip button"));
        }
        if (this.B != null) {
            arrayList.add((Object)new com.applovin.impl.sdk.a.d(this.B, FriendlyObstructionPurpose.OTHER, "countdown clock"));
        }
        if (this.E != null) {
            arrayList.add((Object)new com.applovin.impl.sdk.a.d((View)this.E, FriendlyObstructionPurpose.OTHER, "progress bar"));
        }
        if (this.F != null) {
            arrayList.add((Object)new com.applovin.impl.sdk.a.d((View)this.F, FriendlyObstructionPurpose.OTHER, "postitial progress bar"));
        }
        if (this.C != null) {
            arrayList.add((Object)new com.applovin.impl.sdk.a.d((View)this.C, FriendlyObstructionPurpose.VIDEO_CONTROLS, "mute button"));
        }
        if (this.D != null) {
            arrayList.add((Object)new com.applovin.impl.sdk.a.d((View)this.D, FriendlyObstructionPurpose.VIDEO_CONTROLS, "generic webview overlay containing HTML controls"));
        }
        if (this.g != null && this.g.b()) {
            arrayList.add((Object)new com.applovin.impl.sdk.a.d(this.g, FriendlyObstructionPurpose.NOT_VISIBLE, this.g.getIdentifier()));
        }
        this.M.g().a((View)this.y, (List)arrayList);
    }

    @Override
    public void c() {
        this.a(a.c.d, "skip");
        this.M.g().n();
        super.c();
    }

    @Override
    protected void c(long l2) {
        super.c(l2);
        this.M.g().a((float)TimeUnit.MILLISECONDS.toSeconds(l2), com.applovin.impl.sdk.utils.w.c((com.applovin.impl.sdk.o)this.b));
    }

    @Override
    public void c(String string) {
        this.a(a.c.h, com.applovin.impl.c.f.m);
        this.M.g().a(string);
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
        a.c c2 = this.L ? a.c.e : a.c.d;
        this.a(c2, "resume");
        this.M.g().k();
    }

    public void g() {
        super.g();
        a.c c2 = this.L ? a.c.e : a.c.d;
        this.a(c2, "pause");
        this.M.g().j();
    }

    @Override
    public void h() {
        if (this.M != null) {
            this.a(a.c.d, "close");
            this.a(a.c.e, "close");
        }
        super.h();
    }

    @Override
    protected void v() {
        long l2;
        long l3 = this.M.ai();
        if (l3 >= (l2 = 0L) || this.M.aj() >= 0) {
            long l4;
            if (this.M.ai() >= l2) {
                l4 = this.M.ai();
            } else {
                int n2;
                com.applovin.impl.c.a a2 = this.M;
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
                double d3 = this.M.aj();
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
        com.applovin.impl.c.a a2 = this.M;
        if (a2 != null) {
            a2.g().l();
        }
    }

    @Override
    protected void z() {
        super.z();
        com.applovin.impl.c.a a2 = this.M;
        if (a2 != null) {
            a2.g().m();
        }
    }

}

