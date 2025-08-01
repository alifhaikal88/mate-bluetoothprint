/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.Context
 *  android.text.TextUtils
 *  com.ironsource.mediationsdk.logger.IronSourceError
 *  com.ironsource.mediationsdk.logger.IronSourceLogger
 *  com.ironsource.mediationsdk.logger.IronSourceLogger$IronSourceTag
 *  com.ironsource.mediationsdk.model.NetworkSettings
 *  com.ironsource.mediationsdk.model.f
 *  com.ironsource.mediationsdk.model.k
 *  com.ironsource.mediationsdk.model.l
 *  com.ironsource.mediationsdk.model.p
 *  com.ironsource.mediationsdk.sdk.d
 *  com.ironsource.mediationsdk.sdk.f
 *  com.ironsource.mediationsdk.services.a
 *  com.ironsource.mediationsdk.services.a$a
 *  com.ironsource.mediationsdk.utils.k
 *  java.lang.Boolean
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.lang.reflect.Method
 *  java.util.concurrent.atomic.AtomicBoolean
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.ironsource.mediationsdk;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.ironsource.environment.ContextProvider;
import com.ironsource.environment.StringUtils;
import com.ironsource.mediationsdk.AbstractAdapter;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.events.i;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.logger.IronSourceLogger;
import com.ironsource.mediationsdk.logger.IronSourceLoggerManager;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.model.f;
import com.ironsource.mediationsdk.model.l;
import com.ironsource.mediationsdk.model.p;
import com.ironsource.mediationsdk.sdk.d;
import com.ironsource.mediationsdk.services.IMediationServiceEditor;
import com.ironsource.mediationsdk.services.IMediationServiceProvider;
import com.ironsource.mediationsdk.services.MediationServices;
import com.ironsource.mediationsdk.services.a;
import com.ironsource.mediationsdk.utils.ErrorBuilder;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.ironsource.mediationsdk.utils.k;
import com.ironsource.mediationsdk.z;
import java.lang.reflect.Method;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

