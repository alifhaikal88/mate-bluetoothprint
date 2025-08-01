/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.graphics.Rect
 *  android.text.TextUtils
 *  android.view.View
 *  android.widget.FrameLayout
 *  android.widget.FrameLayout$LayoutParams
 *  com.ironsource.lifecycle.a.a
 *  com.ironsource.mediationsdk.AdapterUtils
 *  com.ironsource.mediationsdk.ISBannerSize
 *  com.ironsource.mediationsdk.IronSourceBannerLayout
 *  com.ironsource.mediationsdk.IronSourceSegment
 *  com.ironsource.mediationsdk.adunit.adapter.internal.BaseAdAdapter
 *  com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdViewListener
 *  com.ironsource.mediationsdk.adunit.adapter.utility.AdInfo
 *  com.ironsource.mediationsdk.adunit.b.b
 *  com.ironsource.mediationsdk.adunit.b.d
 *  com.ironsource.mediationsdk.adunit.b.h
 *  com.ironsource.mediationsdk.adunit.b.j
 *  com.ironsource.mediationsdk.adunit.c.a.b
 *  com.ironsource.mediationsdk.adunit.c.c.a
 *  com.ironsource.mediationsdk.adunit.c.c.a$a
 *  com.ironsource.mediationsdk.adunit.c.d
 *  com.ironsource.mediationsdk.adunit.c.d$a
 *  com.ironsource.mediationsdk.adunit.c.d.a
 *  com.ironsource.mediationsdk.adunit.c.d.b
 *  com.ironsource.mediationsdk.adunit.d.a.c
 *  com.ironsource.mediationsdk.adunit.e.c
 *  com.ironsource.mediationsdk.d
 *  com.ironsource.mediationsdk.f
 *  com.ironsource.mediationsdk.k
 *  com.ironsource.mediationsdk.logger.IronLog
 *  com.ironsource.mediationsdk.logger.IronSourceError
 *  com.ironsource.mediationsdk.model.NetworkSettings
 *  com.ironsource.mediationsdk.model.Placement
 *  com.ironsource.mediationsdk.model.d
 *  com.ironsource.mediationsdk.q
 *  com.ironsource.mediationsdk.services.a
 *  com.ironsource.mediationsdk.utils.d
 *  com.ironsource.mediationsdk.utils.j
 *  java.lang.CharSequence
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.List
 *  java.util.Map
 *  org.json.JSONObject
 */
package com.ironsource.mediationsdk.adunit.c;

import android.content.Context;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import com.ironsource.environment.ContextProvider;
import com.ironsource.mediationsdk.AdapterUtils;
import com.ironsource.mediationsdk.ISBannerSize;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.IronSourceBannerLayout;
import com.ironsource.mediationsdk.IronSourceSegment;
import com.ironsource.mediationsdk.adunit.adapter.internal.BaseAdAdapter;
import com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdViewListener;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdData;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdInfo;
import com.ironsource.mediationsdk.adunit.b.h;
import com.ironsource.mediationsdk.adunit.b.j;
import com.ironsource.mediationsdk.adunit.c.c.a;
import com.ironsource.mediationsdk.adunit.c.d;
import com.ironsource.mediationsdk.adunit.d.a.c;
import com.ironsource.mediationsdk.d;
import com.ironsource.mediationsdk.f;
import com.ironsource.mediationsdk.k;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.model.Placement;
import com.ironsource.mediationsdk.n;
import com.ironsource.mediationsdk.q;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

