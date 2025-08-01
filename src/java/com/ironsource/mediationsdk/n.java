/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  com.ironsource.mediationsdk.bidding.BiddingDataCallback
 *  com.ironsource.mediationsdk.logger.IronSourceError
 *  com.ironsource.mediationsdk.logger.IronSourceLogger
 *  com.ironsource.mediationsdk.logger.IronSourceLogger$IronSourceTag
 *  com.ironsource.mediationsdk.model.NetworkSettings
 *  com.ironsource.mediationsdk.model.a
 *  java.lang.CharSequence
 *  java.lang.Enum
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.Date
 *  java.util.Map
 *  java.util.Timer
 *  java.util.TimerTask
 *  org.json.JSONObject
 */
package com.ironsource.mediationsdk;

import android.text.TextUtils;
import com.ironsource.mediationsdk.AbstractAdapter;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.M;
import com.ironsource.mediationsdk.O;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdData;
import com.ironsource.mediationsdk.bidding.BiddingDataCallback;
import com.ironsource.mediationsdk.bidding.c;
import com.ironsource.mediationsdk.config.ConfigFile;
import com.ironsource.mediationsdk.events.e;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.logger.IronSourceLogger;
import com.ironsource.mediationsdk.logger.IronSourceLoggerManager;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.sdk.InterstitialSmashListener;
import com.ironsource.mediationsdk.utils.ErrorBuilder;
import java.util.Date;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import org.json.JSONObject;

