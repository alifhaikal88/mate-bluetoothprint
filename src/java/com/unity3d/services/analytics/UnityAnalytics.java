/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Boolean
 *  java.lang.Class
 *  java.lang.Enum
 *  java.lang.Float
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Date
 *  java.util.HashMap
 *  java.util.Map
 *  org.json.JSONArray
 *  org.json.JSONObject
 */
package com.unity3d.services.analytics;

import com.unity3d.services.analytics.AcquisitionType;
import com.unity3d.services.core.webview.WebViewApp;
import com.unity3d.services.core.webview.WebViewEventCategory;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

public class UnityAnalytics {
    protected static JSONArray eventQueue = new JSONArray();

    private static JSONObject createAdComplete(String string2, String string3, Boolean bl) {
        HashMap hashMap = new HashMap();
        hashMap.put((Object)"rewarded", (Object)bl);
        hashMap.put((Object)"network", (Object)string2);
        hashMap.put((Object)"placement_id", (Object)string3);
        HashMap hashMap2 = new HashMap();
        hashMap2.put((Object)"custom_params", (Object)hashMap);
        hashMap2.put((Object)"ts", (Object)new Date().getTime());
        hashMap2.put((Object)"name", (Object)"ad_complete");
        HashMap hashMap3 = new HashMap();
        hashMap3.put((Object)"type", (Object)"analytics.custom.v1");
        hashMap3.put((Object)"msg", (Object)hashMap2);
        return new JSONObject((Map)hashMap3);
    }

    private static JSONObject createIapTransaction(String string2, Float f2, String string3, Boolean bl, String string4) {
        HashMap hashMap = new HashMap();
        hashMap.put((Object)"ts", (Object)new Date().getTime());
        hashMap.put((Object)"productid", (Object)string2);
        hashMap.put((Object)"amount", (Object)f2);
        hashMap.put((Object)"currency", (Object)string3);
        hashMap.put((Object)"promo", (Object)bl);
        hashMap.put((Object)"receipt", (Object)string4);
        HashMap hashMap2 = new HashMap();
        hashMap2.put((Object)"type", (Object)"analytics.transaction.v1");
        hashMap2.put((Object)"msg", (Object)hashMap);
        return new JSONObject((Map)hashMap2);
    }

    private static JSONObject createItemAcquired(String string2, Float f2, String string3, Float f3, String string4, String string5, String string6, AcquisitionType acquisitionType) {
        HashMap hashMap = new HashMap();
        hashMap.put((Object)"currency_type", (Object)acquisitionType.toString());
        hashMap.put((Object)"transaction_context", (Object)string2);
        hashMap.put((Object)"amount", (Object)f2);
        hashMap.put((Object)"item_id", (Object)string3);
        hashMap.put((Object)"balance", (Object)f3);
        hashMap.put((Object)"item_type", (Object)string4);
        hashMap.put((Object)"level", (Object)string5);
        hashMap.put((Object)"transaction_id", (Object)string6);
        HashMap hashMap2 = new HashMap();
        hashMap2.put((Object)"custom_params", (Object)hashMap);
        hashMap2.put((Object)"ts", (Object)1533594423477L);
        hashMap2.put((Object)"name", (Object)"item_acquired");
        HashMap hashMap3 = new HashMap();
        hashMap3.put((Object)"type", (Object)"analytics.custom.v1");
        hashMap3.put((Object)"msg", (Object)hashMap2);
        return new JSONObject((Map)hashMap3);
    }

    private static JSONObject createItemSpent(String string2, Float f2, String string3, Float f3, String string4, String string5, String string6, AcquisitionType acquisitionType) {
        HashMap hashMap = new HashMap();
        hashMap.put((Object)"currency_type", (Object)acquisitionType.toString());
        hashMap.put((Object)"transaction_context", (Object)string2);
        hashMap.put((Object)"amount", (Object)f2);
        hashMap.put((Object)"item_id", (Object)string3);
        hashMap.put((Object)"balance", (Object)f3);
        hashMap.put((Object)"item_type", (Object)string4);
        hashMap.put((Object)"level", (Object)string5);
        hashMap.put((Object)"transaction_id", (Object)string6);
        HashMap hashMap2 = new HashMap();
        hashMap2.put((Object)"custom_params", (Object)hashMap);
        hashMap2.put((Object)"ts", (Object)new Date().getTime());
        hashMap2.put((Object)"name", (Object)"item_spent");
        HashMap hashMap3 = new HashMap();
        hashMap3.put((Object)"type", (Object)"analytics.custom.v1");
        hashMap3.put((Object)"msg", (Object)hashMap2);
        return new JSONObject((Map)hashMap3);
    }

