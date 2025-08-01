/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.os.SystemClock
 *  android.text.TextUtils
 *  com.ironsource.mediationsdk.IronSourceSegment
 *  com.ironsource.mediationsdk.h
 *  com.ironsource.mediationsdk.logger.IronLog
 *  com.ironsource.mediationsdk.logger.IronSourceLogger
 *  com.ironsource.mediationsdk.logger.IronSourceLogger$IronSourceTag
 *  com.ironsource.mediationsdk.model.f
 *  com.ironsource.mediationsdk.utils.c
 *  com.ironsource.mediationsdk.utils.e
 *  com.ironsource.mediationsdk.utils.k
 *  com.ironsource.mediationsdk.utils.n
 *  com.safedk.android.internal.partials.IronSourceNetworkBridge
 *  java.io.BufferedReader
 *  java.io.BufferedWriter
 *  java.io.InputStream
 *  java.io.InputStreamReader
 *  java.io.OutputStream
 *  java.io.OutputStreamWriter
 *  java.io.Reader
 *  java.io.Writer
 *  java.lang.CharSequence
 *  java.lang.Deprecated
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.lang.ref.WeakReference
 *  java.net.HttpURLConnection
 *  java.net.SocketTimeoutException
 *  java.net.URL
 *  java.net.URLConnection
 *  java.nio.charset.Charset
 *  java.nio.charset.StandardCharsets
 *  java.util.ArrayList
 *  java.util.Date
 *  java.util.Iterator
 *  java.util.List
 *  java.util.Map
 *  java.util.concurrent.ConcurrentHashMap
 *  java.util.concurrent.CopyOnWriteArrayList
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.ironsource.mediationsdk;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import com.ironsource.environment.thread.IronSourceThreadManager;
import com.ironsource.mediationsdk.ISBannerSize;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.IronSourceSegment;
import com.ironsource.mediationsdk.O;
import com.ironsource.mediationsdk.d;
import com.ironsource.mediationsdk.e;
import com.ironsource.mediationsdk.g;
import com.ironsource.mediationsdk.h;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceLogger;
import com.ironsource.mediationsdk.logger.IronSourceLoggerManager;
import com.ironsource.mediationsdk.utils.IronSourceAES;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.ironsource.mediationsdk.utils.c;
import com.ironsource.mediationsdk.utils.k;
import com.ironsource.mediationsdk.utils.n;
import com.ironsource.mediationsdk.z;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Reader;
import java.io.Writer;
import java.lang.ref.WeakReference;
import java.net.HttpURLConnection;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.net.URLConnection;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONException;
import org.json.JSONObject;

public final class f {
    public g a;
    private final String b = "1";
    private final String c = "102";
    private final String d = "102";
    private final String e = "GenericNotifications";
    private IronSource.AD_UNIT f;
    private String g;
    private c h;
    private d i;
    private ISBannerSize j;

    @Deprecated
    public f(IronSource.AD_UNIT aD_UNIT, c c2, d d2) {
        this.f = aD_UNIT;
        this.h = c2;
        this.i = d2;
        this.g = IronSourceUtils.getSessionId();
    }

    public f(g g2) {
        this.a = g2;
    }

    private JSONObject a(Context context, Map<String, Object> map, List<String> list, h h2, int n2, boolean bl, IronSourceSegment ironSourceSegment) {
        new JSONObject();
        if (z.a().f.c.f().c().d) {
            com.ironsource.mediationsdk.k k2 = new com.ironsource.mediationsdk.k(this.f);
            k2.a(map);
            k2.a(list);
            k2.a(h2);
            k2.a(n2);
            k2.a(this.j);
            k2.a(ironSourceSegment);
            k2.b(bl);
            return e.a().a(k2);
        }
        JSONObject jSONObject = ironSourceSegment != null ? ironSourceSegment.toJson() : null;
        JSONObject jSONObject2 = jSONObject;
        JSONObject jSONObject3 = e.a().a(context, map, list, h2, n2, this.g, this.h, this.j, jSONObject2, false, false);
        jSONObject3.put("adUnit", (Object)this.f.toString());
        String string = bl ? "false" : "true";
        jSONObject3.put("doNotEncryptResponse", (Object)string);
        return jSONObject3;
    }

