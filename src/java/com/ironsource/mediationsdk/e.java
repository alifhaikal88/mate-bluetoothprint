/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.BroadcastReceiver
 *  android.content.Context
 *  android.content.Intent
 *  android.content.IntentFilter
 *  android.os.CountDownTimer
 *  android.os.Handler
 *  android.text.TextUtils
 *  com.ironsource.environment.NetworkStateReceiver
 *  com.ironsource.environment.c.e
 *  com.ironsource.environment.e
 *  com.ironsource.environment.g
 *  com.ironsource.environment.j
 *  com.ironsource.mediationsdk.T
 *  com.ironsource.mediationsdk.b.a
 *  com.ironsource.mediationsdk.integration.IntegrationHelper
 *  com.ironsource.mediationsdk.logger.IronLog
 *  com.ironsource.mediationsdk.logger.IronSourceLogger
 *  com.ironsource.mediationsdk.logger.IronSourceLogger$IronSourceTag
 *  com.ironsource.mediationsdk.logger.IronSourceLoggerManager
 *  com.ironsource.mediationsdk.model.b
 *  com.ironsource.mediationsdk.model.c
 *  com.ironsource.mediationsdk.model.d
 *  com.ironsource.mediationsdk.model.f
 *  com.ironsource.mediationsdk.model.h
 *  com.ironsource.mediationsdk.model.i
 *  com.ironsource.mediationsdk.model.k
 *  com.ironsource.mediationsdk.model.o
 *  com.ironsource.mediationsdk.model.q
 *  com.ironsource.mediationsdk.model.r
 *  com.ironsource.mediationsdk.sdk.c
 *  com.ironsource.mediationsdk.utils.IronSourceUtils
 *  com.ironsource.mediationsdk.utils.b
 *  com.ironsource.mediationsdk.utils.h
 *  com.ironsource.mediationsdk.utils.k
 *  com.ironsource.mediationsdk.utils.k$a
 *  com.ironsource.mediationsdk.utils.n
 *  com.ironsource.mediationsdk.v
 *  com.ironsource.mediationsdk.z
 *  com.ironsource.mediationsdk.z$a
 *  com.ironsource.sdk.a.g
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.Enum
 *  java.lang.Exception
 *  java.lang.NoSuchFieldError
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Thread
 *  java.lang.Throwable
 *  java.util.ArrayList
 *  java.util.Date
 *  java.util.HashSet
 *  java.util.Iterator
 *  java.util.List
 *  java.util.Map
 *  java.util.Set
 *  java.util.concurrent.atomic.AtomicBoolean
 *  org.json.JSONObject
 */
package com.ironsource.mediationsdk;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.CountDownTimer;
import android.os.Handler;
import android.text.TextUtils;
import com.ironsource.environment.ContextProvider;
import com.ironsource.environment.NetworkStateReceiver;
import com.ironsource.environment.e;
import com.ironsource.environment.g;
import com.ironsource.environment.j;
import com.ironsource.environment.thread.IronSourceThreadManager;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.T;
import com.ironsource.mediationsdk.V;
import com.ironsource.mediationsdk.events.i;
import com.ironsource.mediationsdk.integration.IntegrationHelper;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceLogger;
import com.ironsource.mediationsdk.logger.IronSourceLoggerManager;
import com.ironsource.mediationsdk.model.d;
import com.ironsource.mediationsdk.model.f;
import com.ironsource.mediationsdk.model.o;
import com.ironsource.mediationsdk.model.q;
import com.ironsource.mediationsdk.model.r;
import com.ironsource.mediationsdk.sdk.SegmentListener;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.ironsource.mediationsdk.utils.h;
import com.ironsource.mediationsdk.utils.k;
import com.ironsource.mediationsdk.utils.n;
import com.ironsource.mediationsdk.v;
import com.ironsource.mediationsdk.z;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

