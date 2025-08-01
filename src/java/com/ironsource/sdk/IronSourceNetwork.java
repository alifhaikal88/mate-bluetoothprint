/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.Context
 *  android.text.TextUtils
 *  android.util.Pair
 *  com.ironsource.a.a
 *  com.ironsource.a.a$a
 *  com.ironsource.sdk.controller.g
 *  com.ironsource.sdk.service.d
 *  com.ironsource.sdk.utils.Logger
 *  com.ironsource.sdk.utils.SDKUtils
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.Exception
 *  java.lang.NullPointerException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.ArrayList
 *  java.util.Collection
 *  java.util.Iterator
 *  java.util.Map
 *  org.json.JSONObject
 */
package com.ironsource.sdk;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import com.ironsource.a.a;
import com.ironsource.sdk.a.d;
import com.ironsource.sdk.a.f;
import com.ironsource.sdk.b;
import com.ironsource.sdk.controller.g;
import com.ironsource.sdk.e;
import com.ironsource.sdk.service.d;
import com.ironsource.sdk.utils.Logger;
import com.ironsource.sdk.utils.SDKUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

public class IronSourceNetwork {
    private static e a;
    private static com.ironsource.sdk.j.d b;
    private static JSONObject c;

    private static void a() {
        Class<IronSourceNetwork> class_ = IronSourceNetwork.class;
        synchronized (IronSourceNetwork.class) {
            block4 : {
                e e2 = a;
                if (e2 == null) break block4;
                return;
            }
            throw new NullPointerException("Call initSDK first");
        }
    }

    public static void applyConsentInfo(JSONObject jSONObject) {
        Class<IronSourceNetwork> class_ = IronSourceNetwork.class;
        synchronized (IronSourceNetwork.class) {
            e e2;
            block5 : {
                e2 = a;
                if (e2 != null) break block5;
                return;
            }
            if (jSONObject == null) {
                // ** MonitorExit[var3_1] (shouldn't be in output)
                return;
            }
            e2.a(jSONObject);
            // ** MonitorExit[var3_1] (shouldn't be in output)
            return;
        }
    }

    public static void destroyAd(b b2) {
        Class<IronSourceNetwork> class_ = IronSourceNetwork.class;
        synchronized (IronSourceNetwork.class) {
            IronSourceNetwork.a();
            a.a(b2);
            // ** MonitorExit[var2_1] (shouldn't be in output)
            return;
        }
    }

    public static g getControllerManager() {
        Class<IronSourceNetwork> class_ = IronSourceNetwork.class;
        synchronized (IronSourceNetwork.class) {
            g g2 = a.a();
            // ** MonitorExit[var2] (shouldn't be in output)
            return g2;
        }
    }

    public static com.ironsource.sdk.j.d getInitListener() {
        return b;
    }

    public static void getOfferWallCredits(com.ironsource.sdk.j.e e2) {
        Class<IronSourceNetwork> class_ = IronSourceNetwork.class;
        synchronized (IronSourceNetwork.class) {
            IronSourceNetwork.a();
            a.a(e2);
            // ** MonitorExit[var2_1] (shouldn't be in output)
            return;
        }
    }

    public static JSONObject getRawToken(Context context) {
        Class<IronSourceNetwork> class_ = IronSourceNetwork.class;
        synchronized (IronSourceNetwork.class) {
            JSONObject jSONObject = d.a().b(context);
            // ** MonitorExit[var3_1] (shouldn't be in output)
            return jSONObject;
        }
    }

    public static String getToken(Context context) {
        Class<IronSourceNetwork> class_ = IronSourceNetwork.class;
        synchronized (IronSourceNetwork.class) {
            String string = d.a().a(context);
            // ** MonitorExit[var3_1] (shouldn't be in output)
            return string;
        }
    }

    public static String getVersion() {
        return SDKUtils.getSDKVersion();
    }

