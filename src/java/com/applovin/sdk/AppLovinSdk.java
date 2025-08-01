/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.text.TextUtils
 *  com.applovin.sdk.AppLovinSdk$a
 *  java.io.File
 *  java.lang.Boolean
 *  java.lang.CharSequence
 *  java.lang.IllegalArgumentException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.ArrayList
 *  java.util.Collection
 *  java.util.HashMap
 *  java.util.Iterator
 *  java.util.List
 *  java.util.Map
 *  org.json.JSONArray
 *  org.json.JSONObject
 */
package com.applovin.sdk;

import android.content.Context;
import android.text.TextUtils;
import com.applovin.impl.mediation.MaxMediatedNetworkInfoImpl;
import com.applovin.impl.mediation.d.c;
import com.applovin.impl.sdk.AppLovinAdServiceImpl;
import com.applovin.impl.sdk.VariableServiceImpl;
import com.applovin.impl.sdk.g;
import com.applovin.impl.sdk.n;
import com.applovin.impl.sdk.network.PostbackServiceImpl;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.d;
import com.applovin.impl.sdk.w;
import com.applovin.mediation.MaxMediatedNetworkInfo;
import com.applovin.sdk.AppLovinAdService;
import com.applovin.sdk.AppLovinEventService;
import com.applovin.sdk.AppLovinPostbackService;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkConfiguration;
import com.applovin.sdk.AppLovinSdkSettings;
import com.applovin.sdk.AppLovinTargetingData;
import com.applovin.sdk.AppLovinUserSegment;
import com.applovin.sdk.AppLovinUserService;
import com.applovin.sdk.AppLovinVariableService;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/*
 * Exception performing whole class analysis.
 */
public final class AppLovinSdk {
    private static final String TAG = "AppLovinSdk";
    public static final String VERSION;
    public static final int VERSION_CODE;
    private static final Map<String, AppLovinSdk> sdkInstances;
    private static final Object sdkInstancesLock;
    public final n coreSdk;

    static {
        VERSION = AppLovinSdk.getVersion();
        VERSION_CODE = AppLovinSdk.getVersionCode();
        sdkInstances = new HashMap();
        sdkInstancesLock = new Object();
    }

    private AppLovinSdk(n n2) {
        this.coreSdk = n2;
    }

    public static List<AppLovinSdk> a() {
        return new ArrayList(sdkInstances.values());
    }

    public static AppLovinSdk getInstance(Context context) {
        return AppLovinSdk.getInstance((AppLovinSdkSettings)new /* Unavailable Anonymous Inner Class!! */, context);
    }

    public static AppLovinSdk getInstance(AppLovinSdkSettings appLovinSdkSettings, Context context) {
        if (context != null) {
            return AppLovinSdk.getInstance(d.a(context).a("applovin.sdk.key", ""), appLovinSdkSettings, context);
        }
        throw new IllegalArgumentException("No context specified");
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static AppLovinSdk getInstance(String string2, AppLovinSdkSettings appLovinSdkSettings, Context context) {
        Object object;
        if (appLovinSdkSettings == null) {
            throw new IllegalArgumentException("No userSettings specified");
        }
        if (context == null) {
            throw new IllegalArgumentException("No context specified");
        }
        Object object2 = object = sdkInstancesLock;
        synchronized (object2) {
            if (sdkInstances.containsKey((Object)string2)) {
                return (AppLovinSdk)sdkInstances.get((Object)string2);
            }
            if (!TextUtils.isEmpty((CharSequence)string2) && string2.contains((CharSequence)File.separator)) {
                if (w.a()) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("\n**************************************************\nINVALID SDK KEY: ");
                    stringBuilder.append(string2);
                    stringBuilder.append("\n**************************************************\n");
                    w.i(TAG, stringBuilder.toString());
                }
                if (!sdkInstances.isEmpty()) {
                    return (AppLovinSdk)sdkInstances.values().iterator().next();
                }
                string2 = string2.replace((CharSequence)File.separator, (CharSequence)"");
            }
            n n2 = new n();
            n2.a(string2, appLovinSdkSettings, context);
            AppLovinSdk appLovinSdk = new AppLovinSdk(n2);
            n2.a(appLovinSdk);
            appLovinSdkSettings.attachAppLovinSdk(n2);
            sdkInstances.put((Object)string2, (Object)appLovinSdk);
            return appLovinSdk;
        }
    }

    private static String getVersion() {
        return "11.4.2";
    }

    private static int getVersionCode() {
        return 11040299;
    }

    public static void initializeSdk(Context context) {
        AppLovinSdk.initializeSdk(context, null);
    }

