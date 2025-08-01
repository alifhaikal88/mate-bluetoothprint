/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.content.SharedPreferences
 *  android.content.SharedPreferences$Editor
 *  android.net.ConnectivityManager
 *  android.net.NetworkInfo
 *  android.preference.PreferenceManager
 *  com.applovin.impl.sdk.o
 *  java.io.ByteArrayOutputStream
 *  java.io.IOException
 *  java.io.InputStream
 *  java.lang.Boolean
 *  java.lang.IllegalArgumentException
 *  java.lang.Integer
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.HashMap
 *  java.util.Iterator
 *  java.util.Map
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.applovin.impl.sdk.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.preference.PreferenceManager;
import com.applovin.impl.sdk.VariableServiceImpl;
import com.applovin.impl.sdk.c.b;
import com.applovin.impl.sdk.c.c;
import com.applovin.impl.sdk.c.d;
import com.applovin.impl.sdk.c.e;
import com.applovin.impl.sdk.l;
import com.applovin.impl.sdk.network.b;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.p;
import com.applovin.impl.sdk.q;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.sdk.utils.w;
import com.applovin.impl.sdk.y;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

public class i {
    private static final int[] a = new int[]{7, 4, 2, 1, 11};
    private static final int[] b = new int[]{5, 6, 12, 10, 3, 9, 8, 14};
    private static final int[] c = new int[]{15, 13};
    private static final int[] d = new int[]{20};

    public static String a(String string2, o o2) {
        return i.a((String)o2.a(b.bj), string2, o2);
    }