    public static void a(com.ironsource.mediationsdk.adunit.a.a a2, int n2, com.ironsource.mediationsdk.adunit.a.a a3) {
        for (String string : a2.i()) {
            String string2 = e.a().a(string, n2, a2, "", "", "");
            e.a();
            e.a("reportLoadSuccess", a2.a(), string2);
        }
        if (a3 != null) {
            for (String string : a3.i()) {
                String string3 = e.a().a(string, n2, a2, "", "102", "");
                e.a();
                e.a("reportLoadSuccess", "GenericNotifications", string3);
            }
        }
    }

    public static void a(com.ironsource.mediationsdk.adunit.a.a a2, int n2, com.ironsource.mediationsdk.adunit.a.a a3, String string) {
        for (String string2 : a2.g()) {
            String string3 = e.a().a(string2, n2, a2, "", "", string);
            e.a();
            e.a("reportImpression", a2.a(), string3);
        }
        if (a3 != null) {
            for (String string4 : a3.g()) {
                String string5 = e.a().a(string4, n2, a2, "", "102", string);
                e.a();
                e.a("reportImpression", "GenericNotifications", string5);
            }
        }
    }

    public static void a(ArrayList<String> arrayList, ConcurrentHashMap<String, com.ironsource.mediationsdk.adunit.a.a> concurrentHashMap, int n2, com.ironsource.mediationsdk.adunit.a.a a2, com.ironsource.mediationsdk.adunit.a.a a3) {
        int n3 = a3.f();
        for (String string : arrayList) {
            if (string.equals((Object)a3.a())) continue;
            com.ironsource.mediationsdk.adunit.a.a a4 = (com.ironsource.mediationsdk.adunit.a.a)concurrentHashMap.get((Object)string);
            int n4 = a4.f();
            String string2 = a4.d();
            boolean bl = n4 < n3;
            String string3 = bl ? "1" : "102";
            String string4 = string3;
            IronLog ironLog = IronLog.INTERNAL;
            StringBuilder stringBuilder = new StringBuilder("instance=");
            stringBuilder.append(a4.a());
            stringBuilder.append(", instancePriceOrder= ");
            stringBuilder.append(n4);
            stringBuilder.append(", loseReasonCode=");
            stringBuilder.append(string4);
            stringBuilder.append(", winnerInstance=");
            stringBuilder.append(a3.a());
            stringBuilder.append(", winnerInstancePriceOrder=");
            stringBuilder.append(n3);
            ironLog.verbose(stringBuilder.toString());
            for (String string5 : a4.h()) {
                String string6 = e.a().a(string5, n2, a3, string2, string4, "");
                e.a();
                e.a("reportAuctionLose", a4.a(), string6);
            }
        }
        if (a2 != null) {
            for (String string : a2.h()) {
                String string7 = e.a().a(string, n2, a3, "", "102", "");
                e.a();
                e.a("reportAuctionLose", "GenericNotifications", string7);
            }
        }
    }

    public final void a(Context context, com.ironsource.mediationsdk.k k2, d d2) {
        try {
            a a2 = this.a.a(context, k2, d2);
            IronSourceThreadManager.INSTANCE.postMediationBackgroundTask(a2);
            return;
        }
        catch (Exception exception) {
            IronLog ironLog = IronLog.INTERNAL;
            StringBuilder stringBuilder = new StringBuilder("execute auction exception ");
            stringBuilder.append(exception.getMessage());
            ironLog.error(stringBuilder.toString());
            if (d2 != null) {
                d2.a(1000, exception.getMessage(), 0, "other", 0L);
            }
            return;
        }
    }

    @Deprecated
    public final void a(Context context, Map<String, Object> map, List<String> list, h h2, int n2, IronSourceSegment ironSourceSegment) {
        try {
            boolean bl = IronSourceUtils.isEncryptedResponse();
            JSONObject jSONObject = this.a(context, map, list, h2, n2, bl, ironSourceSegment);
            a a2 = new a(this.i, new URL(this.h.a(false)), jSONObject, bl, this.h.c, this.h.f, this.h.l, this.h.m, this.h.n);
            IronSourceThreadManager.INSTANCE.postMediationBackgroundTask(a2);
            return;
        }
        catch (Exception exception) {
            IronLog ironLog = IronLog.INTERNAL;
            StringBuilder stringBuilder = new StringBuilder("execute auction exception ");
            stringBuilder.append(exception.getMessage());
            ironLog.error(stringBuilder.toString());
            this.i.a(1000, exception.getMessage(), 0, "other", 0L);
            return;
        }
    }

