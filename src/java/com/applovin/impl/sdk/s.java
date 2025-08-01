/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Build
 *  android.os.Build$VERSION
 *  com.applovin.impl.mediation.a.a
 *  com.applovin.impl.sdk.ad.e
 *  com.applovin.impl.sdk.c.b
 *  com.applovin.impl.sdk.o
 *  com.applovin.impl.sdk.utils.w
 *  com.applovin.sdk.AppLovinSdk
 *  com.safedk.android.internal.partials.AppLovinNetworkBridge
 *  java.io.UnsupportedEncodingException
 *  java.lang.Enum
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.lang.Thread
 *  java.lang.Throwable
 *  java.net.HttpURLConnection
 *  java.net.MalformedURLException
 *  java.net.URL
 *  java.net.URLConnection
 *  java.net.URLEncoder
 *  java.util.Collections
 *  java.util.HashMap
 *  java.util.Iterator
 *  java.util.Map
 *  java.util.Map$Entry
 *  java.util.Set
 *  java.util.concurrent.TimeUnit
 */
package com.applovin.impl.sdk;

import android.os.Build;
import com.applovin.impl.sdk.ad.e;
import com.applovin.impl.sdk.c.b;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.p;
import com.applovin.impl.sdk.q;
import com.applovin.impl.sdk.r;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.sdk.utils.w;
import com.applovin.impl.sdk.v;
import com.applovin.impl.sdk.y;
import com.applovin.sdk.AppLovinSdk;
import com.safedk.android.internal.partials.AppLovinNetworkBridge;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLEncoder;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;

public class s {
    private static final int c = (int)TimeUnit.SECONDS.toMillis(30L);
    protected final o a;
    protected final y b;
    private final Map<a, Long> d = Collections.synchronizedMap((Map)new HashMap());

    public s(o o2) {
        this.a = o2;
        this.b = o2.F();
    }

    private Map<String, String> a(String string, Map<String, String> map) {
        HashMap hashMap = new HashMap();
        hashMap.put((Object)"type", (Object)string);
        if (this.a.M() != null) {
            hashMap.put((Object)"platform", (Object)this.a.L().v());
        } else {
            hashMap.put((Object)"platform", (Object)this.a.K().f());
        }
        hashMap.put((Object)"applovin_random_token", (Object)this.a.s());
        hashMap.put((Object)"compass_random_token", (Object)this.a.r());
        hashMap.put((Object)"model", (Object)Build.MODEL);
        hashMap.put((Object)"brand", (Object)Build.MANUFACTURER);
        hashMap.put((Object)"brand_name", (Object)Build.BRAND);
        hashMap.put((Object)"hardware", (Object)Build.HARDWARE);
        hashMap.put((Object)"revision", (Object)Build.DEVICE);
        hashMap.put((Object)"os", (Object)Build.VERSION.RELEASE);
        hashMap.put((Object)"api_level", (Object)String.valueOf((int)Build.VERSION.SDK_INT));
        hashMap.put((Object)"sdk_version", (Object)String.valueOf((Object)AppLovinSdk.VERSION));
        hashMap.put((Object)"aei", (Object)String.valueOf((Object)this.a.a(b.aw)));
        hashMap.put((Object)"mei", (Object)String.valueOf((Object)this.a.a(b.ax)));
        this.a((Map<String, String>)hashMap);
        this.b((Map<String, String>)hashMap);
        if (map != null) {
            hashMap.putAll(map);
        }
        return hashMap;
    }

