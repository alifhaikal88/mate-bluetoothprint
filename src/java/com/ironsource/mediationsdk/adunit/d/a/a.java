/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  com.ironsource.mediationsdk.adunit.adapter.internal.AdapterAdFullScreenInterface
 *  com.ironsource.mediationsdk.adunit.b.a
 *  com.ironsource.mediationsdk.adunit.b.d
 *  com.ironsource.mediationsdk.adunit.b.j
 *  com.ironsource.mediationsdk.logger.IronLog
 *  com.ironsource.mediationsdk.logger.IronSourceError
 *  com.ironsource.mediationsdk.model.Placement
 *  com.ironsource.mediationsdk.model.a
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.Locale
 */
package com.ironsource.mediationsdk.adunit.d.a;

import android.app.Activity;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterAdFullScreenInterface;
import com.ironsource.mediationsdk.adunit.adapter.internal.BaseAdAdapter;
import com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdInteractionListener;
import com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdListener;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdData;
import com.ironsource.mediationsdk.adunit.b.d;
import com.ironsource.mediationsdk.adunit.b.j;
import com.ironsource.mediationsdk.adunit.c.b.b;
import com.ironsource.mediationsdk.adunit.d.a.c;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.model.Placement;
import java.util.Locale;

public abstract class a<Listener extends b>
extends c<Listener>
implements AdapterAdInteractionListener {
    public a(com.ironsource.mediationsdk.adunit.d.a a2, BaseAdAdapter<?, ?> baseAdAdapter, com.ironsource.mediationsdk.model.a a3, Listener Listener) {
        super(a2, baseAdAdapter, a3, Listener);
    }

    public final void a(Activity activity, Placement placement) {
        IronLog ironLog = IronLog.INTERNAL;
        StringBuilder stringBuilder = new StringBuilder("placementName = ");
        stringBuilder.append(placement.getPlacementName());
        ironLog.verbose(this.b(stringBuilder.toString()));
        try {
            this.h = placement;
            this.a(c.a.f);
            this.f.f.a(activity, this.x());
            if (this.e instanceof AdapterAdFullScreenInterface) {
                ((AdapterAdFullScreenInterface)this.e).showAd(this.i, (AdapterAdListener)this);
                return;
            }
            IronLog.INTERNAL.error(this.b("showAd - adapter not instance of AdapterAdFullScreenInterface"));
            if (this.f != null) {
                this.f.g.n("showAd - adapter not instance of AdapterAdFullScreenInterface");
            }
            return;
        }
        catch (Throwable throwable) {
            IronSource.AD_UNIT aD_UNIT;
            int n2;
            this.a(c.a.g);
            StringBuilder stringBuilder2 = new StringBuilder("showAd - exception = ");
            stringBuilder2.append(throwable.getLocalizedMessage());
            stringBuilder2.append(" - state = ");
            stringBuilder2.append((Object)this.g);
            String string = stringBuilder2.toString();
            IronLog.INTERNAL.error(this.b(string));
            if (this.f != null) {
                this.f.g.n(string);
            }
            if ((aD_UNIT = this.c.a) == IronSource.AD_UNIT.REWARDED_VIDEO) {
                n2 = 1038;
            } else if (aD_UNIT == IronSource.AD_UNIT.INTERSTITIAL) {
                n2 = 1039;
            } else {
                IronLog ironLog2 = IronLog.INTERNAL;
                StringBuilder stringBuilder3 = new StringBuilder("ad unit not supported - ");
                stringBuilder3.append((Object)aD_UNIT);
                ironLog2.warning(stringBuilder3.toString());
                n2 = 510;
            }
            this.onAdShowFailed(n2, string);
            return;
        }
    }

    public final void a(boolean bl) {
        if (this.f != null) {
            this.f.f.a(bl);
        }
    }

    @Override
    public final boolean b_() {
        block6 : {
            if (this.i != null) {
                if (!this.g()) {
                    return false;
                }
                try {
                    if (this.e instanceof AdapterAdFullScreenInterface) {
                        return ((AdapterAdFullScreenInterface)this.e).isAdAvailable(this.i);
                    }
                    IronLog.INTERNAL.error(this.b("isReadyToShow - adapter not instance of AdapterAdFullScreenInterface"));
                    if (this.f != null) {
                        this.f.g.n("isReadyToShow - adapter not instance of AdapterAdFullScreenInterface");
                        return false;
                    }
                }
                catch (Throwable throwable) {
                    StringBuilder stringBuilder = new StringBuilder("isReadyToShow - exception = ");
                    stringBuilder.append(throwable.getLocalizedMessage());
                    stringBuilder.append(" - state = ");
                    stringBuilder.append((Object)this.g);
                    String string = stringBuilder.toString();
                    IronLog.INTERNAL.error(this.b(string));
                    if (this.f == null) break block6;
                    this.f.g.n(string);
                }
            }
        }
        return false;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void onAdClosed() {
        Object object;
        IronLog.INTERNAL.verbose(this.w());
        Object object2 = object = this.j;
        synchronized (object2) {
            if (this.g == c.a.f) {
                this.a(c.a.a);
                if (this.f != null) {
                    String string = "";
                    if (this.c.a == IronSource.AD_UNIT.REWARDED_VIDEO) {
                        String string2;
                        String string3 = ((b)this.d).h();
                        StringBuilder stringBuilder = new StringBuilder("otherInstanceAvailable = ");
                        if (string3.length() > 0) {
                            StringBuilder stringBuilder2 = new StringBuilder("true|");
                            stringBuilder2.append(string3);
                            string2 = stringBuilder2.toString();
                        } else {
                            string2 = "false";
                        }
                        stringBuilder.append(string2);
                        string = stringBuilder.toString();
                    }
                    this.f.f.a(this.x(), string);
                }
                // MONITOREXIT [2, 8] lbl20 : w: MONITOREXIT : var15_2
                ((b)this.d).b(this);
                return;
            }
            if (this.f != null) {
                j j2 = this.f.g;
                StringBuilder stringBuilder = new StringBuilder("unexpected closed for ");
                stringBuilder.append(this.o());
                stringBuilder.append(" - state = ");
                stringBuilder.append((Object)this.g);
                j2.k(stringBuilder.toString());
            }
            return;
        }
    }

    @Override
    public void onAdEnded() {
        IronLog.INTERNAL.verbose(this.w());
        if (this.f != null) {
            this.f.f.e(this.x());
        }
        ((b)this.d).d(this);
    }

    @Override
    public void onAdShowFailed(int n2, String string) {
        IronLog ironLog = IronLog.INTERNAL;
        StringBuilder stringBuilder = new StringBuilder("error = ");
        stringBuilder.append(n2);
        stringBuilder.append(", ");
        stringBuilder.append(string);
        ironLog.verbose(this.b(stringBuilder.toString()));
        if (this.g == c.a.f) {
            this.a(c.a.g);
            if (this.f != null) {
                this.f.f.a(this.x(), n2, string, "");
            }
            ((b)this.d).a(new IronSourceError(n2, string), this);
            return;
        }
        if (this.f != null) {
            j j2 = this.f.g;
            String string2 = this.o();
            c.a a2 = this.g;
            Locale locale = Locale.ENGLISH;
            Object[] arrobject = new Object[]{string2, a2, n2, string};
            j2.j(String.format((Locale)locale, (String)"unexpected show failed for %s, state - %s, error - %d %s", (Object[])arrobject));
        }
    }

    @Override
    public void onAdShowSuccess() {
        IronLog.INTERNAL.verbose(this.w());
        if (this.f != null) {
            this.f.f.a(this.x());
        }
        ((b)this.d).a(this);
    }

    @Override
    public void onAdStarted() {
        IronLog.INTERNAL.verbose(this.w());
        if (this.f != null) {
            this.f.f.d(this.x());
        }
        ((b)this.d).c(this);
    }

    @Override
    public void onAdVisible() {
        IronLog.INTERNAL.verbose(this.w());
        if (this.f != null) {
            this.f.f.f(this.x());
        }
    }
}

