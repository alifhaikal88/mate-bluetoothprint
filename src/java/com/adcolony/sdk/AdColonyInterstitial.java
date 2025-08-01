/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.content.Intent
 *  com.adcolony.sdk.AdColonyAdOptions
 *  com.adcolony.sdk.AdColonyInterstitialListener
 *  com.adcolony.sdk.AdColonyZone
 *  com.adcolony.sdk.c0
 *  com.adcolony.sdk.d
 *  com.adcolony.sdk.f1
 *  com.adcolony.sdk.k
 *  com.adcolony.sdk.z0
 *  com.adcolony.sdk.z0$b
 *  java.lang.Class
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.HashMap
 *  java.util.concurrent.ConcurrentHashMap
 */
package com.adcolony.sdk;

import android.content.Context;
import android.content.Intent;
import com.adcolony.sdk.AdColony;
import com.adcolony.sdk.AdColonyAdOptions;
import com.adcolony.sdk.AdColonyInterstitialActivity;
import com.adcolony.sdk.AdColonyInterstitialListener;
import com.adcolony.sdk.AdColonyRewardListener;
import com.adcolony.sdk.AdColonyZone;
import com.adcolony.sdk.c0;
import com.adcolony.sdk.e0;
import com.adcolony.sdk.f1;
import com.adcolony.sdk.h0;
import com.adcolony.sdk.k;
import com.adcolony.sdk.m0;
import com.adcolony.sdk.p0;
import com.adcolony.sdk.z0;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;