    public static void initOfferWall(Map<String, String> map, com.ironsource.sdk.j.e e2) {
        Class<IronSourceNetwork> class_ = IronSourceNetwork.class;
        synchronized (IronSourceNetwork.class) {
            IronSourceNetwork.a();
            a.a(map, e2);
            // ** MonitorExit[var3_2] (shouldn't be in output)
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void initSDK(Context context, String string, String string2, Map<String, String> map) {
        Class<IronSourceNetwork> class_ = IronSourceNetwork.class;
        synchronized (IronSourceNetwork.class) {
            if (TextUtils.isEmpty((CharSequence)string)) {
                Logger.e((String)"IronSourceNetwork", (String)"applicationKey is NULL");
                // ** MonitorExit[var17_4] (shouldn't be in output)
                return;
            }
            if (a == null) {
                SDKUtils.setInitSDKParams(map);
                JSONObject jSONObject = SDKUtils.getNetworkConfiguration();
                try {
                    JSONObject jSONObject2 = jSONObject.optJSONObject("events");
                    if (jSONObject2 != null) {
                        a.a a2 = new a.a(jSONObject2.optString("endpoint"));
                        a2.c = "GET";
                        a2.b = jSONObject2.optBoolean("enabled");
                        a2.d = new com.ironsource.sdk.a.e();
                        ArrayList arrayList = new ArrayList();
                        arrayList.add((Object)new Pair((Object)"Content-Type", (Object)"application/json"));
                        arrayList.add((Object)new Pair((Object)"charset", (Object)"utf-8"));
                        a2.f.addAll((Collection)arrayList);
                        a2.e = false;
                        a a3 = new a(a2);
                        if (a3.b) {
                            d.a a4 = new d.a();
                            if (map != null && map.containsKey((Object)"sessionid")) {
                                a4.a = (String)map.get((Object)"sessionid");
                            }
                            a4.c = context;
                            a4.d = string2;
                            a4.b = string;
                            f.a(a3, new com.ironsource.sdk.a.d(a4, 0));
                        }
                    }
                }
                catch (Exception exception) {
                    StringBuilder stringBuilder = new StringBuilder("Failed to init event tracker: ");
                    stringBuilder.append(exception.getMessage());
                    Logger.e((String)"IronSourceNetwork", (String)stringBuilder.toString());
                }
                a = com.ironsource.sdk.d.b.a(string, string2, context);
                IronSourceNetwork.applyConsentInfo(c);
            }
            // ** MonitorExit[var17_4] (shouldn't be in output)
            return;
        }
    }

    public static boolean isAdAvailableForInstance(b b2) {
        Class<IronSourceNetwork> class_ = IronSourceNetwork.class;
        synchronized (IronSourceNetwork.class) {
            e e2;
            block4 : {
                e2 = a;
                if (e2 != null) break block4;
                return false;
            }
            boolean bl = e2.b(b2);
            // ** MonitorExit[var4_1] (shouldn't be in output)
            return bl;
        }
    }

    public static void loadAd(b b2, Map<String, String> map) {
        Class<IronSourceNetwork> class_ = IronSourceNetwork.class;
        synchronized (IronSourceNetwork.class) {
            IronSourceNetwork.a();
            a.a(b2, map);
            // ** MonitorExit[var3_2] (shouldn't be in output)
            return;
        }
    }

    public static void loadAdView(Activity activity, b b2, Map<String, String> map) {
        Class<IronSourceNetwork> class_ = IronSourceNetwork.class;
        synchronized (IronSourceNetwork.class) {
            IronSourceNetwork.a();
            a.a(activity, b2, map);
            // ** MonitorExit[var4_3] (shouldn't be in output)
            return;
        }
    }

    public static void onPause(Activity activity) {
        e e2 = a;
        if (e2 == null) {
            return;
        }
        e2.b(activity);
    }

    public static void onResume(Activity activity) {
        e e2 = a;
        if (e2 == null) {
            return;
        }
        e2.c(activity);
    }

    public static void release(Activity activity) {
        Class<IronSourceNetwork> class_ = IronSourceNetwork.class;
        synchronized (IronSourceNetwork.class) {
            e e2;
            block4 : {
                e2 = a;
                if (e2 != null) break block4;
                return;
            }
            e2.a(activity);
            // ** MonitorExit[var3_1] (shouldn't be in output)
            return;
        }
    }

    public static void setInitListener(com.ironsource.sdk.j.d d2) {
        Class<IronSourceNetwork> class_ = IronSourceNetwork.class;
        synchronized (IronSourceNetwork.class) {
            b = d2;
            // ** MonitorExit[var2_1] (shouldn't be in output)
            return;
        }
    }

    public static void showAd(Activity activity, b b2, Map<String, String> map) {
        Class<IronSourceNetwork> class_ = IronSourceNetwork.class;
        synchronized (IronSourceNetwork.class) {
            IronSourceNetwork.a();
            a.b(activity, b2, map);
            // ** MonitorExit[var4_3] (shouldn't be in output)
            return;
        }
    }

    public static void showOfferWall(Activity activity, Map<String, String> map) {
        Class<IronSourceNetwork> class_ = IronSourceNetwork.class;
        synchronized (IronSourceNetwork.class) {
            IronSourceNetwork.a();
            a.a(activity, map);
            // ** MonitorExit[var3_2] (shouldn't be in output)
            return;
        }
    }

    public static void updateConsentInfo(JSONObject jSONObject) {
        Class<IronSourceNetwork> class_ = IronSourceNetwork.class;
        synchronized (IronSourceNetwork.class) {
            c = jSONObject;
            IronSourceNetwork.applyConsentInfo(jSONObject);
            // ** MonitorExit[var2_1] (shouldn't be in output)
            return;
        }
    }

    public static void updateMetadata(JSONObject jSONObject) {
        Class<IronSourceNetwork> class_ = IronSourceNetwork.class;
        synchronized (IronSourceNetwork.class) {
            try {
                d d2 = d.a();
                Iterator iterator = jSONObject.keys();
                while (iterator.hasNext()) {
                    String string = (String)iterator.next();
                    StringBuilder stringBuilder = new StringBuilder("metadata_");
                    stringBuilder.append(string);
                    d2.a(stringBuilder.toString(), jSONObject.opt(string));
                }
                // ** MonitorExit[var7_1] (shouldn't be in output)
                return;
            }
            catch (Throwable throwable) {
                // ** MonitorExit[var7_1] (shouldn't be in output)
                throw throwable;
            }
        }
    }
}