    private static JSONObject createLevelFail(String string2) {
        HashMap hashMap = new HashMap();
        hashMap.put((Object)"level_index", (Object)string2);
        HashMap hashMap2 = new HashMap();
        hashMap2.put((Object)"custom_params", (Object)hashMap);
        hashMap2.put((Object)"ts", (Object)new Date().getTime());
        hashMap2.put((Object)"name", (Object)"level_fail");
        HashMap hashMap3 = new HashMap();
        hashMap3.put((Object)"type", (Object)"analytics.custom.v1");
        hashMap3.put((Object)"msg", (Object)hashMap2);
        return new JSONObject((Map)hashMap3);
    }

    private static JSONObject createLevelUp(String string2) {
        HashMap hashMap = new HashMap();
        hashMap.put((Object)"new_level_index", (Object)string2);
        HashMap hashMap2 = new HashMap();
        hashMap2.put((Object)"custom_params", (Object)hashMap);
        hashMap2.put((Object)"ts", (Object)new Date().getTime());
        hashMap2.put((Object)"name", (Object)"level_up");
        HashMap hashMap3 = new HashMap();
        hashMap3.put((Object)"type", (Object)"analytics.custom.v1");
        hashMap3.put((Object)"msg", (Object)hashMap2);
        return new JSONObject((Map)hashMap3);
    }

    public static void onAdComplete(String string2, String string3, Boolean bl) {
        UnityAnalytics.postEvent(UnityAnalytics.createAdComplete(string2, string3, bl));
    }

    public static void onEvent(JSONObject jSONObject) {
        UnityAnalytics.postEvent(jSONObject);
    }

    public static void onIapTransaction(String string2, Float f2, String string3, Boolean bl, String string4) {
        UnityAnalytics.postEvent(UnityAnalytics.createIapTransaction(string2, f2, string3, bl, string4));
    }

    public static void onItemAcquired(String string2, Float f2, String string3, Float f3, String string4, String string5, String string6, AcquisitionType acquisitionType) {
        UnityAnalytics.postEvent(UnityAnalytics.createItemAcquired(string2, f2, string3, f3, string4, string5, string6, acquisitionType));
    }

    public static void onItemSpent(String string2, Float f2, String string3, Float f3, String string4, String string5, String string6, AcquisitionType acquisitionType) {
        UnityAnalytics.postEvent(UnityAnalytics.createItemSpent(string2, f2, string3, f3, string4, string5, string6, acquisitionType));
    }

    public static void onLevelFail(String string2) {
        UnityAnalytics.postEvent(UnityAnalytics.createLevelFail(string2));
    }

    public static void onLevelUp(String string2) {
        UnityAnalytics.postEvent(UnityAnalytics.createLevelUp(string2));
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static void postEvent(JSONObject jSONObject) {
        Class<UnityAnalytics> class_ = UnityAnalytics.class;
        synchronized (UnityAnalytics.class) {
            WebViewApp webViewApp;
            if (eventQueue.length() < 200) {
                eventQueue.put((Object)jSONObject);
            }
            if ((webViewApp = WebViewApp.getCurrentApp()) != null) {
                WebViewEventCategory webViewEventCategory = WebViewEventCategory.ANALYTICS;
                AnalyticsEventType analyticsEventType = AnalyticsEventType.POSTEVENT;
                Object[] arrobject = new Object[]{eventQueue.toString()};
                if (Boolean.valueOf((boolean)webViewApp.sendEvent(webViewEventCategory, analyticsEventType, arrobject)).booleanValue()) {
                    eventQueue = new JSONArray();
                }
            }
            // ** MonitorExit[var7_1] (shouldn't be in output)
            return;
        }
    }

    private static final class AnalyticsEventType
    extends Enum<AnalyticsEventType> {
        private static final /* synthetic */ AnalyticsEventType[] $VALUES;
        public static final /* enum */ AnalyticsEventType POSTEVENT;

        static {
            AnalyticsEventType analyticsEventType;
            POSTEVENT = analyticsEventType = new AnalyticsEventType();
            $VALUES = new AnalyticsEventType[]{analyticsEventType};
        }

        public static AnalyticsEventType valueOf(String string2) {
            return (AnalyticsEventType)Enum.valueOf(AnalyticsEventType.class, (String)string2);
        }

        public static AnalyticsEventType[] values() {
            return (AnalyticsEventType[])$VALUES.clone();
        }
    }

}

