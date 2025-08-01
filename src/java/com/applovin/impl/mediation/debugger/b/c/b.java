/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.Context
 *  android.content.res.Resources
 *  android.os.Bundle
 *  android.text.TextUtils
 *  com.applovin.mediation.MaxAdFormat
 *  java.lang.Boolean
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.Comparable
 *  java.lang.Enum
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.lang.reflect.Method
 *  java.util.ArrayList
 *  java.util.Collections
 *  java.util.HashMap
 *  java.util.Iterator
 *  java.util.LinkedHashMap
 *  java.util.List
 *  java.util.Map
 *  org.json.JSONArray
 *  org.json.JSONObject
 */
package com.applovin.impl.mediation.debugger.b.c;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import com.applovin.communicator.AppLovinCommunicator;
import com.applovin.communicator.AppLovinCommunicatorMessage;
import com.applovin.communicator.AppLovinCommunicatorSubscriber;
import com.applovin.impl.mediation.d.c;
import com.applovin.impl.mediation.e;
import com.applovin.impl.sdk.l;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.w;
import com.applovin.impl.sdk.y;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.adapter.MaxAdViewAdapter;
import com.applovin.mediation.adapter.MaxAdapter;
import com.applovin.mediation.adapter.MaxAppOpenAdapter;
import com.applovin.mediation.adapter.MaxInterstitialAdapter;
import com.applovin.mediation.adapter.MaxNativeAdAdapter;
import com.applovin.mediation.adapter.MaxRewardedAdapter;
import com.applovin.mediation.adapter.MaxRewardedInterstitialAdapter;
import com.applovin.mediation.adapter.listeners.MaxNativeAdAdapterListener;
import com.applovin.mediation.adapter.parameters.MaxAdapterResponseParameters;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

