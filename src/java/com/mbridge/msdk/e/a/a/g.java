/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  com.mbridge.msdk.e.a.a.a
 *  com.mbridge.msdk.e.a.a.f
 *  com.mbridge.msdk.e.a.a.k
 *  com.mbridge.msdk.e.a.g
 *  com.mbridge.msdk.e.a.m
 *  com.safedk.android.internal.partials.MintegralNetworkBridge
 *  java.io.DataOutputStream
 *  java.io.FilterInputStream
 *  java.io.IOException
 *  java.io.InputStream
 *  java.io.OutputStream
 *  java.lang.CharSequence
 *  java.lang.IllegalStateException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.net.HttpURLConnection
 *  java.net.URL
 *  java.net.URLConnection
 *  java.util.ArrayList
 *  java.util.HashMap
 *  java.util.List
 *  java.util.Map
 *  java.util.Map$Entry
 *  java.util.Set
 *  javax.net.ssl.HttpsURLConnection
 *  javax.net.ssl.SSLSocketFactory
 */
package com.mbridge.msdk.e.a.a;

import android.text.TextUtils;
import com.mbridge.msdk.e.a.a.f;
import com.mbridge.msdk.e.a.a.k;
import com.mbridge.msdk.e.a.m;
import com.safedk.android.internal.partials.MintegralNetworkBridge;
import java.io.DataOutputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSocketFactory;

