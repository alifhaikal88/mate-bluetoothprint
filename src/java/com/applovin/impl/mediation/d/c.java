/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.graphics.Point
 *  com.applovin.impl.sdk.e.r
 *  com.applovin.impl.sdk.e.r$b
 *  com.applovin.impl.sdk.o
 *  com.applovin.mediation.MaxAdFormat
 *  com.applovin.mediation.adapter.MaxAdapter
 *  com.applovin.sdk.AppLovinSdkUtils
 *  com.applovin.sdk.AppLovinSdkUtils$Size
 *  java.lang.Class
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 *  java.lang.reflect.Method
 *  java.util.ArrayList
 *  java.util.Collection
 *  java.util.Iterator
 *  java.util.List
 *  java.util.Set
 *  java.util.TreeMap
 *  org.json.JSONArray
 *  org.json.JSONObject
 */
package com.applovin.impl.mediation.d;

import android.content.Context;
import android.graphics.Point;
import com.applovin.impl.mediation.a.a;
import com.applovin.impl.sdk.ad.e;
import com.applovin.impl.sdk.e.r;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.sdk.utils.h;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.adapter.MaxAdapter;
import com.applovin.sdk.AppLovinSdkUtils;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.TreeMap;
import org.json.JSONArray;
import org.json.JSONObject;

public class c {
    private static final TreeMap<String, String> a;
    private static final List<String> b;
    private static JSONArray c;
    private static final Object d;

    static {
        TreeMap treeMap;
        d = new Object();
        a = treeMap = new TreeMap();
        treeMap.put((Object)"com.applovin.mediation.adapters.AdColonyMediationAdapter", (Object)"AdColony");
        treeMap.put((Object)"com.applovin.mediation.adapters.AmazonMediationAdapter", (Object)"Amazon");
        treeMap.put((Object)"com.applovin.mediation.adapters.AmazonPublisherServicesMediationAdapter", (Object)"Amazon Publisher Services");
        treeMap.put((Object)"com.applovin.mediation.adapters.AmazonAdMarketplaceMediationAdapter", (Object)"Amazon Publisher Services");
        treeMap.put((Object)"com.applovin.mediation.adapters.AppLovinMediationAdapter", (Object)"AppLovin");
        treeMap.put((Object)"com.applovin.mediation.adapters.BidMachineMediationAdapter", (Object)"BidMachine");
        treeMap.put((Object)"com.applovin.mediation.adapters.ByteDanceMediationAdapter", (Object)"Pangle");
        treeMap.put((Object)"com.applovin.mediation.adapters.ChartboostMediationAdapter", (Object)"Chartboost");
        treeMap.put((Object)"com.applovin.mediation.adapters.CriteoMediationAdapter", (Object)"Criteo");
        treeMap.put((Object)"com.applovin.mediation.adapters.CSJMediationAdapter", (Object)"CSJ");
        treeMap.put((Object)"com.applovin.mediation.adapters.DataseatMediationAdapter", (Object)"Dataseat");
        treeMap.put((Object)"com.applovin.mediation.adapters.FacebookMediationAdapter", (Object)"Facebook");
        treeMap.put((Object)"com.applovin.mediation.adapters.GoogleMediationAdapter", (Object)"AdMob");
        treeMap.put((Object)"com.applovin.mediation.adapters.GoogleAdManagerMediationAdapter", (Object)"Google Ad Manager");
        treeMap.put((Object)"com.applovin.mediation.adapters.HyprMXMediationAdapter", (Object)"HyprMX");
        treeMap.put((Object)"com.applovin.mediation.adapters.InMobiMediationAdapter", (Object)"InMobi");
        treeMap.put((Object)"com.applovin.mediation.adapters.InneractiveMediationAdapter", (Object)"Fyber");
        treeMap.put((Object)"com.applovin.mediation.adapters.IronSourceMediationAdapter", (Object)"ironSource");
        treeMap.put((Object)"com.applovin.mediation.adapters.LineMediationAdapter", (Object)"LINE");
        treeMap.put((Object)"com.applovin.mediation.adapters.MaioMediationAdapter", (Object)"Maio");
        treeMap.put((Object)"com.applovin.mediation.adapters.MintegralMediationAdapter", (Object)"Mintegral");
        treeMap.put((Object)"com.applovin.mediation.adapters.MobileFuseMediationAdapter", (Object)"MobileFuse");
        treeMap.put((Object)"com.applovin.mediation.adapters.MyTargetMediationAdapter", (Object)"myTarget");
        treeMap.put((Object)"com.applovin.mediation.adapters.NendMediationAdapter", (Object)"Nend");
        treeMap.put((Object)"com.applovin.mediation.adapters.NimbusMediationAdapter", (Object)"Nimbus");
        treeMap.put((Object)"com.applovin.mediation.adapters.OguryMediationAdapter", (Object)"Ogury");
        treeMap.put((Object)"com.applovin.mediation.adapters.OguryPresageMediationAdapter", (Object)"Ogury Presage");
        treeMap.put((Object)"com.applovin.mediation.adapters.PangleMediationAdapter", (Object)"Pangle");
        treeMap.put((Object)"com.applovin.mediation.adapters.SayGamesMediationAdapter", (Object)"SayGames");
        treeMap.put((Object)"com.applovin.mediation.adapters.SmaatoMediationAdapter", (Object)"Smaato");
        treeMap.put((Object)"com.applovin.mediation.adapters.SnapMediationAdapter", (Object)"Snap");
        treeMap.put((Object)"com.applovin.mediation.adapters.TapjoyMediationAdapter", (Object)"Tapjoy");
        treeMap.put((Object)"com.applovin.mediation.adapters.TencentMediationAdapter", (Object)"Tencent");
        treeMap.put((Object)"com.applovin.mediation.adapters.TaboolaMediationAdapter", (Object)"Taboola");
        treeMap.put((Object)"com.applovin.mediation.adapters.UnityAdsMediationAdapter", (Object)"Unity Ads");
        treeMap.put((Object)"com.applovin.mediation.adapters.VerizonAdsMediationAdapter", (Object)"Verizon");
        treeMap.put((Object)"com.applovin.mediation.adapters.VerveMediationAdapter", (Object)"Verve");
        treeMap.put((Object)"com.applovin.mediation.adapters.VungleMediationAdapter", (Object)"Vungle");
        treeMap.put((Object)"com.applovin.mediation.adapters.YahooMediationAdapter", (Object)"Yahoo");
        treeMap.put((Object)"com.applovin.mediation.adapters.YandexMediationAdapter", (Object)"Yandex");
        b = new ArrayList((Collection)treeMap.keySet());
    }