public final class E
implements j {
    private static E t;
    private c A = new c(this){
        private /* synthetic */ E d;
        {
            this.d = e2;
            super(e2);
        }

        /*
         * Unable to fully structure code
         * Enabled aggressive block sorting
         * Enabled unnecessary exception pruning
         * Enabled aggressive exception aggregation
         */
        public final void run() {
            var2_1 = z.a();
            var3_2 = V.a();
            try {
                new Thread(new Runnable(var3_2){
                    private /* synthetic */ V a;
                    {
                        this.a = v2;
                    }

                    public final void run() {
                        try {
                            V v2 = this.a;
                            V.a(v2, V.a(v2));
                            return;
                        }
                        catch (Exception exception) {
                            exception.printStackTrace();
                            return;
                        }
                    }
                }).start();
                ** GOTO lbl10
            }
            catch (Exception var4_3) {
                var4_3.printStackTrace();
lbl10: // 2 sources:
                if (!TextUtils.isEmpty((CharSequence)this.d.l)) {
                    com.ironsource.mediationsdk.sdk.c.a().a("userId", (Object)this.d.l);
                }
                if (!TextUtils.isEmpty((CharSequence)this.d.m)) {
                    com.ironsource.mediationsdk.sdk.c.a().a("appKey", (Object)this.d.m);
                }
                this.d.r.a(this.d.l);
                this.d.q = new Date().getTime();
                this.d.n = var2_1.a(ContextProvider.getInstance().getApplicationContext(), this.d.l, this.c);
                if (this.d.n == null) ** GOTO lbl68
                this.d.i.removeCallbacks((Runnable)this);
                if (!this.d.n.b()) ** GOTO lbl60
                this.d.a(a.d);
                var11_4 = this.d;
                var11_4.a(var11_4.n);
                this.d.b(var2_1.k());
                var12_5 = this.d.n.c.f().f();
                if (var12_5 != null) {
                    g.a((boolean)var12_5.a());
                    g.c((boolean)var12_5.b());
                    g.a((int)var12_5.c());
                    IronSourceThreadManager.INSTANCE.setUseSharedExecutorService(var12_5.d());
                }
                this.d.a(ContextProvider.getInstance().getApplicationContext(), this.d.n);
                var16_6 = new Date().getTime() - this.d.q;
                var18_7 = IronSourceUtils.getMediationAdditionalData((boolean)var2_1.k());
                try {
                    var18_7.put("duration", var16_6);
                    var18_7.put("sessionDepth", var2_1.q);
                    ** GOTO lbl40
                }
                catch (Exception var19_8) {
                    try {
                        block29 : {
                            block28 : {
                                var19_8.printStackTrace();
lbl40: // 2 sources:
                                var20_9 = new com.ironsource.environment.c.a(514, var18_7);
                                i.d().a(var20_9);
                                this.d.a = new T();
                                this.d.a.a();
                                if (this.d.n.c.f().d() && ContextProvider.getInstance().getApplicationContext() != null) {
                                    IntegrationHelper.validateIntegration((Context)ContextProvider.getInstance().getApplicationContext());
                                }
                                var21_10 = this.d.n;
                                if (var21_10.d == null || var21_10.c == null) break block28;
                                var22_11 = new ArrayList();
                                if (var21_10.c.a() != null && var21_10.a != null && !var21_10.a.a.isEmpty()) {
                                    var22_11.add((Object)IronSource.AD_UNIT.REWARDED_VIDEO);
                                }
                                if (var21_10.c.b() != null && var21_10.a != null && !var21_10.a.b.isEmpty()) {
                                    var22_11.add((Object)IronSource.AD_UNIT.INTERSTITIAL);
                                }
                                if (var21_10.c.c() != null) {
                                    var22_11.add((Object)IronSource.AD_UNIT.OFFERWALL);
                                }
                                if (var21_10.c.d() != null && var21_10.a != null && !var21_10.a.c.isEmpty()) {
                                    var22_11.add((Object)IronSource.AD_UNIT.BANNER);
                                }
                                if (var21_10.c.e() != null && var21_10.a != null && !var21_10.a.d.isEmpty()) {
                                    var22_11.add((Object)IronSource.AD_UNIT.NATIVE_AD);
                                }
                                break block29;
lbl60: // 1 sources:
                                if (this.d.h) return;
                                this.d.a(a.c);
                                this.d.h = true;
                                var10_16 = this.d.k.iterator();
                                while (var10_16.hasNext()) {
                                    ((h)var10_16.next()).a("serverResponseIsNotValid");
                                }
                                return;
lbl68: // 1 sources:
                                if (this.d.c == 3) {
                                    this.d.p = true;
                                    var9_17 = this.d.k.iterator();
                                    while (var9_17.hasNext()) {
                                        ((h)var9_17.next()).c();
                                    }
                                }
                                if (this.a && this.d.c < this.d.d) {
                                    this.d.g = true;
                                    this.d.i.postDelayed((Runnable)this, (long)(1000 * this.d.b));
                                    if (this.d.c < this.d.e) {
                                        var8_18 = this.d;
                                        var8_18.b = 2 * var8_18.b;
                                    }
                                }
                                if (!(this.a && this.d.c != this.d.f || this.d.h)) {
                                    this.d.h = true;
                                    if (TextUtils.isEmpty((CharSequence)this.b)) {
                                        this.b = "noServerResponse";
                                    }
                                    var6_19 = this.d.k.iterator();
                                    while (var6_19.hasNext()) {
                                        ((h)var6_19.next()).a(this.b);
                                    }
                                    this.d.a(a.c);
                                    IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.API, "Mediation availability false reason: No server response", 1);
                                }
                                var5_20 = this.d;
                                var5_20.c = 1 + var5_20.c;
                                return;
                            }
                            var22_11 = null;
                        }
                        var23_12 = this.d.k.iterator();
                        while (var23_12.hasNext()) {
                            ((h)var23_12.next()).a((List)var22_11, this.d.g, this.d.n.c);
                        }
                        if (this.d.o != null && (var26_13 = this.d.n.c.f().b()) != null && !TextUtils.isEmpty((CharSequence)var26_13.a)) {
                            this.d.o.onSegmentReceived(var26_13.a);
                        }
                        if (!(var24_14 = this.d.n.c.f().e()).b()) return;
                        {
                            var25_15 = IronSourceUtils.getSessionId();
                            e.a().a(ContextProvider.getInstance().getApplicationContext(), var24_14.a(), var24_14.c(), var24_14.d(), var24_14.e(), var25_15, var24_14.f(), var24_14.g());
                            return;
                        }
                    }
                    catch (Exception var1_21) {
                        var1_21.printStackTrace();
                    }
                }
            }
        }
    };
    T a;
    int b = 1;
    int c = 0;
    int d = 62;
    int e = 12;
    int f = 5;
    boolean g = false;
    boolean h = false;
    Handler i = IronSourceThreadManager.INSTANCE.getInitHandler();
    CountDownTimer j;
    List<h> k = new ArrayList();
    String l = "";
    String m;
    k n;
    SegmentListener o;
    boolean p = false;
    long q;
    com.ironsource.mediationsdk.b.a r = new com.ironsource.mediationsdk.b.a();
    private int s = b.e;
    private final String u = "appKey";
    private final String v = this.getClass().getSimpleName();
    private boolean w = false;
    private AtomicBoolean x = new AtomicBoolean(true);
    private NetworkStateReceiver y;
    private a z = a.a;

    private E() {
    }

    public static E a() {
        Class<E> class_ = E.class;
        synchronized (E.class) {
            if (t == null) {
                t = new E();
            }
            E e2 = t;
            // ** MonitorExit[var2] (shouldn't be in output)
            return e2;
        }
    }

    public final void a(Context context, k k2) {
        this.r.a(k2.a().b());
        com.ironsource.environment.c.e.a((String)"apky", (Object)k2.a().a());
        com.ironsource.sdk.a.g g2 = k2.c.f();
        com.ironsource.environment.c.e.a((String)"audt", (Object)g2.i().a());
        com.ironsource.environment.c.e.a((String)"tkgp", (Object)g2.c().c);
        com.ironsource.environment.c.e.a((String)"fs", (Object)IronSourceUtils.getFirstSession((Context)context));
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final /* varargs */ void a(Context context, String string,  /* corrupt varargs signature?! */ String string2) {
        E e2 = this;
        synchronized (e2) {
            try {
                block9 : {
                    try {
                        AtomicBoolean atomicBoolean = this.x;
                        if (atomicBoolean != null && atomicBoolean.compareAndSet(true, false)) {
                            this.a(a.b);
                            this.l = string2;
                            this.m = string;
                            if (IronSourceUtils.isNetworkConnected((Context)context)) {
                                this.i.post((Runnable)this.A);
                            } else {
                                this.w = true;
                                if (this.y == null) {
                                    this.y = new NetworkStateReceiver(context, (j)this);
                                }
                                context.registerReceiver((BroadcastReceiver)this.y, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
                                IronSourceThreadManager.INSTANCE.postMediationBackgroundTask(new Runnable(){

                                    public final void run() {
                                        E e2 = E.this;
                                        CountDownTimer countDownTimer = new CountDownTimer(this, 60000L, 15000L){
                                            private /* synthetic */ 2 a;
                                            {
                                                this.a = var1_1;
                                                super(60000L, 15000L);
                                            }

                                            public final void onFinish() {
                                                if (!this.a.E.this.h) {
                                                    this.a.E.this.h = true;
                                                    Iterator iterator = this.a.E.this.k.iterator();
                                                    while (iterator.hasNext()) {
                                                        ((h)iterator.next()).a("noInternetConnection");
                                                    }
                                                    IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.API, "Mediation availability false reason: No internet connection", 1);
                                                }
                                            }

                                            public final void onTick(long l2) {
                                                if (l2 <= 45000L) {
                                                    this.a.E.this.p = true;
                                                    Iterator iterator = this.a.E.this.k.iterator();
                                                    while (iterator.hasNext()) {
                                                        ((h)iterator.next()).c();
                                                    }
                                                }
                                            }
                                        };
                                        e2.j = countDownTimer.start();
                                    }

                                });
                            }
                            break block9;
                        }
                        IronSourceLoggerManager ironSourceLoggerManager = IronSourceLoggerManager.getLogger();
                        IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.API;
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append(this.v);
                        stringBuilder.append(": Multiple calls to init are not allowed");
                        ironSourceLoggerManager.log(ironSourceTag, stringBuilder.toString(), 2);
                        return;
                    }
                    catch (Exception exception) {
                        exception.printStackTrace();
                    }
                }
                return;
            }
            catch (Throwable throwable2) {}
            throw throwable2;
        }
    }

    void a(a a2) {
        E e2 = this;
        synchronized (e2) {
            IronLog ironLog = IronLog.INTERNAL;
            StringBuilder stringBuilder = new StringBuilder("old status: ");
            stringBuilder.append((Object)this.z);
            stringBuilder.append(", new status: ");
            stringBuilder.append((Object)a2);
            stringBuilder.append(")");
            ironLog.verbose(stringBuilder.toString());
            this.z = a2;
            return;
        }
    }

    public final void a(h h2) {
        if (h2 == null) {
            return;
        }
        this.k.add((Object)h2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void a(k k2) {
        E e2 = this;
        synchronized (e2) {
            int n2;
            int n3 = k2 != null ? k2.e : k.a.a;
            a a2 = this.z;
            int n4 = n3 == k.a.b ? b.c : ((n2 = 3.a[a2.ordinal()]) != 1 ? (n2 != 2 ? (n2 != 3 ? b.a : b.b) : b.e) : b.d);
            this.s = n4;
            com.ironsource.environment.c.e.a((String)"itp", (Object)n4);
            return;
        }
    }

    public final void a(boolean bl) {
        if (this.w && bl) {
            CountDownTimer countDownTimer = this.j;
            if (countDownTimer != null) {
                countDownTimer.cancel();
            }
            this.w = false;
            this.g = true;
            this.i.post((Runnable)this.A);
        }
    }

    public final a b() {
        E e2 = this;
        synchronized (e2) {
            a a2 = this.z;
            return a2;
        }
    }

    public final void b(boolean bl) {
        if (!bl) {
            return;
        }
        if (!TextUtils.isEmpty((CharSequence)z.a().k)) {
            return;
        }
        Map map = this.n.c.f().g().a();
        if (map != null) {
            if (map.isEmpty()) {
                return;
            }
            for (String string : map.keySet()) {
                if (!IronSourceUtils.doesClassExist((String)string)) continue;
                String string2 = (String)map.get((Object)string);
                if (!TextUtils.isEmpty((CharSequence)string2)) {
                    string = string2;
                }
                z.a().d(string);
                break;
            }
        }
    }

    public final boolean c() {
        E e2 = this;
        synchronized (e2) {
            boolean bl = this.p;
            return bl;
        }
    }

    public static final class a
    extends Enum<a> {
        public static final /* enum */ a a;
        public static final /* enum */ a b;
        public static final /* enum */ a c;
        public static final /* enum */ a d;
        private static final /* synthetic */ a[] e;

        static {
            a a2;
            a a3;
            a a4;
            a a5;
            a = a3 = new a();
            b = a2 = new a();
            c = a4 = new a();
            d = a5 = new a();
            e = new a[]{a3, a2, a4, a5};
        }

        public static a valueOf(String string) {
            return (a)Enum.valueOf(a.class, (String)string);
        }

        public static a[] values() {
            return (a[])e.clone();
        }
    }

    public static final class b {
        public static int a = 0;
        public static int b = 1;
        public static int c = 2;
        public static int d = 3;
        public static int e = 4;
    }

    abstract class c
    implements Runnable {
        boolean a = true;
        String b;
        protected z.a c = new z.a(this){
            private /* synthetic */ c a;
            {
                this.a = c2;
            }

            public final void a(String string) {
                this.a.a = false;
                this.a.b = string;
            }
        };
        private /* synthetic */ E d;

        c(E e2) {
            this.d = e2;
        }

    }

}