public final class g
extends com.mbridge.msdk.e.a.a.a {
    private final b a;
    private final SSLSocketFactory b;

    public g() {
        this(null);
    }

    private g(b b2) {
        this(b2, null);
    }

    private g(b b2, SSLSocketFactory sSLSocketFactory) {
        this.a = b2;
        this.b = sSLSocketFactory;
    }

    private static List<com.mbridge.msdk.e.a.g> a(Map<String, List<String>> map) {
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry entry : map.entrySet()) {
            if (entry.getKey() == null) continue;
            for (String string2 : (List)entry.getValue()) {
                arrayList.add((Object)new com.mbridge.msdk.e.a.g((String)entry.getKey(), string2));
            }
        }
        return arrayList;
    }

    private void a(HttpURLConnection httpURLConnection, m<?> m2) throws IOException {
        byte[] arrby = m2.n();
        if (arrby != null) {
            this.a(httpURLConnection, m2, arrby);
        }
    }

    private void a(HttpURLConnection httpURLConnection, m<?> m2, byte[] arrby) throws IOException {
        httpURLConnection.setDoOutput(true);
        if (!httpURLConnection.getRequestProperties().containsKey((Object)"Content-Type")) {
            httpURLConnection.setRequestProperty("Content-Type", m2.m());
        }
        arrby.length;
        DataOutputStream dataOutputStream = new DataOutputStream(MintegralNetworkBridge.urlConnectionGetOutputStream((URLConnection)httpURLConnection));
        dataOutputStream.write(arrby);
        dataOutputStream.close();
    }

    private static InputStream b(HttpURLConnection httpURLConnection) {
        try {
            InputStream inputStream = MintegralNetworkBridge.urlConnectionGetInputStream((URLConnection)httpURLConnection);
            return inputStream;
        }
        catch (IOException iOException) {
            return httpURLConnection.getErrorStream();
        }
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    public final f a(m<?> var1_1, Map<String, String> var2_2) throws IOException {
        block30 : {
            if (var1_1.f() == 0) {
                var3_3 = var1_1.h();
                if (TextUtils.isEmpty((CharSequence)var3_3)) {
                    var3_3 = "";
                } else {
                    var22_4 = var1_1.n();
                    if (var22_4 != null && var22_4.length != 0) {
                        if (var3_3.endsWith("?")) {
                            var23_5 = new StringBuilder();
                            var23_5.append(var3_3);
                            var23_5.append(new String(var22_4));
                            var3_3 = var23_5.toString();
                        } else {
                            var26_6 = new StringBuilder();
                            var26_6.append(var3_3);
                            var26_6.append("?");
                            var26_6.append(new String(var22_4));
                            var3_3 = var26_6.toString();
                        }
                    }
                }
            } else {
                var3_3 = var1_1.h();
            }
            var4_7 = new HashMap();
            var4_7.putAll(var2_2);
            var4_7.putAll(var1_1.c());
            var5_8 = this.a;
            if (var5_8 != null) {
                var18_9 = var5_8.a(var3_3);
                if (var18_9 == null) {
                    var19_10 = new StringBuilder();
                    var19_10.append("URL blocked by rewriter: ");
                    var19_10.append(var3_3);
                    throw new IOException(var19_10.toString());
                }
                var3_3 = var18_9;
            }
            var6_11 = new URL(var3_3);
            var7_12 = (HttpURLConnection)var6_11.openConnection();
            var7_12.setInstanceFollowRedirects(HttpURLConnection.getFollowRedirects());
            var8_13 = var1_1.r();
            var7_12.setConnectTimeout(var8_13);
            var7_12.setReadTimeout(var8_13);
            var9_14 = false;
            var7_12.setUseCaches(false);
            var7_12.setDoInput(true);
            if ("https".equals((Object)var6_11.getProtocol()) && (var17_15 = this.b) != null) {
                ((HttpsURLConnection)var7_12).setSSLSocketFactory(var17_15);
            }
            try {
                for (String var16_17 : var4_7.keySet()) {
                    var7_12.setRequestProperty(var16_17, (String)var4_7.get((Object)var16_17));
                }
                switch (var1_1.f()) {
                    default: {
                        throw new IllegalStateException("Unknown method type.");
                    }
                    case 7: {
                        var7_12.setRequestMethod("PATCH");
                        this.a(var7_12, var1_1);
                        ** break;
                    }
                    case 6: {
                        var7_12.setRequestMethod("TRACE");
                        ** break;
                    }
                    case 5: {
                        var7_12.setRequestMethod("OPTIONS");
                        ** break;
                    }
                    case 4: {
                        var7_12.setRequestMethod("HEAD");
                        ** break;
                    }
                    case 3: {
                        var7_12.setRequestMethod("DELETE");
                        ** break;
                    }
                    case 2: {
                        var7_12.setRequestMethod("PUT");
                        this.a(var7_12, var1_1);
                        ** break;
                    }
                    case 1: {
                        var7_12.setRequestMethod("POST");
                        this.a(var7_12, var1_1);
                        ** break;
                    }
                    case 0: 
                }
                var7_12.setRequestMethod("GET");
lbl77: // 8 sources:
                var12_18 = MintegralNetworkBridge.httpUrlConnectionGetResponseCode((HttpURLConnection)var7_12);
                if (var12_18 == -1) throw new IOException("Could not retrieve response code from HttpUrlConnection.");
                if (var1_1.f() != 4 && (100 > var12_18 || var12_18 >= 200)) {
                }
                ** GOTO lbl-1000
            }
            catch (Throwable var10_23) {
                // empty catch block
                break block30;
            }
            if (var12_18 != 204 && var12_18 != 304) {
                var13_19 = true;
            } else lbl-1000: // 2 sources:
            {
                var13_19 = false;
            }
            if (!var13_19) {
                var14_20 = new f(var12_18, g.a((Map<String, List<String>>)var7_12.getHeaderFields()));
                MintegralNetworkBridge.httpUrlConnectionDisconnect((HttpURLConnection)var7_12);
                return var14_20;
            }
            try {
                return new f(var12_18, g.a((Map<String, List<String>>)var7_12.getHeaderFields()), var7_12.getContentLength(), (InputStream)new a(var7_12));
            }
            catch (Throwable var10_22) {
                var9_14 = true;
            }
        }
        if (var9_14 != false) throw var10_24;
        MintegralNetworkBridge.httpUrlConnectionDisconnect((HttpURLConnection)var7_12);
        throw var10_24;
    }

    static final class a
    extends FilterInputStream {
        private final HttpURLConnection a;

        a(HttpURLConnection httpURLConnection) {
            super(g.b(httpURLConnection));
            this.a = httpURLConnection;
        }

        public final void close() throws IOException {
            super.close();
            MintegralNetworkBridge.httpUrlConnectionDisconnect((HttpURLConnection)this.a);
        }
    }

    public static interface b
    extends k {
    }

}

