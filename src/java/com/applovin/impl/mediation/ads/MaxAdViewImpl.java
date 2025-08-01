/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.graphics.Point
 *  android.view.View
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.widget.RelativeLayout
 *  android.widget.RelativeLayout$LayoutParams
 *  com.applovin.impl.mediation.MediationServiceImpl
 *  com.applovin.impl.mediation.a.a
 *  com.applovin.impl.mediation.a.b
 *  com.applovin.impl.mediation.a.e
 *  com.applovin.impl.mediation.ads.a
 *  com.applovin.impl.mediation.ads.a$a
 *  com.applovin.impl.mediation.d.c
 *  com.applovin.impl.sdk.c.a
 *  com.applovin.impl.sdk.c.b
 *  com.applovin.impl.sdk.e.ac
 *  com.applovin.impl.sdk.e.d
 *  com.applovin.impl.sdk.e.r
 *  com.applovin.impl.sdk.e.r$b
 *  com.applovin.impl.sdk.f
 *  com.applovin.impl.sdk.f$a
 *  com.applovin.impl.sdk.o
 *  com.applovin.impl.sdk.utils.c
 *  com.applovin.impl.sdk.utils.w
 *  com.applovin.mediation.MaxAd
 *  com.applovin.mediation.MaxAdFormat
 *  com.applovin.mediation.MaxAdListener
 *  com.applovin.mediation.MaxAdRequestListener
 *  com.applovin.mediation.MaxAdRevenueListener
 *  com.applovin.mediation.MaxAdViewAdListener
 *  com.applovin.mediation.MaxError
 *  com.applovin.mediation.ads.MaxAdView
 *  com.applovin.sdk.AppLovinSdkUtils
 *  com.applovin.sdk.AppLovinSdkUtils$Size
 *  java.lang.Boolean
 *  java.lang.IllegalArgumentException
 *  java.lang.Long
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.List
 *  java.util.Locale
 *  java.util.Map
 *  java.util.UUID
 *  java.util.concurrent.TimeUnit
 */
package com.applovin.impl.mediation.ads;

import android.content.Context;
import android.graphics.Point;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.applovin.impl.mediation.MaxErrorImpl;
import com.applovin.impl.mediation.MediationServiceImpl;
import com.applovin.impl.mediation.a.e;
import com.applovin.impl.mediation.ads.a;
import com.applovin.impl.mediation.d;
import com.applovin.impl.sdk.ad;
import com.applovin.impl.sdk.e;
import com.applovin.impl.sdk.e.ac;
import com.applovin.impl.sdk.e.r;
import com.applovin.impl.sdk.f;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.sdk.utils.h;
import com.applovin.impl.sdk.utils.w;
import com.applovin.impl.sdk.utils.x;
import com.applovin.impl.sdk.y;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxAdListener;
import com.applovin.mediation.MaxAdRequestListener;
import com.applovin.mediation.MaxAdRevenueListener;
import com.applovin.mediation.MaxAdReviewListener;
import com.applovin.mediation.MaxAdViewAdListener;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.ads.MaxAdView;
import com.applovin.sdk.AppLovinSdkUtils;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

