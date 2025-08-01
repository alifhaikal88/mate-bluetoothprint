/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.os.SystemClock
 *  com.applovin.impl.mediation.MaxErrorImpl
 *  com.applovin.impl.mediation.MediationServiceImpl
 *  com.applovin.impl.mediation.MediationServiceImpl$a
 *  com.applovin.impl.mediation.a.a
 *  com.applovin.impl.mediation.ads.a
 *  com.applovin.impl.mediation.ads.a$a
 *  com.applovin.impl.mediation.c.b
 *  com.applovin.impl.mediation.c.b$a
 *  com.applovin.impl.mediation.c.c
 *  com.applovin.impl.mediation.d.c
 *  com.applovin.impl.mediation.debugger.ui.testmode.c
 *  com.applovin.impl.mediation.g
 *  com.applovin.impl.sdk.c.a
 *  com.applovin.impl.sdk.c.b
 *  com.applovin.impl.sdk.e.d
 *  com.applovin.impl.sdk.e.r
 *  com.applovin.impl.sdk.e.r$b
 *  com.applovin.impl.sdk.o
 *  com.applovin.impl.sdk.utils.CollectionUtils
 *  com.applovin.impl.sdk.utils.w
 *  com.applovin.mediation.MaxAd
 *  com.applovin.mediation.MaxAdFormat
 *  com.applovin.mediation.MaxAdListener
 *  com.applovin.mediation.MaxError
 *  com.applovin.sdk.AppLovinSdkUtils
 *  java.lang.Enum
 *  java.lang.IllegalStateException
 *  java.lang.Integer
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.ref.WeakReference
 *  java.util.Collections
 *  java.util.HashMap
 *  java.util.List
 *  java.util.Map
 *  java.util.concurrent.TimeUnit
 *  java.util.concurrent.atomic.AtomicBoolean
 *  org.json.JSONArray
 */
package com.applovin.impl.mediation;

import android.content.Context;
import android.os.SystemClock;
import com.applovin.impl.mediation.MaxErrorImpl;
import com.applovin.impl.mediation.MediationServiceImpl;
import com.applovin.impl.mediation.ads.a;
import com.applovin.impl.mediation.c.b;
import com.applovin.impl.mediation.g;
import com.applovin.impl.sdk.e.r;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.sdk.utils.w;
import com.applovin.impl.sdk.y;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxAdListener;
import com.applovin.mediation.MaxError;
import com.applovin.sdk.AppLovinSdkUtils;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;

public class d {
    private final o a;
    private final Map<String, c> b = new HashMap(4);
    private final Object c = new Object();
    private final Map<String, com.applovin.impl.mediation.a.a> d = new HashMap(4);
    private final Object e = new Object();
    private final Map<String, Integer> f = new HashMap();
    private final Object g = new Object();

    public d(o o2) {
        this.a = o2;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void a(com.applovin.impl.mediation.a.a a2) {
        Object object;
        Object object2 = object = this.e;
        synchronized (object2) {
            if (this.d.containsKey((Object)a2.getAdUnitId())) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Ad in cache already: ");
                stringBuilder.append(a2.getAdUnitId());
                y.j("AppLovinSdk", stringBuilder.toString());
            }
            this.d.put((Object)a2.getAdUnitId(), (Object)a2);
            return;
        }
    }

