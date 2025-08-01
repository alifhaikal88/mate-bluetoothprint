/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.net.ConnectivityManager
 *  android.net.Network
 *  android.net.NetworkCapabilities
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.text.TextUtils
 *  com.ironsource.environment.a
 *  com.ironsource.environment.a$1
 *  com.ironsource.mediationsdk.logger.IronSourceError
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.ironsource.d;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Build;
import android.text.TextUtils;
import com.ironsource.environment.a;
import com.ironsource.mediationsdk.logger.IronSourceError;
import org.json.JSONException;
import org.json.JSONObject;

public class a {
    private boolean a = true;
    private IronSourceError b = null;

    public static String a(Context context) {
        if (Build.VERSION.SDK_INT >= 23) {
            return a.a(a.b(context), context);
        }
        return a.d(context);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static String a(Network network, Context context) {
        if (context == null) {
            return "none";
        }
        ConnectivityManager connectivityManager = (ConnectivityManager)context.getSystemService("connectivity");
        if (network == null) return "none";
        if (connectivityManager == null) return "none";
        try {
            if (Build.VERSION.SDK_INT < 21) {
                return a.d(context);
            }
            NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(network);
            if (networkCapabilities == null) {
                return a.d(context);
            }
            if (networkCapabilities.hasTransport(1)) {
                return "wifi";
            }
            if (!networkCapabilities.hasTransport(0)) return a.d(context);
            return "3g";
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        return "none";
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static JSONObject a(Context context, Network network) {
        if (context == null) {
            return new JSONObject();
        }
        JSONObject jSONObject = new JSONObject();
        if (Build.VERSION.SDK_INT < 23 || network == null) return jSONObject;
        ConnectivityManager connectivityManager = (ConnectivityManager)context.getSystemService("connectivity");
        if (connectivityManager == null) return jSONObject;
        NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(network);
        if (networkCapabilities == null) return jSONObject;
        try {
            jSONObject.put("networkCapabilities", (Object)networkCapabilities.toString());
            jSONObject.put("downloadSpeed", networkCapabilities.getLinkDownstreamBandwidthKbps());
            jSONObject.put("uploadSpeed", networkCapabilities.getLinkUpstreamBandwidthKbps());
            jSONObject.put("hasVPN", a.c(context));
            return jSONObject;
        }
        catch (JSONException jSONException) {
            jSONException.printStackTrace();
        }
        return jSONObject;
    }

    public static Network b(Context context) {
        if (context == null) {
            return null;
        }
        ConnectivityManager connectivityManager = (ConnectivityManager)context.getSystemService("connectivity");
        if (Build.VERSION.SDK_INT >= 23) {
            if (connectivityManager == null) {
                return null;
            }
            try {
                Network network = connectivityManager.getActiveNetwork();
                return network;
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
        }
        return null;
    }

    private static String b(Context context, Network network) {
        block13 : {
            if (Build.VERSION.SDK_INT >= 23 && network != null) {
                NetworkCapabilities networkCapabilities;
                block20 : {
                    block19 : {
                        block18 : {
                            block17 : {
                                block16 : {
                                    block15 : {
                                        block14 : {
                                            if (context == null) {
                                                return "";
                                            }
                                            ConnectivityManager connectivityManager = (ConnectivityManager)context.getSystemService("connectivity");
                                            if (connectivityManager == null) break block13;
                                            networkCapabilities = connectivityManager.getNetworkCapabilities(network);
                                            if (networkCapabilities != null) break block14;
                                            return "";
                                        }
                                        if (!networkCapabilities.hasTransport(1)) break block15;
                                        return "wifi";
                                    }
                                    if (!networkCapabilities.hasTransport(0)) break block16;
                                    return "cellular";
                                }
                                if (!networkCapabilities.hasTransport(4)) break block17;
                                return "vpn";
                            }
                            if (!networkCapabilities.hasTransport(3)) break block18;
                            return "ethernet";
                        }
                        if (!networkCapabilities.hasTransport(5)) break block19;
                        return "wifiAware";
                    }
                    if (!networkCapabilities.hasTransport(6)) break block20;
                    return "lowpan";
                }
                try {
                    if (networkCapabilities.hasTransport(2)) {
                        return "bluetooth";
                    }
                }
                catch (Exception exception) {
                    exception.printStackTrace();
                }
            }
        }
        return "";
    }

    public static boolean c(Context context) {
        return a.b(context, a.b(context)).equals((Object)"vpn");
    }

    private static String d(Context context) {
        String string = a.1.a((Context)context);
        if (TextUtils.isEmpty((CharSequence)string)) {
            string = "none";
        }
        return string;
    }

    public void a(IronSourceError ironSourceError) {
        this.a = false;
        this.b = ironSourceError;
    }

    public boolean a() {
        return this.a;
    }

    public IronSourceError b() {
        return this.b;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public String toString() {
        StringBuilder stringBuilder;
        if (this.a()) {
            stringBuilder = new StringBuilder("valid:");
            stringBuilder.append(this.a);
            do {
                return stringBuilder.toString();
                break;
            } while (true);
        }
        stringBuilder = new StringBuilder("valid:");
        stringBuilder.append(this.a);
        stringBuilder.append(", IronSourceError:");
        stringBuilder.append((Object)this.b);
        return stringBuilder.toString();
    }
}

