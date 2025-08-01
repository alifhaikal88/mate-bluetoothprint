/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.text.TextUtils
 *  android.util.Pair
 *  com.ironsource.environment.a
 *  com.ironsource.environment.a$1
 *  com.ironsource.environment.c
 *  com.ironsource.environment.d.b
 *  com.ironsource.environment.h
 *  com.ironsource.mediationsdk.config.ConfigFile
 *  com.ironsource.mediationsdk.utils.IronSourceAES
 *  com.ironsource.mediationsdk.utils.IronSourceUtils
 *  com.ironsource.mediationsdk.utils.e
 *  java.lang.Boolean
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.net.URLEncoder
 *  java.util.ArrayList
 *  java.util.Collection
 *  java.util.Iterator
 *  java.util.List
 *  java.util.concurrent.ConcurrentHashMap
 *  org.json.JSONObject
 */
package com.ironsource.mediationsdk.server;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.util.Pair;
import com.ironsource.environment.a;
import com.ironsource.environment.c;
import com.ironsource.environment.d.b;
import com.ironsource.environment.h;
import com.ironsource.mediationsdk.config.ConfigFile;
import com.ironsource.mediationsdk.utils.IronSourceAES;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.ironsource.mediationsdk.utils.e;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

public class ServerURL {
    private static final String AMPERSAND = "&";
    private static final String ANDROID = "android";
    private static final String APPLICATION_KEY = "applicationKey";
    private static final String APPLICATION_USER_ID = "applicationUserId";
    private static final String APPLICATION_VERSION = "appVer";
    private static final String AUID = "auid";
    private static String BASE_URL_PREFIX = "https://init.supersonicads.com/sdk/v";
    private static final String BASE_URL_SUFFIX = "?request=";
    private static final String BROWSER_USER_AGENT = "browserUserAgent";
    private static final String BUNDLE_ID = "bundleId";
    private static final String CONNECTION_TYPE = "connType";
    private static final String COPPA = "coppa";
    private static final String DEVICE_LANG = "deviceLang";
    private static final String DEVICE_MAKE = "devMake";
    private static final String DEVICE_MODEL = "devModel";
    private static final String EQUAL = "=";
    private static final String FIRST_SESSION = "fs";
    private static final String GAID = "advId";
    private static final String GOOGLE_FAMILY_SUPPORT = "dff";
    private static final String IMPRESSION = "impression";
    private static final String ISO_COUNTRY_CODE = "icc";
    private static final String IS_DEMAND_ONLY = "isDemandOnly";
    private static final String MEDIATION_TYPE = "mt";
    private static final String MOBILE_CARRIER = "mCar";
    private static final String MOBILE_COUNTRY_CODE = "mcc";
    private static final String MOBILE_NETWORK_CODE = "mnc";
    private static final String OS_VERSION = "osVer";
    private static final String PLACEMENT = "placementId";
    private static final String PLATFORM_KEY = "platform";
    private static final String PLUGIN_FW_VERSION = "plugin_fw_v";
    private static final String PLUGIN_TYPE = "pluginType";
    private static final String PLUGIN_VERSION = "pluginVersion";
    private static final String REWARDED_VIDEO_MANUAL_MODE = "rvManual";
    private static final String SDK_VERSION = "sdkVersion";
    private static final String SERR = "serr";
    private static final String TEST_SUITE = "ts";
    private static final String TIME_ZONE_ID = "tz";
    private static final String TIME_ZONE_OFFSET = "tzOff";

