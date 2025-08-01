/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.text.TextUtils
 *  android.util.Log
 *  com.ironsource.environment.c.a
 *  com.ironsource.mediationsdk.AbstractAdapter
 *  com.ironsource.mediationsdk.IronSource
 *  com.ironsource.mediationsdk.IronSource$AD_UNIT
 *  com.ironsource.mediationsdk.adunit.a.a
 *  com.ironsource.mediationsdk.d
 *  com.ironsource.mediationsdk.demandOnly.ISDemandOnlyInterstitialListener
 *  com.ironsource.mediationsdk.demandOnly.j
 *  com.ironsource.mediationsdk.demandOnly.j$a
 *  com.ironsource.mediationsdk.demandOnly.k
 *  com.ironsource.mediationsdk.demandOnly.l
 *  com.ironsource.mediationsdk.demandOnly.o
 *  com.ironsource.mediationsdk.demandOnly.q
 *  com.ironsource.mediationsdk.demandOnly.q$b
 *  com.ironsource.mediationsdk.events.e
 *  com.ironsource.mediationsdk.f
 *  com.ironsource.mediationsdk.g
 *  com.ironsource.mediationsdk.i
 *  com.ironsource.mediationsdk.j
 *  com.ironsource.mediationsdk.k
 *  com.ironsource.mediationsdk.logger.IronLog
 *  com.ironsource.mediationsdk.logger.IronSourceError
 *  com.ironsource.mediationsdk.model.NetworkSettings
 *  com.ironsource.mediationsdk.model.a
 *  com.ironsource.mediationsdk.services.a
 *  com.ironsource.mediationsdk.services.a$a
 *  com.ironsource.mediationsdk.utils.ErrorBuilder
 *  com.ironsource.mediationsdk.utils.IronSourceUtils
 *  com.ironsource.mediationsdk.utils.d
 *  com.ironsource.sdk.controller.h
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.List
 *  java.util.Map
 *  java.util.TimerTask
 *  org.json.JSONObject
 */
package com.ironsource.mediationsdk.demandOnly;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.ironsource.environment.ContextProvider;
import com.ironsource.mediationsdk.AbstractAdapter;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.d;
import com.ironsource.mediationsdk.demandOnly.ISDemandOnlyInterstitialListener;
import com.ironsource.mediationsdk.demandOnly.b;
import com.ironsource.mediationsdk.demandOnly.j;
import com.ironsource.mediationsdk.demandOnly.l;
import com.ironsource.mediationsdk.demandOnly.o;
import com.ironsource.mediationsdk.demandOnly.q;
import com.ironsource.mediationsdk.e;
import com.ironsource.mediationsdk.f;
import com.ironsource.mediationsdk.i;
import com.ironsource.mediationsdk.j;
import com.ironsource.mediationsdk.k;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.sdk.InterstitialSmashListener;
import com.ironsource.mediationsdk.services.MediationServices;
import com.ironsource.mediationsdk.services.a;
import com.ironsource.mediationsdk.utils.ErrorBuilder;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.ironsource.sdk.controller.h;
import java.util.List;
import java.util.Map;
import java.util.TimerTask;
import org.json.JSONObject;

