/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.text.TextUtils
 *  com.ironsource.mediationsdk.adunit.adapter.internal.AdapterAdFullScreenInterface
 *  com.ironsource.mediationsdk.logger.IronLog
 *  com.ironsource.mediationsdk.model.NetworkSettings
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.ref.WeakReference
 *  java.util.Map
 *  org.json.JSONObject
 */
package com.ironsource.mediationsdk;

import android.app.Activity;
import android.text.TextUtils;
import com.ironsource.mediationsdk.AbstractAdapter;
import com.ironsource.mediationsdk.F;
import com.ironsource.mediationsdk.G;
import com.ironsource.mediationsdk.ISBannerSize;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.Q;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterAdFullScreenInterface;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBannerInterface;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterNativeAdInterface;
import com.ironsource.mediationsdk.adunit.adapter.internal.BaseAdAdapter;
import com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdListener;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdData;
import com.ironsource.mediationsdk.d.c;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.m;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.x;
import java.lang.ref.WeakReference;
import java.util.Map;
import org.json.JSONObject;

public abstract class a<Listener extends AdapterAdListener>
extends BaseAdAdapter<G, Listener>
implements AdapterAdFullScreenInterface<Listener>,
AdapterBannerInterface<Listener>,
AdapterNativeAdInterface<Listener> {
    protected AbstractAdapter a;
    protected WeakReference<Listener> b = new WeakReference(null);

    public a(AbstractAdapter abstractAdapter, NetworkSettings networkSettings, IronSource.AD_UNIT aD_UNIT) {
        super(aD_UNIT, networkSettings);
        this.a = abstractAdapter;
    }

    public static a<?> a(AbstractAdapter abstractAdapter, NetworkSettings networkSettings, IronSource.AD_UNIT aD_UNIT) {
        if (aD_UNIT == IronSource.AD_UNIT.REWARDED_VIDEO) {
            return new Q(abstractAdapter, networkSettings);
        }
        if (aD_UNIT == IronSource.AD_UNIT.INTERSTITIAL) {
            return new x(abstractAdapter, networkSettings);
        }
        if (aD_UNIT == IronSource.AD_UNIT.BANNER) {
            return new m(abstractAdapter, networkSettings);
        }
        if (aD_UNIT == IronSource.AD_UNIT.NATIVE_AD) {
            return new F(abstractAdapter, networkSettings);
        }
        IronLog ironLog = IronLog.INTERNAL;
        StringBuilder stringBuilder = new StringBuilder("ad unit not supported - ");
        stringBuilder.append((Object)aD_UNIT);
        ironLog.error(stringBuilder.toString());
        return null;
    }

    private void a(AdData adData, Listener Listener) {
        this.b = new WeakReference(Listener);
        this.a(c.a(adData.getConfiguration()), c.a(adData.getAdUnitData()), adData);
    }

    private void b(String string) {
        IronLog ironLog = IronLog.INTERNAL;
        StringBuilder stringBuilder = new StringBuilder("Method '");
        stringBuilder.append(string);
        stringBuilder.append("' is not supported for ");
        stringBuilder.append(this.getClass().getName());
        ironLog.error(this.a(stringBuilder.toString()));
    }

    protected abstract IronSource.AD_UNIT a();

    protected final String a(String string) {
        String string2 = this.a().toString();
        if (TextUtils.isEmpty((CharSequence)string)) {
            return string2;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(" - ");
        stringBuilder.append(string);
        return stringBuilder.toString();
    }

    protected void a(JSONObject jSONObject) {
        this.b("showAd");
    }

    protected abstract void a(JSONObject var1, JSONObject var2, AdData var3);

    protected final String b() {
        return this.a((String)null);
    }

    protected boolean b(JSONObject jSONObject) {
        this.b("isAdAvailable");
        return false;
    }

    protected void c(JSONObject jSONObject) {
        this.b("destroyAd");
    }

    @Override
    public void destroyAd(AdData adData) {
        this.c(c.a(adData.getConfiguration()));
    }

    public boolean isAdAvailable(AdData adData) {
        return this.b(c.a(adData.getConfiguration()));
    }

    @Override
    public void loadAd(AdData adData, Activity activity, ISBannerSize iSBannerSize, Listener Listener) {
        this.a(adData, Listener);
    }

    @Override
    public void loadAd(AdData adData, Activity activity, Listener Listener) {
        this.a(adData, Listener);
    }

    @Override
    public void releaseMemory() {
        IronLog.INTERNAL.verbose(this.a((String)null));
        AbstractAdapter abstractAdapter = this.a;
        if (abstractAdapter != null) {
            abstractAdapter.releaseMemory(this.a(), new JSONObject());
            this.a = null;
        }
    }

    public void showAd(AdData adData, Listener Listener) {
        this.b = new WeakReference(Listener);
        this.a(c.a(adData.getConfiguration()));
    }
}

