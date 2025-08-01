/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.Context
 *  android.text.TextUtils
 *  android.view.View
 *  android.widget.FrameLayout
 *  android.widget.FrameLayout$LayoutParams
 *  com.ironsource.environment.c.a
 *  com.ironsource.mediationsdk.AbstractAdapter
 *  com.ironsource.mediationsdk.ISBannerSize
 *  com.ironsource.mediationsdk.IronSource
 *  com.ironsource.mediationsdk.IronSource$AD_UNIT
 *  com.ironsource.mediationsdk.adunit.a.a
 *  com.ironsource.mediationsdk.d
 *  com.ironsource.mediationsdk.demandOnly.ISDemandOnlyBannerListener
 *  com.ironsource.mediationsdk.demandOnly.j
 *  com.ironsource.mediationsdk.demandOnly.j$a
 *  com.ironsource.mediationsdk.demandOnly.k
 *  com.ironsource.mediationsdk.demandOnly.l
 *  com.ironsource.mediationsdk.demandOnly.o
 *  com.ironsource.mediationsdk.events.e
 *  com.ironsource.mediationsdk.f
 *  com.ironsource.mediationsdk.g
 *  com.ironsource.mediationsdk.j
 *  com.ironsource.mediationsdk.k
 *  com.ironsource.mediationsdk.logger.IronLog
 *  com.ironsource.mediationsdk.logger.IronSourceError
 *  com.ironsource.mediationsdk.model.NetworkSettings
 *  com.ironsource.mediationsdk.model.a
 *  com.ironsource.mediationsdk.n
 *  com.ironsource.mediationsdk.services.a
 *  com.ironsource.mediationsdk.services.a$a
 *  com.ironsource.mediationsdk.utils.ErrorBuilder
 *  com.ironsource.mediationsdk.utils.IronSourceUtils
 *  com.ironsource.mediationsdk.utils.d
 *  com.ironsource.sdk.controller.h
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.ArrayList
 *  java.util.HashMap
 *  java.util.List
 *  java.util.Map
 *  java.util.TimerTask
 *  org.json.JSONObject
 */
package com.ironsource.mediationsdk.demandOnly;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import com.ironsource.environment.ContextProvider;
import com.ironsource.environment.thread.IronSourceThreadManager;
import com.ironsource.mediationsdk.AbstractAdapter;
import com.ironsource.mediationsdk.ISBannerSize;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.demandOnly.ISDemandOnlyBannerLayout;
import com.ironsource.mediationsdk.demandOnly.ISDemandOnlyBannerListener;
import com.ironsource.mediationsdk.demandOnly.a;
import com.ironsource.mediationsdk.demandOnly.b;
import com.ironsource.mediationsdk.demandOnly.j;
import com.ironsource.mediationsdk.demandOnly.l;
import com.ironsource.mediationsdk.demandOnly.o;
import com.ironsource.mediationsdk.e;
import com.ironsource.mediationsdk.f;
import com.ironsource.mediationsdk.g;
import com.ironsource.mediationsdk.j;
import com.ironsource.mediationsdk.k;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.n;
import com.ironsource.mediationsdk.sdk.BannerSmashListener;
import com.ironsource.mediationsdk.services.MediationServices;
import com.ironsource.mediationsdk.services.a;
import com.ironsource.mediationsdk.utils.ErrorBuilder;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.ironsource.sdk.controller.h;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TimerTask;
import org.json.JSONObject;

