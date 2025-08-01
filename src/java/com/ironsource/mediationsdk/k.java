/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  android.util.Log
 *  android.view.View
 *  android.widget.FrameLayout
 *  android.widget.FrameLayout$LayoutParams
 *  com.ironsource.mediationsdk.bidding.BiddingDataCallback
 *  com.ironsource.mediationsdk.logger.IronLog
 *  com.ironsource.mediationsdk.logger.IronSourceError
 *  com.ironsource.mediationsdk.model.NetworkSettings
 *  com.ironsource.mediationsdk.model.a
 *  com.ironsource.mediationsdk.model.e
 *  com.ironsource.mediationsdk.utils.d
 *  java.lang.CharSequence
 *  java.lang.Enum
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.Map
 *  org.json.JSONObject
 */
package com.ironsource.mediationsdk;

import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import com.ironsource.mediationsdk.AbstractAdapter;
import com.ironsource.mediationsdk.ISBannerSize;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.IronSourceBannerLayout;
import com.ironsource.mediationsdk.J;
import com.ironsource.mediationsdk.O;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdData;
import com.ironsource.mediationsdk.bidding.BiddingDataCallback;
import com.ironsource.mediationsdk.bidding.c;
import com.ironsource.mediationsdk.c.b;
import com.ironsource.mediationsdk.config.ConfigFile;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.model.e;
import com.ironsource.mediationsdk.n;
import com.ironsource.mediationsdk.sdk.BannerSmashListener;
import com.ironsource.mediationsdk.utils.d;
import java.util.Map;
import org.json.JSONObject;