    private static String createURLParams(List<Pair<String, String>> list) {
        Iterator iterator = list.iterator();
        String string = "";
        while (iterator.hasNext()) {
            Pair pair = (Pair)iterator.next();
            if (string.length() > 0) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(string);
                stringBuilder.append(AMPERSAND);
                string = stringBuilder.toString();
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string);
            stringBuilder.append((String)pair.first);
            stringBuilder.append(EQUAL);
            stringBuilder.append(URLEncoder.encode((String)((String)pair.second), (String)"UTF-8"));
            string = stringBuilder.toString();
        }
        return string;
    }

    private static String getBaseUrl(String string) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(BASE_URL_PREFIX);
        stringBuilder.append(string);
        stringBuilder.append(BASE_URL_SUFFIX);
        return stringBuilder.toString();
    }

    public static String getCPVProvidersURL(Context context, String string, String string2, String string3, String string4, boolean bl, List<Pair<String, String>> list, boolean bl2) {
        String string5;
        String string6;
        String string7;
        String string8;
        String string9;
        String string10;
        ArrayList arrayList = new ArrayList();
        arrayList.add((Object)new Pair((Object)PLATFORM_KEY, (Object)ANDROID));
        arrayList.add((Object)new Pair((Object)APPLICATION_KEY, (Object)string));
        if (!TextUtils.isEmpty((CharSequence)string2)) {
            arrayList.add((Object)new Pair((Object)APPLICATION_USER_ID, (Object)string2));
        }
        arrayList.add((Object)new Pair((Object)SDK_VERSION, (Object)IronSourceUtils.getSDKVersion()));
        if (bl) {
            arrayList.add((Object)new Pair((Object)REWARDED_VIDEO_MANUAL_MODE, (Object)"1"));
        }
        if (!IronSourceUtils.isEncryptedResponse()) {
            arrayList.add((Object)new Pair((Object)SERR, (Object)"0"));
        }
        if (!TextUtils.isEmpty((CharSequence)ConfigFile.getConfigFile().getPluginType())) {
            arrayList.add((Object)new Pair((Object)PLUGIN_TYPE, (Object)ConfigFile.getConfigFile().getPluginType()));
        }
        if (!TextUtils.isEmpty((CharSequence)ConfigFile.getConfigFile().getPluginVersion())) {
            arrayList.add((Object)new Pair((Object)PLUGIN_VERSION, (Object)ConfigFile.getConfigFile().getPluginVersion()));
        }
        if (!TextUtils.isEmpty((CharSequence)ConfigFile.getConfigFile().getPluginFrameworkVersion())) {
            arrayList.add((Object)new Pair((Object)PLUGIN_FW_VERSION, (Object)ConfigFile.getConfigFile().getPluginFrameworkVersion()));
        }
        if (!TextUtils.isEmpty((CharSequence)string3)) {
            arrayList.add((Object)new Pair((Object)GAID, (Object)string3));
        }
        if (!TextUtils.isEmpty((CharSequence)string4)) {
            arrayList.add((Object)new Pair((Object)MEDIATION_TYPE, (Object)string4));
        }
        if (!TextUtils.isEmpty((CharSequence)(string6 = c.c((Context)context, (String)context.getPackageName())))) {
            arrayList.add((Object)new Pair((Object)APPLICATION_VERSION, (Object)string6));
        }
        int n2 = Build.VERSION.SDK_INT;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(n2);
        arrayList.add((Object)new Pair((Object)OS_VERSION, (Object)stringBuilder.toString()));
        arrayList.add((Object)new Pair((Object)DEVICE_MAKE, (Object)Build.MANUFACTURER));
        arrayList.add((Object)new Pair((Object)DEVICE_MODEL, (Object)Build.MODEL));
        int n3 = IronSourceUtils.getFirstSession((Context)context);
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append(n3);
        arrayList.add((Object)new Pair((Object)FIRST_SESSION, (Object)stringBuilder2.toString()));
        ConcurrentHashMap<String, List<String>> concurrentHashMap = com.ironsource.mediationsdk.d.c.a().c();
        if (concurrentHashMap.containsKey((Object)"is_child_directed")) {
            arrayList.add((Object)new Pair((Object)COPPA, ((List)concurrentHashMap.get((Object)"is_child_directed")).get(0)));
        }
        if (concurrentHashMap.containsKey((Object)"is_test_suite") && !TextUtils.isEmpty((CharSequence)(string8 = (String)((List)concurrentHashMap.get((Object)"is_test_suite")).get(0))) && string8.equalsIgnoreCase("enable")) {
            arrayList.add((Object)new Pair((Object)TEST_SUITE, (Object)"1"));
        }
        if (concurrentHashMap.containsKey((Object)"google_family_self_certified_sdks") && !TextUtils.isEmpty((CharSequence)(string10 = (String)((List)concurrentHashMap.get((Object)"google_family_self_certified_sdks")).get(0))) && string10.equalsIgnoreCase("true")) {
            arrayList.add((Object)new Pair((Object)GOOGLE_FAMILY_SUPPORT, (Object)"1"));
        }
        if (!TextUtils.isEmpty((CharSequence)(string5 = IronSourceUtils.getConnectionType((Context)context)))) {
            arrayList.add((Object)new Pair((Object)CONNECTION_TYPE, (Object)string5));
        }
        if (list != null) {
            arrayList.addAll(list);
        }
        if ((string7 = h.q()).length() != 0) {
            arrayList.add((Object)new Pair((Object)BROWSER_USER_AGENT, (Object)string7));
        }
        String string11 = null;
        try {
            StringBuilder stringBuilder3 = new StringBuilder();
            stringBuilder3.append(h.a((Context)context));
            stringBuilder3.append("-");
            stringBuilder3.append(h.b((Context)context));
            string11 = stringBuilder3.toString();
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        if (string11 != null && string11.length() != 0) {
            arrayList.add((Object)new Pair((Object)DEVICE_LANG, string11));
        }
        if (context != null) {
            String string12;
            arrayList.add((Object)new Pair((Object)BUNDLE_ID, (Object)context.getPackageName()));
            StringBuilder stringBuilder4 = new StringBuilder();
            stringBuilder4.append(a.1.c((Context)context));
            arrayList.add((Object)new Pair((Object)MOBILE_COUNTRY_CODE, (Object)stringBuilder4.toString()));
            StringBuilder stringBuilder5 = new StringBuilder();
            stringBuilder5.append(a.1.d((Context)context));
            arrayList.add((Object)new Pair((Object)MOBILE_NETWORK_CODE, (Object)stringBuilder5.toString()));
            String string13 = h.j((Context)context);
            if (!TextUtils.isEmpty((CharSequence)string13)) {
                arrayList.add((Object)new Pair((Object)ISO_COUNTRY_CODE, (Object)string13));
            }
            if (!TextUtils.isEmpty((CharSequence)(string12 = h.i((Context)context)))) {
                arrayList.add((Object)new Pair((Object)MOBILE_CARRIER, (Object)string12));
            }
        }
        if (!TextUtils.isEmpty((CharSequence)(string9 = h.c()))) {
            arrayList.add((Object)new Pair((Object)TIME_ZONE_ID, (Object)string9));
        }
        StringBuilder stringBuilder6 = new StringBuilder();
        stringBuilder6.append(h.b());
        arrayList.add((Object)new Pair((Object)TIME_ZONE_OFFSET, (Object)stringBuilder6.toString()));
        String string14 = h.y((Context)context);
        if (!TextUtils.isEmpty((CharSequence)string14)) {
            arrayList.add((Object)new Pair((Object)AUID, (Object)string14));
        }
        if (bl2) {
            arrayList.add((Object)new Pair((Object)IS_DEMAND_ONLY, (Object)"1"));
        }
        arrayList.addAll((Collection)IronSourceUtils.parseJsonToPairList((JSONObject)new b().a()));
        String string15 = ServerURL.createURLParams((List<Pair<String, String>>)arrayList);
        String string16 = URLEncoder.encode((String)IronSourceAES.encode((String)e.a().b(), (String)string15), (String)"UTF-8");
        StringBuilder stringBuilder7 = new StringBuilder();
        stringBuilder7.append(ServerURL.getBaseUrl(IronSourceUtils.getSDKVersion()));
        stringBuilder7.append(string16);
        return stringBuilder7.toString();
    }

    public static String getRequestURL(String string, boolean bl, int n2) {
        ArrayList arrayList = new ArrayList();
        arrayList.add((Object)new Pair((Object)IMPRESSION, (Object)Boolean.toString((boolean)bl)));
        arrayList.add((Object)new Pair((Object)PLACEMENT, (Object)Integer.toString((int)n2)));
        String string2 = ServerURL.createURLParams((List<Pair<String, String>>)arrayList);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string);
        stringBuilder.append(AMPERSAND);
        stringBuilder.append(string2);
        return stringBuilder.toString();
    }

    private static void setBaseUrlPrefix(String string) {
        BASE_URL_PREFIX = string;
    }
}