    public static r.b a(MaxAdFormat maxAdFormat) {
        if (maxAdFormat == MaxAdFormat.INTERSTITIAL) {
            return r.b.p;
        }
        if (maxAdFormat == MaxAdFormat.APP_OPEN) {
            return r.b.q;
        }
        if (maxAdFormat == MaxAdFormat.REWARDED) {
            return r.b.r;
        }
        if (maxAdFormat == MaxAdFormat.REWARDED_INTERSTITIAL) {
            return r.b.s;
        }
        return r.b.o;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    public static AppLovinSdkUtils.Size a(int var0, MaxAdFormat var1_1, Context var2_2) {
        if (var0 >= 0) ** GOTO lbl4
        try {
            var0 = AppLovinSdkUtils.pxToDp((Context)var2_2, (int)h.b((Context)var2_2).x);
lbl4: // 2 sources:
            var3_3 = Class.forName((String)"com.google.android.gms.ads.AdSize");
            var4_4 = new Class[]{Context.class, Integer.TYPE};
            var5_5 = var3_3.getMethod("getCurrentOrientationAnchoredAdaptiveBannerAdSize", var4_4);
            var6_6 = var3_3.getMethod("getWidth", new Class[0]);
            var7_7 = var3_3.getMethod("getHeight", new Class[0]);
            var8_8 = new Object[]{var2_2, var0};
            var9_9 = var5_5.invoke(null, var8_8);
            return new AppLovinSdkUtils.Size(((Integer)var6_6.invoke(var9_9, new Object[0])).intValue(), ((Integer)var7_7.invoke(var9_9, new Object[0])).intValue());
        }
        catch (Throwable v0) {
            return var1_1.getSize();
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static JSONArray a(o o2) {
        if (c != null) {
            c.b(o2);
            return c;
        }
        c = new JSONArray();
        Iterator iterator = b.iterator();
        do {
            JSONObject jSONObject;
            Object object;
            if (!iterator.hasNext()) {
                return c;
            }
            String string2 = (String)iterator.next();
            MaxAdapter maxAdapter = c.b(string2, o2);
            if (maxAdapter == null) continue;
            jSONObject = new JSONObject();
            try {
                jSONObject.put("name", a.get((Object)string2));
                jSONObject.put("class", (Object)string2);
                jSONObject.put("sdk_version", (Object)maxAdapter.getSdkVersion());
                jSONObject.put("version", (Object)maxAdapter.getAdapterVersion());
            }
            catch (Throwable throwable) {}
            Object object2 = object = d;
            synchronized (object2) {
                c.put((Object)jSONObject);
            }
        } while (true);
    }

    public static JSONObject a(String string2, o o2) {
        JSONArray jSONArray = c.a(o2);
        for (int i2 = 0; i2 < jSONArray.length(); ++i2) {
            JSONObject jSONObject = JsonUtils.getJSONObject(jSONArray, i2, null);
            if (jSONObject == null || !string2.equals((Object)JsonUtils.getString(jSONObject, "class", null))) continue;
            return jSONObject;
        }
        return null;
    }

    public static boolean a(Object object) {
        return object instanceof e && StringUtils.isValidString(((e)object).Q());
    }

    /*
     * Exception decompiling
     */
    public static MaxAdapter b(String var0, o var1) {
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
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static void b(o o2) {
        int n2 = 0;
        while (n2 < c.length()) {
            MaxAdapter maxAdapter;
            String string2;
            JSONObject jSONObject = JsonUtils.getJSONObject(c, n2, null);
            String string3 = JsonUtils.getString(jSONObject, "class", "");
            if (!StringUtils.isValidString(JsonUtils.getString(jSONObject, "sdk_version", "")) && (maxAdapter = c.b(string3, o2)) != null && StringUtils.isValidString(string2 = maxAdapter.getSdkVersion())) {
                Object object;
                Object object2 = object = d;
                synchronized (object2) {
                    JsonUtils.putString(jSONObject, "sdk_version", string2);
                }
            }
            ++n2;
        }
        return;
    }

    public static boolean b(Object object) {
        return object instanceof a && "APPLOVIN".equals((Object)((a)object).ad());
    }
}