public final class b
extends com.ironsource.mediationsdk.adunit.c.d<com.ironsource.mediationsdk.adunit.d.b, AdapterAdViewListener>
implements com.ironsource.mediationsdk.adunit.c.b.a {
    public IronSourceBannerLayout a;
    private boolean t = false;

    public b(List<NetworkSettings> list, com.ironsource.mediationsdk.model.d d2, String string, com.ironsource.mediationsdk.d.c c2, IronSourceSegment ironSourceSegment, boolean bl) {
        super((com.ironsource.mediationsdk.adunit.c.a.a)new com.ironsource.mediationsdk.adunit.c.a.b(string, list, d2), c2, ironSourceSegment, bl);
    }

    private static boolean b(IronSourceBannerLayout ironSourceBannerLayout) {
        return ironSourceBannerLayout != null && !ironSourceBannerLayout.isDestroyed();
    }

    protected final AdData a(NetworkSettings networkSettings, String string) {
        return AdData.createAdDataForNetworkAdapter(networkSettings.getBannerSettings(), this.l.a(), string, this.a);
    }

    protected final /* synthetic */ c a(NetworkSettings networkSettings, BaseAdAdapter baseAdAdapter, int n2, String string) {
        com.ironsource.mediationsdk.adunit.d.a a2 = new com.ironsource.mediationsdk.adunit.d.a(IronSource.AD_UNIT.BANNER, this.l.b(), n2, this.h, string, this.f, this.g, networkSettings, this.l.e());
        com.ironsource.mediationsdk.adunit.d.b b2 = new com.ironsource.mediationsdk.adunit.d.b(a2, baseAdAdapter, this.a, this.i, this.t, this);
        return b2;
    }

    public final Map<String, Object> a(com.ironsource.mediationsdk.adunit.b.b b2) {
        Map map = super.a(b2);
        if (b.b(this.a)) {
            n.a((Map<String, Object>)map, this.a.getSize());
        }
        if (this.i != null) {
            map.put((Object)"placement", (Object)this.n());
        }
        return map;
    }

    protected final JSONObject a(NetworkSettings networkSettings) {
        return networkSettings.getBannerSettings();
    }

    protected final void a(int n2, String string, boolean bl) {
        if (this.t) {
            if (!bl) {
                long l2 = com.ironsource.mediationsdk.utils.d.a((com.ironsource.mediationsdk.utils.d)this.k);
                this.p.c.b(l2, n2, string);
                IronSourceError ironSourceError = new IronSourceError(n2, string);
                q.a().a(this.l.a(), ironSourceError, true);
            }
            if (this.t) {
                this.a(d.a.f);
            }
            this.n.b();
            return;
        }
        super.a(n2, string, bl);
    }

    protected final void a(Context context, k k2, d d2) {
        if (this.e != null) {
            IronSourceBannerLayout ironSourceBannerLayout = this.a;
            ISBannerSize iSBannerSize = null;
            if (ironSourceBannerLayout != null) {
                ISBannerSize iSBannerSize2 = ironSourceBannerLayout.getSize();
                iSBannerSize = null;
                if (iSBannerSize2 != null) {
                    iSBannerSize = this.a.getSize().isSmart() ? (AdapterUtils.isLargeScreen((Context)ContextProvider.getInstance().getApplicationContext()) ? n.a() : ISBannerSize.BANNER) : this.a.getSize();
                }
            }
            k2.a(iSBannerSize);
            this.e.a(context, k2, d2);
            return;
        }
        IronLog.INTERNAL.error(this.a("mAuctionHandler is null"));
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void a(IronSourceBannerLayout ironSourceBannerLayout) {
        String string;
        Object[] arrobject;
        try {
            com.ironsource.mediationsdk.adunit.d.b b2;
            if (!b.b(ironSourceBannerLayout)) {
                arrobject = new Object[1];
                string = ironSourceBannerLayout == null ? "banner is null" : "banner is destroyed";
            }
            IronLog.INTERNAL.verbose("destroying banner");
            com.ironsource.mediationsdk.adunit.c.a a2 = this.n;
            if (a2.a.a == a.a.b) {
                a2.c.a();
            }
            if ((b2 = (com.ironsource.mediationsdk.adunit.d.b)this.b.c) != null) {
                int n2 = b2.t() != null ? b2.t().intValue() : this.s.a(this.l.a());
                this.p.c.a(n2);
                b2.c();
                this.b.a(null);
            }
            n.b(ironSourceBannerLayout);
            this.a = null;
            this.i = null;
            this.t = false;
            this.a(d.a.b);
            return;
        }
        catch (Throwable throwable) {
            StringBuilder stringBuilder = new StringBuilder("destroyBanner - exception = ");
            stringBuilder.append(throwable.getLocalizedMessage());
            stringBuilder.append(" state = ");
            stringBuilder.append((Object)this.m);
            String string2 = stringBuilder.toString();
            IronLog.INTERNAL.error(this.a(string2));
            if (this.p != null) {
                this.p.g.n(string2);
            }
            return;
        }
        arrobject[0] = string;
        String string3 = String.format((String)"can't destroy banner - %s", (Object[])arrobject);
        IronLog ironLog = IronLog.API;
        StringBuilder stringBuilder = new StringBuilder("destroy banner failed - errorMessage = ");
        stringBuilder.append(string3);
        ironLog.error(stringBuilder.toString());
    }

    public final void a(IronSourceBannerLayout ironSourceBannerLayout, Placement placement) {
        String string;
        IronLog ironLog = IronLog.INTERNAL;
        StringBuilder stringBuilder = new StringBuilder("placement = ");
        stringBuilder.append((Object)placement);
        ironLog.verbose(stringBuilder.toString());
        boolean bl = b.b(ironSourceBannerLayout);
        int n2 = 510;
        if (!bl) {
            Object[] arrobject = new Object[1];
            String string2 = ironSourceBannerLayout == null ? "banner is null" : "banner is destroyed";
            arrobject[0] = string2;
            string = String.format((String)"can't load banner - %s", (Object[])arrobject);
        } else if (placement != null && !TextUtils.isEmpty((CharSequence)placement.getPlacementName())) {
            if (com.ironsource.mediationsdk.utils.j.a((Context)ContextProvider.getInstance().getApplicationContext(), (String)placement.getPlacementName(), (IronSource.AD_UNIT)this.l.a())) {
                Object[] arrobject = new Object[]{placement.getPlacementName()};
                string = String.format((String)"placement %s is capped", (Object[])arrobject);
                n2 = com.ironsource.mediationsdk.adunit.a.a.f(this.l.a());
            } else {
                string = null;
            }
        } else {
            Object[] arrobject = new Object[1];
            String string3 = placement == null ? "placement is null" : "placement name is empty";
            arrobject[0] = string3;
            string = String.format((String)"can't load banner - %s", (Object[])arrobject);
            n2 = com.ironsource.mediationsdk.adunit.a.a.b(this.l.a());
        }
        if (!TextUtils.isEmpty((CharSequence)string)) {
            IronLog.API.error(this.a(string));
            this.a(n2, string, false);
            return;
        }
        this.a = ironSourceBannerLayout;
        this.i = placement;
        this.i();
    }

    @Override
    public final void a(c<?> c2) {
        IronLog.INTERNAL.verbose(this.a(c2.o()));
        this.q.e(this.b.a(c2.q()));
    }

    @Override
    public final void a(c<?> c2, View view, FrameLayout.LayoutParams layoutParams) {
        IronLog ironLog = IronLog.INTERNAL;
        StringBuilder stringBuilder = new StringBuilder("mState = ");
        stringBuilder.append((Object)this.m);
        ironLog.verbose(stringBuilder.toString());
        super.f(c2);
        if (this.a(d.a.e, d.a.f)) {
            this.b.a(c2);
            n.a(this.a, view, layoutParams);
            this.n.b();
            this.q.a(this.b.a(c2.q()), this.t);
        }
    }

    protected final com.ironsource.mediationsdk.adunit.c.d.a b() {
        return new com.ironsource.mediationsdk.adunit.c.d.b();
    }

    @Override
    public final void b(c<?> c2) {
        IronLog.INTERNAL.verbose(this.a(c2.o()));
        this.q.f(this.b.a(c2.q()));
    }

    @Override
    public final void c(c<?> c2) {
        IronLog.INTERNAL.verbose(this.a(c2.o()));
        this.q.d(this.b.a(c2.q()));
    }

    protected final boolean c() {
        return this.t;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    public final void d() {
        IronLog.INTERNAL.verbose(this.m());
        try {
            block12 : {
                var2_1 = this.a;
                if (var2_1 == null) {
                    IronLog.INTERNAL.error("mIronSourceBanner is null");
                    this.p.c.b(622);
                    return;
                }
                var3_2 = var2_1.isShown();
                var4_3 = false;
                if (var3_2) break block12;
                var5_4 = IronLog.INTERNAL;
                var6_5 = "banner or one of its parents are INVISIBLE or GONE";
                ** GOTO lbl18
            }
            if (!this.a.hasWindowFocus()) {
                var5_4 = IronLog.INTERNAL;
                var6_5 = "banner has no window focus";
lbl18: // 2 sources:
                var5_4.verbose(var6_5);
                var7_6 = false;
            } else {
                var13_7 = new Rect();
                var7_6 = this.a.getGlobalVisibleRect(var13_7);
                var14_8 = IronLog.INTERNAL;
                var15_9 = new StringBuilder("visible = ");
                var15_9.append(var7_6);
                var14_8.verbose(var15_9.toString());
            }
            if (!var7_6) ** GOTO lbl-1000
            var17_11 = var8_10 = this.r;
            // MONITORENTER : var17_11
        }
        catch (Throwable var1_14) {
            this.p.g.q(var1_14.getMessage());
            return;
        }
        if (this.a(d.a.f, d.a.b)) {
            IronLog.INTERNAL.verbose("start reload");
            this.t = true;
            var4_3 = true;
        } else {
            var10_12 = IronLog.INTERNAL;
            var11_13 = new StringBuilder("wrong state = ");
            var11_13.append((Object)this.m);
            var10_12.error(var11_13.toString());
        }
        // MONITOREXIT : var17_11
        if (var4_3 == false) return;
        this.a(this.a, this.i);
        return;
lbl-1000: // 1 sources:
        {
            IronLog.INTERNAL.verbose("banner is not visible, reload skipped");
            this.p.c.b(613);
            this.n.b();
            return;
        }
    }

    protected final void d(c<?> c2) {
    }

    protected final String e() {
        return "OPW_BN";
    }

    protected final void e(c<?> c2) {
    }

    protected final String f() {
        return "BN";
    }
}

