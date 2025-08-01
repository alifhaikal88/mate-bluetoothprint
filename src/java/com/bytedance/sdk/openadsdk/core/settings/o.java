/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.BroadcastReceiver
 *  android.content.Context
 *  android.content.Intent
 *  android.content.IntentFilter
 *  android.content.SharedPreferences
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.os.SystemClock
 *  android.preference.PreferenceManager
 *  android.text.TextUtils
 *  android.util.Log
 *  com.bytedance.sdk.component.adexpress.a.b.a
 *  com.bytedance.sdk.component.adexpress.a.b.c
 *  com.bytedance.sdk.component.adexpress.c.b
 *  com.bytedance.sdk.component.g.h
 *  com.bytedance.sdk.component.utils.h
 *  com.bytedance.sdk.component.utils.i
 *  com.bytedance.sdk.component.utils.l
 *  com.bytedance.sdk.component.utils.o
 *  com.bytedance.sdk.openadsdk.ApmHelper
 *  com.bytedance.sdk.openadsdk.common.TTAdDislikeToast
 *  com.bytedance.sdk.openadsdk.core.f.a
 *  com.bytedance.sdk.openadsdk.core.h
 *  com.bytedance.sdk.openadsdk.core.l
 *  com.bytedance.sdk.openadsdk.core.o
 *  com.bytedance.sdk.openadsdk.core.settings.a
 *  com.bytedance.sdk.openadsdk.core.settings.b
 *  com.bytedance.sdk.openadsdk.core.settings.e
 *  com.bytedance.sdk.openadsdk.core.settings.f
 *  com.bytedance.sdk.openadsdk.core.settings.h
 *  com.bytedance.sdk.openadsdk.core.settings.i
 *  com.bytedance.sdk.openadsdk.core.settings.j
 *  com.bytedance.sdk.openadsdk.core.settings.l
 *  com.bytedance.sdk.openadsdk.core.settings.m
 *  com.bytedance.sdk.openadsdk.core.settings.m$a
 *  com.bytedance.sdk.openadsdk.multipro.aidl.a
 *  com.bytedance.sdk.openadsdk.utils.aa
 *  com.bytedance.sdk.openadsdk.utils.ac
 *  com.safedk.android.utils.Logger
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.IllegalStateException
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.lang.Throwable
 *  java.util.Arrays
 *  java.util.Collection
 *  java.util.Collections
 *  java.util.HashSet
 *  java.util.Iterator
 *  java.util.Map
 *  java.util.Set
 *  java.util.concurrent.ConcurrentHashMap
 *  java.util.concurrent.atomic.AtomicBoolean
 *  org.json.JSONArray
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.bytedance.sdk.openadsdk.core.settings;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.SystemClock;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.sdk.component.adexpress.a.b.c;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeToast;
import com.bytedance.sdk.openadsdk.core.h;
import com.bytedance.sdk.openadsdk.core.settings.b;
import com.bytedance.sdk.openadsdk.core.settings.d;
import com.bytedance.sdk.openadsdk.core.settings.e;
import com.bytedance.sdk.openadsdk.core.settings.f;
import com.bytedance.sdk.openadsdk.core.settings.i;
import com.bytedance.sdk.openadsdk.core.settings.j;
import com.bytedance.sdk.openadsdk.core.settings.l;
import com.bytedance.sdk.openadsdk.core.settings.m;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.sdk.openadsdk.utils.aa;
import com.bytedance.sdk.openadsdk.utils.ac;
import com.safedk.android.utils.Logger;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class o
implements e,
m.a {
    public static String a;
    public static String b;
    static final ConcurrentHashMap<String, Integer> c;
    private static final String e;
    private static final com.bytedance.sdk.component.g.h g;
    private static final j q;
    final d.b<ConcurrentHashMap<String, Integer>> d;
    private Set<String> f = Collections.synchronizedSet((Set)new HashSet());
    private final i h = new i();
    private final l i = new l();
    private final AtomicBoolean j = new AtomicBoolean(false);
    private volatile boolean k = false;
    private boolean l = false;
    private int m = 5000;
    private int n = 10;
    private boolean o;
    private com.bytedance.sdk.openadsdk.core.settings.h p;
    private final BroadcastReceiver r;
    private final Runnable s;
    private final Set<String> t;
    private final d.b<Set<String>> u;

    static {
        e = ac.n();
        g = new com.bytedance.sdk.component.g.h("TemplateReInitTask"){

            public void run() {
                c.a().g();
                c.a().b(false);
                com.bytedance.sdk.component.adexpress.a.b.a.b();
                c.a().b();
            }
        };
        a = "";
        b = "IABTCF_TCString";
        q = new j();
        c = new ConcurrentHashMap();
    }

    private o() {
        BroadcastReceiver broadcastReceiver;
        this.r = broadcastReceiver = new BroadcastReceiver(){
            private final Runnable b = new Runnable(){

                public void run() {
                    aa.b((com.bytedance.sdk.component.g.h)new com.bytedance.sdk.component.g.h("LoadLocalData"){

                        public void run() {
                            try {
                                o.this.b();
                            }
                            catch (Exception exception) {}
                        }
                    });
                }

            };

            public void onReceive(Context context, Intent intent) {
                Logger.d((String)"Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/core/settings/o$6;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
                this.safedk_o$6_onReceive_f713353ba113987ddf5ebc7ffe71183e(context, intent);
            }

            public void safedk_o$6_onReceive_f713353ba113987ddf5ebc7ffe71183e(Context context, final Intent intent) {
                if (intent == null) {
                    return;
                }
                aa.b((com.bytedance.sdk.component.g.h)new com.bytedance.sdk.component.g.h("setting_receiver"){

                    public void run() {
                        String string2 = intent.getAction();
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("onReceive: action=");
                        stringBuilder.append(string2);
                        com.bytedance.sdk.component.utils.l.b((String)"TTAD.SdkSettings", (String)stringBuilder.toString());
                        if ("_tryFetRemoDat".equals((Object)string2)) {
                            o.this.a(intent.getIntExtra("_source", 0), intent.getBooleanExtra("_force", false));
                            return;
                        }
                        if ("_dataChanged".equals((Object)string2)) {
                            com.bytedance.sdk.component.utils.h.a().removeCallbacks(6.this.b);
                            com.bytedance.sdk.component.utils.h.a().postDelayed(6.this.b, 10000L);
                        }
                    }
                });
            }

        };
        this.s = new Runnable(){

            public void run() {
                com.bytedance.sdk.component.utils.l.b((String)"TTAD.SdkSettings", (String)"auto fetch task active, try fetch remote data");
                o.this.d(2);
                o.this.aj();
            }
        };
        this.d = new d.b<ConcurrentHashMap<String, Integer>>(){

            /*
             * Enabled aggressive block sorting
             * Enabled unnecessary exception pruning
             * Enabled aggressive exception aggregation
             */
            public ConcurrentHashMap<String, Integer> a(String string2) {
                if (TextUtils.isEmpty((CharSequence)string2)) {
                    return o.c;
                }
                ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
                try {
                    JSONObject jSONObject = new JSONObject(string2);
                    Iterator iterator = jSONObject.keys();
                    while (iterator.hasNext()) {
                        String string3 = (String)iterator.next();
                        int n2 = jSONObject.optInt(string3, 100);
                        if (TextUtils.isEmpty((CharSequence)string3) || n2 < 0 || n2 > 100) continue;
                        concurrentHashMap.put((Object)string3, (Object)n2);
                    }
                    return concurrentHashMap;
                }
                catch (JSONException jSONException) {
                    Log.i((String)"TTAD.SdkSettings", (String)jSONException.getMessage());
                }
                return concurrentHashMap;
            }

            @Override
            public /* synthetic */ Object b(String string2) {
                return this.a(string2);
            }
        };
        this.t = new HashSet();
        this.u = new d.b<Set<String>>(){

            /*
             * Enabled aggressive block sorting
             * Enabled unnecessary exception pruning
             * Enabled aggressive exception aggregation
             */
            public Set<String> a(String string2) {
                HashSet hashSet;
                block6 : {
                    hashSet = new HashSet();
                    if (!TextUtils.isEmpty((CharSequence)string2)) {
                        JSONArray jSONArray;
                        try {
                            int n2;
                            JSONObject jSONObject = new JSONObject(string2);
                            int n3 = jSONObject.optInt("applog_count");
                            if (n3 >= 2 && n3 <= 100) {
                                o.this.n = n3;
                            }
                            if ((n2 = jSONObject.optInt("applog_interval")) >= 100 && n2 <= 30000) {
                                o.this.m = n2;
                            }
                            if ((jSONArray = jSONObject.getJSONArray("core_label_arr")) == null) break block6;
                        }
                        catch (JSONException jSONException) {
                            Log.i((String)"TTAD.SdkSettings", (String)jSONException.getMessage());
                            break block6;
                        }
                        for (int i2 = 0; i2 < jSONArray.length(); ++i2) {
                            String string3 = jSONArray.getString(i2);
                            if (TextUtils.isEmpty((CharSequence)string3)) continue;
                            hashSet.add((Object)string3);
                        }
                    }
                }
                if (hashSet.size() != 0) return hashSet;
                return new HashSet((Collection)Arrays.asList((Object[])new String[]{"click", "show", "insight_log", "mrc_show"}));
            }

            @Override
            public /* synthetic */ Object b(String string2) {
                return this.a(string2);
            }
        };
        try {
            Context context = com.bytedance.sdk.openadsdk.core.o.a();
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("_dataChanged");
            if (Build.VERSION.SDK_INT >= 33) {
                context.registerReceiver(broadcastReceiver, intentFilter, 4);
                return;
            }
            context.registerReceiver(broadcastReceiver, intentFilter);
            return;
        }
        catch (Exception exception) {
            com.bytedance.sdk.component.utils.l.c((String)"TTAD.SdkSettings", (String)"", (Throwable)exception);
            return;
        }
    }

    public static e ai() {
        if (com.bytedance.sdk.openadsdk.core.o.a() == null) {
            IllegalStateException illegalStateException = new IllegalStateException("context is null");
            Log.e((String)"Pangle", (String)"context is null", (Throwable)illegalStateException);
            ApmHelper.reportCustomError((String)"context is null", (String)"context is null", (Throwable)illegalStateException);
            return q;
        }
        return a.a;
    }

    public static void ak() {
        o.am();
    }

    private static void am() {
        Context context = com.bytedance.sdk.openadsdk.core.o.a();
        if (context != null) {
            try {
                Intent intent = new Intent();
                intent.setPackage(context.getPackageName());
                intent.setAction("_dataChanged");
                context.sendBroadcast(intent);
                return;
            }
            catch (Throwable throwable) {
                com.bytedance.sdk.component.utils.l.c((String)"TTAD.SdkSettings", (String)"", (Throwable)throwable);
            }
        }
    }

    private String an() {
        return this.i.a("force_language", "");
    }

    private int ao() {
        return this.i.a("coppa", -99);
    }

    private long ap() {
        l l2 = this.i;
        long l3 = 600000L;
        long l4 = l2.a("req_inter_min", l3);
        if (l4 >= 0L) {
            if (l4 > 86400000L) {
                return l3;
            }
            l3 = l4;
        }
        return l3;
    }

    private long aq() {
        return this.i.a("last_req_time", 0L);
    }

    private Set<String> ar() {
        return (Set)this.i.a("perf_con_applog_send", this.t, this.u);
    }

    public static int b(Context context) {
        SharedPreferences sharedPreferences;
        if (context != null && (sharedPreferences = o.d(context)) != null) {
            int n2 = sharedPreferences.getInt("IABTCF_CmpSdkID", Integer.MIN_VALUE);
            int n3 = sharedPreferences.getInt("IABTCF_CmpSdkVersion", Integer.MIN_VALUE);
            boolean bl = n2 != Integer.MIN_VALUE || n3 != Integer.MIN_VALUE;
            if (bl) {
                return sharedPreferences.getInt("IABTCF_gdprApplies", -1);
            }
        }
        return -2;
    }

    private static int b(boolean bl) {
        if (bl) {
            return 20;
        }
        return 5;
    }

    /*
     * Exception decompiling
     */
    private static void b(int var0, boolean var1) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Underrun type stack
        // org.benf.cfr.reader.b.a.c.e.a(StackSim.java:35)
        // org.benf.cfr.reader.b.b.af.a(OperationFactoryPop.java:20)
        // org.benf.cfr.reader.b.b.e.a(JVMInstr.java:315)
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:195)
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

    public static String c(Context context) {
        SharedPreferences sharedPreferences;
        if (context != null && (sharedPreferences = o.d(context)) != null) {
            return sharedPreferences.getString(b, "");
        }
        return "";
    }

    private static SharedPreferences d(Context context) {
        try {
            SharedPreferences sharedPreferences = PreferenceManager.getDefaultSharedPreferences((Context)context);
            return sharedPreferences;
        }
        catch (Exception exception) {
            return null;
        }
    }

    public String A() {
        return this.i.a("playableLoadH5Url", "");
    }

    public boolean A(String string2) {
        Set set = (Set)this.i.a("privacy_fields_allowed", (Object)Collections.emptySet(), d.b);
        if (set.isEmpty()) {
            int n2;
            int n3 = ac.p();
            if (n3 != (n2 = 1)) {
                if (n3 != 2 && n3 != 3) {
                    return false;
                }
                if (!"mcc".equals((Object)string2)) {
                    if ("mnc".equals((Object)string2)) {
                        return (boolean)n2;
                    }
                    n2 = 0;
                }
            }
            return (boolean)n2;
        }
        return set.contains((Object)string2);
    }

    public int B() {
        int n2 = this.i.a("fetch_tpl_timeout_ctrl", 3000);
        if (n2 <= 0) {
            return 3000;
        }
        return n2;
    }

    public int C() {
        int n2 = this.i.a("fetch_tpl_second", 0);
        if (n2 <= 0) {
            return 0;
        }
        return n2;
    }

    public void D() {
        String string2;
        if (Build.VERSION.SDK_INT >= 17 && !TextUtils.isEmpty((CharSequence)(string2 = this.an()))) {
            if (string2.equals((Object)"zh-Hant")) {
                com.bytedance.sdk.component.utils.i.a((Context)com.bytedance.sdk.openadsdk.core.o.a(), (String)"zh", (String)"tw");
            } else {
                com.bytedance.sdk.component.utils.i.a((Context)com.bytedance.sdk.openadsdk.core.o.a(), (String)string2, null);
            }
            try {
                TTAdDislikeToast.a();
                return;
            }
            catch (Throwable throwable) {
                com.bytedance.sdk.component.utils.l.e((String)"TTAD.SdkSettings", (String)throwable.getMessage());
            }
        }
    }

    public int E() {
        return this.i.a("disable_rotate_banner_on_dislike", Integer.MAX_VALUE);
    }

    public boolean F() {
        return this.i.b();
    }

    public String G() {
        return this.i.a("ads_url", "");
    }

    public String H() {
        return this.i.a("app_log_url", "");
    }

    public String I() {
        return this.i.a("apm_url", "");
    }

    public String J() {
        return this.i.a("policy_url", "");
    }

    public int K() {
        return this.i.a("ivrv_downward", 0);
    }

    public String L() {
        return this.i.a("dyn_draw_engine_url", e);
    }

    public String M() {
        return this.i.a("dc", "");
    }

    public int N() {
        return this.i.a("isGdprUser", -1);
    }

    public int O() {
        return this.i.a("vbtt", 5);
    }

    public boolean P() {
        int n2 = this.i.a("privacy_ad_enable", Integer.MAX_VALUE);
        if (n2 == 1) {
            return true;
        }
        if (n2 == 0) {
            return false;
        }
        int n3 = ac.p();
        return n3 == 1 || n3 == 2 || n3 == 3;
    }

    public int Q() {
        int n2 = this.i.a("privacy_personalized_ad", Integer.MAX_VALUE);
        if (n2 != Integer.MAX_VALUE) {
            return n2;
        }
        int n3 = ac.p();
        if (n3 != 1 && n3 != 2) {
            return n3 == 3;
        }
        return 2;
    }

    public boolean R() {
        return this.i.a("privacy_sladar_enable", Integer.MAX_VALUE) == 1;
    }

    public boolean S() {
        boolean bl = this.i.a("bus_con_sec_type", Integer.MAX_VALUE) != 0;
        Object[] arrobject = new Object[]{"secSdk type: ", bl};
        com.bytedance.sdk.component.utils.l.b((String)"TTAD.SdkSettings", (Object[])arrobject);
        return bl;
    }

    public boolean T() {
        return this.i.a("bus_con_dislike_report_raw", false);
    }

    public boolean U() {
        return this.i.a("privacy_debug_unlock", 1) != 0;
    }

    public boolean V() {
        return this.k;
    }

    public boolean W() {
        return this.i.a("global_rate", 1.0f) == 1.0f;
    }

    public boolean X() {
        return this.i.a("read_video_from_cache", 1) == 1;
    }

    public int Y() {
        int n2 = this.i.a("perf_con_webview_cache_count", 0);
        if (n2 < 0) {
            return 0;
        }
        return n2;
    }

    public int Z() {
        int n2 = this.i.a("perf_con_webview_preload_cache", 0);
        if (n2 < 0) {
            return 0;
        }
        if (n2 > 5) {
            return 5;
        }
        if (n2 > this.Y()) {
            n2 = this.Y();
        }
        return n2;
    }

    public int a(int n2) {
        return this.z((String)String.valueOf((int)n2)).F;
    }

    public int a(String string2) {
        if (string2 == null) {
            return 0;
        }
        return com.bytedance.sdk.openadsdk.core.o.d().z((String)string2).r;
    }

    public int a(String string2, boolean bl) {
        if (string2 == null) {
            return o.b(bl);
        }
        com.bytedance.sdk.openadsdk.core.settings.a a2 = this.z(string2);
        if (a2.x != -1) {
            return a2.x;
        }
        return o.b(bl);
    }

    /*
     * Exception decompiling
     */
    public void a() {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Underrun type stack
        // org.benf.cfr.reader.b.a.c.e.a(StackSim.java:35)
        // org.benf.cfr.reader.b.b.af.a(OperationFactoryPop.java:20)
        // org.benf.cfr.reader.b.b.e.a(JVMInstr.java:315)
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:195)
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

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    public void a(int var1_1, boolean var2_2) {
        if (!com.bytedance.sdk.openadsdk.core.l.e() && var1_1 != 1 && var1_1 != 2) {
            if (var2_2 == false) return;
            this.o = true;
            return;
        }
        try {
            if (TextUtils.isEmpty((CharSequence)h.b().d())) {
                return;
            }
            if (this.o) {
                this.o = false;
                if (!var2_2) {
                    var2_2 = true;
                }
            }
            var4_3 = this.aq();
            var6_4 = System.currentTimeMillis();
            var8_5 = this.ap();
        }
        catch (Throwable var3_7) {
            com.bytedance.sdk.component.utils.l.a((String)"TTAD.SdkSettings", (String)"load sdk settings error: ", (Throwable)var3_7);
            return;
        }
        var10_6 = var6_4 - var4_3;
        if (var2_2 || var10_6 >= var8_5) ** GOTO lbl23
        com.bytedance.sdk.openadsdk.core.f.a.a();
        return;
lbl23: // 1 sources:
        if (!m.a()) {
            o.b(var1_1, var2_2);
            return;
        }
        if (!this.j.compareAndSet(false, true)) {
            return;
        }
        aa.b((com.bytedance.sdk.component.g.h)new m((m.a)this, this.i, (d)this.h));
        com.bytedance.sdk.openadsdk.core.l.b().removeCallbacks(this.s);
    }

    public void a(long l2) {
        this.i.a().a("last_req_time", l2).a();
    }

    public void a(Context context) {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("_tryFetRemoDat");
        try {
            if (Build.VERSION.SDK_INT >= 33) {
                context.registerReceiver(this.r, intentFilter, 4);
            } else {
                context.registerReceiver(this.r, intentFilter);
            }
        }
        catch (Exception exception) {
            com.bytedance.sdk.component.utils.l.c((String)"TTAD.SdkSettings", (String)"", (Throwable)exception);
        }
        if (this.V()) {
            this.d(1);
            this.aj();
        }
    }

    public void a(JSONObject jSONObject, d.a a2) {
        if (jSONObject != null) {
            if (!jSONObject.has("dyn_draw_engine_url")) {
                return;
            }
            l l2 = this.i;
            String string2 = e;
            String string3 = l2.a("dyn_draw_engine_url", string2);
            String string4 = jSONObject.optString("dyn_draw_engine_url", string2);
            if (!(TextUtils.isEmpty((CharSequence)string3) || TextUtils.isEmpty((CharSequence)string4) || string4.equals((Object)string3))) {
                com.bytedance.sdk.openadsdk.core.l.b().postDelayed(new Runnable(){

                    public void run() {
                        aa.a((com.bytedance.sdk.component.g.h)g);
                    }
                }, 5000L);
            }
            a2.a("dyn_draw_engine_url", string4);
        }
    }

    public void a(boolean bl) {
        this.j.set(false);
        this.aj();
        if (bl) {
            o.am();
        }
    }

    /*
     * Exception decompiling
     */
    public String[] aa() {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl59.1 : ACONST_NULL : trying to set 1 previously set to 0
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

    public int ab() {
        return this.i.a("blank_detect_rate", 30);
    }

    public JSONObject ac() {
        return (JSONObject)this.i.a("video_cache_config", null, d.a);
    }

    public void ad() {
        this.l = true;
    }

    public boolean ae() {
        if (!com.bytedance.sdk.component.adexpress.c.b.a((Context)com.bytedance.sdk.openadsdk.core.o.a())) {
            return false;
        }
        return this.i.a("support_rtl", false);
    }

    public int af() {
        return this.i.a("bus_con_send_log_type", 1);
    }

    public boolean ag() {
        return this.i.a("perf_con_apm_native", Integer.MAX_VALUE) == 1;
    }

    public int ah() {
        return this.i.a("perf_con_thread_stack_size", 0);
    }

    void aj() {
        if (!m.a()) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.l.b().removeCallbacks(this.s);
        long l2 = this.ap();
        com.bytedance.sdk.openadsdk.core.l.b().postDelayed(this.s, l2);
    }

    public int b(int n2) {
        return this.z((String)String.valueOf((int)n2)).b;
    }

    public int b(String string2) {
        Integer n2;
        Map map = (Map)this.i.a("perf_con_stats_rate", c, this.d);
        if (map != null && (n2 = (Integer)map.get((Object)string2)) != null && n2 >= 0 && n2 <= 100) {
            return n2;
        }
        return 100;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void b() {
        o o2 = this;
        synchronized (o2) {
            com.bytedance.sdk.component.utils.l.b((String)"TTAD.SdkSettings", (String)"loadLocalData: ");
            long l2 = SystemClock.elapsedRealtime();
            boolean bl = !this.k;
            this.h.a(this.k);
            this.i.a(this.k);
            b.a((boolean)bl);
            h.b().d(this.ao());
            this.k = true;
            Object[] arrobject = new Object[]{"loadLocalData: finished, used", SystemClock.elapsedRealtime() - l2, "ms"};
            com.bytedance.sdk.component.utils.l.a((String)"TTAD.SdkSettings", (Object[])arrobject);
            if (bl) {
                com.bytedance.sdk.openadsdk.core.l.b().postDelayed(new Runnable(){

                    public void run() {
                        if (m.a()) {
                            o.this.d(1);
                            o.this.aj();
                            return;
                        }
                        com.bytedance.sdk.openadsdk.multipro.aidl.a.a().b();
                    }
                }, 1000L);
            }
            return;
        }
    }

    public void b(JSONObject jSONObject, d.a a2) {
        if (!jSONObject.has("is_gdpr_user")) {
            return;
        }
        int n2 = -1;
        int n3 = jSONObject.optInt("is_gdpr_user", n2);
        if (n3 == n2 || n3 == 1 || n3 == 0) {
            n2 = n3;
        }
        a2.a("isGdprUser", n2);
    }

    public int c(int n2) {
        return this.z((String)String.valueOf((int)n2)).i;
    }

    public String c() {
        return this.i.a("aes_key", "");
    }

    public boolean c(String string2) {
        return this.z((String)string2).c == 1;
    }

    public int d() {
        return this.i.a("max_tpl_cnts", 100);
    }

    public void d(int n2) {
        this.a(n2, false);
    }

    public boolean d(String string2) {
        return this.z((String)string2).B;
    }

    public JSONObject e() {
        return (JSONObject)this.i.a("digest", null, d.a);
    }

    public boolean e(String string2) {
        int n2 = this.z((String)string2).e;
        if (n2 != 1) {
            if (n2 != 2) {
                return false;
            }
            return com.bytedance.sdk.component.utils.o.c((Context)com.bytedance.sdk.openadsdk.core.o.a()) != 0;
        }
        return com.bytedance.sdk.component.utils.o.d((Context)com.bytedance.sdk.openadsdk.core.o.a());
    }

    public long f() {
        return this.i.a("data_time", 0L);
    }

    public boolean f(String string2) {
        return this.z((String)string2).g == 1;
    }

    public int g(String string2) {
        return this.z((String)string2).q;
    }

    public void g() {
        this.i.a().a("tt_sdk_settings").a("ab_test_param").a();
    }

    public boolean h() {
        int n2 = this.i.a("if_both_open", 0);
        boolean bl = false;
        if (n2 == 1) {
            bl = true;
        }
        return bl;
    }

    public boolean h(String string2) {
        if (string2 == null) {
            return true;
        }
        return this.z((String)string2).m == 1;
    }

    public int i(String string2) {
        if (string2 == null) {
            return 1500;
        }
        return this.z((String)string2).o;
    }

    public boolean i() {
        boolean bl = this.i.a("support_tnc", 1) == 0;
        return bl ^ true;
    }

    public int j(String string2) {
        return this.z((String)string2).k;
    }

    public String j() {
        return this.i.a("ab_test_version", "");
    }

    public int k() {
        return this.i.a("load_callback_strategy", 0);
    }

    /*
     * Exception decompiling
     */
    public boolean k(String var1) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl10.1 : ICONST_0 : trying to set 1 previously set to 0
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

    public int l(String string2) {
        return this.z((String)String.valueOf((Object)string2)).h;
    }

    public boolean l() {
        int n2 = this.i.a("support_mem_dynamic", 0);
        boolean bl = false;
        if (n2 == 1) {
            bl = true;
        }
        return bl;
    }

    public Set<String> m() {
        return this.ar();
    }

    public boolean m(String string2) {
        return this.l(string2) != 1;
    }

    public int n() {
        this.ar();
        return this.n;
    }

    public int n(String string2) {
        return this.z((String)string2).j;
    }

    public int o() {
        this.ar();
        return this.m;
    }

    public boolean o(String string2) {
        return this.z((String)string2).u == 0;
    }

    public boolean p() {
        return this.i.a("allow_blind_mode_request_ad", false);
    }

    public boolean p(String string2) {
        if (string2 == null) {
            return true;
        }
        if (DeviceUtils.g(com.bytedance.sdk.openadsdk.core.o.a()) == 0) {
            return true;
        }
        return this.z((String)string2).l == 1;
    }

    public int q(String string2) {
        return this.z((String)string2).s;
    }

    public boolean q() {
        return this.i.a("support_gzip", false);
    }

    public boolean r() {
        return this.i.a("ad_revenue_enable", false);
    }

    public boolean r(String string2) {
        return this.z((String)string2).t;
    }

    public int s() {
        return this.i.a("loadedCallbackOpportunity", 0);
    }

    public int s(String string2) {
        return this.z((String)string2).y;
    }

    public int t(String string2) {
        return this.z((String)string2).z;
    }

    public String t() {
        return this.i.a("ab_test_param", "");
    }

    public int u(String string2) {
        return this.z((String)string2).A;
    }

    public com.bytedance.sdk.openadsdk.core.settings.h u() {
        com.bytedance.sdk.openadsdk.core.settings.h h2;
        com.bytedance.sdk.openadsdk.core.settings.h h3 = this.p;
        if (h3 != null) {
            return h3;
        }
        this.p = h2 = (com.bytedance.sdk.openadsdk.core.settings.h)this.h.a("mediation_init_conf", (Object)com.bytedance.sdk.openadsdk.core.settings.h.a, (d.b)new d.b<com.bytedance.sdk.openadsdk.core.settings.h>(){

            public com.bytedance.sdk.openadsdk.core.settings.h a(String string2) {
                return new com.bytedance.sdk.openadsdk.core.settings.h(string2);
            }

            @Override
            public /* synthetic */ Object b(String string2) {
                return this.a(string2);
            }
        });
        return h2;
    }

    public boolean v() {
        return this.i.a("landingpage_new_style", -1) == 1;
    }

    public boolean v(String string2) {
        return this.z((String)string2).C;
    }

    public long w() {
        return this.i.a("duration", 10000L);
    }

    public boolean w(String string2) {
        return this.z((String)string2).D;
    }

    public int x() {
        return this.i.a("max", 50);
    }

    public int x(String string2) {
        return this.z((String)string2).E;
    }

    public String y() {
        return this.i.a("pyload_h5", null);
    }

    public boolean y(String string2) {
        return com.bytedance.sdk.openadsdk.core.o.d().z((String)string2).n == 1;
    }

    public com.bytedance.sdk.openadsdk.core.settings.a z(String string2) {
        return b.a((String)string2);
    }

    public f z() {
        return (f)this.i.a("insert_js_config", (Object)f.a, (d.b)new d.b<f>(){

            public f a(String string2) {
                return new f(string2);
            }

            @Override
            public /* synthetic */ Object b(String string2) {
                return this.a(string2);
            }
        });
    }

    private static final class a {
        static final o a = new o();
    }

}