final class H
implements d {
    com.ironsource.mediationsdk.sdk.f a;
    d b;
    private final String c = this.getClass().getName();
    private IronSourceLoggerManager d;
    private AtomicBoolean e;
    private AtomicBoolean f;
    private k g;
    private NetworkSettings h;
    private String i;
    private final a j;
    private final a.a k;

    H() {
        this(MediationServices.getProvider(), MediationServices.getEditor());
    }

    private H(IMediationServiceProvider iMediationServiceProvider, IMediationServiceEditor iMediationServiceEditor) {
        this.j = iMediationServiceProvider.getSessionDepthService();
        this.k = iMediationServiceEditor.getSessionDepthServiceEditor();
        this.e = new AtomicBoolean(true);
        this.f = new AtomicBoolean(false);
        this.d = IronSourceLoggerManager.getLogger();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void a(IronSourceError ironSourceError) {
        H h2 = this;
        synchronized (h2) {
            AtomicBoolean atomicBoolean;
            d d2;
            AtomicBoolean atomicBoolean2 = this.f;
            if (atomicBoolean2 != null) {
                atomicBoolean2.set(false);
            }
            if ((atomicBoolean = this.e) != null) {
                atomicBoolean.set(true);
            }
            if ((d2 = this.b) != null) {
                d2.a(false, ironSourceError);
            }
            return;
        }
    }

    private AbstractAdapter b(String string) {
        z z2;
        AbstractAdapter abstractAdapter;
        block4 : {
            try {
                z2 = z.a();
                abstractAdapter = z2.b(string);
                if (abstractAdapter != null) break block4;
            }
            catch (Throwable throwable) {
                IronSourceLoggerManager ironSourceLoggerManager = this.d;
                IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.API;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(string);
                stringBuilder.append(" initialization failed - please verify that required dependencies are in you build path.");
                ironSourceLoggerManager.log(ironSourceTag, stringBuilder.toString(), 2);
                IronSourceLoggerManager ironSourceLoggerManager2 = this.d;
                IronSourceLogger.IronSourceTag ironSourceTag2 = IronSourceLogger.IronSourceTag.API;
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append(this.c);
                stringBuilder2.append(":startOfferwallAdapter");
                ironSourceLoggerManager2.logException(ironSourceTag2, stringBuilder2.toString(), throwable);
                return null;
            }
            StringBuilder stringBuilder = new StringBuilder("com.ironsource.adapters.");
            stringBuilder.append(StringUtils.toLowerCase(string));
            stringBuilder.append(".");
            stringBuilder.append(string);
            stringBuilder.append("Adapter");
            Class class_ = Class.forName((String)stringBuilder.toString());
            abstractAdapter = (AbstractAdapter)class_.getMethod("startAdapter", new Class[]{String.class}).invoke((Object)class_, new Object[]{string});
            if (abstractAdapter != null) break block4;
            return null;
        }
        z2.a(abstractAdapter);
        return abstractAdapter;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void a(String string) {
        StringBuilder stringBuilder = new StringBuilder("OWManager:showOfferwall(");
        stringBuilder.append(string);
        stringBuilder.append(")");
        String string2 = stringBuilder.toString();
        try {
            com.ironsource.mediationsdk.sdk.f f2;
            Activity activity = ContextProvider.getInstance().getCurrentActiveActivity();
            if (activity == null) {
                this.b.onOfferwallShowFailed(ErrorBuilder.buildShowFailedError("Offerwall", "Activity must be provided when initializing SDK"));
                return;
            }
            if (!IronSourceUtils.isNetworkConnected((Context)ContextProvider.getInstance().getCurrentActiveActivity())) {
                this.b.onOfferwallShowFailed(ErrorBuilder.buildNoInternetConnectionShowFailError("Offerwall"));
                return;
            }
            this.i = string;
            l l2 = this.g.c.c().a(string);
            if (l2 == null) {
                this.d.log(IronSourceLogger.IronSourceTag.INTERNAL, "Placement is not valid, please make sure you are using the right placements, using the default placement.", 3);
                l2 = this.g.c.c().a();
                if (l2 == null) {
                    this.d.log(IronSourceLogger.IronSourceTag.INTERNAL, "Default placement was not found, please make sure you are using the right placements.", 3);
                    return;
                }
            }
            this.d.log(IronSourceLogger.IronSourceTag.INTERNAL, string2, 1);
            AtomicBoolean atomicBoolean = this.f;
            if (atomicBoolean != null && atomicBoolean.get() && (f2 = this.a) != null) {
                f2.showOfferwall(String.valueOf((int)l2.getPlacementId()), this.h.getRewardedVideoSettings());
            }
            return;
        }
        catch (Exception exception) {
            this.d.logException(IronSourceLogger.IronSourceTag.INTERNAL, string2, exception);
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void a(String string, String string2) {
        H h2 = this;
        synchronized (h2) {
            NetworkSettings networkSettings;
            k k2;
            com.ironsource.mediationsdk.sdk.f f2;
            IronSourceLoggerManager ironSourceLoggerManager = this.d;
            IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.NATIVE;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(this.c);
            stringBuilder.append(":initOfferwall(appKey: ");
            stringBuilder.append(string);
            stringBuilder.append(", userId: ");
            stringBuilder.append(string2);
            stringBuilder.append(")");
            ironSourceLoggerManager.log(ironSourceTag, stringBuilder.toString(), 1);
            this.g = k2 = z.a().f;
            if (k2 == null) {
                this.a(ErrorBuilder.buildInitFailedError("Please check configurations for Offerwall adapters", "Offerwall"));
                return;
            }
            if (ContextProvider.getInstance().getCurrentActiveActivity() == null) {
                this.a(ErrorBuilder.buildInitFailedError("Activity must be provided when initializing SDK", "Offerwall"));
                return;
            }
            k k3 = this.g;
            String string3 = k3 != null && k3.c != null && k3.c.c() != null && k3.c.c().b() != null ? k3.c.c().b() : "SupersonicAds";
            this.h = networkSettings = this.g.b.a(string3);
            if (networkSettings == null) {
                this.a(ErrorBuilder.buildInitFailedError("Please check configurations for Offerwall adapters", "Offerwall"));
                return;
            }
            AbstractAdapter abstractAdapter = this.b(string3);
            if (abstractAdapter == null) {
                this.a(ErrorBuilder.buildInitFailedError("Please check configurations for Offerwall adapters", "Offerwall"));
                return;
            }
            try {
                Boolean bl = z.a().w;
                if (bl != null) {
                    IronSourceLoggerManager ironSourceLoggerManager2 = this.d;
                    IronSourceLogger.IronSourceTag ironSourceTag2 = IronSourceLogger.IronSourceTag.ADAPTER_API;
                    StringBuilder stringBuilder2 = new StringBuilder("Offerwall | setConsent(consent:");
                    stringBuilder2.append((Object)bl);
                    stringBuilder2.append(")");
                    ironSourceLoggerManager2.log(ironSourceTag2, stringBuilder2.toString(), 1);
                    abstractAdapter.setConsent(bl);
                }
            }
            catch (Exception exception) {
                IronSourceLoggerManager ironSourceLoggerManager3 = this.d;
                IronSourceLogger.IronSourceTag ironSourceTag3 = IronSourceLogger.IronSourceTag.INTERNAL;
                StringBuilder stringBuilder3 = new StringBuilder(":setCustomParams():");
                stringBuilder3.append(exception.toString());
                ironSourceLoggerManager3.log(ironSourceTag3, stringBuilder3.toString(), 3);
            }
            this.a = f2 = (com.ironsource.mediationsdk.sdk.f)abstractAdapter;
            f2.setInternalOfferwallListener((d)this);
            this.a.initOfferwall(string, string2, this.h.getRewardedVideoSettings());
            return;
        }
    }

    public final void a(boolean bl, IronSourceError ironSourceError) {
        IronSourceLoggerManager ironSourceLoggerManager = this.d;
        IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.ADAPTER_CALLBACK;
        StringBuilder stringBuilder = new StringBuilder("onOfferwallAvailable(isAvailable: ");
        stringBuilder.append(bl);
        stringBuilder.append(")");
        ironSourceLoggerManager.log(ironSourceTag, stringBuilder.toString(), 1);
        if (bl) {
            this.f.set(true);
            d d2 = this.b;
            if (d2 != null) {
                d2.onOfferwallAvailable(true);
                return;
            }
        } else {
            this.a(ironSourceError);
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final boolean a() {
        H h2 = this;
        synchronized (h2) {
            AtomicBoolean atomicBoolean = this.f;
            boolean bl = false;
            if (atomicBoolean == null) return bl;
            return atomicBoolean.get();
        }
    }

    public final void onGetOfferwallCreditsFailed(IronSourceError ironSourceError) {
        IronSourceLoggerManager ironSourceLoggerManager = this.d;
        IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.ADAPTER_CALLBACK;
        StringBuilder stringBuilder = new StringBuilder("onGetOfferwallCreditsFailed(");
        stringBuilder.append((Object)ironSourceError);
        stringBuilder.append(")");
        ironSourceLoggerManager.log(ironSourceTag, stringBuilder.toString(), 1);
        d d2 = this.b;
        if (d2 != null) {
            d2.onGetOfferwallCreditsFailed(ironSourceError);
        }
    }

    public final boolean onOfferwallAdCredited(int n2, int n3, boolean bl) {
        this.d.log(IronSourceLogger.IronSourceTag.ADAPTER_CALLBACK, "onOfferwallAdCredited()", 1);
        d d2 = this.b;
        if (d2 != null) {
            return d2.onOfferwallAdCredited(n2, n3, bl);
        }
        return false;
    }

    public final void onOfferwallAvailable(boolean bl) {
        this.a(bl, null);
    }

    public final void onOfferwallClosed() {
        this.d.log(IronSourceLogger.IronSourceTag.ADAPTER_CALLBACK, "onOfferwallClosed()", 1);
        d d2 = this.b;
        if (d2 != null) {
            d2.onOfferwallClosed();
        }
    }

    public final void onOfferwallOpened() {
        this.d.log(IronSourceLogger.IronSourceTag.ADAPTER_CALLBACK, "onOfferwallOpened()", 1);
        int n2 = this.j.a(IronSource.AD_UNIT.OFFERWALL);
        JSONObject jSONObject = IronSourceUtils.getMediationAdditionalData(false);
        try {
            if (!TextUtils.isEmpty((CharSequence)this.i)) {
                jSONObject.put("placement", (Object)this.i);
            }
            jSONObject.put("sessionDepth", n2);
        }
        catch (JSONException jSONException) {
            jSONException.printStackTrace();
        }
        com.ironsource.environment.c.a a2 = new com.ironsource.environment.c.a(305, jSONObject);
        i.d().a(a2);
        this.k.b(IronSource.AD_UNIT.OFFERWALL);
        d d2 = this.b;
        if (d2 != null) {
            d2.onOfferwallOpened();
        }
    }

    public final void onOfferwallShowFailed(IronSourceError ironSourceError) {
        IronSourceLoggerManager ironSourceLoggerManager = this.d;
        IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.ADAPTER_CALLBACK;
        StringBuilder stringBuilder = new StringBuilder("onOfferwallShowFailed(");
        stringBuilder.append((Object)ironSourceError);
        stringBuilder.append(")");
        ironSourceLoggerManager.log(ironSourceTag, stringBuilder.toString(), 1);
        d d2 = this.b;
        if (d2 != null) {
            d2.onOfferwallShowFailed(ironSourceError);
        }
    }
}