public class AdColonyInterstitial {
    public static final int ADCOLONY_IAP_ENGAGEMENT_END_CARD = 0;
    public static final int ADCOLONY_IAP_ENGAGEMENT_OVERLAY = 1;
    private AdColonyInterstitialListener a;
    private f b;
    private com.adcolony.sdk.c c;
    private AdColonyAdOptions d;
    private p0 e;
    private int f;
    private String g;
    private String h;
    private final String i;
    private String j;
    private String k;
    private g l;
    private boolean m;
    private String n;
    final z0.b o = new z0.b(){
        private boolean a;

        public boolean a() {
            return this.a;
        }

        /*
         * Enabled aggressive block sorting
         * Enabled unnecessary exception pruning
         * Enabled aggressive exception aggregation
         * Converted monitor instructions to comments
         * Lifted jumps to return sites
         */
        public void run() {
            a a2 = this;
            // MONITORENTER : a2
            if (this.a) {
                // MONITOREXIT : a2
                return;
            }
            this.a = true;
            // MONITOREXIT : a2
            if (!com.adcolony.sdk.a.d()) {
                return;
            }
            k k2 = com.adcolony.sdk.a.b();
            if (k2.I()) {
                k2.a();
            }
            e0.a a3 = new e0.a().a("Ad show failed due to a native timeout (5000 ms). ");
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Interstitial with adSessionId(");
            stringBuilder.append(AdColonyInterstitial.this.g);
            stringBuilder.append("). ");
            a3.a(stringBuilder.toString()).a("Reloading controller.").a(e0.i);
        }
    };

    AdColonyInterstitial(String string, AdColonyInterstitialListener adColonyInterstitialListener, String string2) {
        this.a = adColonyInterstitialListener;
        this.i = string2;
        this.g = string;
        this.l = g.a;
    }

    private boolean k() {
        String string = com.adcolony.sdk.a.b().s().e();
        String string2 = this.getViewNetworkPassFilter();
        return string2 == null || string2.length() == 0 || string2.equals((Object)string) || string2.equals((Object)"all") || string2.equals((Object)"online") && (string.equals((Object)"wifi") || string.equals((Object)"cell")) || string2.equals((Object)"offline") && string.equals((Object)"none");
        {
        }
    }

    String a() {
        String string = this.h;
        if (string == null) {
            string = "";
        }
        return string;
    }

    void a(int n2) {
        this.f = n2;
    }

    void a(AdColonyAdOptions adColonyAdOptions) {
        this.d = adColonyAdOptions;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    void a(f f2) {
        boolean bl;
        AdColonyInterstitial adColonyInterstitial = this;
        synchronized (adColonyInterstitial) {
            if (this.l != g.f) {
                this.b = f2;
                return;
            }
            bl = true;
        }
        if (!bl) return;
        f2.a();
    }

    void a(com.adcolony.sdk.c c2) {
        this.c = c2;
    }

    void a(f1 f12) {
        if (!f12.b()) {
            this.e = new p0(f12, this.g);
        }
    }

    void a(String string) {
        this.h = string;
    }

    void a(boolean bl) {
    }

    boolean a(AdColonyZone adColonyZone) {
        if (adColonyZone != null) {
            if (adColonyZone.getPlayFrequency() <= 1) {
                return false;
            }
            if (adColonyZone.a() == 0) {
                adColonyZone.b(adColonyZone.getPlayFrequency() - 1);
                return false;
            }
            adColonyZone.b(adColonyZone.a() - 1);
        }
        return true;
    }

    String b() {
        return this.g;
    }

    void b(String string) {
        this.j = string;
    }

    void b(boolean bl) {
        this.m = bl;
    }

    String c() {
        return this.j;
    }

    void c(String string) {
    }

    public boolean cancel() {
        Context context;
        if (this.c != null && ((context = com.adcolony.sdk.a.a()) == null || context instanceof AdColonyInterstitialActivity)) {
            f1 f12 = c0.b();
            c0.a((f1)f12, (String)"id", (String)this.c.a());
            new h0("AdSession.on_request_close", this.c.k(), f12).c();
            return true;
        }
        return false;
    }

    com.adcolony.sdk.c d() {
        return this.c;
    }

    void d(String string) {
        this.k = string;
    }

    public boolean destroy() {
        com.adcolony.sdk.a.b().c().f().remove((Object)this.g);
        return true;
    }

    p0 e() {
        return this.e;
    }

    void e(final String string) {
        if (!com.adcolony.sdk.a.d()) {
            return;
        }
        k k2 = com.adcolony.sdk.a.b();
        final com.adcolony.sdk.d d2 = k2.c();
        z0.b((Runnable)new Runnable(){

            public void run() {
                if (!(com.adcolony.sdk.a.a() instanceof AdColonyInterstitialActivity) && AdColonyInterstitial.this.a != null) {
                    AdColonyInterstitial.this.a.onOpened(AdColonyInterstitial.this);
                }
            }
        });
        AdColonyZone adColonyZone = (AdColonyZone)k2.C().get((Object)this.i);
        if (adColonyZone != null && adColonyZone.isRewarded()) {
            f1 f12 = new f1();
            c0.b((f1)f12, (String)"reward_amount", (int)adColonyZone.getRewardAmount());
            c0.a((f1)f12, (String)"reward_name", (String)adColonyZone.getRewardName());
            c0.b((f1)f12, (String)"success", (boolean)true);
            c0.a((f1)f12, (String)"zone_id", (String)this.i);
            k2.e(new h0("AdColony.v4vc_reward", 0, f12));
        }
        z0.b((Runnable)new Runnable(){

            public void run() {
                Context context = com.adcolony.sdk.a.a();
                if (context instanceof com.adcolony.sdk.b) {
                    d2.a(context, c0.b(), string);
                } else {
                    if (AdColonyInterstitial.this.a != null) {
                        AdColonyInterstitial.this.a.onClosed(AdColonyInterstitial.this);
                        AdColonyInterstitial.this.setListener(null);
                    }
                    AdColonyInterstitial.this.o();
                    AdColonyInterstitial.this.destroy();
                    com.adcolony.sdk.a.b().e(false);
                }
                if (AdColonyInterstitial.this.c != null) {
                    d2.a(AdColonyInterstitial.this.c);
                    AdColonyInterstitial.this.c = null;
                }
            }
        });
    }

    int f() {
        return this.f;
    }

    String g() {
        return this.k;
    }

    public AdColonyInterstitialListener getListener() {
        return this.a;
    }

    public String getViewNetworkPassFilter() {
        return this.n;
    }

    public String getZoneID() {
        return this.i;
    }

    boolean h() {
        return this.m;
    }

    boolean i() {
        return this.e != null;
    }

    public boolean isExpired() {
        g g2 = this.l;
        return g2 == g.d || g2 == g.e || g2 == g.f;
        {
        }
    }

    boolean j() {
        return this.l == g.b;
    }

    boolean l() {
        return this.l == g.a;
    }

    boolean m() {
        return this.l == g.e;
    }

    boolean n() {
        z0.c((Runnable)this.o);
        Context context = com.adcolony.sdk.a.a();
        if (context != null && com.adcolony.sdk.a.d() && !this.o.a()) {
            com.adcolony.sdk.a.b().a(this.c);
            com.adcolony.sdk.a.b().a(this);
            z0.a((Intent)new Intent(context, AdColonyInterstitialActivity.class));
            return true;
        }
        return false;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    void o() {
        f f2;
        AdColonyInterstitial adColonyInterstitial = this;
        synchronized (adColonyInterstitial) {
            this.r();
            f2 = this.b;
            if (f2 == null) return;
            this.b = null;
        }
        if (f2 == null) return;
        f2.a();
    }

    boolean p() {
        this.s();
        final AdColonyInterstitialListener adColonyInterstitialListener = this.a;
        if (adColonyInterstitialListener == null) {
            return false;
        }
        z0.b((Runnable)new Runnable(){

            public void run() {
                adColonyInterstitialListener.onExpiring(AdColonyInterstitial.this);
            }
        });
        return true;
    }

    boolean q() {
        this.u();
        final AdColonyInterstitialListener adColonyInterstitialListener = this.a;
        if (adColonyInterstitialListener == null) {
            return false;
        }
        z0.b((Runnable)new Runnable(){

            public void run() {
                adColonyInterstitialListener.onRequestNotFilled(AdColony.a(AdColonyInterstitial.this.getZoneID()));
            }
        });
        return true;
    }

    void r() {
        this.l = g.f;
    }

    void s() {
        this.l = g.d;
    }

    public void setListener(AdColonyInterstitialListener adColonyInterstitialListener) {
        this.a = adColonyInterstitialListener;
    }

    public void setViewNetworkPassFilter(String string) {
        this.n = string;
    }

    public boolean show() {
        boolean bl;
        AdColonyZone adColonyZone;
        if (!com.adcolony.sdk.a.d()) {
            return false;
        }
        k k2 = com.adcolony.sdk.a.b();
        f1 f12 = c0.b();
        c0.a((f1)f12, (String)"zone_id", (String)this.i);
        c0.b((f1)f12, (String)"type", (int)0);
        c0.a((f1)f12, (String)"id", (String)this.g);
        if (this.m()) {
            c0.b((f1)f12, (String)"request_fail_reason", (int)24);
            new e0.a().a("This ad object has already been shown. Please request a new ad ").a("via AdColony.requestInterstitial.").a(e0.f);
            bl = false;
        } else if (this.l == g.d) {
            c0.b((f1)f12, (String)"request_fail_reason", (int)17);
            new e0.a().a("This ad object has expired. Please request a new ad via AdColony").a(".requestInterstitial.").a(e0.f);
            bl = false;
        } else if (k2.J()) {
            c0.b((f1)f12, (String)"request_fail_reason", (int)23);
            new e0.a().a("Can not show ad while an interstitial is already active.").a(e0.f);
            bl = false;
        } else if (this.a((AdColonyZone)k2.C().get((Object)this.i))) {
            c0.b((f1)f12, (String)"request_fail_reason", (int)11);
            bl = false;
        } else if (!this.k()) {
            c0.b((f1)f12, (String)"request_fail_reason", (int)9);
            new e0.a().a("Tried to show interstitial ad during unacceptable network conditions.").a(e0.f);
            bl = false;
        } else {
            this.v();
            com.adcolony.sdk.a.b().e(true);
            z0.a((Runnable)this.o, (long)5000L);
            bl = true;
        }
        AdColonyAdOptions adColonyAdOptions = this.d;
        if (adColonyAdOptions != null) {
            c0.b((f1)f12, (String)"pre_popup", (boolean)adColonyAdOptions.a);
            c0.b((f1)f12, (String)"post_popup", (boolean)this.d.b);
        }
        if ((adColonyZone = (AdColonyZone)k2.C().get((Object)this.i)) != null && adColonyZone.isRewarded() && k2.w() == null) {
            new e0.a().a("Rewarded ad: show() called with no reward listener set.").a(e0.f);
        }
        new h0("AdSession.launch_ad_unit", 1, f12).c();
        return bl;
    }

    void t() {
        this.l = g.b;
    }

    void u() {
        this.l = g.c;
    }

    void v() {
        this.l = g.e;
    }

    static interface f {
        public void a();
    }

    static final class g
    extends Enum<g> {
        public static final /* enum */ g a;
        public static final /* enum */ g b;
        public static final /* enum */ g c;
        public static final /* enum */ g d;
        public static final /* enum */ g e;
        public static final /* enum */ g f;
        private static final /* synthetic */ g[] g;

        static {
            g g2;
            g g3;
            g g4;
            g g5;
            g g6;
            g g7;
            a = g3 = new g();
            b = g5 = new g();
            c = g4 = new g();
            d = g6 = new g();
            e = g7 = new g();
            f = g2 = new g();
            g = new g[]{g3, g5, g4, g6, g7, g2};
        }

        public static g valueOf(String string) {
            return (g)Enum.valueOf(g.class, (String)string);
        }

        public static g[] values() {
            return (g[])g.clone();
        }
    }

}