public final class d
extends com.ironsource.mediationsdk.demandOnly.j
implements BannerSmashListener,
h {
    private com.ironsource.mediationsdk.utils.d i;
    private com.ironsource.mediationsdk.utils.d j;
    private String k;
    private String l;
    private j m;
    private f n;
    private ISDemandOnlyBannerLayout o;
    private final com.ironsource.mediationsdk.services.a p = MediationServices.getProvider().getSessionDepthService();
    private final a.a q = MediationServices.getEditor().getSessionDepthServiceEditor();

    public d(String string2, String string3, NetworkSettings networkSettings, long l2, AbstractAdapter abstractAdapter, f f2) {
        super(new com.ironsource.mediationsdk.model.a(networkSettings, networkSettings.getBannerSettings(), IronSource.AD_UNIT.BANNER), abstractAdapter);
        this.d = l2;
        this.k = string2;
        this.l = string3;
        this.m = new j();
        this.a.initBannerForBidding(string2, string3, this.c, (BannerSmashListener)this);
        this.n = f2;
    }

    private void a(int n2, Object[][] arrobject) {
        Map<String, Object> map = this.b();
        if (arrobject != null) {
            int n3 = arrobject.length;
            for (int i2 = 0; i2 < n3; ++i2) {
                try {
                    Object[] arrobject2 = arrobject[i2];
                    if (arrobject2[1] == null) continue;
                    map.put((Object)arrobject2[0].toString(), arrobject2[1]);
                }
                catch (Exception exception) {
                    IronLog.INTERNAL.error(exception.getMessage());
                    break;
                }
                continue;
            }
        }
        com.ironsource.environment.c.a a2 = new com.ironsource.environment.c.a(n2, new JSONObject(map));
        com.ironsource.mediationsdk.events.e.d().a(a2);
    }

    private void a(IronSourceError ironSourceError) {
        IronLog ironLog = IronLog.INTERNAL;
        StringBuilder stringBuilder = new StringBuilder("error = ");
        stringBuilder.append(ironSourceError.getErrorMessage());
        stringBuilder.append(" smash - ");
        stringBuilder.append(this.n());
        ironLog.verbose(stringBuilder.toString());
        if (this.a(j.a.b, j.a.a)) {
            this.j();
            this.a(ironSourceError, com.ironsource.mediationsdk.utils.d.a((com.ironsource.mediationsdk.utils.d)this.i));
            this.a((List<String>)this.m.b(), IronSourceUtils.getCurrentMethodName());
            if (!this.c()) {
                this.o.getListener().a(this.g(), ironSourceError);
            }
        }
    }

    private void a(IronSourceError ironSourceError, long l2) {
        boolean bl = ironSourceError.getErrorCode() == 606;
        if (bl) {
            Object[][] arrobject = new Object[2][];
            Object[] arrobject2 = new Object[]{"errorCode", ironSourceError.getErrorCode()};
            arrobject[0] = arrobject2;
            Object[] arrobject3 = new Object[]{"duration", l2};
            arrobject[1] = arrobject3;
            this.a(3306, arrobject);
            return;
        }
        Object[][] arrobject = new Object[3][];
        Object[] arrobject4 = new Object[]{"errorCode", ironSourceError.getErrorCode()};
        arrobject[0] = arrobject4;
        Object[] arrobject5 = new Object[]{"reason", ironSourceError.getErrorMessage()};
        arrobject[1] = arrobject5;
        Object[] arrobject6 = new Object[]{"duration", l2};
        arrobject[2] = arrobject6;
        this.a(3300, arrobject);
    }

    private void a(List<String> list, String string2) {
        d.a(list, (String)this.e(), (int)this.f(), (String)this.h, (String)string2);
    }

    private boolean c() {
        ISDemandOnlyBannerLayout iSDemandOnlyBannerLayout = this.o;
        return iSDemandOnlyBannerLayout == null || iSDemandOnlyBannerLayout.isDestroyed();
        {
        }
    }

    private void d() {
        this.e = null;
        this.f = null;
        this.m = new j();
    }

    private void l() {
        IronLog.INTERNAL.verbose();
        k k2 = this.m();
        IronSourceThreadManager.INSTANCE.postMediationBackgroundTask(new Runnable(this, k2){
            private /* synthetic */ k a;
            private /* synthetic */ d b;
            {
                this.b = d2;
                this.a = k2;
            }

            public final void run() {
                this.b.a(83500, null);
                IronLog ironLog = IronLog.INTERNAL;
                StringBuilder stringBuilder = new StringBuilder("auction waterfallString = ");
                stringBuilder.append(this.a.j());
                ironLog.verbose(stringBuilder.toString());
                Object[][] arrobject = new Object[1][];
                Object[] arrobject2 = new Object[]{"ext1", this.a.j()};
                arrobject[0] = arrobject2;
                this.b.a(83510, arrobject);
                Context context = ContextProvider.getInstance().getApplicationContext();
                this.b.n.a(context, this.a, (com.ironsource.mediationsdk.d)this.b);
            }
        });
    }

    private k m() {
        ArrayList arrayList = new ArrayList();
        arrayList.add((Object)this.e());
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("");
        stringBuilder.append(this.f());
        stringBuilder.append(this.e());
        String string2 = stringBuilder.toString();
        k k2 = new k(IronSource.AD_UNIT.BANNER);
        k2.a((List)arrayList);
        k2.b(string2);
        k2.a(this.g());
        k2.b(IronSourceUtils.isEncryptedResponse());
        k2.c(true);
        k2.a(true);
        k2.a(this.o.getSize());
        return k2;
    }

    private String n() {
        if (this.b.a.isMultipleInstances()) {
            return this.b.a.getProviderTypeForReflection();
        }
        return this.b.a.getProviderName();
    }

    private void o() {
        IronLog.INTERNAL.verbose();
        this.a(new TimerTask(this){
            private /* synthetic */ d a;
            {
                this.a = d2;
            }

            public final void run() {
                IronLog ironLog = IronLog.INTERNAL;
                StringBuilder stringBuilder = new StringBuilder("load timed out state=");
                stringBuilder.append(this.a.i());
                ironLog.verbose(stringBuilder.toString());
                IronSourceError ironSourceError = new IronSourceError(608, "load timed out");
                this.a.a(ironSourceError);
            }
        });
    }

    public final void a() {
        IronLog.INTERNAL.verbose();
        j.a[] arra = new j.a[]{j.a.c, j.a.b, j.a.d};
        this.a(arra, j.a.a);
        if (this.c()) {
            IronLog.INTERNAL.error("Banner is null or already destroyed and can't be used anymore");
            return;
        }
        this.j();
        ISDemandOnlyBannerLayout iSDemandOnlyBannerLayout = this.o;
        if (iSDemandOnlyBannerLayout != null) {
            iSDemandOnlyBannerLayout.e = true;
            iSDemandOnlyBannerLayout.d = null;
            iSDemandOnlyBannerLayout.b = null;
            iSDemandOnlyBannerLayout.c = null;
            iSDemandOnlyBannerLayout.a = null;
            iSDemandOnlyBannerLayout.removeBannerListener();
        }
        this.o = null;
        if (this.a == null) {
            IronLog.INTERNAL.error("can't destroy adapter. mAdapter == null");
        } else {
            this.a.destroyBanner(this.c);
        }
        this.a(3305, null);
        IronLog ironLog = IronLog.INTERNAL;
        StringBuilder stringBuilder = new StringBuilder("banner layout was destroyed. bannerId: ");
        stringBuilder.append(this.g());
        ironLog.verbose(stringBuilder.toString());
    }

    public final void a(int n2, String string2, int n3, String string3, long l2) {
        IronLog ironLog = IronLog.INTERNAL;
        StringBuilder stringBuilder = new StringBuilder("Auction failed. error ");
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
        this.a(83501, arrobject);
        if (!this.b(j.a.b)) {
            return;
        }
        this.a(new IronSourceError(621, "No available ad to load"));
    }

    public final void a(ISDemandOnlyBannerLayout iSDemandOnlyBannerLayout) {
        IronLog ironLog = IronLog.INTERNAL;
        StringBuilder stringBuilder = new StringBuilder("state=");
        stringBuilder.append(this.i());
        ironLog.verbose(stringBuilder.toString());
        if (iSDemandOnlyBannerLayout == null) {
            Object[][] arrobject = new Object[1][];
            Object[] arrobject2 = new Object[2];
            arrobject2[0] = "reason";
            StringBuilder stringBuilder2 = new StringBuilder("bannerLayout is null | state: ");
            stringBuilder2.append(this.i());
            arrobject2[1] = stringBuilder2.toString();
            arrobject[0] = arrobject2;
            this.a(83309, arrobject);
            return;
        }
        j.a[] arra = new j.a[]{j.a.a, j.a.c};
        j.a a2 = this.a(arra, j.a.b);
        if (a2 != j.a.b && a2 != j.a.d) {
            this.d();
            this.a(3002, null);
            if (!this.h()) {
                IronLog.INTERNAL.verbose("can't load banner when isOneFlow = false");
                this.a(new IronSourceError(1063, "Missing configuration settings"));
                return;
            }
            this.o = iSDemandOnlyBannerLayout;
            this.i = new com.ironsource.mediationsdk.utils.d();
            this.o();
            if (this.n.a.a()) {
                this.l();
                return;
            }
            IronLog.INTERNAL.verbose("can't load the banner the auction isn't enabled");
            this.a(new IronSourceError(1063, "Missing server configuration"));
            return;
        }
        if (iSDemandOnlyBannerLayout.isDestroyed()) {
            Object[][] arrobject = new Object[1][];
            Object[] arrobject3 = new Object[2];
            arrobject3[0] = "reason";
            StringBuilder stringBuilder3 = new StringBuilder("bannerLayout is destroyed | state: ");
            stringBuilder3.append(this.i());
            arrobject3[1] = stringBuilder3.toString();
            arrobject[0] = arrobject3;
            this.a(83309, arrobject);
            return;
        }
        StringBuilder stringBuilder4 = new StringBuilder("banner layout in blocking state | state: ");
        stringBuilder4.append(this.i());
        String string2 = stringBuilder4.toString();
        IronSourceError ironSourceError = new IronSourceError(619, string2);
        iSDemandOnlyBannerLayout.getListener().a(this.g(), ironSourceError);
        this.a(83309, new Object[][]{{"reason", string2}});
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void a(ISDemandOnlyBannerLayout iSDemandOnlyBannerLayout, o o2) {
        IronLog ironLog = IronLog.INTERNAL;
        StringBuilder stringBuilder = new StringBuilder("state=");
        stringBuilder.append(this.i());
        ironLog.verbose(stringBuilder.toString());
        j.a[] arra = new j.a[]{j.a.a, j.a.c};
        j.a a2 = this.a(arra, j.a.b);
        if (a2 != j.a.b && a2 != j.a.d) {
            IronSourceError ironSourceError;
            this.d();
            this.a(3002, null);
            if (this.c()) {
                ironSourceError = new IronSourceError(610, "bannerLayout is null or destroyed");
            } else if (!this.k()) {
                ironSourceError = ErrorBuilder.buildLoadFailedError((String)"loadBannerForBidder in IAB flow must be called by bidder instances");
                this.a(3300, null);
            } else {
                try {
                    e.a a3 = (e.a)o2.a((l)new com.ironsource.mediationsdk.demandOnly.k());
                    com.ironsource.mediationsdk.adunit.a.a a4 = new b.a(a3.b).a(this.e());
                    if (a4 == null) {
                        IronSourceError ironSourceError2 = ErrorBuilder.buildLoadFailedError((String)"loadBannerForBidder invalid enriched ADM");
                        this.a(3300, null);
                        this.a(ironSourceError2);
                        return;
                    }
                    String string2 = a4.b();
                    if (string2 == null) {
                        IronLog.INTERNAL.error("serverData is null");
                        this.a(new IronSourceError(618, "No available ad to load"));
                        return;
                    }
                    this.a(string2);
                    this.b(a3.a);
                    this.a(a3.d);
                    this.a(83302, null);
                    this.m.c(a4.g());
                    this.i = new com.ironsource.mediationsdk.utils.d();
                    this.o();
                    this.a.initBannerForBidding(this.k, this.l, this.c, (BannerSmashListener)this);
                    this.a.loadBannerForDemandOnlyForBidding(this.c, string2, iSDemandOnlyBannerLayout, (BannerSmashListener)this);
                    return;
                }
                catch (Exception exception) {
                    StringBuilder stringBuilder2 = new StringBuilder("loadBannerForBidder: Exception= ");
                    stringBuilder2.append(exception.getMessage());
                    ironSourceError = ErrorBuilder.buildLoadFailedError((String)stringBuilder2.toString());
                }
            }
            this.a(ironSourceError);
            return;
        }
        if (iSDemandOnlyBannerLayout != null && !iSDemandOnlyBannerLayout.isDestroyed()) {
            String string3 = a2 == j.a.b ? "load already in progress" : "cannot load because show is in progress";
            IronSourceError ironSourceError = new IronSourceError(619, string3);
            this.o.getListener().a(this.g(), ironSourceError);
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    public final void a(e.a a2, long l2, int n2, String string2) {
        block7 : {
            String string3;
            block8 : {
                IronSourceError ironSourceError;
                block6 : {
                    b.a a3;
                    block5 : {
                        IronLog.INTERNAL.verbose();
                        this.e = a2.a;
                        this.f = a2.d;
                        a3 = new b.a(a2.b);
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
                        this.a(83502, arrobject);
                        Object[][] arrobject4 = new Object[1][];
                        Object[] arrobject5 = new Object[]{"ext1", a3.a()};
                        arrobject4[0] = arrobject5;
                        this.a(83511, arrobject4);
                        if (!this.b(j.a.b)) {
                            return;
                        }
                        if (!a3.b()) break block5;
                        ironSourceError = new IronSourceError(3306, "There is no available ad to load");
                        IronLog.INTERNAL.error("loadBanner - empty waterfall");
                        break block6;
                    }
                    com.ironsource.mediationsdk.adunit.a.a a4 = a3.a(0);
                    this.m.c(a4.g());
                    this.m.a(a4.i());
                    this.m.b(a4.h());
                    string3 = a4.b();
                    this.a(string3);
                    IronLog.INTERNAL.verbose();
                    if (!this.b(j.a.b)) break block7;
                    if (string3 != null) break block8;
                    IronLog.INTERNAL.verbose("serverData is null");
                    ironSourceError = new IronSourceError(618, "No available ad to load");
                }
                this.a(ironSourceError);
                return;
            }
            this.a(83302, null);
            this.j = new com.ironsource.mediationsdk.utils.d();
            this.a.initBannerForBidding(this.k, this.l, this.c, (BannerSmashListener)this);
            this.a.loadBannerForDemandOnlyForBidding(this.c, string3, this.o, (BannerSmashListener)this);
        }
    }

    public final void a(List<com.ironsource.mediationsdk.adunit.a.a> list, String string2, com.ironsource.mediationsdk.adunit.a.a a2, JSONObject jSONObject, JSONObject jSONObject2, int n2, long l2, int n3, String string3) {
        IronLog.INTERNAL.error("onAuctionSuccess - Deprecated: Please use onAuctionSuccess(AuctionDataUtils.AuctionData auctionData, int auctionTrial, long elapsedTime, int troubleshootingErrorCode, String troubleshootingErrorMessage)");
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Map<String, Object> b() {
        HashMap hashMap = new HashMap();
        try {
            if (this.c()) {
                hashMap.put((Object)"reason", (Object)"banner is destroyed");
            } else {
                n.a((Map)hashMap, (ISBannerSize)this.o.getSize());
            }
            AbstractAdapter abstractAdapter = this.a;
            String string2 = "";
            String string3 = abstractAdapter != null ? this.a.getVersion() : string2;
            hashMap.put((Object)"providerAdapterVersion", (Object)string3);
            if (this.a != null) {
                string2 = this.a.getCoreSDKVersion();
            }
            hashMap.put((Object)"providerSDKVersion", (Object)string2);
            hashMap.put((Object)"spId", (Object)this.b.a.getSubProviderId());
            hashMap.put((Object)"provider", (Object)this.b.a.getAdSourceNameForEvents());
            hashMap.put((Object)"isDemandOnly", (Object)1);
            if (this.h()) {
                hashMap.put((Object)"isOneFlow", (Object)1);
            }
            hashMap.put((Object)"programmatic", (Object)1);
            hashMap.put((Object)"instanceType", (Object)this.b.f);
            if (!TextUtils.isEmpty((CharSequence)this.e)) {
                hashMap.put((Object)"auctionId", (Object)this.e);
            }
            if (this.f != null && this.f.length() > 0) {
                hashMap.put((Object)"genericParams", (Object)this.f);
            }
            if (TextUtils.isEmpty((CharSequence)this.h)) return hashMap;
            {
                hashMap.put((Object)"dynamicDemandSource", (Object)this.h);
                return hashMap;
            }
        }
        catch (Exception exception) {
            IronLog ironLog = IronLog.INTERNAL;
            StringBuilder stringBuilder = new StringBuilder("Instance: ");
            stringBuilder.append(this.e());
            stringBuilder.append(" ");
            stringBuilder.append(exception.getMessage());
            ironLog.error(stringBuilder.toString());
        }
        return hashMap;
    }

    @Override
    public final void onBannerAdClicked() {
        IronLog ironLog = IronLog.INTERNAL;
        StringBuilder stringBuilder = new StringBuilder("smash - ");
        stringBuilder.append(this.n());
        ironLog.verbose(stringBuilder.toString());
        this.a(3008, null);
        if (!this.c()) {
            a a2 = this.o.getListener();
            String string2 = this.g();
            ISDemandOnlyBannerListener iSDemandOnlyBannerListener = (ISDemandOnlyBannerListener)a2.a();
            Runnable runnable = new Runnable(a2, string2, iSDemandOnlyBannerListener){
                private /* synthetic */ String a;
                private /* synthetic */ ISDemandOnlyBannerListener b;
                private /* synthetic */ a c;
                {
                    this.c = a2;
                    this.a = string2;
                    this.b = iSDemandOnlyBannerListener;
                }

                public final void run() {
                    a.a((String)this.a, (String)"onBannerAdClicked()");
                    ISDemandOnlyBannerListener iSDemandOnlyBannerListener = this.b;
                    if (iSDemandOnlyBannerListener != null) {
                        iSDemandOnlyBannerListener.onBannerAdClicked(this.a);
                    }
                }
            };
            boolean bl = iSDemandOnlyBannerListener != null;
            a.a((Runnable)runnable, (boolean)bl);
        }
    }

    @Override
    public final void onBannerAdLeftApplication() {
        IronLog ironLog = IronLog.INTERNAL;
        StringBuilder stringBuilder = new StringBuilder("smash - ");
        stringBuilder.append(this.n());
        ironLog.verbose(stringBuilder.toString());
        this.a(3304, null);
        if (!this.c()) {
            a a2 = this.o.getListener();
            String string2 = this.g();
            ISDemandOnlyBannerListener iSDemandOnlyBannerListener = (ISDemandOnlyBannerListener)a2.a();
            Runnable runnable = new Runnable(a2, string2, iSDemandOnlyBannerListener){
                private /* synthetic */ String a;
                private /* synthetic */ ISDemandOnlyBannerListener b;
                private /* synthetic */ a c;
                {
                    this.c = a2;
                    this.a = string2;
                    this.b = iSDemandOnlyBannerListener;
                }

                public final void run() {
                    a.a((String)this.a, (String)"onBannerAdLeftApplication()");
                    this.b.onBannerAdLeftApplication(this.a);
                }
            };
            boolean bl = iSDemandOnlyBannerListener != null;
            a.a((Runnable)runnable, (boolean)bl);
        }
    }

    @Override
    public final void onBannerAdLoadFailed(IronSourceError ironSourceError) {
        IronLog ironLog = IronLog.INTERNAL;
        StringBuilder stringBuilder = new StringBuilder("smash - ");
        stringBuilder.append(this.n());
        ironLog.verbose(stringBuilder.toString());
        long l2 = com.ironsource.mediationsdk.utils.d.a((com.ironsource.mediationsdk.utils.d)this.j);
        Object[][] arrobject = new Object[3][];
        Object[] arrobject2 = new Object[]{"errorCode", ironSourceError.getErrorCode()};
        arrobject[0] = arrobject2;
        Object[] arrobject3 = new Object[]{"reason", ironSourceError.getErrorMessage()};
        arrobject[1] = arrobject3;
        Object[] arrobject4 = new Object[]{"duration", l2};
        arrobject[2] = arrobject4;
        this.a(83300, arrobject);
        this.a(ironSourceError);
    }

    @Override
    public final void onBannerAdLoaded(View view, FrameLayout.LayoutParams layoutParams) {
        IronLog ironLog = IronLog.INTERNAL;
        StringBuilder stringBuilder = new StringBuilder("smash = ");
        stringBuilder.append(this.n());
        ironLog.verbose(stringBuilder.toString());
        int n2 = this.p.a(IronSource.AD_UNIT.BANNER);
        long l2 = com.ironsource.mediationsdk.utils.d.a((com.ironsource.mediationsdk.utils.d)this.j);
        Object[][] arrobject = new Object[2][];
        Object[] arrobject2 = new Object[]{"sessionDepth", n2};
        arrobject[0] = arrobject2;
        Object[] arrobject3 = new Object[]{"duration", l2};
        arrobject[1] = arrobject3;
        this.a(83305, arrobject);
        if (!this.a(j.a.b, j.a.c)) {
            return;
        }
        this.j();
        if (!this.c()) {
            ISDemandOnlyBannerLayout iSDemandOnlyBannerLayout = this.o;
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new Runnable(iSDemandOnlyBannerLayout, view, layoutParams){
                private /* synthetic */ View a;
                private /* synthetic */ FrameLayout.LayoutParams b;
                private /* synthetic */ ISDemandOnlyBannerLayout c;
                {
                    this.c = iSDemandOnlyBannerLayout;
                    this.a = view;
                    this.b = layoutParams;
                }

                public final void run() {
                    this.c.removeAllViews();
                    android.view.ViewParent viewParent = this.a.getParent();
                    if (viewParent instanceof android.view.ViewGroup) {
                        ((android.view.ViewGroup)viewParent).removeView(this.a);
                    }
                    this.c.a = this.a;
                    this.c.addView(this.a, 0, (android.view.ViewGroup$LayoutParams)this.b);
                }
            });
        }
        long l3 = com.ironsource.mediationsdk.utils.d.a((com.ironsource.mediationsdk.utils.d)this.i);
        Object[][] arrobject4 = new Object[2][];
        Object[] arrobject5 = new Object[]{"sessionDepth", n2};
        arrobject4[0] = arrobject5;
        Object[] arrobject6 = new Object[]{"duration", l3};
        arrobject4[1] = arrobject6;
        this.a(3005, arrobject4);
        this.q.b(IronSource.AD_UNIT.BANNER);
        this.a((List<String>)this.m.a(), IronSourceUtils.getCurrentMethodName());
        if (!this.c()) {
            a a2 = this.o.getListener();
            String string2 = this.g();
            ISDemandOnlyBannerListener iSDemandOnlyBannerListener = (ISDemandOnlyBannerListener)a2.a();
            Runnable runnable = new Runnable(a2, string2, iSDemandOnlyBannerListener){
                private /* synthetic */ String a;
                private /* synthetic */ ISDemandOnlyBannerListener b;
                private /* synthetic */ a c;
                {
                    this.c = a2;
                    this.a = string2;
                    this.b = iSDemandOnlyBannerListener;
                }

                public final void run() {
                    a.a((String)this.a, (String)"onBannerAdLoaded()");
                    ISDemandOnlyBannerListener iSDemandOnlyBannerListener = this.b;
                    if (iSDemandOnlyBannerListener != null) {
                        iSDemandOnlyBannerListener.onBannerAdLoaded(this.a);
                    }
                }
            };
            boolean bl = false;
            if (iSDemandOnlyBannerListener != null) {
                bl = true;
            }
            a.a((Runnable)runnable, (boolean)bl);
        }
    }

    @Override
    public final void onBannerAdScreenDismissed() {
    }

    @Override
    public final void onBannerAdScreenPresented() {
    }

    @Override
    public final void onBannerAdShown() {
        if (this.a(j.a.c, j.a.d)) {
            IronLog ironLog = IronLog.INTERNAL;
            StringBuilder stringBuilder = new StringBuilder("smash - ");
            stringBuilder.append(this.n());
            ironLog.verbose(stringBuilder.toString());
            this.a(3009, null);
            this.a((List<String>)this.m.c(), IronSourceUtils.getCurrentMethodName());
            if (!this.c()) {
                a a2 = this.o.getListener();
                String string2 = this.g();
                ISDemandOnlyBannerListener iSDemandOnlyBannerListener = (ISDemandOnlyBannerListener)a2.a();
                Runnable runnable = new Runnable(a2, string2, iSDemandOnlyBannerListener){
                    private /* synthetic */ String a;
                    private /* synthetic */ ISDemandOnlyBannerListener b;
                    private /* synthetic */ a c;
                    {
                        this.c = a2;
                        this.a = string2;
                        this.b = iSDemandOnlyBannerListener;
                    }

                    public final void run() {
                        a.a((String)this.a, (String)"onBannerAdShown()");
                        ISDemandOnlyBannerListener iSDemandOnlyBannerListener = this.b;
                        if (iSDemandOnlyBannerListener != null) {
                            iSDemandOnlyBannerListener.onBannerAdShown(this.a);
                        }
                    }
                };
                boolean bl = iSDemandOnlyBannerListener != null;
                a.a((Runnable)runnable, (boolean)bl);
            }
        }
    }

    @Override
    public final void onBannerInitFailed(IronSourceError ironSourceError) {
        IronLog ironLog = IronLog.INTERNAL;
        StringBuilder stringBuilder = new StringBuilder("smash - ");
        stringBuilder.append(this.n());
        stringBuilder.append(" ");
        stringBuilder.append(ironSourceError.toString());
        ironLog.verbose(stringBuilder.toString());
    }

    @Override
    public final void onBannerInitSuccess() {
        IronLog ironLog = IronLog.INTERNAL;
        StringBuilder stringBuilder = new StringBuilder("smash - ");
        stringBuilder.append(this.n());
        ironLog.verbose(stringBuilder.toString());
    }

}

