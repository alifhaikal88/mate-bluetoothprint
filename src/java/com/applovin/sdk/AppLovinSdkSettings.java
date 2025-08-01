/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.content.res.Resources
 *  android.net.Uri
 *  android.text.TextUtils
 *  com.applovin.impl.mediation.debugger.ui.testmode.c
 *  com.applovin.impl.sdk.o
 *  com.applovin.impl.sdk.utils.CollectionUtils
 *  com.applovin.impl.sdk.utils.w
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.ArrayList
 *  java.util.Collections
 *  java.util.HashMap
 *  java.util.List
 *  java.util.Map
 *  org.json.JSONObject
 */
package com.applovin.sdk;

import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.text.TextUtils;
import com.applovin.impl.a.a.a;
import com.applovin.impl.b.a.b;
import com.applovin.impl.mediation.debugger.ui.testmode.c;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.sdk.utils.w;
import com.applovin.impl.sdk.y;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

public class AppLovinSdkSettings {
    private boolean a;
    private boolean b;
    private boolean c;
    private boolean d;
    private boolean e;
    private boolean f = true;
    private String g;
    private final TermsFlowSettings h;
    private List<String> i = Collections.emptyList();
    private List<String> j = Collections.emptyList();
    private final Map<String, String> k = new HashMap();
    private final Object l = new Object();
    private final Map<String, Object> localSettings = new HashMap();
    private o m;
    private final Map<String, String> metaData = new HashMap();
    private String n = "";

    public AppLovinSdkSettings(Context context) {
        this.a = w.a((Context)context);
        this.c = true;
        this.d = true;
        this.e = true;
        this.h = b.a(context);
        this.a(context);
        if (context != null) {
            this.n = context.getPackageName();
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void a(Context context) {
        Object object;
        int n2 = context.getResources().getIdentifier("applovin_settings", "raw", context.getPackageName());
        if (n2 == 0) {
            return;
        }
        String string2 = w.a((int)n2, (Context)context, null);
        JSONObject jSONObject = StringUtils.isValidString(string2) ? JsonUtils.jsonObjectFromJsonString(string2, new JSONObject()) : new JSONObject();
        Map<String, String> map = JsonUtils.tryToStringMap(jSONObject);
        Object object2 = object = this.l;
        synchronized (object2) {
            this.k.putAll(map);
            return;
        }
    }

    protected void attachAppLovinSdk(o o2) {
        this.m = o2;
        if (StringUtils.isValidString(this.g)) {
            o2.as().a(this.g);
            this.g = null;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public Map<String, String> getExtraParameters() {
        Object object;
        Object object2 = object = this.l;
        synchronized (object2) {
            return CollectionUtils.map(this.k);
        }
    }

    public List<String> getInitializationAdUnitIds() {
        return this.j;
    }

    public TermsFlowSettings getTermsFlowSettings() {
        return this.h;
    }

    public List<String> getTestDeviceAdvertisingIds() {
        return this.i;
    }

    public boolean isCreativeDebuggerEnabled() {
        return this.c;
    }

    public boolean isExceptionHandlerEnabled() {
        return this.d;
    }

    public boolean isLocationCollectionEnabled() {
        return this.e;
    }

    public boolean isMuted() {
        return this.b;
    }

    public boolean isVerboseLoggingEnabled() {
        return this.a;
    }

    public void setCreativeDebuggerEnabled(boolean bl) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("setCreativeDebuggerEnabled(creativeDebuggerEnabled=");
        stringBuilder.append(bl);
        stringBuilder.append(")");
        y.k("AppLovinSdkSettings", stringBuilder.toString());
        if (this.c == bl) {
            return;
        }
        this.c = bl;
        o o2 = this.m;
        if (o2 == null) {
            return;
        }
        if (bl) {
            o2.ac().a();
            return;
        }
        o2.ac().b();
    }

    public void setExceptionHandlerEnabled(boolean bl) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("setExceptionHandlerEnabled(exceptionHandlerEnabled=");
        stringBuilder.append(bl);
        stringBuilder.append(")");
        y.k("AppLovinSdkSettings", stringBuilder.toString());
        this.d = bl;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void setExtraParameter(String string2, String string3) {
        Object object;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("setExtraParameter(key=");
        stringBuilder.append(string2);
        stringBuilder.append(", value=");
        stringBuilder.append(string3);
        stringBuilder.append(")");
        y.k("AppLovinSdkSettings", stringBuilder.toString());
        if (TextUtils.isEmpty((CharSequence)string2)) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("Failed to set extra parameter for null or empty key: ");
            stringBuilder2.append(string2);
            y.j("AppLovinSdkSettings", stringBuilder2.toString());
            return;
        }
        String string4 = string3 != null ? string3.trim() : null;
        if ("test_mode_network".equalsIgnoreCase(string2)) {
            if (this.m != null) {
                if (StringUtils.isValidString(string4)) {
                    this.m.as().a(string4);
                } else {
                    this.m.as().a(null);
                }
            } else {
                this.g = string4;
            }
        } else if (("fan".equals((Object)string2) || "esc".equals((Object)string2)) && !this.n.startsWith("com.unity.")) {
            return;
        }
        Object object2 = object = this.l;
        synchronized (object2) {
            this.k.put((Object)string2, (Object)string4);
            return;
        }
    }

    public void setInitializationAdUnitIds(List<String> list) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("setInitializationAdUnitIds(initializationAdUnitIds=");
        stringBuilder.append(list);
        stringBuilder.append(")");
        y.k("AppLovinSdkSettings", stringBuilder.toString());
        if (list != null) {
            ArrayList arrayList = new ArrayList(list.size());
            for (String string2 : list) {
                if (!StringUtils.isValidString(string2) || string2.length() <= 0) continue;
                if (string2.length() == 16) {
                    arrayList.add((Object)string2);
                    continue;
                }
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("Unable to set initialization ad unit id (");
                stringBuilder2.append(string2);
                stringBuilder2.append(") - please make sure it is in the format of XXXXXXXXXXXXXXXX");
                y.j("AppLovinSdkSettings", stringBuilder2.toString());
            }
            this.j = arrayList;
            return;
        }
        this.j = Collections.emptyList();
    }

    public void setLocationCollectionEnabled(boolean bl) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("setLocationCollectionEnabled(locationCollectionEnabled=");
        stringBuilder.append(bl);
        stringBuilder.append(")");
        y.k("AppLovinSdkSettings", stringBuilder.toString());
        this.e = bl;
    }