public class b
implements AppLovinCommunicatorSubscriber,
Comparable<b> {
    private final boolean A;
    private final boolean B;
    private final String C;
    private final Map<MaxAdFormat, com.applovin.impl.mediation.debugger.a.b> D;
    private final o a;
    private final a b;
    private int c;
    private final boolean d;
    private final boolean e;
    private final boolean f;
    private final boolean g;
    private final boolean h;
    private final boolean i;
    private final boolean j;
    private final boolean k;
    private final boolean l;
    private final boolean m;
    private final String n;
    private final String o;
    private final String p;
    private String q;
    private final String r;
    private final String s;
    private final String t;
    private final int u;
    private final List<MaxAdFormat> v;
    private final List<com.applovin.impl.mediation.debugger.b.c.c> w;
    private final List<com.applovin.impl.mediation.debugger.b.c.a> x;
    private final List<String> y;
    private final Map<MaxAdFormat, String> z;

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    public b(JSONObject jSONObject, o o2) {
        JSONObject jSONObject2;
        String string3;
        String string2;
        boolean bl2;
        boolean bl;
        this.a = o2;
        this.n = JsonUtils.getString(jSONObject, "name", "");
        this.o = JsonUtils.getString(jSONObject, "display_name", "");
        this.p = JsonUtils.getString(jSONObject, "adapter_class", "");
        this.s = JsonUtils.getString(jSONObject, "latest_adapter_version", "");
        this.y = this.a(jSONObject);
        Boolean bl3 = false;
        this.j = JsonUtils.getBoolean(jSONObject, "hide_if_missing", bl3);
        JSONObject jSONObject3 = JsonUtils.getJSONObject(jSONObject, "configuration", new JSONObject());
        this.w = this.a(jSONObject3, o2);
        this.m = JsonUtils.getBoolean(jSONObject3, "java_8_required", bl3);
        this.A = JsonUtils.getBoolean(jSONObject3, "hide_initialization_status", bl3);
        JSONObject jSONObject4 = JsonUtils.getJSONObject(jSONObject3, "test_mode", new JSONObject());
        this.l = JsonUtils.getBoolean(jSONObject4, "false_coppa_required", bl3);
        JSONObject jSONObject5 = JsonUtils.getJSONObject(jSONObject4, "network_names", null);
        if (jSONObject5 == null || jSONObject5.length() <= 0) {
            this.z = null;
        } else {
            HashMap hashMap = new HashMap(jSONObject5.length());
            Iterator iterator = jSONObject5.keys();
            while (iterator.hasNext()) {
                String string4 = (String)iterator.next();
                MaxAdFormat maxAdFormat = MaxAdFormat.formatFromString((String)string4);
                String string5 = JsonUtils.getString(jSONObject5, string4, null);
                if (maxAdFormat == null || TextUtils.isEmpty((CharSequence)string5)) continue;
                hashMap.put((Object)maxAdFormat, (Object)string5);
            }
            this.z = hashMap;
        }
        JSONObject jSONObject6 = JsonUtils.getJSONObject(jSONObject, "test_mode", new JSONObject());
        this.h = JsonUtils.getBoolean(jSONObject6, "supported", true);
        this.i = JsonUtils.getBoolean(jSONObject, "test_mode_requires_init", bl3);
        this.t = JsonUtils.getString(jSONObject6, "message", null);
        List list = JsonUtils.getList(jSONObject, "existence_classes", null);
        this.d = list != null ? w.a((List<String>)list) : w.b(JsonUtils.getString(jSONObject, "existence_class", ""));
        List<MaxAdFormat> list2 = Collections.emptyList();
        MaxAdapter maxAdapter = c.b(this.p, o2);
        if (maxAdapter != null) {
            boolean bl4;
            List<MaxAdFormat> list3;
            block18 : {
                String string7;
                String string6;
                void var33_26;
                block19 : {
                    this.e = true;
                    string7 = maxAdapter.getAdapterVersion();
                    try {
                        string6 = maxAdapter.getSdkVersion() != null ? maxAdapter.getSdkVersion() : "";
                    }
                    catch (Throwable throwable) {
                        string6 = "";
                        break block19;
                    }
                    try {
                        list2 = this.a(maxAdapter);
                        boolean bl5 = maxAdapter.isBeta();
                        string2 = string6;
                        string3 = string7;
                        list3 = list2;
                        bl4 = bl5;
                        break block18;
                    }
                    catch (Throwable throwable) {
                        break block19;
                    }
                    catch (Throwable throwable) {
                        string6 = string7 = "";
                    }
                }
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Failed to load adapter for network ");
                stringBuilder.append(this.n);
                stringBuilder.append(". Please check that you have a compatible network SDK integrated. Error: ");
                stringBuilder.append((Object)var33_26);
                y.j("MediatedNetwork", stringBuilder.toString());
                string2 = string6;
                string3 = string7;
                list3 = list2;
                bl4 = false;
            }
            try {
                Class class_ = Class.forName((String)this.p);
                bl = class_.getMethod("loadNativeAd", new Class[]{MaxAdapterResponseParameters.class, Activity.class, MaxNativeAdAdapterListener.class}).getDeclaringClass().equals((Object)class_);
                bl2 = bl4;
                list2 = list3;
            }
            catch (Throwable throwable) {
                o2.F();
                if (y.a()) {
                    o2.F().b("MediatedNetwork", "Failed to check if adapter overrides MaxNativeAdAdapter", throwable);
                }
                bl2 = bl4;
                list2 = list3;
                bl = false;
            }
        } else {
            this.e = false;
            string2 = string3 = "";
            bl = false;
            bl2 = false;
        }
        this.r = string3;
        this.q = string2;
        this.v = list2;
        this.k = bl;
        this.x = this.a(jSONObject3, string3, o2);
        this.g = w.b(JsonUtils.getString(JsonUtils.getJSONObject(jSONObject, "alternative_network", null), "adapter_class", ""));
        this.b = this.D();
        boolean bl6 = !string3.equals((Object)this.s) && !bl2;
        this.f = bl6;
        Context context = o.au();
        int n2 = this.n.lastIndexOf("_");
        String string8 = n2 != -1 ? this.n.toLowerCase().substring(0, n2) : this.n.toLowerCase();
        Resources resources = context.getResources();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("applovin_ic_mediation_");
        stringBuilder.append(string8);
        this.u = resources.getIdentifier(stringBuilder.toString(), "drawable", context.getPackageName());
        this.c = MaxAdapter.InitializationStatus.NOT_INITIALIZED.getCode();
        AppLovinCommunicator.getInstance(context).subscribe((AppLovinCommunicatorSubscriber)this, "adapter_initialization_status");
        LinkedHashMap<String, Integer> linkedHashMap = o2.al().b();
        if (linkedHashMap.containsKey((Object)this.p)) {
            this.c = (Integer)linkedHashMap.get((Object)this.p);
        }
        if ((jSONObject2 = JsonUtils.getJSONObject(jSONObject3, "amazon_marketplace", null)) == null || !this.d) {
            this.B = false;
            this.C = null;
            this.D = null;
            return;
        }
        this.B = true;
        this.C = JsonUtils.getString(jSONObject2, "test_mode_app_id", null);
        JSONObject jSONObject7 = JsonUtils.getJSONObject(jSONObject2, "test_mode_slot_ids", new JSONObject());
        HashMap hashMap = new HashMap(jSONObject7.length());
        Iterator iterator = jSONObject7.keys();
        do {
            String string9;
            if (!iterator.hasNext()) {
                this.D = hashMap;
                return;
            }
            String string10 = (String)iterator.next();
            MaxAdFormat maxAdFormat = MaxAdFormat.formatFromString((String)string10);
            JSONObject jSONObject8 = JsonUtils.getJSONObject(jSONObject7, string10, null);
            if (maxAdFormat == null || jSONObject8 == null || (string9 = JsonUtils.getString(jSONObject8, "uuid", null)) == null) continue;
            hashMap.put((Object)maxAdFormat, (Object)new com.applovin.impl.mediation.debugger.a.b(string9, jSONObject8, maxAdFormat));
        } while (true);
    }

    private a D() {
        a a2 = this.d ? (this.e ? a.d : (this.g ? a.a : a.b)) : (this.e ? a.b : a.a);
        if (a2 == a.a) {
            return a2;
        }
        Iterator iterator = this.w.iterator();
        while (iterator.hasNext()) {
            if (((com.applovin.impl.mediation.debugger.b.c.c)iterator.next()).c()) continue;
            return a.c;
        }
        Iterator iterator2 = this.x.iterator();
        while (iterator2.hasNext()) {
            if (((com.applovin.impl.mediation.debugger.b.c.a)iterator2.next()).c()) continue;
            return a.c;
        }
        if (this.m && !o.aw()) {
            a2 = a.c;
        }
        return a2;
    }

    private List<MaxAdFormat> a(MaxAdapter maxAdapter) {
        ArrayList arrayList = new ArrayList(5);
        if (maxAdapter instanceof MaxInterstitialAdapter) {
            arrayList.add((Object)MaxAdFormat.INTERSTITIAL);
        }
        if (maxAdapter instanceof MaxAppOpenAdapter) {
            arrayList.add((Object)MaxAdFormat.APP_OPEN);
        }
        if (maxAdapter instanceof MaxRewardedAdapter) {
            arrayList.add((Object)MaxAdFormat.REWARDED);
        }
        if (maxAdapter instanceof MaxRewardedInterstitialAdapter) {
            arrayList.add((Object)MaxAdFormat.REWARDED_INTERSTITIAL);
        }
        if (maxAdapter instanceof MaxAdViewAdapter) {
            arrayList.add((Object)MaxAdFormat.BANNER);
            arrayList.add((Object)MaxAdFormat.LEADER);
            arrayList.add((Object)MaxAdFormat.MREC);
        }
        if (maxAdapter instanceof MaxNativeAdAdapter) {
            arrayList.add((Object)MaxAdFormat.NATIVE);
        }
        return arrayList;
    }

    private List<String> a(JSONObject jSONObject) {
        return JsonUtils.optList(JsonUtils.getJSONArray(jSONObject, "supported_regions", null), null);
    }

    /*
     * Exception decompiling
     */
    private List<com.applovin.impl.mediation.debugger.b.c.c> a(JSONObject var1, o var2) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl34 : ALOAD : trying to set 1 previously set to 0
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

    private List<com.applovin.impl.mediation.debugger.b.c.a> a(JSONObject jSONObject, String string2, o o2) {
        JSONArray jSONArray = JsonUtils.getJSONArray(jSONObject, "dependencies", new JSONArray());
        JSONArray jSONArray2 = JsonUtils.getJSONArray(jSONObject, "dependencies_v2", new JSONArray());
        ArrayList arrayList = new ArrayList(jSONArray.length() + jSONArray2.length());
        int n2 = 0;
        do {
            int n3 = jSONArray.length();
            if (n2 >= n3) break;
            JSONObject jSONObject2 = JsonUtils.getJSONObject(jSONArray, n2, null);
            if (jSONObject2 != null) {
                arrayList.add((Object)new com.applovin.impl.mediation.debugger.b.c.a(jSONObject2, o2));
            }
            ++n2;
        } while (true);
        for (int i2 = 0; i2 < jSONArray2.length(); ++i2) {
            JSONObject jSONObject3 = JsonUtils.getJSONObject(jSONArray2, i2, null);
            if (jSONObject3 == null || !com.applovin.impl.mediation.debugger.b.c.a.a(string2, JsonUtils.getString(jSONObject3, "min_adapter_version", null), JsonUtils.getString(jSONObject3, "max_adapter_version", null))) continue;
            arrayList.add((Object)new com.applovin.impl.mediation.debugger.b.c.a(jSONObject3, o2));
        }
        return arrayList;
    }

    public boolean A() {
        return this.B;
    }

    public String B() {
        return this.C;
    }

    public Map<MaxAdFormat, com.applovin.impl.mediation.debugger.a.b> C() {
        return this.D;
    }

    public int a(b b2) {
        return this.o.compareToIgnoreCase(b2.o);
    }

    public a a() {
        return this.b;
    }

    public int b() {
        return this.c;
    }

    public b c() {
        if (!this.h) {
            return b.a;
        }
        if (!(this.b == a.d || this.b == a.b && this.d() && this.e())) {
            return b.b;
        }
        if (!this.a.as().a()) {
            return b.d;
        }
        if (this.i && (this.c == MaxAdapter.InitializationStatus.INITIALIZED_FAILURE.getCode() || this.c == MaxAdapter.InitializationStatus.INITIALIZING.getCode())) {
            return b.c;
        }
        return b.e;
    }

    public /* synthetic */ int compareTo(Object object) {
        return this.a((b)object);
    }

    public boolean d() {
        return this.d;
    }

    public boolean e() {
        return this.e;
    }

    public boolean f() {
        return this.f;
    }

    public boolean g() {
        return this.b == a.a && this.j;
    }

    @Override
    public String getCommunicatorId() {
        return "MediatedNetwork";
    }

    public String h() {
        return this.n;
    }

    public String i() {
        return this.o;
    }

    public String j() {
        return this.q;
    }

    public String k() {
        return this.r;
    }

    public String l() {
        return this.s;
    }

    public String m() {
        return this.p;
    }

    public List<String> n() {
        return this.y;
    }

    public int o() {
        return this.u;
    }

    @Override
    public void onMessageReceived(AppLovinCommunicatorMessage appLovinCommunicatorMessage) {
        String string2 = appLovinCommunicatorMessage.getMessageData().getString("adapter_class", "");
        if (this.p.equals((Object)string2)) {
            this.c = appLovinCommunicatorMessage.getMessageData().getInt("init_status", 0);
            MaxAdapter maxAdapter = c.b(string2, this.a);
            if (maxAdapter != null && !this.q.equals((Object)maxAdapter.getSdkVersion())) {
                this.q = maxAdapter.getSdkVersion();
                this.a.X().b(this.q, string2);
            }
        }
    }

    public List<MaxAdFormat> p() {
        return this.v;
    }

    public boolean q() {
        return this.k;
    }

    public List<com.applovin.impl.mediation.debugger.b.c.c> r() {
        return this.w;
    }

    public List<com.applovin.impl.mediation.debugger.b.c.a> s() {
        return this.x;
    }

    public boolean t() {
        return this.m;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("MediatedNetwork{name=");
        stringBuilder.append(this.n);
        stringBuilder.append(", displayName=");
        stringBuilder.append(this.o);
        stringBuilder.append(", sdkAvailable=");
        stringBuilder.append(this.d);
        stringBuilder.append(", sdkVersion=");
        stringBuilder.append(this.q);
        stringBuilder.append(", adapterAvailable=");
        stringBuilder.append(this.e);
        stringBuilder.append(", adapterVersion=");
        stringBuilder.append(this.r);
        stringBuilder.append("}");
        return stringBuilder.toString();
    }

    public boolean u() {
        return this.A;
    }

    public Map<MaxAdFormat, String> v() {
        return this.z;
    }

    public String w() {
        return this.t;
    }

    public boolean x() {
        return this.l;
    }

    public final o y() {
        return this.a;
    }

    public final String z() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("\n---------- ");
        stringBuilder.append(this.n);
        stringBuilder.append(" ----------");
        stringBuilder.append("\nStatus  - ");
        stringBuilder.append(this.b.a());
        stringBuilder.append("\nSDK     - ");
        boolean bl = this.d;
        String string2 = "UNAVAILABLE";
        String string3 = bl && !TextUtils.isEmpty((CharSequence)this.q) ? this.q : string2;
        stringBuilder.append(string3);
        stringBuilder.append("\nAdapter - ");
        if (this.e && !TextUtils.isEmpty((CharSequence)this.r)) {
            string2 = this.r;
        }
        stringBuilder.append(string2);
        for (com.applovin.impl.mediation.debugger.b.c.c c2 : this.r()) {
            if (c2.c()) continue;
            stringBuilder.append("\n* MISSING ");
            stringBuilder.append(c2.a());
            stringBuilder.append(": ");
            stringBuilder.append(c2.b());
        }
        for (com.applovin.impl.mediation.debugger.b.c.a a2 : this.s()) {
            if (a2.c()) continue;
            stringBuilder.append("\n* MISSING ");
            stringBuilder.append(a2.a());
            stringBuilder.append(": ");
            stringBuilder.append(a2.b());
        }
        return stringBuilder.toString();
    }

    public static final class a
    extends Enum<a> {
        public static final /* enum */ a a;
        public static final /* enum */ a b;
        public static final /* enum */ a c;
        public static final /* enum */ a d;
        private static final /* synthetic */ a[] f;
        private final String e;

        static {
            a a2;
            a a3;
            a a4;
            a a5;
            a = a5 = new a("MISSING");
            b = a4 = new a("INCOMPLETE INTEGRATION");
            c = a3 = new a("INVALID INTEGRATION");
            d = a2 = new a("COMPLETE");
            f = new a[]{a5, a4, a3, a2};
        }

        private a(String string3) {
            this.e = string3;
        }

        private String a() {
            return this.e;
        }

        public static a valueOf(String string2) {
            return (a)Enum.valueOf(a.class, (String)string2);
        }

        public static a[] values() {
            return (a[])f.clone();
        }
    }

    public static final class b
    extends Enum<b> {
        public static final /* enum */ b a;
        public static final /* enum */ b b;
        public static final /* enum */ b c;
        public static final /* enum */ b d;
        public static final /* enum */ b e;
        private static final /* synthetic */ b[] i;
        private final String f;
        private final int g;
        private final String h;

        static {
            b b2;
            b b3;
            b b4;
            b b5;
            b b6;
            a = b5 = new b("Not Supported", -65536, "This network does not support test mode.");
            b = b3 = new b("Invalid Integration", -65536, "Please address all the integration issue(s) marked in red above.");
            c = b2 = new b("Not Initialized", -65536, "Please configure this network in your MAX dashboard.");
            d = b6 = new b("Enable", -16776961, "Please re-launch the app to enable test ads.");
            e = b4 = new b("", -16776961, "");
            i = new b[]{b5, b3, b2, b6, b4};
        }

        private b(String string3, int n3, String string4) {
            this.f = string3;
            this.g = n3;
            this.h = string4;
        }

        public static b valueOf(String string2) {
            return (b)Enum.valueOf(b.class, (String)string2);
        }

        public static b[] values() {
            return (b[])i.clone();
        }

        public String a() {
            return this.f;
        }

        public int b() {
            return this.g;
        }

        public String c() {
            return this.h;
        }
    }

}