    @Deprecated
    public final void a(Context context, Map<String, Object> map, List<String> list, h h2, int n2, IronSourceSegment ironSourceSegment, ISBannerSize iSBannerSize) {
        this.j = iSBannerSize;
        this.a(context, map, list, h2, n2, ironSourceSegment);
    }

    public final void a(CopyOnWriteArrayList<O> copyOnWriteArrayList, ConcurrentHashMap<String, com.ironsource.mediationsdk.adunit.a.a> concurrentHashMap, int n2, com.ironsource.mediationsdk.adunit.a.a a2, com.ironsource.mediationsdk.adunit.a.a a3) {
        ArrayList arrayList = new ArrayList();
        Iterator iterator = copyOnWriteArrayList.iterator();
        while (iterator.hasNext()) {
            arrayList.add((Object)((O)iterator.next()).n());
        }
        f.a((ArrayList<String>)arrayList, concurrentHashMap, n2, a2, a3);
    }

    public static class a
    implements Runnable {
        protected e.a a;
        protected int b;
        protected String c;
        protected int d;
        protected String e = "other";
        protected String f = "";
        protected int g = 0;
        private WeakReference<d> h;
        private long i;
        private int j;
        private final URL k;
        private final JSONObject l;
        private final boolean m;
        private final int n;
        private final long o;
        private final boolean p;
        private final boolean q;
        private final int r;

        public a(d d2, URL uRL, JSONObject jSONObject, boolean bl, int n2, long l2, boolean bl2, boolean bl3, int n3) {
            this.h = new WeakReference((Object)d2);
            this.k = uRL;
            this.l = jSONObject;
            this.m = bl;
            this.n = n2;
            this.o = l2;
            this.p = bl2;
            this.q = bl3;
            this.r = n3;
        }

        private static String a(HttpURLConnection httpURLConnection) {
            String string;
            InputStreamReader inputStreamReader = new InputStreamReader(IronSourceNetworkBridge.urlConnectionGetInputStream((URLConnection)httpURLConnection));
            BufferedReader bufferedReader = new BufferedReader((Reader)inputStreamReader);
            StringBuilder stringBuilder = new StringBuilder();
            while ((string = bufferedReader.readLine()) != null) {
                stringBuilder.append(string);
            }
            bufferedReader.close();
            inputStreamReader.close();
            return stringBuilder.toString();
        }

        /*
         * Loose catch block
         * Enabled aggressive block sorting
         * Enabled unnecessary exception pruning
         * Enabled aggressive exception aggregation
         * Lifted jumps to return sites
         */
        private boolean a() {
            e.a a2;
            JSONObject jSONObject;
            HttpURLConnection httpURLConnection;
            block30 : {
                String string2;
                boolean bl;
                String string;
                JSONObject jSONObject2;
                this.i = new Date().getTime();
                try {}
                catch (Exception exception) {
                    this.b = 1007;
                    this.c = exception.getMessage();
                    this.d = 0;
                    this.e = "other";
                    IronLog ironLog = IronLog.INTERNAL;
                    StringBuilder stringBuilder = new StringBuilder("Auction request exception ");
                    stringBuilder.append(exception.getMessage());
                    ironLog.error(stringBuilder.toString());
                    return false;
                }
                int n2 = this.g;
                int n3 = 1015;
                int n4 = 1;
                int n5 = n2 == n3 ? 1 : this.r;
                this.j = n5;
                this.d = 0;
                HttpURLConnection httpURLConnection2 = null;
                do {
                    block33 : {
                        block29 : {
                            void var12_11;
                            block32 : {
                                void var16_53;
                                block31 : {
                                    int n7;
                                    int n6;
                                    if ((n6 = this.d) >= (n7 = this.n)) {
                                        this.d = n7 - 1;
                                        this.e = "trials_fail";
                                        return false;
                                    }
                                    long l2 = new Date().getTime();
                                    StringBuilder stringBuilder = new StringBuilder("Auction Handler: auction trial ");
                                    stringBuilder.append(n4 + this.d);
                                    stringBuilder.append(" out of ");
                                    stringBuilder.append(this.n);
                                    stringBuilder.append(" max trials");
                                    String string3 = stringBuilder.toString();
                                    IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, string3, 0);
                                    IronSourceUtils.sendAutomationLog(string3);
                                    URL uRL = this.k;
                                    int n8 = (int)this.o;
                                    httpURLConnection = (HttpURLConnection)uRL.openConnection();
                                    httpURLConnection.setRequestMethod("POST");
                                    httpURLConnection.setRequestProperty("Content-Type", "application/json; charset=utf-8");
                                    httpURLConnection.setReadTimeout(n8);
                                    httpURLConnection.setDoInput((boolean)n4);
                                    httpURLConnection.setDoOutput((boolean)n4);
                                    try {
                                        String string4;
                                        JSONObject jSONObject3 = this.l;
                                        boolean bl2 = this.p;
                                        OutputStream outputStream = IronSourceNetworkBridge.urlConnectionGetOutputStream((URLConnection)httpURLConnection);
                                        OutputStreamWriter outputStreamWriter = new OutputStreamWriter(outputStream, StandardCharsets.UTF_8);
                                        BufferedWriter bufferedWriter = new BufferedWriter((Writer)outputStreamWriter);
                                        String string5 = "";
                                        int n9 = this.j;
                                        if (n9 == 2) {
                                            try {
                                                string5 = com.ironsource.mediationsdk.utils.e.a().d();
                                            }
                                            catch (JSONException jSONException) {
                                                this.f = jSONException.getLocalizedMessage();
                                                this.g = n3;
                                                this.j = n4;
                                                IronLog ironLog = IronLog.INTERNAL;
                                                StringBuilder stringBuilder2 = new StringBuilder("get encrypted session key exception ");
                                                stringBuilder2.append(jSONException.getMessage());
                                                ironLog.error(stringBuilder2.toString());
                                            }
                                        }
                                        String string6 = jSONObject3.toString();
                                        String string7 = this.b();
                                        if (bl2) {
                                            IronLog.INTERNAL.verbose("compressing and encrypting auction request");
                                            string4 = IronSourceAES.compressAndEncrypt(string7, string6);
                                        } else {
                                            string4 = IronSourceAES.encode(string7, string6);
                                        }
                                        String string8 = this.j == 2 ? String.format((String)"{\"sk\" : \"%1$s\", \"ct\" : \"%2$s\"}", (Object[])new Object[]{string5, string4}) : String.format((String)"{\"request\" : \"%1$s\"}", (Object[])new Object[]{string4});
                                        bufferedWriter.write(string8);
                                        bufferedWriter.flush();
                                        bufferedWriter.close();
                                        outputStreamWriter.close();
                                        outputStream.close();
                                        int n10 = IronSourceNetworkBridge.httpUrlConnectionGetResponseCode((HttpURLConnection)httpURLConnection);
                                        if (n10 != 200 && n10 != 204) {
                                            long l3;
                                            this.b = 1001;
                                            StringBuilder stringBuilder3 = new StringBuilder("Auction response code not valid, error code response from server - ");
                                            stringBuilder3.append(n10);
                                            this.c = stringBuilder3.toString();
                                            IronLog.INTERNAL.error(this.c);
                                            IronSourceNetworkBridge.httpUrlConnectionDisconnect((HttpURLConnection)httpURLConnection);
                                            if (this.d < this.n - 1 && (l3 = this.o - (new Date().getTime() - l2)) > 0L) {
                                                SystemClock.sleep((long)l3);
                                            }
                                            break block29;
                                        }
                                        String string9 = a.a(httpURLConnection);
                                        try {
                                            boolean bl3 = this.m;
                                            bl = this.q;
                                            if (TextUtils.isEmpty((CharSequence)string9)) throw new JSONException("empty response");
                                            jSONObject = new JSONObject(string9);
                                            if (bl3) {
                                                string = this.b();
                                                string2 = this.j == 2 ? "ct" : "response";
                                            }
                                            break block30;
                                        }
                                        catch (JSONException jSONException) {
                                            String string10;
                                            if (jSONException.getMessage() != null && jSONException.getMessage().equalsIgnoreCase("decryption error")) {
                                                this.b = 1003;
                                                string10 = "Auction decryption error";
                                            } else if (jSONException.getMessage() != null && jSONException.getMessage().equalsIgnoreCase("decompression error")) {
                                                this.b = 1008;
                                                string10 = "Auction decompression error";
                                            } else {
                                                this.b = 1002;
                                                string10 = "Auction parsing error";
                                            }
                                            this.c = string10;
                                            this.e = "parsing";
                                            IronLog ironLog = IronLog.INTERNAL;
                                            StringBuilder stringBuilder4 = new StringBuilder("Auction handle response exception ");
                                            stringBuilder4.append(jSONException.getMessage());
                                            ironLog.error(stringBuilder4.toString());
                                            IronSourceNetworkBridge.httpUrlConnectionDisconnect((HttpURLConnection)httpURLConnection);
                                            return false;
                                        }
                                    }
                                    catch (Throwable throwable) {
                                        httpURLConnection2 = httpURLConnection;
                                        break block31;
                                    }
                                    catch (SocketTimeoutException socketTimeoutException) {
                                        httpURLConnection2 = httpURLConnection;
                                        break block32;
                                    }
                                    catch (Throwable throwable) {
                                        // empty catch block
                                    }
                                }
                                IronLog ironLog = IronLog.INTERNAL;
                                StringBuilder stringBuilder = new StringBuilder("getting exception ");
                                stringBuilder.append((Object)var16_53);
                                ironLog.error(stringBuilder.toString());
                                if (httpURLConnection2 != null) {
                                    IronSourceNetworkBridge.httpUrlConnectionDisconnect(httpURLConnection2);
                                }
                                this.b = 1000;
                                this.c = var16_53.getMessage();
                                this.e = "other";
                                return false;
                                catch (SocketTimeoutException socketTimeoutException) {
                                    // empty catch block
                                }
                            }
                            if (httpURLConnection2 != null) {
                                IronSourceNetworkBridge.httpUrlConnectionDisconnect(httpURLConnection2);
                            }
                            this.b = 1006;
                            this.c = "Connection timed out";
                            IronLog ironLog = IronLog.INTERNAL;
                            StringBuilder stringBuilder = new StringBuilder("Auction socket timeout exception ");
                            stringBuilder.append(var12_11.getMessage());
                            ironLog.error(stringBuilder.toString());
                            break block33;
                        }
                        httpURLConnection2 = httpURLConnection;
                    }
                    this.d = 1 + this.d;
                    n3 = 1015;
                    n4 = 1;
                } while (true);
                String string11 = jSONObject.getString(string2);
                if (bl) {
                    IronLog.INTERNAL.verbose("decrypting and decompressing auction response");
                    String string12 = IronSourceAES.decryptAndDecompress(string, string11);
                    if (string12 == null) throw new JSONException("decompression error");
                    jSONObject2 = new JSONObject(string12);
                } else {
                    String string13 = IronSourceAES.decode(string, string11);
                    if (TextUtils.isEmpty((CharSequence)string13)) throw new JSONException("decryption error");
                    jSONObject2 = new JSONObject(string13);
                }
                jSONObject = jSONObject2;
            }
            e.a();
            this.a = a2 = e.a(jSONObject);
            this.b = a2.f;
            this.c = this.a.g;
            IronSourceNetworkBridge.httpUrlConnectionDisconnect((HttpURLConnection)httpURLConnection);
            return true;
        }

        private String b() {
            if (this.j == 2) {
                return com.ironsource.mediationsdk.utils.e.a().c();
            }
            return com.ironsource.mediationsdk.utils.e.a().b();
        }

        protected void a(boolean bl, d d2, long l2) {
            if (bl) {
                d2.a(this.a.b, this.a.a, this.a.c, this.a.d, this.a.e, 1 + this.d, l2, this.g, this.f);
                return;
            }
            d2.a(this.b, this.c, 1 + this.d, this.e, l2);
        }

        public void run() {
            boolean bl = this.a();
            d d2 = (d)this.h.get();
            if (d2 == null) {
                return;
            }
            this.a(bl, d2, new Date().getTime() - this.i);
        }
    }

}