public class MaxAdViewImpl
extends com.applovin.impl.mediation.ads.a
implements ad.a,
e.a,
f.a {
    private final Context a;
    private final MaxAdView b;
    private final String c = UUID.randomUUID().toString().toLowerCase(Locale.US);
    private final View d;
    private long e = Long.MAX_VALUE;
    private com.applovin.impl.mediation.a.b f;
    private String g;
    private String h;
    private final a i;
    private final c j;
    private final com.applovin.impl.sdk.e k;
    private final com.applovin.impl.sdk.ac l;
    private final ad m;
    private final Object n = new Object();
    private com.applovin.impl.mediation.a.b o = null;
    private boolean p;
    private boolean q;
    private boolean r;
    private boolean s;
    private boolean t = false;
    private boolean u;
    private boolean v;
    private boolean w;
    private boolean x;
    private boolean y;
    private boolean z;

    public MaxAdViewImpl(String string2, MaxAdFormat maxAdFormat, MaxAdView maxAdView, View view, o o2, Context context) {
        super(string2, maxAdFormat, "MaxAdView", o2);
        if (context != null) {
            this.a = context.getApplicationContext();
            this.b = maxAdView;
            this.d = view;
            this.i = new a();
            this.j = new c();
            this.k = new com.applovin.impl.sdk.e(o2, this);
            this.l = new com.applovin.impl.sdk.ac((View)maxAdView, o2);
            this.m = new ad((View)maxAdView, o2, this);
            o2.aj().a((f.a)this);
            if (y.a()) {
                y y2 = this.logger;
                String string3 = this.tag;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Created new MaxAdView (");
                stringBuilder.append((Object)this);
                stringBuilder.append(")");
                y2.b(string3, stringBuilder.toString());
            }
            return;
        }
        throw new IllegalArgumentException("No context specified");
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    private void a() {
        Object object;
        MaxAdView maxAdView = this.b;
        if (maxAdView != null) {
            com.applovin.impl.sdk.utils.c.a((ViewGroup)maxAdView, (View)this.d);
        }
        this.m.a();
        Object object2 = object = this.n;
        // MONITORENTER : object2
        com.applovin.impl.mediation.a.b b2 = this.o;
        // MONITOREXIT : object2
        if (b2 == null) return;
        this.sdk.am().destroyAd((MaxAd)b2);
    }

    private void a(long l2) {
        if (w.a((long)l2, (long)((Long)this.sdk.a(com.applovin.impl.sdk.c.a.x))) && !this.y) {
            if (y.a()) {
                y y2 = this.logger;
                String string2 = this.tag;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Undesired flags matched - current: ");
                stringBuilder.append(Long.toBinaryString((long)l2));
                stringBuilder.append(", undesired: ");
                stringBuilder.append(Long.toBinaryString((long)l2));
                y2.b(string2, stringBuilder.toString());
            }
            if (y.a()) {
                this.logger.b(this.tag, "Waiting for refresh timer to manually fire request");
            }
            this.p = true;
            return;
        }
        if (y.a()) {
            this.logger.b(this.tag, "No undesired viewability flags matched or forcing pre-cache - scheduling viewability");
        }
        this.p = false;
        this.b();
    }

    private void a(View view, com.applovin.impl.mediation.a.b b2) {
        int n2 = b2.I();
        int n3 = b2.J();
        int n4 = -1;
        int n5 = n2 == n4 ? -1 : AppLovinSdkUtils.dpToPx((Context)view.getContext(), (int)n2);
        if (n3 != n4) {
            n4 = AppLovinSdkUtils.dpToPx((Context)view.getContext(), (int)n3);
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new RelativeLayout.LayoutParams(n5, n4);
        } else {
            layoutParams.width = n5;
            layoutParams.height = n4;
        }
        if (layoutParams instanceof RelativeLayout.LayoutParams) {
            if (y.a()) {
                y y2 = this.logger;
                String string2 = this.tag;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Pinning ad view to MAX ad view with width: ");
                stringBuilder.append(n5);
                stringBuilder.append(" and height: ");
                stringBuilder.append(n4);
                stringBuilder.append(".");
                y2.b(string2, stringBuilder.toString());
            }
            int[] arrn = x.a(this.b.getGravity(), 10, 14);
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams)layoutParams;
            int n6 = arrn.length;
            for (int i2 = 0; i2 < n6; ++i2) {
                layoutParams2.addRule(arrn[i2]);
            }
        }
        view.setLayoutParams(layoutParams);
    }

    private void a(final com.applovin.impl.mediation.a.b b2) {
        AppLovinSdkUtils.runOnUiThread((Runnable)new Runnable(){

            /*
             * Enabled aggressive block sorting
             * Enabled unnecessary exception pruning
             * Enabled aggressive exception aggregation
             * Converted monitor instructions to comments
             * Lifted jumps to return sites
             */
            public void run() {
                Object object;
                View view = b2.w();
                String string2 = view == null ? "MaxAdView does not have a loaded ad view" : null;
                MaxAdView maxAdView = MaxAdViewImpl.this.b;
                if (maxAdView == null) {
                    string2 = "MaxAdView does not have a parent view";
                }
                if (string2 != null) {
                    if (y.a()) {
                        MaxAdViewImpl.this.logger.e(MaxAdViewImpl.this.tag, string2);
                    }
                    MaxErrorImpl maxErrorImpl = new MaxErrorImpl(-1, string2);
                    if (y.a()) {
                        y y2 = MaxAdViewImpl.this.logger;
                        String string3 = MaxAdViewImpl.this.tag;
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("MaxAdListener.onAdDisplayFailed(ad=");
                        stringBuilder.append((Object)b2);
                        stringBuilder.append(", error=");
                        stringBuilder.append((Object)maxErrorImpl);
                        stringBuilder.append("), listener=");
                        stringBuilder.append((Object)MaxAdViewImpl.this.adListener);
                        y2.b(string3, stringBuilder.toString());
                    }
                    com.applovin.impl.sdk.utils.o.a(MaxAdViewImpl.this.adListener, (MaxAd)b2, (MaxError)maxErrorImpl, true);
                    MaxAdViewImpl.this.sdk.am().processAdDisplayErrorPostbackForUserError((MaxError)maxErrorImpl, (com.applovin.impl.mediation.a.a)b2);
                    return;
                }
                MaxAdViewImpl.this.a();
                MaxAdViewImpl.this.a((com.applovin.impl.mediation.a.a)b2);
                if (b2.X()) {
                    MaxAdViewImpl.this.m.a((e)b2);
                }
                maxAdView.setDescendantFocusability(393216);
                if (b2.O() != Long.MAX_VALUE) {
                    MaxAdViewImpl.this.d.setBackgroundColor((int)b2.O());
                } else if (MaxAdViewImpl.this.e != Long.MAX_VALUE) {
                    MaxAdViewImpl.this.d.setBackgroundColor((int)MaxAdViewImpl.this.e);
                } else {
                    MaxAdViewImpl.this.d.setBackgroundColor(0);
                }
                maxAdView.addView(view);
                MaxAdViewImpl.this.a(view, b2);
                MaxAdViewImpl.this.sdk.ac().a((Object)b2);
                MaxAdViewImpl.this.b(b2);
                Object object2 = object = MaxAdViewImpl.this.n;
                // MONITORENTER : object2
                MaxAdViewImpl.this.o = b2;
                // MONITOREXIT : object2
                if (y.a()) {
                    MaxAdViewImpl.this.logger.b(MaxAdViewImpl.this.tag, "Scheduling impression for ad manually...");
                }
                MaxAdViewImpl.this.sdk.am().processRawAdImpressionPostback((com.applovin.impl.mediation.a.a)b2, (a.a)MaxAdViewImpl.this.i);
                if (StringUtils.isValidString(MaxAdViewImpl.this.o.getAdReviewCreativeId())) {
                    com.applovin.impl.sdk.utils.o.a(MaxAdViewImpl.this.adReviewListener, MaxAdViewImpl.this.o.getAdReviewCreativeId(), (MaxAd)MaxAdViewImpl.this.o, true);
                }
                AppLovinSdkUtils.runOnUiThreadDelayed((Runnable)new Runnable(){

                    public void run() {
                        long l2 = MaxAdViewImpl.this.l.a((e)b2);
                        if (!b2.X()) {
                            MaxAdViewImpl.this.a(b2, l2);
                        }
                        MaxAdViewImpl.this.a(l2);
                    }
                }, (long)b2.K());
            }

        });
    }

    private void a(com.applovin.impl.mediation.a.b b2, long l2) {
        if (y.a()) {
            this.logger.b(this.tag, "Scheduling viewability impression for ad...");
        }
        this.sdk.am().processViewabilityAdImpressionPostback((e)b2, l2, (a.a)this.i);
    }

    private void a(final d.a a2, final a.a a3) {
        if (this.e()) {
            y.j(this.tag, "Failed to load new ad - this instance is already destroyed");
            return;
        }
        AppLovinSdkUtils.runOnUiThread((boolean)true, (Runnable)new Runnable(){

            public void run() {
                if (MaxAdViewImpl.this.o != null) {
                    long l2 = MaxAdViewImpl.this.l.a((e)MaxAdViewImpl.this.o);
                    MaxAdViewImpl.this.extraParameters.put((Object)"visible_ad_ad_unit_id", (Object)MaxAdViewImpl.this.o.getAdUnitId());
                    MaxAdViewImpl.this.extraParameters.put((Object)"viewability_flags", (Object)l2);
                } else {
                    MaxAdViewImpl.this.extraParameters.remove((Object)"visible_ad_ad_unit_id");
                    MaxAdViewImpl.this.extraParameters.remove((Object)"viewability_flags");
                }
                int n2 = AppLovinSdkUtils.pxToDp((Context)MaxAdViewImpl.this.b.getContext(), (int)MaxAdViewImpl.this.b.getWidth());
                int n3 = AppLovinSdkUtils.pxToDp((Context)MaxAdViewImpl.this.b.getContext(), (int)MaxAdViewImpl.this.b.getHeight());
                MaxAdViewImpl.this.extraParameters.put((Object)"viewport_width", (Object)n2);
                MaxAdViewImpl.this.extraParameters.put((Object)"viewport_height", (Object)n3);
                Map map = MaxAdViewImpl.this.extraParameters;
                boolean bl = MaxAdViewImpl.this.k.f() || MaxAdViewImpl.this.q;
                map.put((Object)"auto_refresh_stopped", (Object)bl);
                MaxAdViewImpl.this.extraParameters.put((Object)"auto_retries_disabled", (Object)MaxAdViewImpl.this.v);
                if (y.a()) {
                    y y2 = MaxAdViewImpl.this.logger;
                    String string2 = MaxAdViewImpl.this.tag;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Loading ");
                    stringBuilder.append(MaxAdViewImpl.this.adFormat.getLabel().toLowerCase(Locale.ENGLISH));
                    stringBuilder.append(" ad for '");
                    stringBuilder.append(MaxAdViewImpl.this.adUnitId);
                    stringBuilder.append("' and notifying ");
                    stringBuilder.append((Object)a3);
                    stringBuilder.append("...");
                    y2.b(string2, stringBuilder.toString());
                }
                MaxAdViewImpl.this.sdk.am().loadAd(MaxAdViewImpl.this.adUnitId, MaxAdViewImpl.this.c, MaxAdViewImpl.this.adFormat, a2, MaxAdViewImpl.this.localExtraParameters, MaxAdViewImpl.this.extraParameters, MaxAdViewImpl.this.a, a3);
            }
        });
    }

    private void a(MaxAd maxAd) {
        com.applovin.impl.mediation.a.b b2;
        this.s = false;
        if (this.r) {
            this.r = false;
            if (y.a()) {
                y y2 = this.logger;
                String string2 = this.tag;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Rendering precache request ad: ");
                stringBuilder.append(maxAd.getAdUnitId());
                stringBuilder.append("...");
                y2.b(string2, stringBuilder.toString());
            }
            this.i.onAdLoaded(maxAd);
            return;
        }
        if (y.a()) {
            this.logger.b(this.tag, "Saving pre-cache ad...");
        }
        this.f = b2 = (com.applovin.impl.mediation.a.b)maxAd;
        b2.e(this.g);
        this.f.f(this.h);
    }

    private void a(MaxError maxError) {
        if (this.sdk.b(com.applovin.impl.sdk.c.a.n).contains((Object)String.valueOf((int)maxError.getCode()))) {
            this.sdk.F();
            if (y.a()) {
                y y2 = this.sdk.F();
                String string2 = this.tag;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Ignoring banner ad refresh for error code ");
                stringBuilder.append(maxError.getCode());
                y2.b(string2, stringBuilder.toString());
            }
            return;
        }
        if (!this.q && !this.k.f()) {
            this.p = true;
            this.s = false;
            long l2 = (Long)this.sdk.a(com.applovin.impl.sdk.c.a.m);
            if (l2 >= 0L) {
                this.sdk.F();
                if (y.a()) {
                    y y3 = this.sdk.F();
                    String string3 = this.tag;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Scheduling failed banner ad refresh ");
                    stringBuilder.append(l2);
                    stringBuilder.append(" milliseconds from now for '");
                    stringBuilder.append(this.adUnitId);
                    stringBuilder.append("'...");
                    y3.b(string3, stringBuilder.toString());
                }
                this.k.a(l2);
            }
            return;
        }
        if (this.s) {
            if (y.a()) {
                this.logger.b(this.tag, "Refresh pre-cache failed when auto-refresh is stopped");
            }
            this.s = false;
        }
        if (this.r) {
            if (y.a()) {
                y y4 = this.logger;
                String string4 = this.tag;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Refresh pre-cache failed - MaxAdListener.onAdLoadFailed(adUnitId=");
                stringBuilder.append(this.adUnitId);
                stringBuilder.append(", error=");
                stringBuilder.append((Object)maxError);
                stringBuilder.append("), listener=");
                stringBuilder.append((Object)this.adListener);
                y4.b(string4, stringBuilder.toString());
            }
            com.applovin.impl.sdk.utils.o.a(this.adListener, this.adUnitId, maxError, true);
        }
    }

    private void a(String string2, String string3) {
        if ("allow_pause_auto_refresh_immediately".equalsIgnoreCase(string2)) {
            if (y.a()) {
                y y2 = this.logger;
                String string4 = this.tag;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Updated allow immediate auto-refresh pause and ad load to: ");
                stringBuilder.append(string3);
                y2.b(string4, stringBuilder.toString());
            }
            this.u = Boolean.parseBoolean((String)string3);
            return;
        }
        if ("disable_auto_retries".equalsIgnoreCase(string2)) {
            if (y.a()) {
                y y3 = this.logger;
                String string5 = this.tag;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Updated disable auto-retries to: ");
                stringBuilder.append(string3);
                y3.b(string5, stringBuilder.toString());
            }
            this.v = Boolean.parseBoolean((String)string3);
            return;
        }
        if ("disable_precache".equalsIgnoreCase(string2)) {
            if (y.a()) {
                y y4 = this.logger;
                String string6 = this.tag;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Updated precached disabled to: ");
                stringBuilder.append(string3);
                y4.b(string6, stringBuilder.toString());
            }
            this.w = Boolean.parseBoolean((String)string3);
            return;
        }
        if ("should_stop_auto_refresh_on_ad_expand".equals((Object)string2)) {
            if (y.a()) {
                y y5 = this.logger;
                String string7 = this.tag;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Updated should stop auto-refresh on ad expand to: ");
                stringBuilder.append(string3);
                y5.b(string7, stringBuilder.toString());
            }
            this.x = Boolean.parseBoolean((String)string3);
            return;
        }
        if ("force_precache".equals((Object)string2)) {
            if (y.a()) {
                y y6 = this.logger;
                String string8 = this.tag;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Updated force precache to: ");
                stringBuilder.append(string3);
                y6.b(string8, stringBuilder.toString());
            }
            this.y = Boolean.parseBoolean((String)string3);
            return;
        }
        if ("adaptive_banner".equalsIgnoreCase(string2)) {
            if (y.a()) {
                y y7 = this.logger;
                String string9 = this.tag;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Updated is adaptive banner to: ");
                stringBuilder.append(string3);
                y7.b(string9, stringBuilder.toString());
            }
            this.z = Boolean.parseBoolean((String)string3);
            this.setLocalExtraParameter(string2, (Object)string3);
        }
    }

    private void b() {
        if (!this.d()) {
            return;
        }
        if (y.a()) {
            this.logger.b(this.tag, "Scheduling refresh precache request now");
        }
        this.s = true;
        ac ac2 = new ac(this.sdk, "loadMaxAdForPrecacheRequest", new Runnable(){

            public void run() {
                if (y.a()) {
                    MaxAdViewImpl.this.logger.b(MaxAdViewImpl.this.tag, "Loading ad for pre-cache request...");
                }
                MaxAdViewImpl.this.a(d.a.b, MaxAdViewImpl.this.j);
            }
        });
        r.b b2 = com.applovin.impl.mediation.d.c.a((MaxAdFormat)this.adFormat);
        this.sdk.G().a((com.applovin.impl.sdk.e.d)ac2, b2);
    }

    private void b(com.applovin.impl.mediation.a.b b2) {
        int n2 = this.b.getHeight();
        int n3 = this.b.getWidth();
        if (n2 <= 0 && n3 <= 0) {
            return;
        }
        int n4 = AppLovinSdkUtils.pxToDp((Context)this.a, (int)n2);
        int n5 = AppLovinSdkUtils.pxToDp((Context)this.a, (int)n3);
        MaxAdFormat maxAdFormat = b2.getFormat();
        AppLovinSdkUtils.Size size = this.z ? maxAdFormat.getAdaptiveSize(n5, this.b.getContext()) : maxAdFormat.getSize();
        int n6 = size.getHeight();
        int n7 = Math.min((int)maxAdFormat.getSize().getWidth(), (int)h.a((Context)this.a).x);
        if (n4 < n6 || n5 < n7) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("\n**************************************************\n`MaxAdView` size ");
            stringBuilder.append(n5);
            stringBuilder.append("x");
            stringBuilder.append(n4);
            stringBuilder.append(" dp smaller than required ");
            String string2 = this.z ? "adaptive " : "";
            stringBuilder.append(string2);
            stringBuilder.append("size: ");
            stringBuilder.append(n7);
            stringBuilder.append("x");
            stringBuilder.append(n6);
            stringBuilder.append(" dp\nSome mediated networks (e.g. Google Ad Manager) may not render correctly\n**************************************************\n");
            String string3 = stringBuilder.toString();
            if (y.a()) {
                this.logger.e("AppLovinSdk", string3);
            }
        }
    }

    private void c() {
        if (y.a()) {
            y y2 = this.logger;
            String string2 = this.tag;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Rendering for cached ad: ");
            stringBuilder.append((Object)this.f);
            stringBuilder.append("...");
            y2.b(string2, stringBuilder.toString());
        }
        this.i.onAdLoaded((MaxAd)this.f);
        this.f = null;
    }

    private boolean d() {
        if (this.w) {
            return false;
        }
        return (Boolean)this.sdk.a(com.applovin.impl.sdk.c.a.y);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean e() {
        Object object;
        Object object2 = object = this.n;
        synchronized (object2) {
            return this.t;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void destroy() {
        Object object;
        this.a();
        if (this.f != null) {
            this.sdk.am().destroyAd((MaxAd)this.f);
        }
        Object object2 = object = this.n;
        synchronized (object2) {
            this.t = true;
        }
        this.k.c();
        this.sdk.aj().b((f.a)this);
        this.sdk.ar().a(this.adUnitId, this.c);
        super.destroy();
    }

    public MaxAdFormat getAdFormat() {
        return this.adFormat;
    }

    public String getPlacement() {
        return this.g;
    }

    public void loadAd() {
        this.loadAd(d.a.a);
    }

    public void loadAd(d.a a2) {
        if (y.a()) {
            y y2 = this.logger;
            String string2 = this.tag;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("");
            stringBuilder.append((Object)this);
            stringBuilder.append(" Loading ad for ");
            stringBuilder.append(this.adUnitId);
            stringBuilder.append("...");
            y2.b(string2, stringBuilder.toString());
        }
        boolean bl = this.u || ((Boolean)this.sdk.a(com.applovin.impl.sdk.c.a.t)).booleanValue();
        if (bl && !this.k.f() && this.k.a()) {
            String string3 = this.tag;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Unable to load a new ad. An ad refresh has already been scheduled in ");
            stringBuilder.append(TimeUnit.MILLISECONDS.toSeconds(this.k.b()));
            stringBuilder.append(" seconds.");
            y.j(string3, stringBuilder.toString());
            return;
        }
        if (bl) {
            if (this.f != null) {
                if (y.a()) {
                    this.logger.b(this.tag, "Rendering cached ad");
                }
                this.c();
                return;
            }
            if (this.s) {
                if (y.a()) {
                    this.logger.b(this.tag, "Waiting for precache ad to load to render");
                }
                this.r = true;
                return;
            }
            if (y.a()) {
                this.logger.b(this.tag, "Loading ad...");
            }
            this.a(a2, this.i);
            return;
        }
        if (y.a()) {
            this.logger.b(this.tag, "Loading ad...");
        }
        this.a(a2, this.i);
    }

    @Override
    public void onAdRefresh() {
        this.r = false;
        if (this.f != null) {
            this.c();
            return;
        }
        if (this.d()) {
            if (this.p) {
                if (y.a()) {
                    this.logger.b(this.tag, "Refreshing ad from network due to viewability requirements not met for refresh request...");
                }
                this.loadAd(d.a.c);
                return;
            }
            if (y.a()) {
                this.logger.e(this.tag, "Ignoring attempt to refresh ad - either still waiting for precache or did not attempt request due to visibility requirement not met");
            }
            this.r = true;
            return;
        }
        if (y.a()) {
            this.logger.b(this.tag, "Refreshing ad from network...");
        }
        this.loadAd(d.a.c);
    }

    public void onCreativeIdGenerated(String string2, String string3) {
        com.applovin.impl.mediation.a.b b2 = this.o;
        if (b2 != null && b2.j().equalsIgnoreCase(string2)) {
            this.o.b(string3);
            com.applovin.impl.sdk.utils.o.a(this.adReviewListener, string3, (MaxAd)this.o);
            return;
        }
        com.applovin.impl.mediation.a.b b3 = this.f;
        if (b3 != null && b3.j().equalsIgnoreCase(string2)) {
            this.f.b(string3);
        }
    }

    @Override
    public void onLogVisibilityImpression() {
        long l2 = this.l.a((e)this.o);
        this.a(this.o, l2);
    }

    public void onWindowVisibilityChanged(int n2) {
        if (((Boolean)this.sdk.a(com.applovin.impl.sdk.c.a.r)).booleanValue()) {
            if (!this.k.a()) {
                return;
            }
            if (x.a(n2)) {
                if (y.a()) {
                    this.logger.b(this.tag, "Ad view visible");
                }
                this.k.h();
                return;
            }
            if (y.a()) {
                this.logger.b(this.tag, "Ad view hidden");
            }
            this.k.g();
        }
    }

    public void setCustomData(String string2) {
        if (this.o != null && y.a()) {
            y y2 = this.logger;
            String string3 = this.tag;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Setting custom data (");
            stringBuilder.append(string2);
            stringBuilder.append(") for Ad Unit ID (");
            stringBuilder.append(this.adUnitId);
            stringBuilder.append(") after an ad has been loaded already.");
            y2.d(string3, stringBuilder.toString());
        }
        w.a((String)string2, (String)this.tag);
        this.h = string2;
    }

    public void setExtraParameter(String string2, String string3) {
        super.setExtraParameter(string2, string3);
        this.a(string2, string3);
    }

    public void setPlacement(String string2) {
        if (this.o != null && y.a()) {
            y y2 = this.logger;
            String string3 = this.tag;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Setting placement (");
            stringBuilder.append(string2);
            stringBuilder.append(") for Ad Unit ID (");
            stringBuilder.append(this.adUnitId);
            stringBuilder.append(") after an ad has been loaded already.");
            y2.d(string3, stringBuilder.toString());
        }
        this.g = string2;
    }

    public void setPublisherBackgroundColor(int n2) {
        this.e = n2;
    }

    public void startAutoRefresh() {
        this.q = false;
        if (this.k.f()) {
            this.k.e();
            if (y.a()) {
                y y2 = this.logger;
                String string2 = this.tag;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Resumed auto-refresh with remaining time: ");
                stringBuilder.append(this.k.b());
                stringBuilder.append("ms");
                y2.b(string2, stringBuilder.toString());
                return;
            }
        } else if (y.a()) {
            this.logger.b(this.tag, "Ignoring call to startAutoRefresh() - ad refresh is not paused");
        }
    }

    public void stopAutoRefresh() {
        if (this.o != null) {
            if (y.a()) {
                y y2 = this.logger;
                String string2 = this.tag;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Pausing auto-refresh with remaining time: ");
                stringBuilder.append(this.k.b());
                stringBuilder.append("ms");
                y2.b(string2, stringBuilder.toString());
            }
            this.k.d();
            return;
        }
        if (!this.u && !((Boolean)this.sdk.a(com.applovin.impl.sdk.c.a.t)).booleanValue()) {
            y.h(this.tag, "Stopping auto-refresh has no effect until after the first ad has been loaded.");
            return;
        }
        this.q = true;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("MaxAdView{adUnitId='");
        stringBuilder.append(this.adUnitId);
        stringBuilder.append('\'');
        stringBuilder.append(", adListener=");
        String string2 = this.adListener == this.b ? "this" : this.adListener;
        stringBuilder.append((Object)string2);
        stringBuilder.append(", isDestroyed=");
        stringBuilder.append(this.e());
        stringBuilder.append('}');
        return stringBuilder.toString();
    }

    private class a
    extends b {
        private a() {
            super();
        }

        public void onAdLoadFailed(String string2, MaxError maxError) {
            if (y.a()) {
                y y2 = MaxAdViewImpl.this.logger;
                String string3 = MaxAdViewImpl.this.tag;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("MaxAdListener.onAdLoadFailed(adUnitId=");
                stringBuilder.append(string2);
                stringBuilder.append(", error=");
                stringBuilder.append((Object)maxError);
                stringBuilder.append("), listener=");
                stringBuilder.append((Object)MaxAdViewImpl.this.adListener);
                y2.b(string3, stringBuilder.toString());
            }
            com.applovin.impl.sdk.utils.o.a(MaxAdViewImpl.this.adListener, string2, maxError, true, true);
            MaxAdViewImpl.this.a(maxError);
        }

        public void onAdLoaded(MaxAd maxAd) {
            if (MaxAdViewImpl.this.t) {
                if (y.a()) {
                    y y2 = MaxAdViewImpl.this.logger;
                    String string2 = MaxAdViewImpl.this.tag;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Precache ad with ad unit ID '");
                    stringBuilder.append(MaxAdViewImpl.this.adUnitId);
                    stringBuilder.append("' loaded after MaxAdView was destroyed. Destroying the ad.");
                    y2.b(string2, stringBuilder.toString());
                }
                MaxAdViewImpl.this.sdk.am().destroyAd(maxAd);
                return;
            }
            com.applovin.impl.mediation.a.b b2 = (com.applovin.impl.mediation.a.b)maxAd;
            b2.e(MaxAdViewImpl.this.g);
            b2.f(MaxAdViewImpl.this.h);
            if (b2.w() != null) {
                MaxAdViewImpl.this.a(b2);
                if (b2.L()) {
                    long l2 = b2.M();
                    MaxAdViewImpl.this.sdk.F();
                    if (y.a()) {
                        y y3 = MaxAdViewImpl.this.sdk.F();
                        String string3 = MaxAdViewImpl.this.tag;
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("Scheduling banner ad refresh ");
                        stringBuilder.append(l2);
                        stringBuilder.append(" milliseconds from now for '");
                        stringBuilder.append(MaxAdViewImpl.this.adUnitId);
                        stringBuilder.append("'...");
                        y3.b(string3, stringBuilder.toString());
                    }
                    MaxAdViewImpl.this.k.a(l2);
                    if (MaxAdViewImpl.this.k.f() || MaxAdViewImpl.this.q) {
                        if (y.a()) {
                            MaxAdViewImpl.this.logger.b(MaxAdViewImpl.this.tag, "Pausing ad refresh for publisher");
                        }
                        MaxAdViewImpl.this.k.d();
                    }
                }
                if (y.a()) {
                    y y4 = MaxAdViewImpl.this.logger;
                    String string4 = MaxAdViewImpl.this.tag;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("MaxAdListener.onAdLoaded(ad=");
                    stringBuilder.append((Object)maxAd);
                    stringBuilder.append("), listener=");
                    stringBuilder.append((Object)MaxAdViewImpl.this.adListener);
                    y4.b(string4, stringBuilder.toString());
                }
                com.applovin.impl.sdk.utils.o.a(MaxAdViewImpl.this.adListener, maxAd, true, true);
                return;
            }
            MaxAdViewImpl.this.sdk.am().destroyAd((MaxAd)b2);
            MaxErrorImpl maxErrorImpl = new MaxErrorImpl(-5001, "Ad view not fully loaded");
            this.onAdLoadFailed(b2.getAdUnitId(), maxErrorImpl);
        }
    }

    private abstract class b
    implements a.a,
    MaxAdListener,
    MaxAdRevenueListener,
    MaxAdViewAdListener {
        private boolean a;

        private b() {
        }

        public void onAdClicked(MaxAd maxAd) {
            if (maxAd.equals((Object)MaxAdViewImpl.this.o)) {
                if (y.a()) {
                    y y2 = MaxAdViewImpl.this.logger;
                    String string2 = MaxAdViewImpl.this.tag;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("MaxAdListener.onAdClicked(ad=");
                    stringBuilder.append((Object)maxAd);
                    stringBuilder.append("), listener=");
                    stringBuilder.append((Object)MaxAdViewImpl.this.adListener);
                    y2.b(string2, stringBuilder.toString());
                }
                com.applovin.impl.sdk.utils.o.d(MaxAdViewImpl.this.adListener, maxAd, true, true);
            }
        }

        public void onAdCollapsed(MaxAd maxAd) {
            if (maxAd.equals((Object)MaxAdViewImpl.this.o)) {
                if ((MaxAdViewImpl.this.o.N() || MaxAdViewImpl.this.x) && this.a) {
                    this.a = false;
                    MaxAdViewImpl.this.startAutoRefresh();
                }
                if (y.a()) {
                    y y2 = MaxAdViewImpl.this.logger;
                    String string2 = MaxAdViewImpl.this.tag;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("MaxAdViewAdListener.onAdCollapsed(ad=");
                    stringBuilder.append((Object)maxAd);
                    stringBuilder.append("), listener=");
                    stringBuilder.append((Object)MaxAdViewImpl.this.adListener);
                    y2.b(string2, stringBuilder.toString());
                }
                com.applovin.impl.sdk.utils.o.h(MaxAdViewImpl.this.adListener, maxAd, true, true);
            }
        }

        public void onAdDisplayFailed(MaxAd maxAd, MaxError maxError) {
            if (maxAd.equals((Object)MaxAdViewImpl.this.o)) {
                if (y.a()) {
                    y y2 = MaxAdViewImpl.this.logger;
                    String string2 = MaxAdViewImpl.this.tag;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("MaxAdListener.onAdDisplayFailed(ad=");
                    stringBuilder.append((Object)maxAd);
                    stringBuilder.append(", error=");
                    stringBuilder.append((Object)maxError);
                    stringBuilder.append("), listener=");
                    stringBuilder.append((Object)MaxAdViewImpl.this.adListener);
                    y2.b(string2, stringBuilder.toString());
                }
                com.applovin.impl.sdk.utils.o.a(MaxAdViewImpl.this.adListener, maxAd, maxError, true, true);
            }
        }

        public void onAdDisplayed(MaxAd maxAd) {
            if (maxAd.equals((Object)MaxAdViewImpl.this.o)) {
                if (y.a()) {
                    y y2 = MaxAdViewImpl.this.logger;
                    String string2 = MaxAdViewImpl.this.tag;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("MaxAdListener.onAdDisplayed(ad=");
                    stringBuilder.append((Object)maxAd);
                    stringBuilder.append("), listener=");
                    stringBuilder.append((Object)MaxAdViewImpl.this.adListener);
                    y2.b(string2, stringBuilder.toString());
                }
                com.applovin.impl.sdk.utils.o.b(MaxAdViewImpl.this.adListener, maxAd, true, true);
            }
        }

        public void onAdExpanded(MaxAd maxAd) {
            if (maxAd.equals((Object)MaxAdViewImpl.this.o)) {
                if ((MaxAdViewImpl.this.o.N() || MaxAdViewImpl.this.x) && !MaxAdViewImpl.this.k.f()) {
                    this.a = true;
                    MaxAdViewImpl.this.stopAutoRefresh();
                }
                if (y.a()) {
                    y y2 = MaxAdViewImpl.this.logger;
                    String string2 = MaxAdViewImpl.this.tag;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("MaxAdViewAdListener.onAdExpanded(ad=");
                    stringBuilder.append((Object)maxAd);
                    stringBuilder.append("), listener=");
                    stringBuilder.append((Object)MaxAdViewImpl.this.adListener);
                    y2.b(string2, stringBuilder.toString());
                }
                com.applovin.impl.sdk.utils.o.g(MaxAdViewImpl.this.adListener, maxAd, true, true);
            }
        }

        public void onAdHidden(MaxAd maxAd) {
            if (maxAd.equals((Object)MaxAdViewImpl.this.o)) {
                if (y.a()) {
                    y y2 = MaxAdViewImpl.this.logger;
                    String string2 = MaxAdViewImpl.this.tag;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("MaxAdListener.onAdHidden(ad=");
                    stringBuilder.append((Object)maxAd);
                    stringBuilder.append("), listener=");
                    stringBuilder.append((Object)MaxAdViewImpl.this.adListener);
                    y2.b(string2, stringBuilder.toString());
                }
                com.applovin.impl.sdk.utils.o.c(MaxAdViewImpl.this.adListener, maxAd, true, true);
            }
        }

        public void onAdRequestStarted(String string2) {
            if (y.a()) {
                y y2 = MaxAdViewImpl.this.logger;
                String string3 = MaxAdViewImpl.this.tag;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("MaxAdRequestListener.onAdRequestStarted(adUnitId=");
                stringBuilder.append(string2);
                stringBuilder.append("), listener=");
                stringBuilder.append((Object)MaxAdViewImpl.this.requestListener);
                y2.b(string3, stringBuilder.toString());
            }
            com.applovin.impl.sdk.utils.o.a(MaxAdViewImpl.this.requestListener, string2, true, true);
        }

        public void onAdRevenuePaid(MaxAd maxAd) {
            if (y.a()) {
                y y2 = MaxAdViewImpl.this.logger;
                String string2 = MaxAdViewImpl.this.tag;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("MaxAdRevenueListener.onAdRevenuePaid(ad=");
                stringBuilder.append((Object)maxAd);
                stringBuilder.append("), listener=");
                stringBuilder.append((Object)MaxAdViewImpl.this.revenueListener);
                y2.b(string2, stringBuilder.toString());
            }
            com.applovin.impl.sdk.utils.o.a(MaxAdViewImpl.this.revenueListener, maxAd, true, true);
        }
    }

    private class c
    extends b {
        private c() {
        }

        public void onAdLoadFailed(String string2, MaxError maxError) {
            if (y.a()) {
                y y2 = MaxAdViewImpl.this.logger;
                String string3 = MaxAdViewImpl.this.tag;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Failed to precache ad for refresh with error code: ");
                stringBuilder.append(maxError.getCode());
                y2.b(string3, stringBuilder.toString());
            }
            MaxAdViewImpl.this.a(maxError);
        }

        public void onAdLoaded(MaxAd maxAd) {
            if (MaxAdViewImpl.this.t) {
                if (y.a()) {
                    y y2 = MaxAdViewImpl.this.logger;
                    String string2 = MaxAdViewImpl.this.tag;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Ad with ad unit ID '");
                    stringBuilder.append(MaxAdViewImpl.this.adUnitId);
                    stringBuilder.append("' loaded after MaxAdView was destroyed. Destroying the ad.");
                    y2.b(string2, stringBuilder.toString());
                }
                MaxAdViewImpl.this.sdk.am().destroyAd(maxAd);
                return;
            }
            if (y.a()) {
                MaxAdViewImpl.this.logger.b(MaxAdViewImpl.this.tag, "Successfully pre-cached ad for refresh");
            }
            MaxAdViewImpl.this.a(maxAd);
        }
    }

}

