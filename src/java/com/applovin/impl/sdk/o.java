/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.Context
 *  android.content.SharedPreferences
 *  android.content.SharedPreferences$Editor
 *  android.content.res.Resources
 *  android.os.StrictMode
 *  android.os.StrictMode$ThreadPolicy
 *  android.preference.PreferenceManager
 *  android.text.TextUtils
 *  android.util.Log
 *  com.applovin.impl.sdk.a.f
 *  com.applovin.impl.sdk.f
 *  com.applovin.mediation.MaxAdFormat
 *  com.applovin.sdk.AppLovinSdk
 *  com.applovin.sdk.AppLovinSdk$SdkInitializationListener
 *  com.applovin.sdk.AppLovinSdkUtils
 *  java.lang.Boolean
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.Integer
 *  java.lang.Long
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.StackTraceElement
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.lang.Thread
 *  java.lang.Throwable
 *  java.lang.ref.WeakReference
 *  java.util.ArrayList
 *  java.util.Arrays
 *  java.util.Collection
 *  java.util.Collections
 *  java.util.Iterator
 *  java.util.LinkedHashMap
 *  java.util.List
 *  java.util.Map
 *  java.util.Map$Entry
 *  java.util.Set
 *  java.util.concurrent.atomic.AtomicBoolean
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.applovin.impl.sdk;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.os.StrictMode;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import android.util.Log;
import com.applovin.impl.b.a.c;
import com.applovin.impl.mediation.MediationServiceImpl;
import com.applovin.impl.sdk.AppLovinAdServiceImpl;
import com.applovin.impl.sdk.AppLovinExceptionHandler;
import com.applovin.impl.sdk.AppLovinTargetingDataImpl;
import com.applovin.impl.sdk.EventServiceImpl;
import com.applovin.impl.sdk.SdkConfigurationImpl;
import com.applovin.impl.sdk.SessionTracker;
import com.applovin.impl.sdk.UserServiceImpl;
import com.applovin.impl.sdk.VariableServiceImpl;
import com.applovin.impl.sdk.ae;
import com.applovin.impl.sdk.array.ArrayService;
import com.applovin.impl.sdk.c.a;
import com.applovin.impl.sdk.c.b;
import com.applovin.impl.sdk.c.c;
import com.applovin.impl.sdk.c.d;
import com.applovin.impl.sdk.c.e;
import com.applovin.impl.sdk.d.f;
import com.applovin.impl.sdk.d.g;
import com.applovin.impl.sdk.e.ac;
import com.applovin.impl.sdk.e.l;
import com.applovin.impl.sdk.e.r;
import com.applovin.impl.sdk.h;
import com.applovin.impl.sdk.i;
import com.applovin.impl.sdk.j;
import com.applovin.impl.sdk.n;
import com.applovin.impl.sdk.nativeAd.AppLovinNativeAdService;
import com.applovin.impl.sdk.network.PostbackServiceImpl;
import com.applovin.impl.sdk.network.d;
import com.applovin.impl.sdk.network.k;
import com.applovin.impl.sdk.p;
import com.applovin.impl.sdk.q;
import com.applovin.impl.sdk.s;
import com.applovin.impl.sdk.u;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.sdk.utils.v;
import com.applovin.impl.sdk.utils.w;
import com.applovin.impl.sdk.utils.y;
import com.applovin.impl.sdk.x;
import com.applovin.impl.sdk.z;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.adapter.MaxAdapter;
import com.applovin.sdk.AppLovinCFError;
import com.applovin.sdk.AppLovinCFService;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkConfiguration;
import com.applovin.sdk.AppLovinSdkSettings;
import com.applovin.sdk.AppLovinSdkUtils;
import com.applovin.sdk.AppLovinTargetingData;
import com.applovin.sdk.AppLovinUserSegment;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

public class o {
    public static o a;
    public static o b;
    protected static Context c;
    private static final long d;
    private static final boolean e;
    private static com.applovin.impl.sdk.a f;
    private final Object A = new Object();
    private volatile VariableServiceImpl B;
    private final Object C = new Object();
    private volatile AppLovinSdk D;
    private volatile com.applovin.impl.sdk.y E;
    private final Object F = new Object();
    private volatile r G;
    private final Object H = new Object();
    private volatile c I;
    private final Object J = new Object();
    private volatile com.applovin.impl.sdk.network.b K;
    private final Object L = new Object();
    private volatile g M;
    private final Object N = new Object();
    private volatile com.applovin.impl.sdk.r O;
    private final Object P = new Object();
    private volatile p Q;
    private final Object R = new Object();
    private volatile q S;
    private final Object T = new Object();
    private volatile Boolean U;
    private volatile e V;
    private final Object W = new Object();
    private volatile n X;
    private final Object Y = new Object();
    private volatile v Z;
    private final Object aA = new Object();
    private volatile com.applovin.impl.a.a.a aB;
    private final Object aC = new Object();
    private volatile com.applovin.impl.sdk.a.f aD;
    private final Object aE = new Object();
    private volatile x aF;
    private final Object aG = new Object();
    private volatile ArrayService aH;
    private final Object aI = new Object();
    private volatile s aJ;
    private final Object aK = new Object();
    private volatile PostbackServiceImpl aL;
    private final Object aM = new Object();
    private volatile k aN;
    private final Object aO = new Object();
    private volatile com.applovin.impl.sdk.f aP;
    private final Object aQ = new Object();
    private volatile com.applovin.impl.mediation.f aR;
    private final Object aS = new Object();
    private volatile com.applovin.impl.mediation.e aT;
    private final Object aU = new Object();
    private volatile MediationServiceImpl aV;
    private final Object aW = new Object();
    private volatile com.applovin.mediation.hybridAds.d aX;
    private final Object aY = new Object();
    private volatile com.applovin.impl.mediation.h aZ;
    private final Object aa = new Object();
    private volatile com.applovin.impl.sdk.d ab;
    private final Object ac = new Object();
    private volatile com.applovin.impl.sdk.b ad;
    private final Object ae = new Object();
    private volatile u af;
    private final Object ag = new Object();
    private volatile com.applovin.impl.sdk.d.c ah;
    private final Object ai = new Object();
    private volatile SessionTracker aj;
    private final Object ak = new Object();
    private volatile com.applovin.impl.sdk.v al;
    private final Object am = new Object();
    private volatile ae an;
    private final Object ao = new Object();
    private volatile com.applovin.impl.sdk.network.d ap;
    private final Object aq = new Object();
    private volatile com.applovin.impl.sdk.l ar;
    private final Object as = new Object();
    private volatile com.applovin.impl.sdk.utils.s at;
    private final Object au = new Object();
    private volatile j av;
    private final Object aw = new Object();
    private volatile com.applovin.impl.b.a.b ax;
    private final Object ay = new Object();
    private volatile com.applovin.impl.b.b.a az;
    private final Object ba = new Object();
    private volatile com.applovin.impl.mediation.debugger.b bb;
    private final Object bc = new Object();
    private volatile z bd;
    private final Object be = new Object();
    private volatile com.applovin.impl.mediation.d bf;
    private final Object bg = new Object();
    private volatile com.applovin.impl.mediation.debugger.ui.testmode.c bh;
    private final Object bi = new Object();
    private List<MaxAdFormat> bj;
    private final Object bk = new Object();
    private final AtomicBoolean bl = new AtomicBoolean(true);
    private final AtomicBoolean bm = new AtomicBoolean();
    private boolean bn = false;
    private boolean bo = false;
    private boolean bp = false;
    private boolean bq = false;
    private boolean br = false;
    private int bs = 0;
    private Map<String, String> bt = null;
    private String bu = "";
    private AppLovinSdk.SdkInitializationListener bv;
    private AppLovinSdk.SdkInitializationListener bw;
    private AppLovinSdkConfiguration bx;
    private String g;
    private WeakReference<Activity> h;
    private long i;
    private boolean j;
    private long k;
    private final AtomicBoolean l = new AtomicBoolean();
    private boolean m;
    private AppLovinSdkSettings n;
    private AppLovinUserSegment o;
    private AppLovinTargetingData p;
    private String q;
    private volatile AppLovinAdServiceImpl r;
    private final Object s = new Object();
    private volatile AppLovinNativeAdService t;
    private final Object u = new Object();
    private volatile EventServiceImpl v;
    private final Object w = new Object();
    private volatile UserServiceImpl x;
    private final Object y = new Object();
    private volatile AppLovinCFService z;