    public static String a(String string2, String string3, o o2) {
        if (string2 != null && string2.length() >= 4) {
            if (string3 != null) {
                if (o2 != null) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(string2);
                    stringBuilder.append(string3);
                    return stringBuilder.toString();
                }
                throw new IllegalArgumentException("No sdk specified");
            }
            throw new IllegalArgumentException("No endpoint specified");
        }
        throw new IllegalArgumentException("Invalid domain specified");
    }

    public static void a(int n2, o o2) {
        if (n2 == 401) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("SDK key \"");
            stringBuilder.append(o2.ax());
            stringBuilder.append("\" is rejected by AppLovin. Please make sure the SDK key is correct.");
            y.j("AppLovinSdk", stringBuilder.toString());
            return;
        }
        if (n2 == 418) {
            o2.H().a(b.ac, true);
            o2.H().a();
            return;
        }
        if (n2 >= 400 && n2 < 500) {
            if (((Boolean)o2.a(b.ae)).booleanValue()) {
                o2.m();
                return;
            }
        } else if (n2 == -1 && ((Boolean)o2.a(b.ae)).booleanValue()) {
            o2.m();
        }
    }

    public static void a(JSONObject jSONObject, boolean bl, o o2) {
        o2.X().a(jSONObject, bl);
    }

    private static boolean a(int n2, int[] arrn) {
        int n3 = arrn.length;
        for (int i2 = 0; i2 < n3; ++i2) {
            if (arrn[i2] != n2) continue;
            return true;
        }
        return false;
    }

    public static boolean a(Context context) {
        if (context.getSystemService("connectivity") != null) {
            NetworkInfo networkInfo = i.b(context);
            if (networkInfo != null) {
                return networkInfo.isConnected();
            }
            return false;
        }
        return true;
    }

    public static byte[] a(InputStream inputStream, o o2) throws IOException {
        int n2;
        if (inputStream == null) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] arrby = new byte[((Integer)o2.a(b.dD)).intValue()];
        while ((n2 = inputStream.read(arrby)) > 0) {
            byteArrayOutputStream.write(arrby, 0, n2);
        }
        return byteArrayOutputStream.toByteArray();
    }

    private static NetworkInfo b(Context context) {
        ConnectivityManager connectivityManager = (ConnectivityManager)context.getSystemService("connectivity");
        if (connectivityManager != null) {
            return connectivityManager.getActiveNetworkInfo();
        }
        return null;
    }

    public static String b(String string2, o o2) {
        return i.a((String)o2.a(b.bk), string2, o2);
    }

    public static void d(JSONObject jSONObject, o o2) {
        String string2 = JsonUtils.getString(jSONObject, "persisted_data", null);
        if (StringUtils.isValidString(string2)) {
            o2.a(d.N, (Object)string2);
            o2.F();
            if (y.a()) {
                o2.F().c("ConnectionUtils", "Updated persisted data");
            }
        }
    }

    public static Map<String, String> e(o o2) {
        HashMap hashMap = new HashMap();
        String string2 = (String)o2.a(b.ag);
        if (StringUtils.isValidString(string2)) {
            hashMap.put((Object)"device_token", (Object)string2);
        } else if (!((Boolean)o2.a(b.fx)).booleanValue()) {
            hashMap.put((Object)"api_key", (Object)o2.ax());
        }
        if (o2.M() != null) {
            hashMap.putAll(w.a(o2.M().f()));
            return hashMap;
        }
        hashMap.putAll(w.a(o2.K().i()));
        return hashMap;
    }

    public static void e(JSONObject jSONObject, o o2) {
        if (jSONObject != null) {
            if (o2 != null) {
                block6 : {
                    try {
                        if (jSONObject.has("settings")) {
                            c c2 = o2.H();
                            if (!jSONObject.isNull("settings")) {
                                c2.a(jSONObject.getJSONObject("settings"));
                                c2.a();
                                return;
                            }
                        }
                    }
                    catch (JSONException jSONException) {
                        o2.F();
                        if (!y.a()) break block6;
                        o2.F().b("ConnectionUtils", "Unable to parse settings out of API response", jSONException);
                    }
                }
                return;
            }
            throw new IllegalArgumentException("No sdk specified");
        }
        throw new IllegalArgumentException("No response specified");
    }

    public static String f(o o2) {
        NetworkInfo networkInfo = i.b(o.au());
        String string2 = "unknown";
        if (networkInfo != null) {
            int n2 = networkInfo.getType();
            int n3 = networkInfo.getSubtype();
            if (n2 == 1) {
                return "wifi";
            }
            if (n2 == 0) {
                if (i.a(n3, a)) {
                    return "2g";
                }
                if (i.a(n3, b)) {
                    return "3g";
                }
                if (i.a(n3, c)) {
                    return "4g";
                }
                if (i.a(n3, d)) {
                    return "5g";
                }
                string2 = "mobile";
            }
        }
        return string2;
    }

    public static void f(JSONObject jSONObject, o o2) {
        JSONObject jSONObject2 = JsonUtils.getJSONObject(jSONObject, "filesystem_values", null);
        if (jSONObject2 != null) {
            SharedPreferences.Editor editor = PreferenceManager.getDefaultSharedPreferences((Context)o.au()).edit();
            Iterator iterator = jSONObject2.keys();
            while (iterator.hasNext()) {
                String string2 = (String)iterator.next();
                Object object = JsonUtils.getObject(jSONObject2, string2, null);
                if (object == null) continue;
                e.a(string2, object, null, editor);
            }
            editor.apply();
        }
    }

    public static int g(o o2) {
        NetworkInfo networkInfo = i.b(o.au());
        if (networkInfo != null) {
            int n2 = networkInfo.getType();
            int n3 = networkInfo.getSubtype();
            if (n2 == 1) {
                return 2;
            }
            if (n2 == 0) {
                if (i.a(n3, a)) {
                    return 4;
                }
                if (i.a(n3, b)) {
                    return 5;
                }
                if (i.a(n3, c)) {
                    return 6;
                }
                if (i.a(n3, d)) {
                    return 7;
                }
                return 3;
            }
        }
        return 0;
    }

    public static void g(JSONObject jSONObject, o o2) {
        JSONObject jSONObject2 = JsonUtils.getJSONObject(jSONObject, "variables", null);
        if (jSONObject2 != null) {
            o2.A().updateVariables(jSONObject2);
        }
    }

    public static String h(o o2) {
        String string2 = (Boolean)o2.a(b.dL) != false ? "5.0/ad" : "4.0/ad";
        return i.a((String)o2.a(b.bh), string2, o2);
    }

    public static String i(o o2) {
        String string2 = (Boolean)o2.a(b.dL) != false ? "5.0/ad" : "4.0/ad";
        return i.a((String)o2.a(b.bi), string2, o2);
    }

    public static String j(o o2) {
        return i.a((String)o2.a(b.bh), "4.0/ad", o2);
    }

    public static String k(o o2) {
        return i.a((String)o2.a(b.bi), "4.0/ad", o2);
    }

    public static String l(o o2) {
        return i.a((String)o2.a(b.bn), "1.0/variable_config", o2);
    }

    public static String m(o o2) {
        return i.a((String)o2.a(b.bo), "1.0/variable_config", o2);
    }

    public static Long n(o o2) {
        b.c c2 = o2.I().a();
        if (c2 == null) {
            return null;
        }
        double d2 = w.d(c2.c());
        double d3 = w.a(c2.d());
        if (d3 == 0.0) {
            return null;
        }
        return (long)(d2 / d3);
    }
}