public final class N
extends O
implements c,
InterstitialSmashListener {
    a a = a.a;
    private M b;
    private Timer i;
    private int j;
    private String k;
    private String l;
    private long m;
    private JSONObject n;
    private final Object o = new Object();
    private boolean p;

    public N(String string, String string2, NetworkSettings networkSettings, M m2, int n2, AbstractAdapter abstractAdapter) {
        super(new com.ironsource.mediationsdk.model.a(networkSettings, networkSettings.getInterstitialSettings(), IronSource.AD_UNIT.INTERSTITIAL), abstractAdapter);
        this.k = string;
        this.l = string2;
        this.b = m2;
        this.i = null;
        this.j = n2;
        this.n = null;
    }

    private void a(int n2, Object[][] arrobject) {
        Map<String, Object> map = this.q();
        if (arrobject != null) {
            int n3 = arrobject.length;
            for (int i2 = 0; i2 < n3; ++i2) {
                try {
                    Object[] arrobject2 = arrobject[i2];
                    map.put((Object)arrobject2[0].toString(), arrobject2[1]);
                }
                catch (Exception exception) {
                    StringBuilder stringBuilder = new StringBuilder("IS sendProviderEvent ");
                    stringBuilder.append(exception.getMessage());
                    super.a(stringBuilder.toString(), 3);
                    break;
                }
                continue;
            }
        }
        com.ironsource.environment.c.a a2 = new com.ironsource.environment.c.a(n2, new JSONObject(map));
        e.d().a(a2);
    }

    private void a(a a2) {
        StringBuilder stringBuilder = new StringBuilder("current state=");
        stringBuilder.append((Object)this.a);
        stringBuilder.append(", new state=");
        stringBuilder.append((Object)a2);
        super.a(stringBuilder.toString(), 0);
        this.a = a2;
    }

    private void b(String string) {
        StringBuilder stringBuilder = new StringBuilder("ProgIsSmash ");
        stringBuilder.append(this.n());
        stringBuilder.append(" : ");
        stringBuilder.append(string);
        String string2 = stringBuilder.toString();
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.ADAPTER_CALLBACK, string2, 0);
    }

    private void t() {
        try {
            String string = ConfigFile.getConfigFile().getPluginType();
            if (!TextUtils.isEmpty((CharSequence)string)) {
                this.c.setPluginData(string);
            }
            return;
        }
        catch (Throwable throwable) {
            StringBuilder stringBuilder = new StringBuilder("setCustomParams() ");
            stringBuilder.append(throwable.getMessage());
            super.a(stringBuilder.toString(), 0);
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void u() {
        Object object;
        Object object2 = object = this.o;
        synchronized (object2) {
            Timer timer = this.i;
            if (timer != null) {
                timer.cancel();
                this.i = null;
            }
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void v() {
        Object object;
        Object object2 = object = this.o;
        synchronized (object2) {
            Timer timer;
            super.a("start timer", 0);
            this.u();
            this.i = timer = new Timer();
            timer.schedule(new TimerTask(this){
                private /* synthetic */ N a;
                {
                    this.a = n2;
                }

                public final void run() {
                    N n2 = this.a;
                    StringBuilder stringBuilder = new StringBuilder("timed out state=");
                    stringBuilder.append(this.a.a.name());
                    stringBuilder.append(" isBidder=");
                    stringBuilder.append(this.a.h());
                    n2.a(stringBuilder.toString(), 0);
                    if (this.a.a == a.b && this.a.h()) {
                        this.a.a(a.a);
                        return;
                    }
                    this.a.a(a.f);
                    long l2 = new Date().getTime() - this.a.m;
                    this.a.b.a(ErrorBuilder.buildLoadFailedError("timed out"), this.a, l2);
                }
            }, (long)(1000 * this.j));
            return;
        }
    }

    @Override
    public final Map<String, Object> a(AdData adData) {
        JSONObject jSONObject = adData != null ? com.ironsource.mediationsdk.d.c.a(adData.getAdUnitData()) : null;
        try {
            if (this.h()) {
                Map<String, Object> map = this.c.getInterstitialBiddingData(this.f, jSONObject);
                return map;
            }
            return null;
        }
        catch (Throwable throwable) {
            StringBuilder stringBuilder = new StringBuilder("getBiddingData exception: ");
            stringBuilder.append(throwable.getLocalizedMessage());
            super.a(stringBuilder.toString(), 3);
            throwable.printStackTrace();
            return null;
        }
    }

    public final void a() {
        StringBuilder stringBuilder = new StringBuilder("isBidder = ");
        stringBuilder.append(this.h());
        stringBuilder.append(", shouldEarlyInit = ");
        stringBuilder.append(this.i());
        super.a(stringBuilder.toString(), 0);
        this.p = true;
        this.a(a.b);
        this.t();
        try {
            if (this.h()) {
                this.c.initInterstitialForBidding(this.k, this.l, this.f, this);
                return;
            }
            this.c.initInterstitial(this.k, this.l, this.f, this);
            return;
        }
        catch (Throwable throwable) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append(this.n());
            stringBuilder2.append(" initForBidding exception : ");
            stringBuilder2.append(throwable.getLocalizedMessage());
            super.a(stringBuilder2.toString(), 3);
            throwable.printStackTrace();
            this.onInterstitialInitFailed(new IronSourceError(1041, throwable.getLocalizedMessage()));
            return;
        }
    }

    @Override
    public final void a(AdData adData, BiddingDataCallback biddingDataCallback) {
        this.a(2020, null);
        JSONObject jSONObject = null;
        if (adData != null) {
            jSONObject = com.ironsource.mediationsdk.d.c.a(adData.getAdUnitData());
        }
        try {
            this.c.collectInterstitialBiddingData(this.f, jSONObject, biddingDataCallback);
            return;
        }
        catch (Throwable throwable) {
            StringBuilder stringBuilder = new StringBuilder("collectBiddingData exception: ");
            stringBuilder.append(throwable.getLocalizedMessage());
            super.a(stringBuilder.toString(), 3);
            throwable.printStackTrace();
            return;
        }
    }

    public final void a(String string, JSONObject jSONObject) {
        try {
            this.m = new Date().getTime();
            this.n = jSONObject;
            super.a("loadInterstitial", 0);
            this.e = false;
            if (this.h()) {
                this.v();
                this.a(a.d);
                this.c.loadInterstitialForBidding(this.f, jSONObject, string, this);
                return;
            }
            if (this.a == a.a) {
                this.v();
                this.a(a.b);
                this.t();
                this.c.initInterstitial(this.k, this.l, this.f, this);
                return;
            }
            this.v();
            this.a(a.d);
            this.c.loadInterstitial(this.f, jSONObject, this);
            return;
        }
        catch (Throwable throwable) {
            StringBuilder stringBuilder = new StringBuilder("loadInterstitial exception: ");
            stringBuilder.append(throwable.getLocalizedMessage());
            super.a(stringBuilder.toString(), 3);
            throwable.printStackTrace();
            this.onInterstitialAdLoadFailed(new IronSourceError(5005, throwable.getLocalizedMessage()));
            return;
        }
    }

    public final void b() {
        try {
            this.c.showInterstitial(this.f, this);
            return;
        }
        catch (Throwable throwable) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(this.n());
            stringBuilder.append("showInterstitial exception : ");
            stringBuilder.append(throwable.getLocalizedMessage());
            super.a(stringBuilder.toString(), 3);
            throwable.printStackTrace();
            this.onInterstitialAdShowFailed(new IronSourceError(1039, throwable.getLocalizedMessage()));
            return;
        }
    }

    @Override
    public final IronSource.AD_UNIT d() {
        return IronSource.AD_UNIT.INTERSTITIAL;
    }

    @Override
    public final String e() {
        return "ProgIsSmash";
    }

    public final boolean g() {
        if (this.a != a.e) {
            return false;
        }
        try {
            boolean bl = this.c.isInterstitialReady(this.f);
            return bl;
        }
        catch (Throwable throwable) {
            StringBuilder stringBuilder = new StringBuilder("isReadyToShow exception: ");
            stringBuilder.append(throwable.getLocalizedMessage());
            super.a(stringBuilder.toString(), 3);
            throwable.printStackTrace();
            Object[][] arrobject = new Object[2][];
            Object[] arrobject2 = new Object[]{"errorCode", 5002};
            arrobject[0] = arrobject2;
            Object[] arrobject3 = new Object[]{"reason", throwable.getLocalizedMessage()};
            arrobject[1] = arrobject3;
            this.a(82322, arrobject);
            return false;
        }
    }

    @Override
    public final void onInterstitialAdClicked() {
        this.b("onInterstitialAdClicked");
        this.b.d(this);
    }

    @Override
    public final void onInterstitialAdClosed() {
        this.b("onInterstitialAdClosed");
        this.b.b(this);
    }

    @Override
    public final void onInterstitialAdLoadFailed(IronSourceError ironSourceError) {
        StringBuilder stringBuilder = new StringBuilder("onInterstitialAdLoadFailed error=");
        stringBuilder.append(ironSourceError.getErrorMessage());
        stringBuilder.append(" state=");
        stringBuilder.append(this.a.name());
        this.b(stringBuilder.toString());
        this.u();
        if (this.a != a.d) {
            return;
        }
        this.a(a.f);
        long l2 = new Date().getTime() - this.m;
        this.b.a(ironSourceError, this, l2);
    }

    @Override
    public final void onInterstitialAdOpened() {
        this.b("onInterstitialAdOpened");
        this.b.a(this);
    }

    @Override
    public final void onInterstitialAdReady() {
        StringBuilder stringBuilder = new StringBuilder("onInterstitialAdReady state=");
        stringBuilder.append(this.a.name());
        this.b(stringBuilder.toString());
        this.u();
        if (this.a != a.d) {
            return;
        }
        this.a(a.e);
        long l2 = new Date().getTime() - this.m;
        this.b.a(this, l2);
    }

    @Override
    public final void onInterstitialAdShowFailed(IronSourceError ironSourceError) {
        StringBuilder stringBuilder = new StringBuilder("onInterstitialAdShowFailed error=");
        stringBuilder.append(ironSourceError.getErrorMessage());
        this.b(stringBuilder.toString());
        this.b.a(ironSourceError, this);
    }

    @Override
    public final void onInterstitialAdShowSucceeded() {
        this.b("onInterstitialAdShowSucceeded");
        this.b.c(this);
    }

    @Override
    public final void onInterstitialAdVisible() {
        this.b("onInterstitialAdVisible");
        this.b.e(this);
    }

    @Override
    public final void onInterstitialInitFailed(IronSourceError ironSourceError) {
        StringBuilder stringBuilder = new StringBuilder("onInterstitialInitFailed error");
        stringBuilder.append(ironSourceError.getErrorMessage());
        stringBuilder.append(" state=");
        stringBuilder.append(this.a.name());
        this.b(stringBuilder.toString());
        if (this.a != a.b) {
            return;
        }
        this.u();
        this.a(a.a);
        this.b.b(ironSourceError, this);
        if (!this.h()) {
            long l2 = new Date().getTime() - this.m;
            this.b.a(ironSourceError, this, l2);
        }
    }

    @Override
    public final void onInterstitialInitSuccess() {
        StringBuilder stringBuilder = new StringBuilder("onInterstitialInitSuccess state=");
        stringBuilder.append(this.a.name());
        this.b(stringBuilder.toString());
        if (this.a != a.b) {
            return;
        }
        this.u();
        if (!this.h() && !this.p) {
            this.a(a.d);
            this.v();
            try {
                this.c.loadInterstitial(this.f, this.n, this);
            }
            catch (Throwable throwable) {
                StringBuilder stringBuilder2 = new StringBuilder("onInterstitialInitSuccess exception: ");
                stringBuilder2.append(throwable.getLocalizedMessage());
                super.a(stringBuilder2.toString(), 3);
                throwable.printStackTrace();
                this.onInterstitialAdLoadFailed(new IronSourceError(5005, throwable.getLocalizedMessage()));
            }
        } else {
            this.p = false;
            this.a(a.c);
        }
        this.b.f(this);
    }

    public static final class a
    extends Enum<a> {
        public static final /* enum */ a a;
        public static final /* enum */ a b;
        public static final /* enum */ a c;
        public static final /* enum */ a d;
        public static final /* enum */ a e;
        public static final /* enum */ a f;
        private static final /* synthetic */ a[] g;

        static {
            a a2;
            a a3;
            a a4;
            a a5;
            a a6;
            a a7;
            a = a6 = new a();
            b = a5 = new a();
            c = a3 = new a();
            d = a2 = new a();
            e = a4 = new a();
            f = a7 = new a();
            g = new a[]{a6, a5, a3, a2, a4, a7};
        }

        public static a valueOf(String string) {
            return (a)Enum.valueOf(a.class, (String)string);
        }

        public static a[] values() {
            return (a[])g.clone();
        }
    }

}