    private void a(final String string, final MaxAdFormat maxAdFormat, final Map<String, Object> map, final Map<String, Object> map2, final Map<String, Object> map3, final Context context, final a.a a2) {
        o o2 = this.a;
        b.a a3 = new b.a(){

            public void a(JSONArray jSONArray) {
                map3.put((Object)"calfc", (Object)d.this.c(string));
                com.applovin.impl.mediation.c.c c2 = new com.applovin.impl.mediation.c.c(string, maxAdFormat, map, map2, map3, jSONArray, context, d.this.a, a2);
                d.this.a.G().a((com.applovin.impl.sdk.e.d)c2);
            }
        };
        com.applovin.impl.mediation.c.b b2 = new com.applovin.impl.mediation.c.b(string, maxAdFormat, map, context, o2, a3);
        r.b b3 = com.applovin.impl.mediation.d.c.a((MaxAdFormat)maxAdFormat);
        this.a.G().a((com.applovin.impl.sdk.e.d)b2, b3);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private c b(String string, String string2) {
        Object object;
        Object object2 = object = this.c;
        synchronized (object2) {
            String string3 = this.c(string, string2);
            c c2 = (c)this.b.get((Object)string3);
            if (c2 == null) {
                c2 = new c(string2);
                this.b.put((Object)string3, (Object)c2);
            }
            return c2;
        }
    }

    private String c(String string, String string2) {
        String string3;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string);
        if (string2 != null) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("-");
            stringBuilder2.append(string2);
            string3 = stringBuilder2.toString();
        } else {
            string3 = "";
        }
        stringBuilder.append(string3);
        return stringBuilder.toString();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private com.applovin.impl.mediation.a.a d(String string) {
        Object object;
        Object object2 = object = this.e;
        synchronized (object2) {
            com.applovin.impl.mediation.a.a a2 = (com.applovin.impl.mediation.a.a)this.d.get((Object)string);
            this.d.remove((Object)string);
            return a2;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void e(String string) {
        Object object;
        Object object2 = object = this.g;
        synchronized (object2) {
            this.a.F();
            if (y.a()) {
                y y2 = this.a.F();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Clearing ad load failures count for ad unit ID: ");
                stringBuilder.append(string);
                y2.b("MediationAdLoadManager", stringBuilder.toString());
            }
            this.f.remove((Object)string);
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(String string, String string2) {
        Object object;
        Object object2 = object = this.c;
        synchronized (object2) {
            String string3 = this.c(string, string2);
            this.b.remove((Object)string3);
            return;
        }
    }

    public void a(String string, String string2, MaxAdFormat maxAdFormat, a a2, Map<String, Object> map, Map<String, Object> map2, Context context, a.a a3) {
        c c2;
        com.applovin.impl.mediation.a.a a4 = !this.a.as().b() && !w.g((Context)o.au()) ? this.d(string) : null;
        if (a4 != null) {
            a4.a(string2);
            a4.m().e().a(a3);
            a3.onAdLoaded((MaxAd)a4);
            if (a4.i().endsWith("load")) {
                a3.onAdRevenuePaid((MaxAd)a4);
            }
        }
        if ((c2 = this.b(string, string2)).b.compareAndSet(false, true)) {
            if (a4 == null) {
                c2.d = a3;
            }
            Map map3 = Collections.synchronizedMap((Map)new HashMap());
            map3.put((Object)"art", (Object)a2.a());
            if (StringUtils.isValidString(string2)) {
                map3.put((Object)"alt", (Object)string2);
            }
            long l2 = SystemClock.elapsedRealtime();
            b b2 = new b(map, map2, map3, c2, maxAdFormat, l2, this, this.a, context);
            this.a(string, maxAdFormat, map, map2, (Map<String, Object>)map3, context, b2);
            return;
        }
        if (c2.d != null && c2.d != a3) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Attempting to load ad for same ad unit id (");
            stringBuilder.append(string);
            stringBuilder.append(") while another ad load is already in progress!");
            y.h("MediationAdLoadManager", stringBuilder.toString());
        }
        c2.d = a3;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean a(String string) {
        Object object;
        Object object2 = object = this.e;
        synchronized (object2) {
            if (this.d.get((Object)string) == null) return false;
            return true;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void b(String string) {
        Object object;
        Object object2 = object = this.g;
        synchronized (object2) {
            Integer n2;
            this.a.F();
            if (y.a()) {
                y y2 = this.a.F();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Incrementing ad load failures count for ad unit ID: ");
                stringBuilder.append(string);
                y2.b("MediationAdLoadManager", stringBuilder.toString());
            }
            if ((n2 = (Integer)this.f.get((Object)string)) == null) {
                n2 = 0;
            }
            this.f.put((Object)string, (Object)(1 + n2));
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public int c(String string) {
        Object object;
        Object object2 = object = this.g;
        synchronized (object2) {
            Integer n2 = (Integer)this.f.get((Object)string);
            if (n2 == null) return 0;
            return n2;
        }
    }

    public static final class a
    extends Enum<a> {
        public static final /* enum */ a a;
        public static final /* enum */ a b;
        public static final /* enum */ a c;
        public static final /* enum */ a d;
        public static final /* enum */ a e;
        public static final /* enum */ a f;
        private static final /* synthetic */ a[] h;
        private final String g;

        static {
            a a2;
            a a3;
            a a4;
            a a5;
            a a6;
            a a7;
            a = a5 = new a("publisher_initiated");
            b = a3 = new a("sequential_or_precache");
            c = a7 = new a("refresh");
            d = a6 = new a("exponential_retry");
            e = a2 = new a("expired");
            f = a4 = new a("native_ad_placer");
            h = new a[]{a5, a3, a7, a6, a2, a4};
        }

        private a(String string2) {
            this.g = string2;
        }

        public static a valueOf(String string) {
            return (a)Enum.valueOf(a.class, (String)string);
        }

        public static a[] values() {
            return (a[])h.clone();
        }

        public String a() {
            return this.g;
        }
    }

    private static class b
    implements a.a {
        private final o a;
        private final WeakReference<Context> b;
        private final d c;
        private final c d;
        private final MaxAdFormat e;
        private final Map<String, Object> f;
        private final Map<String, Object> g;
        private final Map<String, Object> h;
        private final int i;
        private long j;

        private b(Map<String, Object> map, Map<String, Object> map2, Map<String, Object> map3, c c2, MaxAdFormat maxAdFormat, long l2, d d2, o o2, Context context) {
            this.a = o2;
            this.b = new WeakReference((Object)context);
            this.c = d2;
            this.d = c2;
            this.e = maxAdFormat;
            this.g = map2;
            this.f = map;
            this.h = map3;
            this.j = l2;
            if (CollectionUtils.getBoolean(map2, (String)"disable_auto_retries")) {
                this.i = -1;
                return;
            }
            if (maxAdFormat.isAdViewAd() && CollectionUtils.getBoolean(map2, (String)"auto_refresh_stopped")) {
                this.i = Math.min((int)2, (int)((Integer)o2.a(com.applovin.impl.sdk.c.a.N)));
                return;
            }
            this.i = (Integer)o2.a(com.applovin.impl.sdk.c.a.N);
        }

        public void onAdClicked(MaxAd maxAd) {
        }

        public void onAdDisplayFailed(MaxAd maxAd, MaxError maxError) {
        }

        public void onAdDisplayed(MaxAd maxAd) {
        }

        public void onAdHidden(MaxAd maxAd) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Wrong callback invoked for ad: ");
            stringBuilder.append((Object)maxAd);
            throw new IllegalStateException(stringBuilder.toString());
        }

        public void onAdLoadFailed(final String string, MaxError maxError) {
            this.c.b(string);
            if (this.a.a(com.applovin.impl.sdk.c.a.O, this.e) && this.d.c < this.i) {
                c.e(this.d);
                final int n2 = (int)Math.pow((double)2.0, (double)this.d.c);
                AppLovinSdkUtils.runOnUiThreadDelayed((Runnable)new Runnable(){

                    public void run() {
                        b.this.g.put((Object)"retry_delay_sec", (Object)n2);
                        b.this.g.put((Object)"retry_attempt", (Object)b.this.d.c);
                        Context context = (Context)b.this.b.get();
                        if (context == null) {
                            b.this.a;
                            context = o.au();
                        }
                        Context context2 = context;
                        b.this.h.put((Object)"art", (Object)a.d.a());
                        b.this.h.put((Object)"era", (Object)b.this.d.c);
                        b.this.c.a(string, b.this.e, (Map<String, Object>)b.this.f, (Map<String, Object>)b.this.g, (Map<String, Object>)b.this.h, context2, b.this);
                    }
                }, (long)TimeUnit.SECONDS.toMillis((long)n2));
                return;
            }
            this.d.c = 0;
            this.d.b.set(false);
            if (this.d.d != null) {
                MaxErrorImpl maxErrorImpl = (MaxErrorImpl)maxError;
                maxErrorImpl.setLoadTag(this.d.a);
                maxErrorImpl.setRequestLatencyMillis(SystemClock.elapsedRealtime() - this.j);
                com.applovin.impl.sdk.utils.o.a((MaxAdListener)this.d.d, string, maxError);
                this.d.d = null;
            }
        }

        public void onAdLoaded(MaxAd maxAd) {
            com.applovin.impl.mediation.a.a a2 = (com.applovin.impl.mediation.a.a)maxAd;
            a2.a(this.d.a);
            a2.a(SystemClock.elapsedRealtime() - this.j);
            this.c.e(maxAd.getAdUnitId());
            this.d.c = 0;
            if (this.d.d != null) {
                a2.m().e().a(this.d.d);
                this.d.d.onAdLoaded((MaxAd)a2);
                if (a2.i().endsWith("load")) {
                    this.d.d.onAdRevenuePaid((MaxAd)a2);
                }
                this.d.d;
                this.d.d = null;
                if ((this.a.b(com.applovin.impl.sdk.c.a.M).contains((Object)maxAd.getAdUnitId()) || this.a.a(com.applovin.impl.sdk.c.a.L, maxAd.getFormat())) && !this.a.as().a() && !this.a.as().b()) {
                    Context context = (Context)this.b.get();
                    if (context == null) {
                        context = o.au();
                    }
                    Context context2 = context;
                    this.j = SystemClock.elapsedRealtime();
                    this.h.put((Object)"art", (Object)a.b.a());
                    this.c.a(maxAd.getAdUnitId(), maxAd.getFormat(), (Map<String, Object>)this.f, (Map<String, Object>)this.g, (Map<String, Object>)this.h, context2, this);
                    return;
                }
                this.d.b.set(false);
                return;
            }
            this.c.a(a2);
            this.d.b.set(false);
        }

        public void onAdRequestStarted(String string) {
        }

        public void onAdRevenuePaid(MaxAd maxAd) {
        }

    }

    private static class c {
        private final String a;
        private final AtomicBoolean b = new AtomicBoolean();
        private int c;
        private volatile a.a d;

        private c(String string) {
            this.a = string;
        }

        static /* synthetic */ int e(c c2) {
            int n2 = c2.c;
            c2.c = n2 + 1;
            return n2;
        }
    }

}

