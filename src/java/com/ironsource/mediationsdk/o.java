/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.text.TextUtils
 *  com.ironsource.mediationsdk.logger.IronLog
 *  com.ironsource.mediationsdk.logger.IronSourceLogger
 *  com.ironsource.mediationsdk.logger.IronSourceLogger$IronSourceTag
 *  com.ironsource.mediationsdk.model.NetworkSettings
 *  com.ironsource.mediationsdk.model.a
 *  com.ironsource.mediationsdk.utils.m
 *  com.ironsource.mediationsdk.utils.m$a
 *  java.lang.CharSequence
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.HashMap
 *  java.util.Map
 *  org.json.JSONObject
 */
package com.ironsource.mediationsdk;

import android.app.Activity;
import android.text.TextUtils;
import com.ironsource.environment.ContextProvider;
import com.ironsource.mediationsdk.AbstractAdapter;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.e;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceLogger;
import com.ironsource.mediationsdk.logger.IronSourceLoggerManager;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.model.a;
import com.ironsource.mediationsdk.utils.m;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

public abstract class O
implements m.a {
    private String a;
    protected AbstractAdapter c;
    protected a d;
    boolean e;
    protected JSONObject f;
    protected int g;
    protected Long h;

    O(a a2, AbstractAdapter abstractAdapter) {
        this.d = a2;
        this.c = abstractAdapter;
        this.f = a2.b;
        this.h = null;
    }

    private String a() {
        if (this.d.a.isMultipleInstances()) {
            return this.d.a.getProviderTypeForReflection();
        }
        return this.d.a.getProviderName();
    }

    public final void a(String string) {
        e.a();
        this.a = e.d(string);
    }

    void a(String string, int n2) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.e());
        stringBuilder.append(" ");
        stringBuilder.append(this.n());
        stringBuilder.append(" : ");
        stringBuilder.append(string);
        String string2 = stringBuilder.toString();
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, string2, n2);
    }

    public int c() {
        return 1;
    }

    public abstract IronSource.AD_UNIT d();

    public abstract String e();

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void f() {
        try {
            AbstractAdapter abstractAdapter = this.c;
            if (abstractAdapter != null) {
                abstractAdapter.releaseMemory(this.d.c, this.f);
            }
        }
        catch (Throwable throwable) {
            IronLog ironLog = IronLog.INTERNAL;
            StringBuilder stringBuilder = new StringBuilder("exception - ");
            stringBuilder.append(throwable.getMessage());
            ironLog.error(stringBuilder.toString());
        }
        this.c = null;
    }

    public final boolean h() {
        return this.d.d;
    }

    public final boolean i() {
        return this.d.e;
    }

    public final boolean j() {
        if (this.k()) {
            return false;
        }
        return this.h() || this.i();
        {
        }
    }

    public final boolean k() {
        IronLog.INTERNAL.verbose();
        try {
            if (ContextProvider.getInstance().getCurrentActiveActivity() == null && this.c.isUsingActivityBeforeImpression(this.d())) {
                IronLog ironLog = IronLog.INTERNAL;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(this.d.a.getProviderName());
                stringBuilder.append(" - is using activity before impression and activity is null");
                ironLog.verbose(stringBuilder.toString());
                return true;
            }
            return false;
        }
        catch (Throwable throwable) {
            StringBuilder stringBuilder = new StringBuilder("Exception while calling adapter.isUsingActivityBeforeImpression() - ");
            stringBuilder.append(throwable.getLocalizedMessage());
            this.a(stringBuilder.toString(), 3);
            return true;
        }
    }

    public final int l() {
        return this.d.f;
    }

    public final int m() {
        return this.d.g;
    }

    public final String n() {
        return this.d.a.getProviderName();
    }

    public final String o() {
        return this.d.a.getProviderTypeForReflection();
    }

    public final int p() {
        return this.g;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Map<String, Object> q() {
        HashMap hashMap = new HashMap();
        try {
            AbstractAdapter abstractAdapter = this.c;
            String string = "";
            String string2 = abstractAdapter != null ? abstractAdapter.getVersion() : string;
            hashMap.put((Object)"providerAdapterVersion", (Object)string2);
            AbstractAdapter abstractAdapter2 = this.c;
            if (abstractAdapter2 != null) {
                string = abstractAdapter2.getCoreSDKVersion();
            }
            hashMap.put((Object)"providerSDKVersion", (Object)string);
            hashMap.put((Object)"spId", (Object)this.d.a.getSubProviderId());
            hashMap.put((Object)"provider", (Object)this.d.a.getAdSourceNameForEvents());
            int n2 = this.h() ? 2 : 1;
            hashMap.put((Object)"instanceType", (Object)n2);
            hashMap.put((Object)"programmatic", (Object)this.c());
            if (TextUtils.isEmpty((CharSequence)this.a)) return hashMap;
            {
                hashMap.put((Object)"dynamicDemandSource", (Object)this.a);
                return hashMap;
            }
        }
        catch (Throwable throwable) {
            IronSourceLoggerManager ironSourceLoggerManager = IronSourceLoggerManager.getLogger();
            IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.NATIVE;
            StringBuilder stringBuilder = new StringBuilder("getProviderEventData ");
            stringBuilder.append(this.n());
            stringBuilder.append(")");
            ironSourceLoggerManager.logException(ironSourceTag, stringBuilder.toString(), throwable);
        }
        return hashMap;
    }

    public final Long r() {
        return this.h;
    }

    public final String s() {
        Object[] arrobject = new Object[]{this.a(), this.hashCode()};
        return String.format((String)"%s %s", (Object[])arrobject);
    }
}