    /*
     * Exception decompiling
     */
    private void a(Map<String, String> var1) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl19 : ACONST_NULL : trying to set 1 previously set to 0
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:203)
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:1489)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:308)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:182)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:127)
        // org.benf.cfr.reader.entities.attributes.f.c(AttributeCode.java:96)
        // org.benf.cfr.reader.entities.g.p(Method.java:396)
        // org.benf.cfr.reader.entities.d.e(ClassFile.java:890)
        // org.benf.cfr.reader.entities.d.b(ClassFile.java:792)
        // org.benf.cfr.reader.b.a(Driver.java:128)
        // org.benf.cfr.reader.a.a(CfrDriverImpl.java:63)
        // com.njlabs.showjava.decompilers.JavaExtractionWorker.decompileWithCFR(JavaExtractionWorker.kt:61)
        // com.njlabs.showjava.decompilers.JavaExtractionWorker.doWork(JavaExtractionWorker.kt:130)
        // com.njlabs.showjava.decompilers.BaseDecompiler.withAttempt(BaseDecompiler.kt:108)
        // com.njlabs.showjava.workers.DecompilerWorker$b.run(DecompilerWorker.kt:118)
        // java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1167)
        // java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:641)
        // java.lang.Thread.run(Thread.java:929)
        throw new IllegalStateException("Decompilation failed");
    }

    private boolean a(a a2, long l2) {
        long l3 = this.d.containsKey((Object)a2) ? (Long)this.d.get((Object)a2) : -1L;
        return System.currentTimeMillis() - l3 < l2;
    }

    private void b(a a2, Map<String, String> map) {
        if (y.a()) {
            y y2 = this.b;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Reporting ");
            stringBuilder.append(a2.a());
            stringBuilder.append(" error...");
            y2.b("ErrorReporter", stringBuilder.toString());
        }
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection)this.c(a2, map).openConnection();
            int n2 = c;
            httpURLConnection.setConnectTimeout(n2);
            httpURLConnection.setReadTimeout(n2);
            httpURLConnection.setDefaultUseCaches(false);
            httpURLConnection.setAllowUserInteraction(false);
            httpURLConnection.setUseCaches(false);
            httpURLConnection.setInstanceFollowRedirects(true);
            httpURLConnection.setDoOutput(false);
            httpURLConnection.setRequestMethod("POST");
            int n3 = AppLovinNetworkBridge.httpUrlConnectionGetResponseCode((HttpURLConnection)httpURLConnection);
            if (y.a()) {
                y y3 = this.b;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(a2.a());
                stringBuilder.append(" reported with code ");
                stringBuilder.append(n3);
                y3.b("ErrorReporter", stringBuilder.toString());
            }
            this.d.put((Object)a2, (Object)System.currentTimeMillis());
            return;
        }
        catch (Throwable throwable) {
            if (y.a()) {
                y y4 = this.b;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Failed to report ");
                stringBuilder.append(a2.a());
                y4.a("ErrorReporter", stringBuilder.toString(), throwable);
            }
            return;
        }
    }

    private void b(Map<String, String> map) {
        Object object = this.a.V().c();
        if (object instanceof e) {
            e e2 = (e)object;
            map.put((Object)"fs_ad_network", (Object)"AppLovin");
            map.put((Object)"fs_ad_creative_id", (Object)Long.toString((long)e2.getAdIdNumber()));
            return;
        }
        if (object instanceof com.applovin.impl.mediation.a.a) {
            com.applovin.impl.mediation.a.a a2 = (com.applovin.impl.mediation.a.a)object;
            map.put((Object)"fs_ad_network", (Object)a2.getNetworkName());
            map.put((Object)"fs_ad_creative_id", (Object)a2.getCreativeId());
            return;
        }
        map.put((Object)"fs_ad_network", (Object)"None");
        map.put((Object)"fs_ad_creative_id", (Object)"None");
    }

    private URL c(a a2, Map<String, String> map) throws MalformedURLException, UnsupportedEncodingException {
        StringBuilder stringBuilder = new StringBuilder("https://ms.applovin.com/1.0/sdk/error");
        stringBuilder.append("?");
        Iterator iterator = this.a(a2.a(), map).entrySet().iterator();
        while (iterator.hasNext()) {
            Map.Entry entry = (Map.Entry)iterator.next();
            String string = URLEncoder.encode((String)((String)entry.getKey()), (String)"UTF-8");
            String string2 = URLEncoder.encode((String)((String)entry.getValue()), (String)"UTF-8");
            stringBuilder.append(string);
            stringBuilder.append("=");
            stringBuilder.append(string2);
            if (!iterator.hasNext()) continue;
            stringBuilder.append("&");
        }
        return new URL(stringBuilder.toString());
    }

    public void a(a a2) {
        this.a(a2, null);
    }

    public void a(a a2, Map<String, String> map) {
        this.a(a2, map, 0L);
    }

    public void a(final a a2, final Map<String, String> map, long l2) {
        if (this.a(a2, l2)) {
            return;
        }
        if (w.b()) {
            new Thread(new Runnable(){

                public void run() {
                    s.this.b(a2, (Map<String, String>)map);
                }
            }).start();
            return;
        }
        this.b(a2, map);
    }

    public void a(String string, String string2, Throwable throwable) {
        HashMap hashMap = new HashMap(3);
        hashMap.put((Object)"source", (Object)string);
        hashMap.put((Object)"details", (Object)StringUtils.emptyIfNull(string2));
        hashMap.put((Object)"top_main_method", (Object)throwable.toString());
        this.a(a.f, (Map<String, String>)hashMap);
    }

    public void a(String string, Throwable throwable) {
        this.a(string, null, throwable);
    }

    public static final class a
    extends Enum<a> {
        public static final /* enum */ a a;
        public static final /* enum */ a b;
        public static final /* enum */ a c;
        public static final /* enum */ a d;
        public static final /* enum */ a e;
        public static final /* enum */ a f;
        public static final /* enum */ a g;
        public static final /* enum */ a h;
        private static final /* synthetic */ a[] j;
        private final String i;

        static {
            a a2;
            a a3;
            a a4;
            a a5;
            a a6;
            a a7;
            a a8;
            a a9;
            a = a3 = new a("anr");
            b = a5 = new a("black_view");
            c = a8 = new a("crash");
            d = a6 = new a("java_8_exception");
            e = a2 = new a("task_exception");
            f = a9 = new a("caught_exception");
            g = a4 = new a("web_view_error");
            h = a7 = new a("integration_error");
            j = new a[]{a3, a5, a8, a6, a2, a9, a4, a7};
        }

        private a(String string2) {
            this.i = string2;
        }

        public static a valueOf(String string) {
            return (a)Enum.valueOf(a.class, (String)string);
        }

        public static a[] values() {
            return (a[])j.clone();
        }

        public String a() {
            return this.i;
        }
    }

}