public final class g
extends com.ironsource.mediationsdk.demandOnly.j
implements InterstitialSmashListener,
h {
    private com.ironsource.mediationsdk.utils.d i;
    private com.ironsource.mediationsdk.utils.d j;
    private ISDemandOnlyInterstitialListener k;
    private j l;
    private f m;
    private q n = new q.b();
    private final a o = MediationServices.getProvider().getSessionDepthService();
    private final a.a p = MediationServices.getEditor().getSessionDepthServiceEditor();

    public g(String string2, String string3, NetworkSettings networkSettings, ISDemandOnlyInterstitialListener iSDemandOnlyInterstitialListener, long l2, AbstractAdapter abstractAdapter, f f2) {
        super(new com.ironsource.mediationsdk.model.a(networkSettings, networkSettings.getInterstitialSettings(), IronSource.AD_UNIT.INTERSTITIAL), abstractAdapter);
        this.k = iSDemandOnlyInterstitialListener;
        this.d = l2;
        this.a.initInterstitial(string2, string3, this.c, (InterstitialSmashListener)this);
        this.m = f2;
    }

    private void a(int n2, Object[][] arrobject) {
        Map map = this.b();
        if (arrobject != null) {
            int n3 = arrobject.length;
            for (int i2 = 0; i2 < n3; ++i2) {
                try {
                    Object[] arrobject2 = arrobject[i2];
                    map.put((Object)arrobject2[0].toString(), arrobject2[1]);
                }
                catch (Exception exception) {
                    IronLog ironLog = IronLog.INTERNAL;
                    StringBuilder stringBuilder = new StringBuilder("Exception: ");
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

    private void a(IronSourceError ironSourceError, long l2) {
        boolean bl = ironSourceError.getErrorCode() == 1158;
        if (bl) {
            Object[][] arrobject = new Object[2][];
            Object[] arrobject2 = new Object[]{"duration", l2};
            arrobject[0] = arrobject2;
            Object[] arrobject3 = new Object[]{"errorCode", ironSourceError.getErrorCode()};
            arrobject[1] = arrobject3;
            this.a(2213, arrobject);
            return;
        }
        Object[][] arrobject = new Object[3][];
        Object[] arrobject4 = new Object[]{"duration", l2};
        arrobject[0] = arrobject4;
        Object[] arrobject5 = new Object[]{"errorCode", ironSourceError.getErrorCode()};
        arrobject[1] = arrobject5;
        Object[] arrobject6 = new Object[]{"reason", ironSourceError.getErrorMessage()};
        arrobject[2] = arrobject6;
        this.a(2200, arrobject);
    }

    private void a(List<String> list, String string2) {
        g.a(list, (String)this.e(), (int)this.f(), (String)this.h, (String)string2);
    }

    private void l() {
        this.j = new com.ironsource.mediationsdk.utils.d();
        this.a.loadInterstitial(this.c, null, (InterstitialSmashListener)this);
    }

    private void m() {
        if (!this.m.a.a()) {
            IronLog.INTERNAL.verbose("can't load the interstitial the auction isn't enabled");
            this.a(new IronSourceError(1063, "Missing server configuration"));
            return;
        }
        this.a(82500, null);
        k k2 = this.n();
        IronLog ironLog = IronLog.INTERNAL;
        StringBuilder stringBuilder = new StringBuilder("auction waterfallString = ");
        stringBuilder.append(k2.j());
        ironLog.verbose(stringBuilder.toString());
        Object[][] arrobject = new Object[1][];
        Object[] arrobject2 = new Object[]{"ext1", k2.j()};
        arrobject[0] = arrobject2;
        this.a(82510, arrobject);
        this.m.a(ContextProvider.getInstance().getApplicationContext(), k2, (d)this);
    }

    private k n() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.f());
        stringBuilder.append(this.e());
        String string2 = stringBuilder.toString();
        k k2 = new k(IronSource.AD_UNIT.INTERSTITIAL);
        k2.b(IronSourceUtils.isEncryptedResponse());
        k2.c(true);
        k2.a(true);
        k2.b(string2);
        k2.a(this.g());
        k2.a(this.o.a(IronSource.AD_UNIT.INTERSTITIAL));
        i i2 = new i(this.e(), false);
        i2.a(this.n.a());
        Map map = this.a.getInterstitialBiddingData(this.c, new JSONObject());
        if (map != null) {
            i2.a(map);
        }
        k2.a(i2);
        return k2;
    }

    private void o() {
        this.e = null;
        this.f = null;
        this.h = null;
        this.l = new j();
    }

    public final void a() {
        IronLog ironLog = IronLog.INTERNAL;
        StringBuilder stringBuilder = new StringBuilder("state=");
        stringBuilder.append(this.i());
        ironLog.verbose(stringBuilder.toString());
        j.a[] arra = new j.a[]{j.a.a, j.a.c};
        j.a a2 = this.a(arra, j.a.b);
        if (a2 != j.a.a && a2 != j.a.c) {
            String string2 = a2 == j.a.b ? "load already in progress" : "cannot load because show is in progress";
            IronSourceError ironSourceError = new IronSourceError(1050, string2);
            this.k.onInterstitialAdLoadFailed(this.g(), ironSourceError);
            return;
        }
        this.o();
        this.a(2002, null);
        this.i = new com.ironsource.mediationsdk.utils.d();
        this.a(new TimerTask(this){
            private /* synthetic */ g a;
            {
                this.a = g2;
            }

            public final void run() {
                IronLog ironLog = IronLog.INTERNAL;
                StringBuilder stringBuilder = new StringBuilder("load timed out state=");
                stringBuilder.append(this.a.i());
                ironLog.verbose(stringBuilder.toString());
                this.a.a(new IronSourceError(1052, "load timed out"));
            }
        });
        if (this.k()) {
            IronSourceError ironSourceError = ErrorBuilder.buildLoadFailedError((String)"loadInterstitial must be called by non bidder instances");
            this.a(2303, null);
            this.a(ironSourceError);
            return;
        }
        if (this.h()) {
            this.m();
            return;
        }
        this.l();
    }

    public final void a(int n2, String string2, int n3, String string3, long l2) {
        IronLog ironLog = IronLog.INTERNAL;
        StringBuilder stringBuilder = new StringBuilder("error ");
        stringBuilder.append(n2);
        stringBuilder.append(" - ");
        stringBuilder.append(string2);
        ironLog.verbose(stringBuilder.toString());
        this.e = null;
        this.f = null;
        Object[][] arrobject = new Object[4][];
        Object[] arrobject2 = new Object[]{"errorCode", n2};
        arrobject[0] = arrobject2;
        arrobject[1] = new Object[]{"reason", string2};
        Object[] arrobject3 = new Object[]{"duration", l2};
        arrobject[2] = arrobject3;
        Object[] arrobject4 = new Object[]{"ext1", this.i()};
        arrobject[3] = arrobject4;
        this.a(82300, arrobject);
        if (!this.b(j.a.b)) {
            return;
        }
        this.a(new IronSourceError(1164, "No available ad to load"));
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void a(o o2) {
        IronLog ironLog = IronLog.INTERNAL;
        StringBuilder stringBuilder = new StringBuilder("state=");
        stringBuilder.append(this.i());
        ironLog.verbose(stringBuilder.toString());
        j.a[] arra = new j.a[]{j.a.a, j.a.c};
        j.a a2 = this.a(arra, j.a.b);
        if (a2 != j.a.a && a2 != j.a.c) {
            String string2 = a2 == j.a.b ? "load already in progress" : "cannot load because show is in progress";
            this.a(new IronSourceError(1050, string2));
            return;
        }
        this.o();
        this.a(2002, null);
        this.i = new com.ironsource.mediationsdk.utils.d();
        this.a(new TimerTask(this){
            private /* synthetic */ g a;
            {
                this.a = g2;
            }

            public final void run() {
                IronLog ironLog = IronLog.INTERNAL;
                StringBuilder stringBuilder = new StringBuilder("load timed out state=");
                stringBuilder.append(this.a.i());
                ironLog.verbose(stringBuilder.toString());
                this.a.a(new IronSourceError(1052, "load timed out"));
            }
        });
        if (!this.k()) {
            this.a(new IronSourceError(2303, "loadInterstitialWithAdm: must be called by bidder instance"));
            return;
        }
        try {
            e.a a3 = (e.a)o2.a((l)new com.ironsource.mediationsdk.demandOnly.k());
            com.ironsource.mediationsdk.adunit.a.a a4 = new b.a(a3.b).a(this.e());
            if (a4 == null) {
                IronSourceError ironSourceError = ErrorBuilder.buildLoadFailedError((String)"loadInterstitialWithAdm invalid enriched adm");
                this.a(2303, null);
                this.a(ironSourceError);
                return;
            }
            String string3 = a4.b();
            if (string3 == null) {
                IronLog.INTERNAL.error("serverData is null");
                this.a(new IronSourceError(1162, "No available ad to load"));
                return;
            }
            this.a(string3);
            this.b(a3.a);
            this.a(a3.d);
            this.a(82002, null);
            this.l.c(a4.g());
            this.j = new com.ironsource.mediationsdk.utils.d();
            this.a.loadInterstitialForBidding(this.c, null, string3, (InterstitialSmashListener)this);
            return;
        }
        catch (Exception exception) {
            StringBuilder stringBuilder2 = new StringBuilder("loadInterstitialWithAdm: Exception= ");
            stringBuilder2.append(exception.getMessage());
            this.a(ErrorBuilder.buildLoadFailedError((String)stringBuilder2.toString()));
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    public final void a(e.a a2, long l2, int n2, String string2) {
        block10 : {
            String string3;
            block11 : {
                IronSourceError ironSourceError;
                block9 : {
                    block8 : {
                        IronLog.INTERNAL.verbose();
                        this.e = a2.a;
                        this.f = a2.d;
                        b.a a3 = new b.a(a2.b);
                        if (!a3.b()) {
                            com.ironsource.mediationsdk.a.a a4 = a2.h;
                            if (a4 != null) {
                                this.n = a4.a(this.g());
                            }
                            com.ironsource.mediationsdk.adunit.a.a a5 = a3.a(0);
                            this.l.c(a5.g());
                            this.l.a(a5.i());
                            this.l.b(a5.h());
                            string3 = a5.b();
                            this.a(string3);
                        } else {
                            string3 = "";
                        }
                        if (!TextUtils.isEmpty((CharSequence)string2)) {
                            Object[][] arrobject = new Object[2][];
                            Object[] arrobject2 = new Object[]{"errorCode", n2};
                            arrobject[0] = arrobject2;
                            arrobject[1] = new Object[]{"reason", string2};
                            this.a(88002, arrobject);
                        }
                        Object[][] arrobject = new Object[1][];
                        Object[] arrobject3 = new Object[]{"duration", l2};
                        arrobject[0] = arrobject3;
                        this.a(82301, arrobject);
                        Object[][] arrobject4 = new Object[1][];
                        Object[] arrobject5 = new Object[]{"ext1", a3.a()};
                        arrobject4[0] = arrobject5;
                        this.a(82302, arrobject4);
                        if (!this.b(j.a.b)) {
                            return;
                        }
                        if (!a3.b()) break block8;
                        ironSourceError = new IronSourceError(2213, "There is no available ad to load");
                        IronLog.INTERNAL.error("interstitial - empty waterfall");
                        break block9;
                    }
                    IronLog.INTERNAL.verbose();
                    if (!this.b(j.a.b)) break block10;
                    if (string3 != null) break block11;
                    IronLog.INTERNAL.verbose("serverData is null");
                    ironSourceError = new IronSourceError(1162, "No available ad to load");
                }
                this.a(ironSourceError);
                return;
            }
            this.a(82002, null);
            this.a.loadInterstitialForBidding(this.c, null, string3, (InterstitialSmashListener)this);
        }
    }

    final void a(IronSourceError ironSourceError) {
        IronLog ironLog = IronLog.INTERNAL;
        StringBuilder stringBuilder = new StringBuilder("instanceName = ");
        stringBuilder.append(this.e());
        stringBuilder.append(", error = ");
        stringBuilder.append(ironSourceError.getErrorMessage());
        ironLog.verbose(stringBuilder.toString());
        this.j();
        if (this.a(j.a.b, j.a.a)) {
            this.a(ironSourceError, com.ironsource.mediationsdk.utils.d.a((com.ironsource.mediationsdk.utils.d)this.i));
            this.a((List<String>)this.l.b(), IronSourceUtils.getCurrentMethodName());
            this.k.onInterstitialAdLoadFailed(this.g(), ironSourceError);
        }
    }

    public final void a(List<com.ironsource.mediationsdk.adunit.a.a> list, String string2, com.ironsource.mediationsdk.adunit.a.a a2, JSONObject jSONObject, JSONObject jSONObject2, int n2, long l2, int n3, String string3) {
        IronLog.INTERNAL.error("Deprecated: Please use onAuctionSuccess(AuctionDataUtils.AuctionData auctionData, int auctionTrial, long elapsedTime, int troubleshootingErrorCode, String troubleshootingErrorMessage)");
    }

    public final void c() {
        IronLog ironLog = IronLog.INTERNAL;
        StringBuilder stringBuilder = new StringBuilder("instanceName = ");
        stringBuilder.append(this.e());
        stringBuilder.append(", state=");
        stringBuilder.append(this.i());
        ironLog.verbose(stringBuilder.toString());
        this.a(2201, null);
        if (this.a(j.a.c, j.a.d)) {
            this.a.showInterstitial(this.c, (InterstitialSmashListener)this);
            return;
        }
        IronSourceError ironSourceError = this.b(j.a.d) ? new IronSourceError(1064, "showInterstitial error: can't show ad while an ad is already showing") : (this.b(j.a.b) ? new IronSourceError(1065, "showInterstitial error: can't show ad while an ad is loading") : new IronSourceError(1066, "showInterstitial error: no available ads to show"));
        this.k.onInterstitialAdShowFailed(this.g(), ironSourceError);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final boolean d() {
        boolean bl = this.b(j.a.c);
        boolean bl2 = false;
        if (!bl) {
            return false;
        }
        try {
            bl2 = this.a.isInterstitialReady(this.c);
            int n2 = bl2 ? 2211 : 2212;
            this.a(n2, null);
            return bl2;
        }
        catch (Exception exception) {
            IronLog ironLog = IronLog.INTERNAL;
            StringBuilder stringBuilder = new StringBuilder("exception=");
            stringBuilder.append(exception.getMessage());
            ironLog.error(stringBuilder.toString());
            return bl2;
        }
    }

    @Override
    public final void onInterstitialAdClicked() {
        IronLog ironLog = IronLog.ADAPTER_CALLBACK;
        StringBuilder stringBuilder = new StringBuilder("instance name= ");
        stringBuilder.append(this.e());
        ironLog.verbose(stringBuilder.toString());
        this.a(2006, new Object[0][]);
        this.k.onInterstitialAdClicked(this.g());
    }

    @Override
    public final void onInterstitialAdClosed() {
        this.a(j.a.a);
        IronLog ironLog = IronLog.ADAPTER_CALLBACK;
        StringBuilder stringBuilder = new StringBuilder("instance name= ");
        stringBuilder.append(this.e());
        ironLog.verbose(stringBuilder.toString());
        int n2 = this.o.a(IronSource.AD_UNIT.INTERSTITIAL);
        Object[][] arrobject = new Object[1][];
        Object[] arrobject2 = new Object[]{"sessionDepth", n2};
        arrobject[0] = arrobject2;
        this.a(2204, arrobject);
        this.p.b(IronSource.AD_UNIT.INTERSTITIAL);
        this.k.onInterstitialAdClosed(this.g());
    }

    @Override
    public final void onInterstitialAdLoadFailed(IronSourceError ironSourceError) {
        IronLog ironLog = IronLog.ADAPTER_CALLBACK;
        StringBuilder stringBuilder = new StringBuilder("error=");
        stringBuilder.append(ironSourceError.getErrorMessage());
        stringBuilder.append(" instance name= ");
        stringBuilder.append(this.e());
        stringBuilder.append(" state=");
        stringBuilder.append(this.i());
        ironLog.verbose(stringBuilder.toString());
        long l2 = com.ironsource.mediationsdk.utils.d.a((com.ironsource.mediationsdk.utils.d)this.j);
        Object[][] arrobject = new Object[3][];
        Object[] arrobject2 = new Object[]{"errorCode", ironSourceError.getErrorCode()};
        arrobject[0] = arrobject2;
        Object[] arrobject3 = new Object[]{"reason", ironSourceError.getErrorMessage()};
        arrobject[1] = arrobject3;
        Object[] arrobject4 = new Object[]{"duration", l2};
        arrobject[2] = arrobject4;
        this.a(82110, arrobject);
        this.a(ironSourceError);
    }

    @Override
    public final void onInterstitialAdOpened() {
        IronLog ironLog = IronLog.ADAPTER_CALLBACK;
        StringBuilder stringBuilder = new StringBuilder("instance name= ");
        stringBuilder.append(this.e());
        ironLog.verbose(stringBuilder.toString());
        this.a(2005, new Object[0][]);
        this.a((List<String>)this.l.c(), IronSourceUtils.getCurrentMethodName());
        this.k.onInterstitialAdOpened(this.g());
    }

    @Override
    public final void onInterstitialAdReady() {
        IronLog ironLog = IronLog.ADAPTER_CALLBACK;
        StringBuilder stringBuilder = new StringBuilder("instance name= ");
        stringBuilder.append(this.e());
        stringBuilder.append(" state=");
        stringBuilder.append(this.i());
        ironLog.verbose(stringBuilder.toString());
        this.j();
        Object[][] arrobject = new Object[1][];
        Object[] arrobject2 = new Object[]{"duration", com.ironsource.mediationsdk.utils.d.a((com.ironsource.mediationsdk.utils.d)this.j)};
        arrobject[0] = arrobject2;
        this.a(82003, arrobject);
        if (this.a(j.a.b, j.a.c)) {
            long l2 = com.ironsource.mediationsdk.utils.d.a((com.ironsource.mediationsdk.utils.d)this.i);
            Object[][] arrobject3 = new Object[1][];
            Object[] arrobject4 = new Object[]{"duration", l2};
            arrobject3[0] = arrobject4;
            this.a(2003, arrobject3);
            this.a((List<String>)this.l.a(), IronSourceUtils.getCurrentMethodName());
            this.k.onInterstitialAdReady(this.g());
        }
    }

    @Override
    public final void onInterstitialAdShowFailed(IronSourceError ironSourceError) {
        IronLog ironLog = IronLog.ADAPTER_CALLBACK;
        StringBuilder stringBuilder = new StringBuilder("error=");
        stringBuilder.append(ironSourceError.toString());
        stringBuilder.append(" instance name= ");
        stringBuilder.append(this.e());
        stringBuilder.append(" state=");
        stringBuilder.append(this.i());
        ironLog.verbose(stringBuilder.toString());
        this.a(j.a.a);
        Object[][] arrobject = new Object[2][];
        Object[] arrobject2 = new Object[]{"errorCode", ironSourceError.getErrorCode()};
        arrobject[0] = arrobject2;
        Object[] arrobject3 = new Object[]{"reason", ironSourceError.getErrorMessage()};
        arrobject[1] = arrobject3;
        this.a(2203, arrobject);
        this.k.onInterstitialAdShowFailed(this.g(), ironSourceError);
    }

    @Override
    public final void onInterstitialAdShowSucceeded() {
    }

    @Override
    public final void onInterstitialAdVisible() {
        IronLog ironLog = IronLog.ADAPTER_CALLBACK;
        StringBuilder stringBuilder = new StringBuilder("instance name= ");
        stringBuilder.append(this.e());
        ironLog.verbose(stringBuilder.toString());
        this.a(2210, new Object[0][]);
    }

    @Override
    public final void onInterstitialInitFailed(IronSourceError ironSourceError) {
    }

    @Override
    public final void onInterstitialInitSuccess() {
    }

}

