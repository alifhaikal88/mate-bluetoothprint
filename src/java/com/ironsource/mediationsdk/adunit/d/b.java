/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.text.TextUtils
 *  android.view.View
 *  android.widget.FrameLayout
 *  android.widget.FrameLayout$LayoutParams
 *  com.ironsource.mediationsdk.ISBannerSize
 *  com.ironsource.mediationsdk.IronSource
 *  com.ironsource.mediationsdk.IronSource$AD_UNIT
 *  com.ironsource.mediationsdk.IronSourceBannerLayout
 *  com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBannerInterface
 *  com.ironsource.mediationsdk.adunit.adapter.internal.BaseAdAdapter
 *  com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdViewListener
 *  com.ironsource.mediationsdk.adunit.b.a
 *  com.ironsource.mediationsdk.adunit.b.b
 *  com.ironsource.mediationsdk.adunit.b.c
 *  com.ironsource.mediationsdk.adunit.b.d
 *  com.ironsource.mediationsdk.adunit.b.h
 *  com.ironsource.mediationsdk.adunit.b.j
 *  com.ironsource.mediationsdk.adunit.d.a.c
 *  com.ironsource.mediationsdk.adunit.d.a.c$a
 *  com.ironsource.mediationsdk.logger.IronLog
 *  com.ironsource.mediationsdk.model.NetworkSettings
 *  com.ironsource.mediationsdk.model.Placement
 *  com.ironsource.mediationsdk.model.a
 *  com.ironsource.mediationsdk.n
 *  java.lang.CharSequence
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.Map
 *  org.json.JSONObject
 */
package com.ironsource.mediationsdk.adunit.d;

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import com.ironsource.environment.ContextProvider;
import com.ironsource.mediationsdk.ISBannerSize;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.IronSourceBannerLayout;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBannerInterface;
import com.ironsource.mediationsdk.adunit.adapter.internal.BaseAdAdapter;
import com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdListener;
import com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdViewListener;
import com.ironsource.mediationsdk.adunit.adapter.listener.BannerAdListener;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdData;
import com.ironsource.mediationsdk.adunit.b.d;
import com.ironsource.mediationsdk.adunit.b.h;
import com.ironsource.mediationsdk.adunit.b.j;
import com.ironsource.mediationsdk.adunit.d.a;
import com.ironsource.mediationsdk.adunit.d.a.c;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.model.Placement;
import com.ironsource.mediationsdk.n;
import java.util.Map;
import org.json.JSONObject;

public final class b
extends c<com.ironsource.mediationsdk.adunit.c.b.a>
implements BannerAdListener,
com.ironsource.mediationsdk.adunit.b.c {
    private final IronSourceBannerLayout a;
    private final boolean b;

    public b(a a2, BaseAdAdapter<?, AdapterAdViewListener> baseAdAdapter, IronSourceBannerLayout ironSourceBannerLayout, Placement placement, boolean bl, com.ironsource.mediationsdk.adunit.c.b.a a3) {
        super(a2, baseAdAdapter, new com.ironsource.mediationsdk.model.a(a2.c, a2.c.getBannerSettings(), IronSource.AD_UNIT.BANNER), (com.ironsource.mediationsdk.adunit.c.b.c)a3);
        this.a = ironSourceBannerLayout;
        this.h = placement;
        this.b = bl;
    }

    public final AdData a(String string2, Map<String, Object> map) {
        return new AdData(string2, (Map<String, Object>)this.v(), this.a(map));
    }

    public final Map<String, Object> a(com.ironsource.mediationsdk.adunit.b.b b2) {
        Map map = super.a(b2);
        IronSourceBannerLayout ironSourceBannerLayout = this.a;
        if (ironSourceBannerLayout != null && !ironSourceBannerLayout.isDestroyed()) {
            n.a((Map)map, (ISBannerSize)this.a.getSize());
        }
        if (this.h != null) {
            map.put((Object)"placement", (Object)this.x());
        }
        return map;
    }

    public final Map<String, Object> a(Map<String, Object> map) {
        Map map2 = super.a(map);
        if (this.c != null && this.a != null && TextUtils.isEmpty((CharSequence)this.c.c.getCustomNetwork())) {
            map2.put((Object)"bannerLayout", (Object)this.a);
        }
        return map2;
    }

    public final void a() {
        if (this.e instanceof AdapterBannerInterface) {
            ((AdapterBannerInterface)this.e).loadAd(this.i, ContextProvider.getInstance().getCurrentActiveActivity(), this.a.getSize(), (AdapterAdListener)((Object)this));
            return;
        }
        IronLog.INTERNAL.error(this.b("adapter not instance of AdapterBannerInterface"));
    }

    public final void c() {
        block6 : {
            IronLog.INTERNAL.verbose(this.o());
            this.a(c.a.a);
            if (this.e == null) {
                IronLog.INTERNAL.warning("mAdapter == null");
                return;
            }
            try {
                if (this.e instanceof AdapterBannerInterface) {
                    ((AdapterBannerInterface)this.e).destroyAd(this.i);
                } else {
                    IronLog.INTERNAL.error(this.b("adapter not instance of AdapterBannerInterface"));
                }
            }
            catch (Throwable throwable) {
                StringBuilder stringBuilder = new StringBuilder("destroyBanner - exception = ");
                stringBuilder.append(throwable.getLocalizedMessage());
                stringBuilder.append(" state = ");
                stringBuilder.append((Object)this.g);
                String string2 = stringBuilder.toString();
                IronLog.INTERNAL.error(this.b(string2));
                if (this.f == null) break block6;
                this.f.g.n(string2);
            }
        }
        if (this.f != null) {
            this.f.c.a(this.t().intValue());
        }
    }

    public final boolean d() {
        return false;
    }

    public final boolean e() {
        return this.b;
    }

    public final void onAdLeftApplication() {
        if (this.h != null && this.f != null) {
            this.f.f.g(this.h.getPlacementName());
        }
        if (this.d != null) {
            ((com.ironsource.mediationsdk.adunit.c.b.a)this.d).c((c)this);
        }
    }

    @Override
    public final void onAdLoadSuccess(View view, FrameLayout.LayoutParams layoutParams) {
        super.onAdLoadSuccess();
        if (this.g() && this.d != null) {
            ((com.ironsource.mediationsdk.adunit.c.b.a)this.d).a(this, view, layoutParams);
        }
    }

    public final void onAdOpened() {
        IronLog.INTERNAL.verbose(this.w());
        if (this.g()) {
            super.onAdOpened();
            return;
        }
        if (this.g != c.a.g) {
            Object[] arrobject = new Object[]{this.o(), this.g};
            String string2 = String.format((String)"unexpected onAdOpened for %s, state - %s", (Object[])arrobject);
            if (this.f != null) {
                this.f.g.m(string2);
            }
        }
    }

    public final void onAdScreenDismissed() {
        if (this.h != null && this.f != null) {
            this.f.f.i(this.h.getPlacementName());
        }
        if (this.d != null) {
            ((com.ironsource.mediationsdk.adunit.c.b.a)this.d).b((c)this);
        }
    }

    public final void onAdScreenPresented() {
        if (this.h != null && this.f != null) {
            this.f.f.h(this.h.getPlacementName());
        }
        if (this.d != null) {
            ((com.ironsource.mediationsdk.adunit.c.b.a)this.d).a((c)this);
        }
    }
}

