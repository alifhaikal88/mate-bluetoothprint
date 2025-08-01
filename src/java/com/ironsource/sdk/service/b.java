/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.content.res.Configuration
 *  android.content.res.Resources
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.text.TextUtils
 *  com.ironsource.environment.a
 *  com.ironsource.environment.a$1
 *  com.ironsource.environment.c
 *  com.ironsource.sdk.utils.Logger
 *  java.lang.Boolean
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.Locale
 *  org.json.JSONObject
 */
package com.ironsource.sdk.service;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.text.TextUtils;
import com.ironsource.environment.a;
import com.ironsource.environment.c;
import com.ironsource.environment.h;
import com.ironsource.environment.k;
import com.ironsource.sdk.utils.IronSourceStorageUtils;
import com.ironsource.sdk.utils.Logger;
import com.ironsource.sdk.utils.SDKUtils;
import java.util.Locale;
import org.json.JSONObject;

public class b {
    private static final String a = "b";

    public static JSONObject a(Context context) {
        SDKUtils.loadGoogleAdvertiserInfo(context);
        String string2 = SDKUtils.getAdvertiserId();
        String string3 = SDKUtils.getLimitAdTracking();
        JSONObject jSONObject = new JSONObject();
        try {
            if (!TextUtils.isEmpty((CharSequence)string2)) {
                Logger.i((String)a, (String)"add AID");
                StringBuilder stringBuilder = new StringBuilder("deviceIds");
                stringBuilder.append("[AID");
                stringBuilder.append("]");
                jSONObject.put(stringBuilder.toString(), (Object)SDKUtils.encodeString(string2));
            }
            if (!TextUtils.isEmpty((CharSequence)string3)) {
                Logger.i((String)a, (String)"add LAT");
                jSONObject.put("isLimitAdTrackingEnabled", Boolean.parseBoolean((String)string3));
                return jSONObject;
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        return jSONObject;
    }

    private static void a(JSONObject jSONObject, String string2, String string3) {
        try {
            if (!TextUtils.isEmpty((CharSequence)string3)) {
                jSONObject.put(string2, (Object)SDKUtils.encodeString(string3));
            }
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return;
        }
    }

    public static JSONObject b(Context context) {
        JSONObject jSONObject = new JSONObject();
        try {
            b.a(jSONObject, "displaySizeWidth", String.valueOf((int)h.k()));
            b.a(jSONObject, "displaySizeHeight", String.valueOf((int)h.l()));
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        try {
            String string2 = com.ironsource.d.a.a(context);
            if (!TextUtils.isEmpty((CharSequence)string2) && !string2.equals((Object)"none")) {
                jSONObject.put(SDKUtils.encodeString("connectionType"), (Object)SDKUtils.encodeString(string2));
            }
            if (Build.VERSION.SDK_INT >= 23) {
                jSONObject.put(SDKUtils.encodeString("hasVPN"), com.ironsource.d.a.c(context));
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        try {
            long l2 = h.p();
            jSONObject.put(SDKUtils.encodeString("diskFreeSize"), (Object)SDKUtils.encodeString(String.valueOf((long)l2)));
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        try {
            jSONObject.put(SDKUtils.encodeString("batteryLevel"), h.v(context));
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        try {
            jSONObject.put(SDKUtils.encodeString("lpm"), h.w(context));
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        try {
            com.ironsource.sdk.utils.a.a(context);
            float f2 = com.ironsource.sdk.utils.a.b(context);
            jSONObject.put(SDKUtils.encodeString("deviceVolume"), (double)f2);
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        try {
            if (SDKUtils.getControllerConfigAsJSONObject().optBoolean("sdCardAvailable")) {
                jSONObject.put(SDKUtils.encodeString("sdCardAvailable"), h.d());
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        try {
            if (SDKUtils.getControllerConfigAsJSONObject().optBoolean("isCharging")) {
                jSONObject.put(SDKUtils.encodeString("isCharging"), h.e(context));
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        try {
            if (SDKUtils.getControllerConfigAsJSONObject().optBoolean("chargingType")) {
                jSONObject.put(SDKUtils.encodeString("chargingType"), h.f(context));
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        try {
            if (SDKUtils.getControllerConfigAsJSONObject().optBoolean("airplaneMode")) {
                jSONObject.put(SDKUtils.encodeString("airplaneMode"), h.g(context));
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        try {
            if (SDKUtils.getControllerConfigAsJSONObject().optBoolean("stayOnWhenPluggedIn")) {
                jSONObject.put(SDKUtils.encodeString("stayOnWhenPluggedIn"), h.h(context));
                return jSONObject;
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        return jSONObject;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static JSONObject c(Context context) {
        com.ironsource.sdk.utils.a a2 = com.ironsource.sdk.utils.a.a(context);
        JSONObject jSONObject = new JSONObject();
        try {
            String string2;
            String string3;
            String string4;
            String string5;
            String string6;
            String string7;
            String string8;
            String string9;
            String string10;
            String string11 = a2.a;
            if (string11 != null) {
                jSONObject.put(SDKUtils.encodeString("deviceOEM"), (Object)SDKUtils.encodeString(string11));
            }
            if ((string5 = a2.b) != null) {
                jSONObject.put(SDKUtils.encodeString("deviceModel"), (Object)SDKUtils.encodeString(string5));
            }
            if ((string9 = a2.c) != null) {
                jSONObject.put(SDKUtils.encodeString("deviceOs"), (Object)SDKUtils.encodeString(string9));
            }
            if ((string8 = a2.d) != null) {
                String string12 = string8.replaceAll("[^0-9/.]", "");
                jSONObject.put(SDKUtils.encodeString("deviceOSVersion"), (Object)string12);
            }
            if ((string7 = a2.d) != null) {
                jSONObject.put(SDKUtils.encodeString("deviceOSVersionFull"), (Object)SDKUtils.encodeString(string7));
            }
            String string13 = String.valueOf((int)a2.e);
            jSONObject.put(SDKUtils.encodeString("deviceApiLevel"), (Object)string13);
            jSONObject.put(SDKUtils.encodeString("SDKVersion"), (Object)SDKUtils.encodeString(SDKUtils.getSDKVersion()));
            if (a2.f != null && a2.f.length() > 0) {
                jSONObject.put(SDKUtils.encodeString("mobileCarrier"), (Object)SDKUtils.encodeString(a2.f));
            }
            if (!TextUtils.isEmpty((CharSequence)(string2 = context.getResources().getConfiguration().locale.getLanguage()))) {
                jSONObject.put(SDKUtils.encodeString("deviceLanguage"), (Object)SDKUtils.encodeString(string2.toUpperCase()));
            }
            if (SDKUtils.getControllerConfigAsJSONObject().optBoolean("totalDeviceRAM")) {
                long l2 = h.d(context);
                jSONObject.put(SDKUtils.encodeString("totalDeviceRAM"), (Object)SDKUtils.encodeString(String.valueOf((long)l2)));
            }
            if (!TextUtils.isEmpty((CharSequence)(string4 = context.getPackageName()))) {
                jSONObject.put(SDKUtils.encodeString("bundleId"), (Object)SDKUtils.encodeString(string4));
            }
            if (!TextUtils.isEmpty((CharSequence)(string10 = String.valueOf((float)h.o())))) {
                jSONObject.put(SDKUtils.encodeString("deviceScreenScale"), (Object)SDKUtils.encodeString(string10));
            }
            if (!TextUtils.isEmpty((CharSequence)(string6 = String.valueOf((boolean)h.j())))) {
                jSONObject.put(SDKUtils.encodeString("unLocked"), (Object)SDKUtils.encodeString(string6));
            }
            boolean bl = k.a(context);
            jSONObject.put(SDKUtils.encodeString("gpi"), bl);
            jSONObject.put("mcc", a.1.c((Context)context));
            jSONObject.put("mnc", a.1.d((Context)context));
            jSONObject.put(SDKUtils.encodeString("phoneType"), a.1.f((Context)context));
            jSONObject.put(SDKUtils.encodeString("simOperator"), (Object)SDKUtils.encodeString(a.1.e((Context)context)));
            jSONObject.put(SDKUtils.encodeString("lastUpdateTime"), c.b((Context)context));
            jSONObject.put(SDKUtils.encodeString("firstInstallTime"), c.a((Context)context));
            jSONObject.put(SDKUtils.encodeString("appVersion"), (Object)SDKUtils.encodeString(c.c((Context)context)));
            jSONObject.put(SDKUtils.encodeString("stid"), (Object)k.b(context));
            String string14 = c.d((Context)context);
            if (!TextUtils.isEmpty((CharSequence)string14)) {
                jSONObject.put(SDKUtils.encodeString("installerPackageName"), (Object)SDKUtils.encodeString(string14));
            }
            jSONObject.put("localTime", (Object)SDKUtils.encodeString(String.valueOf((long)h.a())));
            jSONObject.put("timezoneOffset", (Object)SDKUtils.encodeString(String.valueOf((int)h.b())));
            String string15 = h.j(context);
            if (!TextUtils.isEmpty((CharSequence)string15)) {
                jSONObject.put("icc", (Object)string15);
            }
            if (!TextUtils.isEmpty((CharSequence)(string3 = h.c()))) {
                jSONObject.put("tz", (Object)SDKUtils.encodeString(string3));
            }
            jSONObject.put("uxt", IronSourceStorageUtils.isUxt());
            return jSONObject;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return jSONObject;
        }
    }
}