    public void setMuted(boolean bl) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("setMuted(muted=");
        stringBuilder.append(bl);
        stringBuilder.append(")");
        y.k("AppLovinSdkSettings", stringBuilder.toString());
        this.b = bl;
    }

    public void setShouldFailAdDisplayIfDontKeepActivitiesIsEnabled(boolean bl) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("setShouldFailAdDisplayIfDontKeepActivitiesIsEnabled(shouldFailAdDisplayIfDontKeepActivitiesIsEnabled=");
        stringBuilder.append(bl);
        stringBuilder.append(")");
        y.k("AppLovinSdkSettings", stringBuilder.toString());
        this.f = bl;
    }

    public void setTestDeviceAdvertisingIds(List<String> list) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("setTestDeviceAdvertisingIds(testDeviceAdvertisingIds=");
        stringBuilder.append(list);
        stringBuilder.append(")");
        y.k("AppLovinSdkSettings", stringBuilder.toString());
        if (list != null) {
            ArrayList arrayList = new ArrayList(list.size());
            for (String string2 : list) {
                if (string2 != null && string2.length() == 36) {
                    arrayList.add((Object)string2);
                    continue;
                }
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("Unable to set test device advertising id (");
                stringBuilder2.append(string2);
                stringBuilder2.append(") - please make sure it is in the format of xxxxxxxx-xxxx-xxxx-xxxx-xxxxxxxxxxxx");
                y.j("AppLovinSdkSettings", stringBuilder2.toString());
            }
            this.i = arrayList;
            return;
        }
        this.i = Collections.emptyList();
    }

    public void setVerboseLogging(boolean bl) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("setVerboseLogging(isVerboseLoggingEnabled=");
        stringBuilder.append(bl);
        stringBuilder.append(")");
        y.k("AppLovinSdkSettings", stringBuilder.toString());
        if (w.a()) {
            y.j("AppLovinSdkSettings", "Ignoring setting of verbose logging - it is configured from Android manifest already.");
            if (w.a(null) != bl) {
                y.j("AppLovinSdkSettings", "Attempted to programmatically set verbose logging flag to value different from value configured in Android Manifest.");
                return;
            }
        } else {
            this.a = bl;
        }
    }

    public boolean shouldFailAdDisplayIfDontKeepActivitiesIsEnabled() {
        return this.f;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("AppLovinSdkSettings{isVerboseLoggingEnabled=");
        stringBuilder.append(this.a);
        stringBuilder.append(", muted=");
        stringBuilder.append(this.b);
        stringBuilder.append(", testDeviceAdvertisingIds=");
        stringBuilder.append(this.i.toString());
        stringBuilder.append(", initializationAdUnitIds=");
        stringBuilder.append(this.j.toString());
        stringBuilder.append(", creativeDebuggerEnabled=");
        stringBuilder.append(this.c);
        stringBuilder.append(", exceptionHandlerEnabled=");
        stringBuilder.append(this.d);
        stringBuilder.append(", locationCollectionEnabled=");
        stringBuilder.append(this.e);
        stringBuilder.append('}');
        return stringBuilder.toString();
    }

    public static interface TermsFlowSettings {
        public Uri getPrivacyPolicyUri();

        public Uri getTermsOfServiceUri();

        public boolean isEnabled();

        public void setEnabled(boolean var1);

        public void setPrivacyPolicyUri(Uri var1);

        public void setTermsOfServiceUri(Uri var1);
    }

}

