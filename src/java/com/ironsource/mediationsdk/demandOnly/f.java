/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  com.ironsource.mediationsdk.AbstractAdapter
 *  com.ironsource.mediationsdk.c
 *  com.ironsource.mediationsdk.demandOnly.ISDemandOnlyInterstitialListener
 *  com.ironsource.mediationsdk.demandOnly.e
 *  com.ironsource.mediationsdk.demandOnly.n
 *  com.ironsource.mediationsdk.demandOnly.o
 *  com.ironsource.mediationsdk.demandOnly.o$a
 *  com.ironsource.mediationsdk.demandOnly.p
 *  com.ironsource.mediationsdk.demandOnly.p$c
 *  com.ironsource.mediationsdk.f
 *  com.ironsource.mediationsdk.g
 *  com.ironsource.mediationsdk.logger.IronLog
 *  com.ironsource.mediationsdk.logger.IronSourceError
 *  com.ironsource.mediationsdk.model.NetworkSettings
 *  com.ironsource.mediationsdk.model.h
 *  com.ironsource.mediationsdk.services.a
 *  com.ironsource.mediationsdk.services.a$a
 *  com.ironsource.mediationsdk.utils.ErrorBuilder
 *  com.ironsource.mediationsdk.utils.IronSourceAES
 *  com.ironsource.mediationsdk.utils.IronSourceUtils
 *  com.ironsource.mediationsdk.utils.c
 *  com.ironsource.mediationsdk.utils.e
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.List
 *  java.util.concurrent.ConcurrentHashMap
 *  java.util.concurrent.TimeUnit
 *  org.json.JSONObject
 */
package com.ironsource.mediationsdk.demandOnly;

import android.text.TextUtils;
import com.ironsource.mediationsdk.AbstractAdapter;
import com.ironsource.mediationsdk.c;
import com.ironsource.mediationsdk.demandOnly.ISDemandOnlyInterstitialListener;
import com.ironsource.mediationsdk.demandOnly.e;
import com.ironsource.mediationsdk.demandOnly.g;
import com.ironsource.mediationsdk.demandOnly.n;
import com.ironsource.mediationsdk.demandOnly.o;
import com.ironsource.mediationsdk.demandOnly.p;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.model.h;
import com.ironsource.mediationsdk.services.MediationServices;
import com.ironsource.mediationsdk.services.a;
import com.ironsource.mediationsdk.utils.ErrorBuilder;
import com.ironsource.mediationsdk.utils.IronSourceAES;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

public final class f {
    public final e a;
    public final ConcurrentHashMap<String, g> b;
    private final n<ISDemandOnlyInterstitialListener> c;
    private final a d;
    private final a.a e;

    public f(List<NetworkSettings> list, h h2, c c2, n n2, String string2, String string3, e e2) {
        h h3 = h2;
        this.d = MediationServices.getProvider().getSessionDepthService();
        this.e = MediationServices.getEditor().getSessionDepthServiceEditor();
        String string4 = IronSourceUtils.getSessionId();
        boolean bl = h3.h;
        com.ironsource.mediationsdk.g g2 = new com.ironsource.mediationsdk.g(h3.g, bl, string4);
        this.b = new ConcurrentHashMap();
        this.a = e2;
        this.c = n2;
        for (NetworkSettings networkSettings : list) {
            if (networkSettings.getProviderTypeForReflection().equalsIgnoreCase("IronSource")) {
                AbstractAdapter abstractAdapter = c2.a(networkSettings, networkSettings.getInterstitialSettings(), true, false);
                if (abstractAdapter != null) {
                    g g3 = new g(string2, string3, networkSettings, (ISDemandOnlyInterstitialListener)this.c.a(networkSettings.getSubProviderId()), TimeUnit.SECONDS.toMillis((long)h3.e), abstractAdapter, new com.ironsource.mediationsdk.f(g2));
                    g3.a(bl);
                    this.b.put((Object)networkSettings.getSubProviderId(), (Object)g3);
                }
            } else {
                IronLog ironLog = IronLog.INTERNAL;
                StringBuilder stringBuilder = new StringBuilder("cannot load ");
                stringBuilder.append(networkSettings.getProviderTypeForReflection());
                ironLog.error(stringBuilder.toString());
            }
            h3 = h2;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void a(p.c c2) {
        String string2 = c2.a();
        String string3 = c2.b();
        try {
            g g2 = (g)this.b.get((Object)string2);
            if (g2 == null) {
                this.a.a(2503, string2);
                IronSourceError ironSourceError = ErrorBuilder.buildNonExistentInstanceError((String)"Interstitial");
                IronLog.API.error(ironSourceError.getErrorMessage());
                ((ISDemandOnlyInterstitialListener)this.c.a(string2)).onInterstitialAdLoadFailed(string2, ironSourceError);
                return;
            }
            if (TextUtils.isEmpty((CharSequence)string3)) {
                g2.a();
                return;
            }
            g2.a((o)new o.a(IronSourceAES.decode((String)com.ironsource.mediationsdk.utils.e.a().b(), (String)string3)));
            return;
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder("loadInterstitial exception ");
            stringBuilder.append(exception.getMessage());
            IronSourceError ironSourceError = ErrorBuilder.buildLoadFailedError((String)stringBuilder.toString());
            IronLog.API.error(ironSourceError.getErrorMessage());
            ((ISDemandOnlyInterstitialListener)this.c.a(string2)).onInterstitialAdLoadFailed(string2, ironSourceError);
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void a(String string2) {
        try {
            g g2 = (g)this.b.get((Object)string2);
            if (g2 == null) {
                this.a.a(2507, string2);
                IronSourceError ironSourceError = ErrorBuilder.buildNonExistentInstanceError((String)"Interstitial");
                IronLog.API.error(ironSourceError.getErrorMessage());
                ((ISDemandOnlyInterstitialListener)this.c.a(string2)).onInterstitialAdShowFailed(string2, ironSourceError);
                return;
            }
            g2.c();
            return;
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder("showInterstitial exception ");
            stringBuilder.append(exception.getMessage());
            IronSourceError ironSourceError = ErrorBuilder.buildShowFailedError((String)"Interstitial", (String)stringBuilder.toString());
            IronLog.API.error(ironSourceError.getErrorMessage());
            ((ISDemandOnlyInterstitialListener)this.c.a(string2)).onInterstitialAdShowFailed(string2, ironSourceError);
            return;
        }
    }
}