    /*
     * Exception decompiling
     */
    static {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl7 : ILOAD_1 : trying to set 1 previously set to 0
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

    public static com.applovin.impl.sdk.a a(Context context) {
        if (f == null) {
            f = new com.applovin.impl.sdk.a(context);
        }
        return f;
    }

    public static String a(int n2) {
        return o.a(n2, null);
    }

    public static String a(int n2, List<String> list) {
        String string2 = o.au().getResources().getString(n2);
        if (list != null) {
            string2 = String.format((String)string2, (Object[])list.toArray());
        }
        return string2;
    }

    public static String a(String string2) {
        return o.a(string2, null);
    }

    public static String a(String string2, List<String> list) {
        if (TextUtils.isEmpty((CharSequence)string2)) {
            return "";
        }
        Context context = o.au();
        return o.a(context.getResources().getIdentifier(string2, "string", context.getPackageName()), list);
    }

    private void a(JSONObject jSONObject) {
        this.k = System.currentTimeMillis();
        com.applovin.impl.sdk.utils.i.e(jSONObject, this);
        com.applovin.impl.sdk.utils.i.d(jSONObject, this);
        com.applovin.impl.sdk.utils.i.f(jSONObject, this);
        com.applovin.impl.mediation.d.b.a(jSONObject, this);
        com.applovin.impl.mediation.d.b.b(jSONObject, this);
        com.applovin.impl.mediation.d.b.c(jSONObject, this);
        com.applovin.impl.mediation.d.b.a(jSONObject);
        com.applovin.impl.sdk.utils.i.g(jSONObject, this);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void a(StackTraceElement[] arrstackTraceElement) {
        int n2;
        Map<String, String> map;
        Integer n3;
        if (this.f()) {
            this.bu = "max";
            return;
        }
        try {
            map = this.aI();
            if (map == null || map.isEmpty()) {
                this.bu = "unknown";
                return;
            }
            n3 = this.a(b.eN);
            n2 = 2;
        }
        catch (Throwable throwable) {
            com.applovin.impl.sdk.y.j("AppLovinSdk", "Failed to detect mediation provider");
            this.ag().a("AppLovinSdk", "detectMediationProvider", throwable);
            this.bt = null;
            return;
        }
        while (n2 < Math.min((int)arrstackTraceElement.length, (int)n3)) {
            {
                String string2 = arrstackTraceElement[n2].getClassName();
                if (!string2.startsWith("com.applovin")) {
                    for (Map.Entry entry : map.entrySet()) {
                        if (!string2.startsWith((String)entry.getKey())) continue;
                        this.bu = (String)entry.getValue();
                        this.bt = null;
                        return;
                    }
                }
            }
            ++n2;
        }
        return;
    }

    private void aE() {
        this.V = new e(this);
        this.I = new c(this);
        this.E = new com.applovin.impl.sdk.y(this);
        this.af = new u(this);
        this.ab = new com.applovin.impl.sdk.d(this);
        this.ad = new com.applovin.impl.sdk.b(this);
        this.v = new EventServiceImpl(this);
        this.x = new UserServiceImpl(this);
        this.z = new h(this){};
        this.B = new VariableServiceImpl(this);
        this.ah = new com.applovin.impl.sdk.d.c(this);
        this.G = new r(this);
        this.K = new com.applovin.impl.sdk.network.b(this);
        this.M = new g(this);
        this.aD = new com.applovin.impl.sdk.a.f(this);
        this.at = new com.applovin.impl.sdk.utils.s(this);
        if (this.a(b.dZ).booleanValue()) {
            this.O = new com.applovin.impl.sdk.r(this);
            this.S = new q(this);
        } else {
            this.Q = new p(this);
        }
        this.r = new AppLovinAdServiceImpl(this);
        this.t = new AppLovinNativeAdService(this);
        this.aj = new SessionTracker(this);
        this.al = new com.applovin.impl.sdk.v(this);
        this.an = new ae(this);
        this.aL = new PostbackServiceImpl(this);
        this.aP = new com.applovin.impl.sdk.f(this);
        this.aR = new com.applovin.impl.mediation.f(this);
        this.aT = new com.applovin.impl.mediation.e(this);
        this.aV = new MediationServiceImpl(this);
        this.aX = new com.applovin.mediation.hybridAds.d(this);
        this.bd = new z(this);
        this.bb = new com.applovin.impl.mediation.debugger.b(this);
        this.aZ = new com.applovin.impl.mediation.h();
        this.bf = new com.applovin.impl.mediation.d(this);
        this.X = new n(this);
        this.av = new j(this);
        this.bh = new com.applovin.impl.mediation.debugger.ui.testmode.c(this);
        this.ax = new com.applovin.impl.b.a.b(this);
        this.az = new com.applovin.impl.b.b.a(this);
        this.aB = new com.applovin.impl.a.a.a(this);
        this.aF = new x(this);
        this.aH = new ArrayService(this);
        this.aJ = new s(this);
        String string2 = (String)this.n.getExtraParameters().get((Object)"use_new_postback_manager");
        k k2 = !this.a(b.dq).booleanValue() && !Boolean.parseBoolean((String)string2) ? new com.applovin.impl.sdk.network.f(this) : new com.applovin.impl.sdk.network.g(this);
        this.aN = k2;
        this.ar = new com.applovin.impl.sdk.l(this);
        this.Z = new v(this);
    }

    private void aF() {
        Context context = c;
        final com.applovin.impl.sdk.y y2 = this.F();
        e e2 = this.N();
        r r2 = this.G();
        final com.applovin.impl.b.a.b b2 = this.aa();
        this.U();
        this.aj();
        this.af();
        this.al().a(MaxAdapter.InitializationStatus.INITIALIZING);
        if (this.n.isExceptionHandlerEnabled() && this.a(b.au).booleanValue()) {
            AppLovinExceptionHandler.shared().addSdk(this);
            AppLovinExceptionHandler.shared().enable();
        }
        if (this.a(b.dG).booleanValue()) {
            this.ap = new com.applovin.impl.sdk.network.d(context);
        }
        if (TextUtils.isEmpty((CharSequence)this.g)) {
            com.applovin.impl.sdk.y.j("AppLovinSdk", "Unable to find AppLovin SDK key. Please add  meta-data android:name=\"applovin.sdk.key\" android:value=\"YOUR_SDK_KEY_HERE\" into AndroidManifest.xml.");
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Called with an invalid SDK key from: ");
            stringBuilder.append(Log.getStackTraceString((Throwable)new Throwable("")));
            com.applovin.impl.sdk.y.j("AppLovinSdk", stringBuilder.toString());
        }
        if (this.g.length() != 86 && w.a(context, this)) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Please double-check that you entered your SDK key correctly (");
            stringBuilder.append(this.g);
            stringBuilder.append(") : ");
            stringBuilder.append(Log.getStackTraceString((Throwable)new Throwable("")));
            com.applovin.impl.sdk.y.j("AppLovinSdk", stringBuilder.toString());
        }
        if (w.h()) {
            com.applovin.impl.sdk.y.j("AppLovinSdk", "Failed to find class for name: com.applovin.sdk.AppLovinSdk. Please ensure proguard rules have not been omitted from the build.");
        }
        if (!w.b(this)) {
            com.applovin.impl.sdk.y.j("AppLovinSdk", "Detected non-Android core JSON library. Please double-check that none of your third party libraries include custom implementation of org.json.JSONObject.");
        }
        if (w.a(context)) {
            this.n.setVerboseLogging(true);
        }
        this.H().a(b.ai, this.n.isVerboseLoggingEnabled());
        SharedPreferences sharedPreferences = PreferenceManager.getDefaultSharedPreferences((Context)context);
        if (TextUtils.isEmpty((CharSequence)e2.b(d.d, null, sharedPreferences))) {
            this.bp = true;
            e2.a(d.d, Boolean.toString((boolean)true), sharedPreferences);
        } else {
            e2.a(d.d, Boolean.toString((boolean)false), sharedPreferences);
        }
        if (e2.b(d.e, false).booleanValue()) {
            if (com.applovin.impl.sdk.y.a()) {
                y2.b("AppLovinSdk", "Initializing SDK for non-maiden launch");
            }
            this.bq = true;
        } else {
            if (com.applovin.impl.sdk.y.a()) {
                y2.b("AppLovinSdk", "Initializing SDK for maiden launch");
            }
            e2.a(d.e, true);
            e2.a(d.q, b2.b());
        }
        String string2 = e2.b(d.f, null);
        if (StringUtils.isValidString(string2)) {
            int n2 = w.d(string2);
            if (AppLovinSdk.VERSION_CODE > n2) {
                e2.a(d.f, AppLovinSdk.VERSION);
            }
        } else {
            e2.a(d.f, AppLovinSdk.VERSION);
        }
        final boolean bl = com.applovin.impl.sdk.utils.i.a(o.au());
        int n3 = StringUtils.parseInt((String)this.n.getExtraParameters().get((Object)"initialization_delay_ms"), this.a(b.eL));
        ac ac2 = new ac(this, true, "scheduleAdLoadIntegrationError", new Runnable(){

            public void run() {
                com.applovin.impl.sdk.w.a(o.this);
            }
        });
        r.b b3 = r.b.a;
        long l2 = n3;
        r2.a(ac2, b3, l2);
        r2.a(new ac(this, true, "sdkInit", new Runnable(){

            /*
             * Enabled aggressive block sorting
             * Enabled unnecessary exception pruning
             * Enabled aggressive exception aggregation
             */
            public void run() {
                Object object;
                Object object2 = object = o.this.bk;
                synchronized (object2) {
                    if (!o.this.a(b.dH).booleanValue() || bl) {
                        o.this.b();
                    }
                    if (o.this.a(b.dG).booleanValue() && !bl) {
                        if (com.applovin.impl.sdk.y.a()) {
                            y2.c("AppLovinSdk", "SDK initialized with no internet connection - listening for connection");
                        }
                        o.this.aJ();
                    }
                    if (b2.c() == c.a.a) {
                        if (o.this.f()) {
                            if (com.applovin.impl.sdk.y.a()) {
                                y2.b("AppLovinSdk", "MAX mediation detected... Generating consent flow...");
                            }
                            b2.a(false);
                            b2.a(o.this.at(), new AppLovinCFService.OnCFCompletionCallback(){

                                @Override
                                public void onFlowCompleted(AppLovinCFError appLovinCFError) {
                                }
                            });
                        } else if (com.applovin.impl.sdk.y.a()) {
                            com.applovin.impl.sdk.y y22 = y2;
                            StringBuilder stringBuilder = new StringBuilder();
                            stringBuilder.append("non-MAX mediation detected, mediation provider is: ");
                            stringBuilder.append(o.this.q);
                            y22.b("AppLovinSdk", stringBuilder.toString());
                        }
                    }
                    return;
                }
            }

        }), r.b.a, l2);
    }

    private void aG() {
        int n2;
        r r2 = this.G();
        this.bs = n2 = 1 + this.bs;
        r2.a(new l(n2, this, new l.a(){

            @Override
            public void a(JSONObject jSONObject) {
                boolean bl = jSONObject != null && jSONObject.length() > 0;
                o.this.a(jSONObject);
                com.applovin.impl.sdk.g.a(o.this);
                w.e(o.this);
                com.applovin.impl.sdk.utils.i.a(jSONObject, bl, o.this);
                boolean bl2 = JsonUtils.getBoolean(jSONObject, "smd", false);
                int n2 = JsonUtils.getInt(jSONObject, "smd_delay_sec", 2);
                o.this.ap().a(bl2, n2);
                o o2 = o.this;
                o2.bj = o2.c(jSONObject);
                if (bl) {
                    List<String> list = CollectionUtils.explode(JsonUtils.getString(jSONObject, "eaaui", ""));
                    o o3 = o.this;
                    o3.bx = new SdkConfigurationImpl(list, o3);
                }
                o.this.as().a(jSONObject);
                o.this.b(jSONObject);
                com.applovin.impl.sdk.utils.o.a(o.this.a(b.gN));
                com.applovin.impl.sdk.utils.o.b(o.this.a(b.gO));
                Boolean bl3 = o.this.a(d.s);
                if (bl3 == null) {
                    boolean bl4 = o.this.bx.getConsentDialogState() == AppLovinSdkConfiguration.ConsentDialogState.APPLIES;
                    o.this.br = bl4;
                    o.this.a(d.s, bl4);
                } else if (bl3.booleanValue()) {
                    o.this.br = true;
                } else {
                    o.this.br = false;
                    if (o.this.bx.getConsentDialogState() == AppLovinSdkConfiguration.ConsentDialogState.APPLIES) {
                        o.this.a(d.s, true);
                    }
                }
                if (!o.this.e() && o.this.f()) {
                    if (o.this.aa().c() == c.a.b) {
                        Activity activity = o.this.at();
                        if (o.this.bm.compareAndSet(false, true)) {
                            o.this.aa().a(false);
                            o.this.aa().a(activity, new AppLovinCFService.OnCFCompletionCallback(){

                                @Override
                                public void onFlowCompleted(AppLovinCFError appLovinCFError) {
                                    o.this.e("Initializing SDK in MAX environment...");
                                }
                            });
                        } else {
                            o.this.e("Initializing SDK in MAX environment...");
                        }
                    } else {
                        o.this.e("Initializing SDK in MAX environment...");
                    }
                } else {
                    o.this.e("Initializing SDK in non-MAX environment...");
                }
                if (o.this.a(b.dG).booleanValue() && !bl && com.applovin.impl.sdk.utils.i.a(o.au())) {
                    o.this.F();
                    if (com.applovin.impl.sdk.y.a()) {
                        o.this.F().c("AppLovinSdk", "SDK initialized with no internet connection - listening for connection");
                    }
                    o.this.aJ();
                    return;
                }
                o.this.aH();
            }

        }), r.b.a);
    }

    private void aH() {
        long l2 = this.a(b.dQ);
        if (l2 < 0L) {
            return;
        }
        if (!this.l.compareAndSet(false, true)) {
            return;
        }
        y.a(l2, false, this, new Runnable(){

            public void run() {
                o.this.G().a(new l(o.h(o.this), o.this, new l.a(){

                    @Override
                    public void a(JSONObject jSONObject) {
                        if (jSONObject != null && jSONObject.length() > 0) {
                            o.this.a(jSONObject);
                        }
                        o.this.l.set(false);
                        o.this.aH();
                    }
                }), r.b.a);
            }

        });
    }

    private Map<String, String> aI() {
        Map<String, String> map = this.bt;
        if (map != null) {
            return map;
        }
        String string2 = this.a(b.eM);
        if (TextUtils.isEmpty((CharSequence)string2)) {
            return null;
        }
        try {
            Map<String, String> map2 = JsonUtils.toStringMap(new JSONObject(string2));
            this.bt = map2;
            return map2;
        }
        catch (JSONException jSONException) {
            return null;
        }
    }

    private void aJ() {
        final com.applovin.impl.sdk.network.d d2 = this.b(c);
        d2.a(new d.a(){

            /*
             * Enabled aggressive block sorting
             * Enabled unnecessary exception pruning
             * Enabled aggressive exception aggregation
             */
            @Override
            public void a() {
                Object object;
                o.this.F();
                if (com.applovin.impl.sdk.y.a()) {
                    o.this.F().c("AppLovinSdk", "Connected to internet - re-initializing SDK");
                }
                Object object2 = object = o.this.bk;
                synchronized (object2) {
                    if (!o.this.bn) {
                        o.this.b();
                    }
                }
                d2.b(this);
            }

            @Override
            public void b() {
            }
        });
    }

    private boolean aK() {
        if (this.U == null) {
            this.U = this.a(b.dZ);
        }
        return Boolean.TRUE.equals((Object)this.U);
    }

    public static Context au() {
        return c;
    }

    public static long av() {
        return d;
    }

    public static boolean aw() {
        return e;
    }

    private void b(JSONObject jSONObject) {
        Iterator iterator = JsonUtils.getList(jSONObject, "error_messages", Collections.emptyList()).iterator();
        while (iterator.hasNext()) {
            com.applovin.impl.sdk.y.j("AppLovinSdk", (String)iterator.next());
        }
    }

    private List<MaxAdFormat> c(JSONObject jSONObject) {
        List list = Arrays.asList((Object[])JsonUtils.getString(jSONObject, "eaf", "").split(","));
        ArrayList arrayList = new ArrayList(list.size());
        Iterator iterator = list.iterator();
        while (iterator.hasNext()) {
            MaxAdFormat maxAdFormat = MaxAdFormat.formatFromString((String)((String)iterator.next()));
            if (maxAdFormat == null) continue;
            arrayList.add((Object)maxAdFormat);
        }
        return arrayList;
    }

    private void e(String string2) {
        this.F();
        if (com.applovin.impl.sdk.y.a()) {
            this.F().b("AppLovinSdk", string2);
        }
        com.applovin.impl.sdk.e.q q2 = new com.applovin.impl.sdk.e.q(this);
        this.G().a(q2);
    }

    static /* synthetic */ int h(o o2) {
        int n2;
        o2.bs = n2 = 1 + o2.bs;
        return n2;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public VariableServiceImpl A() {
        Object object;
        if (this.B != null) return this.B;
        Object object2 = object = this.C;
        synchronized (object2) {
            if (this.B != null) return this.B;
            this.B = new VariableServiceImpl(this);
            return this.B;
        }
    }

    public Activity B() {
        WeakReference<Activity> weakReference = this.h;
        if (weakReference != null) {
            return (Activity)weakReference.get();
        }
        return null;
    }

    public boolean C() {
        return this.bq;
    }

    public boolean D() {
        return this.br;
    }

    public com.applovin.impl.sdk.a E() {
        return f;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public com.applovin.impl.sdk.y F() {
        Object object;
        if (this.E != null) return this.E;
        Object object2 = object = this.F;
        synchronized (object2) {
            if (this.E != null) return this.E;
            this.E = new com.applovin.impl.sdk.y(this);
            return this.E;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public r G() {
        Object object;
        if (this.G != null) return this.G;
        Object object2 = object = this.H;
        synchronized (object2) {
            if (this.G != null) return this.G;
            this.G = new r(this);
            return this.G;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public c H() {
        Object object;
        if (this.I != null) return this.I;
        Object object2 = object = this.J;
        synchronized (object2) {
            if (this.I != null) return this.I;
            this.I = new c(this);
            return this.I;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public com.applovin.impl.sdk.network.b I() {
        Object object;
        if (this.K != null) return this.K;
        Object object2 = object = this.L;
        synchronized (object2) {
            if (this.K != null) return this.K;
            this.K = new com.applovin.impl.sdk.network.b(this);
            return this.K;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public g J() {
        Object object;
        if (this.M != null) return this.M;
        Object object2 = object = this.N;
        synchronized (object2) {
            if (this.M != null) return this.M;
            this.M = new g(this);
            return this.M;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public p K() {
        Object object;
        if (this.Q != null) return this.Q;
        Object object2 = object = this.R;
        synchronized (object2) {
            if (this.Q != null) return this.Q;
            this.Q = new p(this);
            return this.Q;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public com.applovin.impl.sdk.r L() {
        Object object;
        if (!this.aK()) return this.O;
        if (this.O != null) return this.O;
        Object object2 = object = this.P;
        synchronized (object2) {
            if (this.O != null) return this.O;
            this.O = new com.applovin.impl.sdk.r(this);
            return this.O;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public q M() {
        Object object;
        if (!this.aK()) return this.S;
        if (this.S != null) return this.S;
        Object object2 = object = this.T;
        synchronized (object2) {
            if (this.S != null) return this.S;
            this.S = new q(this);
            return this.S;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public e N() {
        Object object;
        if (this.V != null) return this.V;
        Object object2 = object = this.W;
        synchronized (object2) {
            if (this.V != null) return this.V;
            this.V = new e(this);
            return this.V;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public n O() {
        Object object;
        if (this.X != null) return this.X;
        Object object2 = object = this.Y;
        synchronized (object2) {
            if (this.X != null) return this.X;
            this.X = new n(this);
            return this.X;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public v P() {
        Object object;
        if (this.Z != null) return this.Z;
        Object object2 = object = this.aa;
        synchronized (object2) {
            if (this.Z != null) return this.Z;
            this.Z = new v(this);
            return this.Z;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public com.applovin.impl.sdk.d Q() {
        Object object;
        if (this.ab != null) return this.ab;
        Object object2 = object = this.ac;
        synchronized (object2) {
            if (this.ab != null) return this.ab;
            this.ab = new com.applovin.impl.sdk.d(this);
            return this.ab;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public com.applovin.impl.sdk.b R() {
        Object object;
        if (this.ad != null) return this.ad;
        Object object2 = object = this.ae;
        synchronized (object2) {
            if (this.ad != null) return this.ad;
            this.ad = new com.applovin.impl.sdk.b(this);
            return this.ad;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public u S() {
        Object object;
        if (this.af != null) return this.af;
        Object object2 = object = this.ag;
        synchronized (object2) {
            if (this.af != null) return this.af;
            this.af = new u(this);
            return this.af;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public com.applovin.impl.sdk.d.c T() {
        Object object;
        if (this.ah != null) return this.ah;
        Object object2 = object = this.ai;
        synchronized (object2) {
            if (this.ah != null) return this.ah;
            this.ah = new com.applovin.impl.sdk.d.c(this);
            return this.ah;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public SessionTracker U() {
        Object object;
        if (this.aj != null) return this.aj;
        Object object2 = object = this.ak;
        synchronized (object2) {
            if (this.aj != null) return this.aj;
            this.aj = new SessionTracker(this);
            return this.aj;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public com.applovin.impl.sdk.v V() {
        Object object;
        if (this.al != null) return this.al;
        Object object2 = object = this.am;
        synchronized (object2) {
            if (this.al != null) return this.al;
            this.al = new com.applovin.impl.sdk.v(this);
            return this.al;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public ae W() {
        Object object;
        if (this.an != null) return this.an;
        Object object2 = object = this.ao;
        synchronized (object2) {
            if (this.an != null) return this.an;
            this.an = new ae(this);
            return this.an;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public com.applovin.impl.sdk.l X() {
        Object object;
        if (this.ar != null) return this.ar;
        Object object2 = object = this.as;
        synchronized (object2) {
            if (this.ar != null) return this.ar;
            this.ar = new com.applovin.impl.sdk.l(this);
            return this.ar;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public com.applovin.impl.sdk.utils.s Y() {
        Object object;
        if (this.at != null) return this.at;
        Object object2 = object = this.au;
        synchronized (object2) {
            if (this.at != null) return this.at;
            this.at = new com.applovin.impl.sdk.utils.s(this);
            return this.at;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public j Z() {
        Object object;
        if (this.av != null) return this.av;
        Object object2 = object = this.aw;
        synchronized (object2) {
            if (this.av != null) return this.av;
            this.av = new j(this);
            return this.av;
        }
    }

    public <T> T a(b<T> b2) {
        return this.H().a(b2);
    }

    public <T> T a(d<T> d2) {
        return this.b(d2, null);
    }

    public <T> T a(String string2, T t2, Class<?> class_, SharedPreferences sharedPreferences) {
        return e.a(string2, t2, class_, sharedPreferences);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a() {
        Object object;
        Object object2 = object = this.bk;
        synchronized (object2) {
            if (!this.bn && !this.bo) {
                this.b();
            }
            return;
        }
    }

    public void a(long l2) {
        this.O().a(l2);
    }

    public void a(SharedPreferences sharedPreferences) {
        this.N().a(sharedPreferences);
    }

    public void a(com.applovin.impl.mediation.a.f f2) {
        if (this.G().a()) {
            return;
        }
        List<String> list = this.b(a.a);
        if (list.size() > 0 && this.al().b().keySet().containsAll(list)) {
            this.F();
            if (com.applovin.impl.sdk.y.a()) {
                this.F().b("AppLovinSdk", "All required adapters initialized");
            }
            this.G().e();
            this.l();
        }
    }

    public <T> void a(d<T> d2, T t2) {
        this.N().a(d2, t2);
    }

    public <T> void a(d<T> d2, T t2, SharedPreferences sharedPreferences) {
        this.N().a(d2, t2, sharedPreferences);
    }

    public void a(final AppLovinSdk.SdkInitializationListener sdkInitializationListener) {
        if (this.d()) {
            if (sdkInitializationListener != null) {
                AppLovinSdkUtils.runOnUiThread((Runnable)new Runnable(){

                    public void run() {
                        sdkInitializationListener.onSdkInitialized(o.this.bx);
                    }
                });
                return;
            }
        } else {
            this.bv = sdkInitializationListener;
        }
    }

    public void a(AppLovinSdk appLovinSdk) {
        this.D = appLovinSdk;
    }

    public void a(String string2, AppLovinSdkSettings appLovinSdkSettings, Context context) {
        boolean bl;
        this.g = string2;
        this.i = System.currentTimeMillis();
        this.bn = true;
        this.n = appLovinSdkSettings;
        this.o = new i();
        this.p = new AppLovinTargetingDataImpl();
        this.bx = new SdkConfigurationImpl(null, this);
        c = context.getApplicationContext();
        if (context instanceof Activity) {
            this.h = new WeakReference((Object)((Activity)context));
        }
        if ("HSrCHRtOan6wp2kwOIGJC1RDtuSrF2mWVbio2aBcMHX9KF3iTJ1lLSzCKP1ZSo5yNolPNw1kCTtWpxELFF4ah1".equalsIgnoreCase(string2)) {
            this.j = true;
            b = this;
        } else if (a == null) {
            a = this;
        } else {
            com.applovin.impl.sdk.y.j("AppLovinSdk", "Multiple SDK instances detected");
        }
        StrictMode.ThreadPolicy threadPolicy = StrictMode.allowThreadDiskReads();
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.applovin.sdk.1", 0);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("com.applovin.sdk.");
        stringBuilder.append(w.a(string2));
        stringBuilder.append(".lisvib");
        this.m = bl = sharedPreferences.getBoolean(stringBuilder.toString(), false);
        if (!bl) {
            this.aE();
            this.aF();
        } else {
            w.a(new Runnable(){

                public void run() {
                    o.this.aF();
                }
            });
        }
        StrictMode.setThreadPolicy((StrictMode.ThreadPolicy)threadPolicy);
    }

    public <T> void a(String string2, T t2, SharedPreferences.Editor editor) {
        this.N().a(string2, t2, editor);
    }

    public void a(Map<String, List<?>> map) {
        this.ap().a(map);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    public void a(boolean bl) {
        Object object;
        Object object2 = object = this.bk;
        // MONITORENTER : object2
        this.bn = false;
        this.bo = bl;
        // MONITOREXIT : object2
        if (!bl) {
            return;
        }
        List<String> list = this.b(a.a);
        if (list.isEmpty()) {
            this.G().e();
            this.l();
            return;
        }
        long l2 = this.a(a.b);
        ac ac2 = new ac(this, true, "timeoutInitAdapters", new Runnable(){

            public void run() {
                if (o.this.G().a()) {
                    return;
                }
                o.this.F();
                if (com.applovin.impl.sdk.y.a()) {
                    o.this.F().b("AppLovinSdk", "Timing out adapters init...");
                }
                o.this.G().e();
                o.this.l();
            }
        });
        this.F();
        if (com.applovin.impl.sdk.y.a()) {
            com.applovin.impl.sdk.y y2 = this.F();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Waiting for required adapters to init: ");
            stringBuilder.append(list);
            stringBuilder.append(" - timing out in ");
            stringBuilder.append(l2);
            stringBuilder.append("ms...");
            y2.b("AppLovinSdk", stringBuilder.toString());
        }
        this.G().a(ac2, r.b.l, l2, true);
    }

    public boolean a(b<String> b2, MaxAdFormat maxAdFormat) {
        return this.c(b2).contains((Object)maxAdFormat);
    }

    public boolean a(MaxAdFormat maxAdFormat) {
        List<MaxAdFormat> list = this.bj;
        return list != null && list.size() > 0 && !this.bj.contains((Object)maxAdFormat);
    }

    public AppLovinSdk aA() {
        return this.D;
    }

    public boolean aB() {
        return this.bp;
    }

    public String aC() {
        return this.bu;
    }

    public AppLovinSdkConfiguration aD() {
        return this.bx;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public com.applovin.impl.b.a.b aa() {
        Object object;
        if (this.ax != null) return this.ax;
        Object object2 = object = this.ay;
        synchronized (object2) {
            if (this.ax != null) return this.ax;
            this.ax = new com.applovin.impl.b.a.b(this);
            return this.ax;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public com.applovin.impl.b.b.a ab() {
        Object object;
        if (this.az != null) return this.az;
        Object object2 = object = this.aA;
        synchronized (object2) {
            if (this.az != null) return this.az;
            this.az = new com.applovin.impl.b.b.a(this);
            return this.az;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public com.applovin.impl.a.a.a ac() {
        Object object;
        if (this.aB != null) return this.aB;
        Object object2 = object = this.aC;
        synchronized (object2) {
            if (this.aB != null) return this.aB;
            this.aB = new com.applovin.impl.a.a.a(this);
            return this.aB;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public com.applovin.impl.sdk.a.f ad() {
        Object object;
        if (this.aD != null) return this.aD;
        Object object2 = object = this.aE;
        synchronized (object2) {
            if (this.aD != null) return this.aD;
            this.aD = new com.applovin.impl.sdk.a.f(this);
            return this.aD;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public x ae() {
        Object object;
        if (this.aF != null) return this.aF;
        Object object2 = object = this.aG;
        synchronized (object2) {
            if (this.aF != null) return this.aF;
            this.aF = new x(this);
            return this.aF;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public ArrayService af() {
        Object object;
        if (this.aH != null) return this.aH;
        Object object2 = object = this.aI;
        synchronized (object2) {
            if (this.aH != null) return this.aH;
            this.aH = new ArrayService(this);
            return this.aH;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public s ag() {
        Object object;
        if (this.aJ != null) return this.aJ;
        Object object2 = object = this.aK;
        synchronized (object2) {
            if (this.aJ != null) return this.aJ;
            this.aJ = new s(this);
            return this.aJ;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public PostbackServiceImpl ah() {
        Object object;
        if (this.aL != null) return this.aL;
        Object object2 = object = this.aM;
        synchronized (object2) {
            if (this.aL != null) return this.aL;
            this.aL = new PostbackServiceImpl(this);
            return this.aL;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public k ai() {
        if (this.aN == null) {
            Object object;
            Object object2 = object = this.aO;
            synchronized (object2) {
                if (this.aN == null) {
                    boolean bl = Boolean.parseBoolean((String)((String)this.n.getExtraParameters().get((Object)"use_new_postback_manager")));
                    boolean bl2 = this.a(b.dq).booleanValue() || bl;
                    k k2 = bl2 ? new com.applovin.impl.sdk.network.g(this) : new com.applovin.impl.sdk.network.f(this);
                    this.aN = k2;
                }
            }
        }
        return this.aN;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public com.applovin.impl.sdk.f aj() {
        Object object;
        if (this.aP != null) return this.aP;
        Object object2 = object = this.aQ;
        synchronized (object2) {
            if (this.aP != null) return this.aP;
            this.aP = new com.applovin.impl.sdk.f(this);
            return this.aP;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public com.applovin.impl.mediation.f ak() {
        Object object;
        if (this.aR != null) return this.aR;
        Object object2 = object = this.aS;
        synchronized (object2) {
            if (this.aR != null) return this.aR;
            this.aR = new com.applovin.impl.mediation.f(this);
            return this.aR;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public com.applovin.impl.mediation.e al() {
        Object object;
        if (this.aT != null) return this.aT;
        Object object2 = object = this.aU;
        synchronized (object2) {
            if (this.aT != null) return this.aT;
            this.aT = new com.applovin.impl.mediation.e(this);
            return this.aT;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public MediationServiceImpl am() {
        Object object;
        if (this.aV != null) return this.aV;
        Object object2 = object = this.aW;
        synchronized (object2) {
            if (this.aV != null) return this.aV;
            this.aV = new MediationServiceImpl(this);
            return this.aV;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public com.applovin.mediation.hybridAds.d an() {
        Object object;
        if (this.aX != null) return this.aX;
        Object object2 = object = this.aY;
        synchronized (object2) {
            if (this.aX != null) return this.aX;
            this.aX = new com.applovin.mediation.hybridAds.d(this);
            return this.aX;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public com.applovin.impl.mediation.h ao() {
        Object object;
        if (this.aZ != null) return this.aZ;
        Object object2 = object = this.ba;
        synchronized (object2) {
            if (this.aZ != null) return this.aZ;
            this.aZ = new com.applovin.impl.mediation.h();
            return this.aZ;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public com.applovin.impl.mediation.debugger.b ap() {
        Object object;
        if (this.bb != null) return this.bb;
        Object object2 = object = this.bc;
        synchronized (object2) {
            if (this.bb != null) return this.bb;
            this.bb = new com.applovin.impl.mediation.debugger.b(this);
            return this.bb;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public z aq() {
        Object object;
        if (this.bd != null) return this.bd;
        Object object2 = object = this.be;
        synchronized (object2) {
            if (this.bd != null) return this.bd;
            this.bd = new z(this);
            return this.bd;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public com.applovin.impl.mediation.d ar() {
        Object object;
        if (this.bf != null) return this.bf;
        Object object2 = object = this.bg;
        synchronized (object2) {
            if (this.bf != null) return this.bf;
            this.bf = new com.applovin.impl.mediation.d(this);
            return this.bf;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public com.applovin.impl.mediation.debugger.ui.testmode.c as() {
        Object object;
        if (this.bh != null) return this.bh;
        Object object2 = object = this.bi;
        synchronized (object2) {
            if (this.bh != null) return this.bh;
            this.bh = new com.applovin.impl.mediation.debugger.ui.testmode.c(this);
            return this.bh;
        }
    }

    public Activity at() {
        Activity activity = o.a(o.au()).a();
        if (activity != null) {
            return activity;
        }
        return this.B();
    }

    public String ax() {
        return this.g;
    }

    public AppLovinSdkSettings ay() {
        return this.n;
    }

    public AppLovinUserSegment az() {
        return this.o;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public com.applovin.impl.sdk.network.d b(Context context) {
        Object object;
        if (this.ap != null) return this.ap;
        Object object2 = object = this.aq;
        synchronized (object2) {
            if (this.ap != null) return this.ap;
            this.ap = new com.applovin.impl.sdk.network.d(context);
            return this.ap;
        }
    }

    public <T> T b(d<T> d2, T t2) {
        return this.N().b(d2, t2);
    }

    public <T> T b(d<T> d2, T t2, SharedPreferences sharedPreferences) {
        return this.N().b(d2, t2, sharedPreferences);
    }

    public List<String> b(b<String> b2) {
        return this.H().b(b2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void b() {
        Object object;
        Object object2 = object = this.bk;
        synchronized (object2) {
            this.bn = true;
            this.G().d();
            this.aG();
            return;
        }
    }

    public <T> void b(d<T> d2) {
        this.N().a(d2);
    }

    public void b(final String string2) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Setting plugin version: ");
        stringBuilder.append(string2);
        com.applovin.impl.sdk.y.f("AppLovinSdk", stringBuilder.toString());
        if (w.b() && this.m) {
            w.a(new Runnable(){

                public void run() {
                    o.this.H().a(b.eo, string2);
                }
            });
            return;
        }
        this.H().a(b.eo, string2);
    }

    public List<MaxAdFormat> c(b<String> b2) {
        return this.H().c(b2);
    }

    public void c(final String string2) {
        this.F();
        if (com.applovin.impl.sdk.y.a()) {
            com.applovin.impl.sdk.y y2 = this.F();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Setting user id: ");
            stringBuilder.append(string2);
            y2.b("AppLovinSdk", stringBuilder.toString());
        }
        if (StringUtils.isValidString(string2) && string2.length() > w.a(8)) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Provided user id longer than supported (");
            stringBuilder.append(string2.length());
            stringBuilder.append(" bytes, ");
            stringBuilder.append(w.a(8));
            stringBuilder.append(" maximum)");
            com.applovin.impl.sdk.y.j("AppLovinSdk", stringBuilder.toString());
        }
        if (w.b() && this.m) {
            w.a(new Runnable(){

                public void run() {
                    o.this.P().a(string2);
                }
            });
            return;
        }
        this.P().a(string2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean c() {
        Object object;
        Object object2 = object = this.bk;
        synchronized (object2) {
            return this.bn;
        }
    }

    public void d(String string2) {
        this.q = string2;
        if (w.b() && this.m) {
            w.a(new Runnable(){

                public void run() {
                    o.this.b(d.O);
                }
            });
            return;
        }
        this.b(d.O);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean d() {
        Object object;
        Object object2 = object = this.bk;
        synchronized (object2) {
            return this.bo;
        }
    }

    public boolean e() {
        return this.j;
    }

    public boolean f() {
        return StringUtils.containsIgnoreCase(this.u(), "max");
    }

    public boolean g() {
        return w.b("com.unity3d.player.UnityPlayerActivity");
    }

    public boolean h() {
        Map<String, String> map = this.ay().getExtraParameters();
        if (!map.containsKey((Object)"eifc")) {
            return false;
        }
        boolean bl = "iOf8gUDWef".equals((Object)((String)map.get((Object)"eifc")));
        if (!bl) {
            com.applovin.impl.sdk.y.j("AppLovinSdk", "Invalid internal features code. Please contact your account manager to get the code.");
        }
        return bl;
    }

    public void i() {
        if (StringUtils.isValidString(this.bu)) {
            return;
        }
        final StackTraceElement[] arrstackTraceElement = Thread.currentThread().getStackTrace();
        if (w.b() && this.m) {
            w.a(new Runnable(){

                public void run() {
                    o.this.a(arrstackTraceElement);
                }
            });
            return;
        }
        this.a(arrstackTraceElement);
    }

    public void j() {
        int n2;
        String string2 = this.N().b(d.f, null);
        if (StringUtils.isValidString(string2) && AppLovinSdk.VERSION_CODE < (n2 = w.d(string2))) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Current version (");
            stringBuilder.append(AppLovinSdk.VERSION);
            stringBuilder.append(") is older than earlier installed version (");
            stringBuilder.append(string2);
            stringBuilder.append("), which may cause compatibility issues.");
            com.applovin.impl.sdk.y.j("AppLovinSdk", stringBuilder.toString());
        }
    }

    public void k() {
        this.X().a();
    }

    public void l() {
        if (this.aa().h() && this.aa().c() == c.a.b) {
            return;
        }
        final AppLovinSdk.SdkInitializationListener sdkInitializationListener = this.bv;
        if (sdkInitializationListener != null) {
            if (this.d()) {
                this.bv = null;
                this.bw = null;
                this.al().a(MaxAdapter.InitializationStatus.INITIALIZED_SUCCESS);
            } else {
                if (this.bw == sdkInitializationListener) {
                    return;
                }
                this.al().a(MaxAdapter.InitializationStatus.INITIALIZED_FAILURE);
                if (this.a(b.aq).booleanValue()) {
                    this.bv = null;
                } else {
                    this.bw = sdkInitializationListener;
                }
            }
            long l2 = Math.max((long)0L, (long)this.a(b.ar));
            AppLovinSdkUtils.runOnUiThreadDelayed((Runnable)new Runnable(){

                public void run() {
                    o.this.F();
                    if (com.applovin.impl.sdk.y.a()) {
                        o.this.F().b("AppLovinSdk", "Calling back publisher's initialization completion handler...");
                    }
                    sdkInitializationListener.onSdkInitialized(o.this.bx);
                }
            }, (long)l2);
        }
    }

    public void m() {
        com.applovin.impl.sdk.y.j("AppLovinSdk", "Resetting SDK state...");
        long l2 = this.J().b(f.i);
        this.H().c();
        this.H().a();
        this.J().a();
        this.J().b(f.i, l2 + 1L);
        if (this.bl.compareAndSet(true, false)) {
            this.b();
            return;
        }
        this.bl.set(true);
    }

    public void n() {
        this.a((Map<String, List<?>>)null);
    }

    public void o() {
        this.ac().c();
    }

    public long p() {
        if (this.k == 0L) {
            return -1L;
        }
        return System.currentTimeMillis() - this.k;
    }

    public String q() {
        return this.P().a();
    }

    public String r() {
        return this.P().b();
    }

    public String s() {
        return this.P().c();
    }

    public AppLovinTargetingDataImpl t() {
        return (AppLovinTargetingDataImpl)this.p;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("CoreSdk{sdkKey='");
        stringBuilder.append(this.g);
        stringBuilder.append('\'');
        stringBuilder.append(", enabled=");
        stringBuilder.append(this.bo);
        stringBuilder.append(", isFirstSession=");
        stringBuilder.append(this.bp);
        stringBuilder.append('}');
        return stringBuilder.toString();
    }

    public String u() {
        String string2 = this.a(d.O);
        if (StringUtils.isValidString(string2)) {
            return string2;
        }
        return this.q;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public AppLovinAdServiceImpl v() {
        Object object;
        if (this.r != null) return this.r;
        Object object2 = object = this.s;
        synchronized (object2) {
            if (this.r != null) return this.r;
            this.r = new AppLovinAdServiceImpl(this);
            return this.r;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public AppLovinNativeAdService w() {
        Object object;
        if (this.t != null) return this.t;
        Object object2 = object = this.u;
        synchronized (object2) {
            if (this.t != null) return this.t;
            this.t = new AppLovinNativeAdService(this);
            return this.t;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public EventServiceImpl x() {
        Object object;
        if (this.v != null) return this.v;
        Object object2 = object = this.w;
        synchronized (object2) {
            if (this.v != null) return this.v;
            this.v = new EventServiceImpl(this);
            return this.v;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public UserServiceImpl y() {
        Object object;
        if (this.x != null) return this.x;
        Object object2 = object = this.y;
        synchronized (object2) {
            if (this.x != null) return this.x;
            this.x = new UserServiceImpl(this);
            return this.x;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public AppLovinCFService z() {
        Object object;
        if (this.z != null) return this.z;
        Object object2 = object = this.A;
        synchronized (object2) {
            if (this.z != null) return this.z;
            this.z = new h(this);
            return this.z;
        }
    }

}