public final class K
extends O
implements c,
b.a,
BannerSmashListener {
    String a;
    private com.ironsource.mediationsdk.events.d b;
    private b i;
    private a j = a.a;
    private J k;
    private IronSourceBannerLayout l;
    private JSONObject m;
    private int n;
    private String o;
    private e p;
    private final Object q = new Object();
    private d r;
    private boolean s;
    private boolean t;
    private JSONObject u;

    K(com.ironsource.mediationsdk.events.d d2, J j2, NetworkSettings networkSettings, AbstractAdapter abstractAdapter, int n2, String string2, JSONObject jSONObject, int n3, String string3, boolean bl) {
        super(new com.ironsource.mediationsdk.model.a(networkSettings, networkSettings.getBannerSettings(), IronSource.AD_UNIT.BANNER), abstractAdapter);
        this.b = d2;
        this.i = new b(d2.f());
        this.k = j2;
        this.g = n2;
        this.a = string2;
        this.n = n3;
        this.o = string3;
        this.m = jSONObject;
        this.s = bl;
        this.u = null;
        if (this.j()) {
            IronLog ironLog = IronLog.INTERNAL;
            StringBuilder stringBuilder = new StringBuilder("isBidder = ");
            stringBuilder.append(this.h());
            stringBuilder.append(", shouldEarlyInit = ");
            stringBuilder.append(this.i());
            ironLog.verbose(stringBuilder.toString());
            this.t = true;
            this.g();
        }
    }

    K(com.ironsource.mediationsdk.events.d d2, J j2, NetworkSettings networkSettings, AbstractAdapter abstractAdapter, int n2, boolean bl) {
        this(d2, j2, networkSettings, abstractAdapter, n2, "", null, 0, "", bl);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void a(a a2) {
        Object object;
        IronLog ironLog = IronLog.INTERNAL;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.v());
        stringBuilder.append("state = ");
        stringBuilder.append(a2.name());
        ironLog.verbose(stringBuilder.toString());
        Object object2 = object = this.q;
        synchronized (object2) {
            this.j = a2;
            return;
        }
    }

    private void a(IronSourceError ironSourceError) {
        boolean bl = ironSourceError.getErrorCode() == 606;
        if (bl) {
            int n2 = this.s ? 3307 : 3306;
            Object[][] arrobject = new Object[1][];
            Object[] arrobject2 = new Object[]{"duration", d.a((d)this.r)};
            arrobject[0] = arrobject2;
            this.a(n2, arrobject);
        } else {
            int n3 = this.s ? 3301 : 3300;
            Object[][] arrobject = new Object[3][];
            Object[] arrobject3 = new Object[]{"errorCode", ironSourceError.getErrorCode()};
            arrobject[0] = arrobject3;
            Object[] arrobject4 = new Object[]{"reason", ironSourceError.getErrorMessage()};
            arrobject[1] = arrobject4;
            Object[] arrobject5 = new Object[]{"duration", d.a((d)this.r)};
            arrobject[2] = arrobject5;
            this.a(n3, arrobject);
        }
        J j2 = this.k;
        if (j2 != null) {
            j2.a(ironSourceError, this);
        }
    }

    private static boolean a(int n2) {
        return n2 == 3005 || n2 == 3002 || n2 == 3012 || n2 == 3015 || n2 == 3008 || n2 == 3305 || n2 == 3300 || n2 == 3306 || n2 == 3307 || n2 == 3302 || n2 == 3303 || n2 == 3304 || n2 == 3009;
        {
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean a(a a2, a a3) {
        Object object;
        Object object2 = object = this.q;
        synchronized (object2) {
            if (this.j != a2) return false;
            IronLog ironLog = IronLog.INTERNAL;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(this.v());
            stringBuilder.append("set state from '");
            stringBuilder.append((Object)this.j);
            stringBuilder.append("' to '");
            stringBuilder.append((Object)a3);
            stringBuilder.append("'");
            ironLog.verbose(stringBuilder.toString());
            boolean bl = true;
            this.j = a3;
            return bl;
        }
    }

    private void b(String string2) {
        IronLog.INTERNAL.verbose(this.s());
        if (this.a(a.c, a.d)) {
            this.r = new d();
            int n2 = this.s ? 3012 : 3002;
            this.a(n2, null);
            if (this.c != null) {
                try {
                    if (this.h()) {
                        this.c.loadBannerForBidding(this.f, this.u, string2, this.l, this);
                        return;
                    }
                    this.c.loadBanner(this.f, this.u, this.l, this);
                    return;
                }
                catch (Throwable throwable) {
                    IronLog ironLog = IronLog.INTERNAL;
                    StringBuilder stringBuilder = new StringBuilder("Exception while trying to load banner from ");
                    stringBuilder.append(this.c.getProviderName());
                    stringBuilder.append(", exception =  ");
                    stringBuilder.append(throwable.getLocalizedMessage());
                    ironLog.error(stringBuilder.toString());
                    throwable.printStackTrace();
                    this.onBannerAdLoadFailed(new IronSourceError(605, throwable.getLocalizedMessage()));
                    Object[][] arrobject = new Object[2][];
                    Object[] arrobject2 = new Object[]{"errorCode", 5005};
                    arrobject[0] = arrobject2;
                    Object[] arrobject3 = new Object[]{"reason", throwable.getLocalizedMessage()};
                    arrobject[1] = arrobject3;
                    this.a(83322, arrobject);
                    return;
                }
            }
        } else {
            IronLog ironLog = IronLog.INTERNAL;
            StringBuilder stringBuilder = new StringBuilder("wrong state - state = ");
            stringBuilder.append((Object)this.j);
            ironLog.error(stringBuilder.toString());
        }
    }

    private void g() {
        IronLog.INTERNAL.verbose();
        this.a(a.b);
        this.t();
        try {
            if (this.c != null) {
                if (this.h()) {
                    this.c.initBannerForBidding(this.b.a(), this.b.b(), this.f, this);
                    return;
                }
                this.c.initBanners(this.b.a(), this.b.b(), this.f, this);
            }
            return;
        }
        catch (Throwable throwable) {
            IronLog ironLog = IronLog.INTERNAL;
            StringBuilder stringBuilder = new StringBuilder("Exception while trying to init banner from ");
            stringBuilder.append(this.c.getProviderName());
            stringBuilder.append(", exception =  ");
            stringBuilder.append(throwable.getLocalizedMessage());
            ironLog.error(stringBuilder.toString());
            throwable.printStackTrace();
            this.onBannerInitFailed(new IronSourceError(612, throwable.getLocalizedMessage()));
            Object[][] arrobject = new Object[2][];
            Object[] arrobject2 = new Object[]{"errorCode", 5008};
            arrobject[0] = arrobject2;
            Object[] arrobject3 = new Object[]{"reason", throwable.getLocalizedMessage()};
            arrobject[1] = arrobject3;
            this.a(83322, arrobject);
            return;
        }
    }

    private void t() {
        if (this.c == null) {
            return;
        }
        try {
            String string2 = ConfigFile.getConfigFile().getPluginType();
            if (!TextUtils.isEmpty((CharSequence)string2)) {
                this.c.setPluginData(string2);
            }
            return;
        }
        catch (Throwable throwable) {
            IronLog ironLog = IronLog.INTERNAL;
            StringBuilder stringBuilder = new StringBuilder("Exception while trying to set custom params from ");
            stringBuilder.append(this.c.getProviderName());
            stringBuilder.append(", exception =  ");
            stringBuilder.append(throwable.getLocalizedMessage());
            ironLog.error(stringBuilder.toString());
            throwable.printStackTrace();
            Object[][] arrobject = new Object[2][];
            Object[] arrobject2 = new Object[]{"errorCode", 5011};
            arrobject[0] = arrobject2;
            Object[] arrobject3 = new Object[]{"reason", throwable.getLocalizedMessage()};
            arrobject[1] = arrobject3;
            this.a(83322, arrobject);
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean u() {
        Object object;
        Object object2 = object = this.q;
        synchronized (object2) {
            if (this.j != a.e) return false;
            return true;
        }
    }

    private String v() {
        Object[] arrobject = new Object[]{this.s()};
        return String.format((String)"%s - ", (Object[])arrobject);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean w() {
        Object object;
        Object object2 = object = this.q;
        synchronized (object2) {
            if (this.j != a.g) return false;
            return true;
        }
    }

    @Override
    public final Map<String, Object> a(AdData adData) {
        JSONObject jSONObject = adData != null ? com.ironsource.mediationsdk.d.c.a(adData.getAdUnitData()) : null;
        try {
            if (this.h() && this.c != null) {
                Map<String, Object> map = this.c.getBannerBiddingData(this.f, jSONObject);
                return map;
            }
            return null;
        }
        catch (Throwable throwable) {
            IronLog ironLog = IronLog.INTERNAL;
            StringBuilder stringBuilder = new StringBuilder("Exception while trying to getBannerBiddingData from ");
            stringBuilder.append(this.c.getProviderName());
            stringBuilder.append(", exception =  ");
            stringBuilder.append(throwable.getLocalizedMessage());
            ironLog.error(stringBuilder.toString());
            throwable.printStackTrace();
            Object[][] arrobject = new Object[2][];
            Object[] arrobject2 = new Object[]{"errorCode", 5001};
            arrobject[0] = arrobject2;
            Object[] arrobject3 = new Object[]{"reason", throwable.getLocalizedMessage()};
            arrobject[1] = arrobject3;
            this.a(83322, arrobject);
            return null;
        }
    }

    public final void a() {
        IronLog.INTERNAL.verbose(this.s());
        this.a(3305, null);
        this.a(a.g);
        if (this.c == null) {
            IronLog.INTERNAL.warning("mAdapter == null");
            return;
        }
        try {
            this.c.destroyBanner(this.d.a.getBannerSettings());
            return;
        }
        catch (Throwable throwable) {
            IronLog ironLog = IronLog.INTERNAL;
            StringBuilder stringBuilder = new StringBuilder("Exception while trying to destroy banner from ");
            stringBuilder.append(this.c.getProviderName());
            stringBuilder.append(", exception =  ");
            stringBuilder.append(throwable.getLocalizedMessage());
            ironLog.error(stringBuilder.toString());
            throwable.printStackTrace();
            Object[][] arrobject = new Object[2][];
            Object[] arrobject2 = new Object[]{"errorCode", 5010};
            arrobject[0] = arrobject2;
            Object[] arrobject3 = new Object[]{"reason", throwable.getLocalizedMessage()};
            arrobject[1] = arrobject3;
            this.a(83322, arrobject);
            return;
        }
    }

    public final void a(int n2, Object[][] arrobject) {
        e e2;
        JSONObject jSONObject;
        Map<String, Object> map = this.q();
        if (this.w()) {
            map.put((Object)"reason", (Object)"banner is destroyed");
        } else {
            IronSourceBannerLayout ironSourceBannerLayout = this.l;
            if (ironSourceBannerLayout != null) {
                n.a(map, ironSourceBannerLayout.getSize());
            }
        }
        if (!TextUtils.isEmpty((CharSequence)this.a)) {
            map.put((Object)"auctionId", (Object)this.a);
        }
        if ((jSONObject = this.m) != null && jSONObject.length() > 0) {
            map.put((Object)"genericParams", (Object)this.m);
        }
        if ((e2 = this.p) != null) {
            map.put((Object)"placement", (Object)e2.getPlacementName());
        }
        if (K.a(n2)) {
            com.ironsource.mediationsdk.events.e.d();
            com.ironsource.mediationsdk.events.e.a(map, (int)this.n, (String)this.o);
        }
        map.put((Object)"sessionDepth", (Object)this.g);
        if (arrobject != null) {
            int n3 = arrobject.length;
            for (int i2 = 0; i2 < n3; ++i2) {
                try {
                    Object[] arrobject2 = arrobject[i2];
                    map.put((Object)arrobject2[0].toString(), arrobject2[1]);
                }
                catch (Exception exception) {
                    IronLog ironLog = IronLog.INTERNAL;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(this.n());
                    stringBuilder.append(" smash: BN sendMediationEvent ");
                    stringBuilder.append(Log.getStackTraceString((Throwable)exception));
                    ironLog.error(stringBuilder.toString());
                    break;
                }
                continue;
            }
        }
        com.ironsource.environment.c.a a2 = new com.ironsource.environment.c.a(n2, new JSONObject(map));
        com.ironsource.mediationsdk.events.e.d().a(a2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void a(IronSourceBannerLayout ironSourceBannerLayout, e e2, String string2, JSONObject jSONObject) {
        block8 : {
            IronSourceError ironSourceError;
            J j2;
            block7 : {
                block6 : {
                    IronLog.INTERNAL.verbose(this.s());
                    this.p = e2;
                    this.u = jSONObject;
                    if (n.a(ironSourceBannerLayout)) break block6;
                    String string3 = ironSourceBannerLayout == null ? "banner is null" : "banner is destroyed";
                    IronLog.INTERNAL.verbose(string3);
                    j2 = this.k;
                    ironSourceError = new IronSourceError(610, string3);
                    break block7;
                }
                if (this.c != null) break block8;
                IronLog.INTERNAL.verbose("mAdapter is null");
                j2 = this.k;
                ironSourceError = new IronSourceError(611, "mAdapter is null");
            }
            j2.a(ironSourceError, this);
            return;
        }
        this.l = ironSourceBannerLayout;
        this.i.a(this);
        try {
            if (this.h()) {
                this.b(string2);
                return;
            }
            this.g();
            return;
        }
        catch (Throwable throwable) {
            IronLog ironLog = IronLog.INTERNAL;
            StringBuilder stringBuilder = new StringBuilder("exception = ");
            stringBuilder.append(throwable.getLocalizedMessage());
            ironLog.error(stringBuilder.toString());
            throwable.printStackTrace();
            this.onBannerAdLoadFailed(new IronSourceError(605, throwable.getLocalizedMessage()));
            return;
        }
    }

    @Override
    public final void a(AdData adData, BiddingDataCallback biddingDataCallback) {
        this.a(3020, null);
        JSONObject jSONObject = null;
        if (adData != null) {
            jSONObject = com.ironsource.mediationsdk.d.c.a(adData.getAdUnitData());
        }
        try {
            this.c.collectBannerBiddingData(this.f, jSONObject, biddingDataCallback);
            return;
        }
        catch (Throwable throwable) {
            IronLog ironLog = IronLog.INTERNAL;
            StringBuilder stringBuilder = new StringBuilder("Exception while trying to collectBannerBiddingData from ");
            stringBuilder.append(this.c.getProviderName());
            stringBuilder.append(", exception =  ");
            stringBuilder.append(throwable.getLocalizedMessage());
            ironLog.error(stringBuilder.toString());
            throwable.printStackTrace();
            return;
        }
    }

    @Override
    public final void b() {
        block4 : {
            IronSourceError ironSourceError;
            block3 : {
                block2 : {
                    IronLog.INTERNAL.verbose(this.s());
                    if (!this.a(a.b, a.f)) break block2;
                    IronLog.INTERNAL.verbose("init timed out");
                    ironSourceError = new IronSourceError(607, "Timed out");
                    break block3;
                }
                if (!this.a(a.d, a.f)) break block4;
                IronLog.INTERNAL.verbose("load timed out");
                ironSourceError = new IronSourceError(608, "Timed out");
            }
            this.a(ironSourceError);
            return;
        }
        IronLog ironLog = IronLog.INTERNAL;
        StringBuilder stringBuilder = new StringBuilder("unexpected state - ");
        stringBuilder.append((Object)this.j);
        ironLog.error(stringBuilder.toString());
    }

    @Override
    public final IronSource.AD_UNIT d() {
        return IronSource.AD_UNIT.BANNER;
    }

    @Override
    public final String e() {
        return "ProgBannerSmash";
    }

    @Override
    public final void f() {
        this.i.c();
        super.f();
    }

    @Override
    public final void onBannerAdClicked() {
        IronLog.INTERNAL.verbose(this.s());
        this.a(3008, null);
        J j2 = this.k;
        if (j2 != null) {
            j2.a(this);
        }
    }

    @Override
    public final void onBannerAdLeftApplication() {
        IronLog.INTERNAL.verbose(this.s());
        this.a(3304, null);
        J j2 = this.k;
        if (j2 != null) {
            j2.d(this);
        }
    }

    @Override
    public final void onBannerAdLoadFailed(IronSourceError ironSourceError) {
        IronLog ironLog = IronLog.INTERNAL;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.v());
        stringBuilder.append("error = ");
        stringBuilder.append((Object)ironSourceError);
        ironLog.verbose(stringBuilder.toString());
        this.i.d();
        if (this.a(a.d, a.f)) {
            this.a(ironSourceError);
        }
    }

    @Override
    public final void onBannerAdLoaded(View view, FrameLayout.LayoutParams layoutParams) {
        IronLog.INTERNAL.verbose(this.s());
        this.i.d();
        if (this.a(a.d, a.e)) {
            int n2 = this.s ? 3015 : 3005;
            Object[][] arrobject = new Object[1][];
            Object[] arrobject2 = new Object[]{"duration", d.a((d)this.r)};
            arrobject[0] = arrobject2;
            this.a(n2, arrobject);
            J j2 = this.k;
            if (j2 != null) {
                j2.a(this, view, layoutParams);
                return;
            }
        } else {
            int n3 = this.s ? 3017 : 3007;
            this.a(n3, null);
        }
    }

    @Override
    public final void onBannerAdScreenDismissed() {
        IronLog.INTERNAL.verbose(this.s());
        this.a(3303, null);
        J j2 = this.k;
        if (j2 != null) {
            j2.b(this);
        }
    }

    @Override
    public final void onBannerAdScreenPresented() {
        IronLog.INTERNAL.verbose(this.s());
        this.a(3302, null);
        J j2 = this.k;
        if (j2 != null) {
            j2.c(this);
        }
    }

    @Override
    public final void onBannerAdShown() {
        IronLog.INTERNAL.verbose(this.s());
        if (this.u()) {
            this.a(3009, null);
            J j2 = this.k;
            if (j2 != null) {
                j2.e(this);
                return;
            }
        } else {
            IronLog ironLog = IronLog.INTERNAL;
            StringBuilder stringBuilder = new StringBuilder("wrong state - mState = ");
            stringBuilder.append((Object)this.j);
            ironLog.warning(stringBuilder.toString());
            Object[][] arrobject = new Object[3][];
            Object[] arrobject2 = new Object[]{"errorCode", 1};
            arrobject[0] = arrobject2;
            Object[] arrobject3 = new Object[2];
            arrobject3[0] = "reason";
            StringBuilder stringBuilder2 = new StringBuilder("Wrong State - ");
            stringBuilder2.append((Object)this.j);
            arrobject3[1] = stringBuilder2.toString();
            arrobject[1] = arrobject3;
            Object[] arrobject4 = new Object[]{"ext1", this.n()};
            arrobject[2] = arrobject4;
            this.a(83316, arrobject);
        }
    }

    @Override
    public final void onBannerInitFailed(IronSourceError ironSourceError) {
        IronLog ironLog = IronLog.INTERNAL;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.v());
        stringBuilder.append("error = ");
        stringBuilder.append((Object)ironSourceError);
        ironLog.verbose(stringBuilder.toString());
        this.i.d();
        if (this.a(a.b, a.a)) {
            J j2 = this.k;
            if (j2 != null) {
                j2.a(ironSourceError, this);
                return;
            }
        } else {
            IronLog ironLog2 = IronLog.INTERNAL;
            StringBuilder stringBuilder2 = new StringBuilder("wrong state - mState = ");
            stringBuilder2.append((Object)this.j);
            ironLog2.warning(stringBuilder2.toString());
        }
    }

    @Override
    public final void onBannerInitSuccess() {
        IronLog.INTERNAL.verbose(this.s());
        if (this.a(a.b, a.c)) {
            if (this.t) {
                this.t = false;
                return;
            }
            if (!this.h()) {
                if (!n.a(this.l)) {
                    String string2 = this.l == null ? "banner is null" : "banner is destroyed";
                    this.k.a(new IronSourceError(605, string2), this);
                    return;
                }
                this.b(null);
            }
        }
    }

    public static final class a
    extends Enum<a> {
        public static final /* enum */ a a;
        public static final /* enum */ a b;
        public static final /* enum */ a c;
        public static final /* enum */ a d;
        public static final /* enum */ a e;
        public static final /* enum */ a f;
        public static final /* enum */ a g;
        private static final /* synthetic */ a[] h;

        static {
            a a2;
            a a3;
            a a4;
            a a5;
            a a6;
            a a7;
            a a8;
            a = a7 = new a();
            b = a5 = new a();
            c = a8 = new a();
            d = a2 = new a();
            e = a3 = new a();
            f = a6 = new a();
            g = a4 = new a();
            h = new a[]{a7, a5, a8, a2, a3, a6, a4};
        }

        public static a valueOf(String string2) {
            return (a)Enum.valueOf(a.class, (String)string2);
        }

        public static a[] values() {
            return (a[])h.clone();
        }
    }

}