    public static void initializeSdk(Context context, SdkInitializationListener sdkInitializationListener) {
        if (context != null) {
            AppLovinSdk appLovinSdk = AppLovinSdk.getInstance(context);
            if (appLovinSdk != null) {
                appLovinSdk.initializeSdk(sdkInitializationListener);
                return;
            }
            if (w.a()) {
                w.i(TAG, "Unable to initialize AppLovin SDK: SDK object not created");
            }
            return;
        }
        throw new IllegalArgumentException("No context specified");
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    static void reinitializeAll(Boolean bl, Boolean bl2, Boolean bl3) {
        Object object;
        Object object2 = object = sdkInstancesLock;
        synchronized (object2) {
            Iterator iterator = sdkInstances.values().iterator();
            while (iterator.hasNext()) {
                AppLovinSdk appLovinSdk = (AppLovinSdk)iterator.next();
                appLovinSdk.coreSdk.b();
                appLovinSdk.coreSdk.i();
                if (bl != null) {
                    if (w.a()) {
                        w w2 = appLovinSdk.coreSdk.A();
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("Toggled 'huc' to ");
                        stringBuilder.append((Object)bl);
                        w2.c(TAG, stringBuilder.toString());
                    }
                    Map<String, String> map = CollectionUtils.map("value", bl.toString());
                    appLovinSdk.getEventService().trackEvent("huc", map);
                }
                if (bl2 != null) {
                    if (w.a()) {
                        w w3 = appLovinSdk.coreSdk.A();
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("Toggled 'aru' to ");
                        stringBuilder.append((Object)bl2);
                        w3.c(TAG, stringBuilder.toString());
                    }
                    Map<String, String> map = CollectionUtils.map("value", bl2.toString());
                    appLovinSdk.getEventService().trackEvent("aru", map);
                }
                if (bl3 == null) continue;
                if (w.a()) {
                    w w4 = appLovinSdk.coreSdk.A();
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Toggled 'dns' to ");
                    stringBuilder.append((Object)bl3);
                    w4.c(TAG, stringBuilder.toString());
                }
                Map<String, String> map = CollectionUtils.map("value", bl3.toString());
                appLovinSdk.getEventService().trackEvent("dns", map);
            }
            return;
        }
    }

    public AppLovinAdService getAdService() {
        return this.coreSdk.u();
    }

    public List<MaxMediatedNetworkInfo> getAvailableMediatedNetworks() {
        JSONArray jSONArray = c.a(this.coreSdk);
        ArrayList arrayList = new ArrayList(jSONArray.length());
        for (int i2 = 0; i2 < jSONArray.length(); ++i2) {
            arrayList.add((Object)new MaxMediatedNetworkInfoImpl(JsonUtils.getJSONObject(jSONArray, i2, null)));
        }
        return arrayList;
    }

    public AppLovinSdkConfiguration getConfiguration() {
        return this.coreSdk.s();
    }

    public AppLovinEventService getEventService() {
        return this.coreSdk.w();
    }

    public String getMediationProvider() {
        return this.coreSdk.t();
    }

    public AppLovinPostbackService getPostbackService() {
        return this.coreSdk.X();
    }

    public String getSdkKey() {
        return this.coreSdk.z();
    }

    public AppLovinSdkSettings getSettings() {
        return this.coreSdk.p();
    }

    public AppLovinTargetingData getTargetingData() {
        return this.coreSdk.r();
    }

    public String getUserIdentifier() {
        return this.coreSdk.m();
    }

    public AppLovinUserSegment getUserSegment() {
        return this.coreSdk.q();
    }

    public AppLovinUserService getUserService() {
        return this.coreSdk.x();
    }

    public AppLovinVariableService getVariableService() {
        return this.coreSdk.y();
    }

    public void initializeSdk() {
    }

    public void initializeSdk(SdkInitializationListener sdkInitializationListener) {
        this.coreSdk.a(sdkInitializationListener);
    }

    public boolean isEnabled() {
        return this.coreSdk.d();
    }

    public boolean isInitialized() {
        return this.coreSdk.d();
    }

    public void setMediationProvider(String string2) {
        this.coreSdk.c(string2);
    }

    public void setPluginVersion(String string2) {
        this.coreSdk.a(string2);
    }

    public void setUserIdentifier(String string2) {
        this.coreSdk.b(string2);
    }

    public void showMediationDebugger() {
        this.coreSdk.l();
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("AppLovinSdk{sdkKey='");
        stringBuilder.append(this.getSdkKey());
        stringBuilder.append("', isEnabled=");
        stringBuilder.append(this.isEnabled());
        stringBuilder.append(", isFirstSession=");
        stringBuilder.append(this.coreSdk.P());
        stringBuilder.append('}');
        return stringBuilder.toString();
    }

    public static interface SdkInitializationListener {
        public void onSdkInitialized(AppLovinSdkConfiguration var1);
    }

}

