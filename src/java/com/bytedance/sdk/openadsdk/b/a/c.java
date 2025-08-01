/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.telephony.TelephonyManager
 *  android.text.TextUtils
 *  com.bytedance.JProtect
 *  com.bytedance.sdk.component.utils.l
 *  com.bytedance.sdk.openadsdk.b.a
 *  com.bytedance.sdk.openadsdk.b.f
 *  com.bytedance.sdk.openadsdk.core.model.q
 *  com.bytedance.sdk.openadsdk.core.o
 *  com.bytedance.sdk.openadsdk.utils.ac
 *  com.bytedance.sdk.openadsdk.utils.t
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.lang.Throwable
 *  java.text.SimpleDateFormat
 *  java.util.ArrayList
 *  java.util.Date
 *  java.util.Iterator
 *  java.util.List
 *  java.util.TimeZone
 *  org.json.JSONArray
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.bytedance.sdk.openadsdk.b.a;

import android.content.Context;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.bytedance.JProtect;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.openadsdk.b.a;
import com.bytedance.sdk.openadsdk.b.f;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.sdk.openadsdk.utils.ac;
import com.bytedance.sdk.openadsdk.utils.t;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.TimeZone;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class c {
    private long a;
    private int b;
    private final Context c = o.a();
    private final boolean d = this.b();
    private final String e = this.d();

    private String a(int n2) {
        String string2 = "mdpi";
        if (n2 != 120) {
            if (n2 != 160) {
                if (n2 != 240) {
                    if (n2 != 320) {
                        if (n2 != 480) {
                            if (n2 != 640) {
                                return string2;
                            }
                            return "xxxhdpi";
                        }
                        return "xxhdpi";
                    }
                    return "xhdpi";
                }
                return "hdpi";
            }
        } else {
            string2 = "ldpi";
        }
        return string2;
    }

    private String a(Context context) {
        String string2;
        TelephonyManager telephonyManager;
        block3 : {
            string2 = "";
            try {
                telephonyManager = (TelephonyManager)context.getSystemService("phone");
                if (telephonyManager != null) break block3;
                return string2;
            }
            catch (Throwable throwable) {}
        }
        string2 = telephonyManager.getSimOperator();
        return string2;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    private void a(a var1_1, boolean var2_2) {
        if (var1_1 == null) {
            return;
        }
        if (!var2_2) ** GOTO lbl7
        try {
            block5 : {
                var5_3 = var1_1.c().optJSONObject("params");
                break block5;
lbl7: // 1 sources:
                var5_3 = var1_1.c();
            }
            var6_4 = var5_3.optString("log_extra", "");
            var7_5 = q.a((String)var6_4);
            var9_6 = q.d((String)var6_4);
            if (var7_5 == 0L) {
                var7_5 = this.a;
            }
            this.a = var7_5;
            if (var9_6 == 0) {
                var9_6 = this.b;
            }
            this.b = var9_6;
            return;
        }
        catch (Exception var3_7) {
            var4_8 = new Object[]{"getInfoFromLogExtra exception", var3_7.getMessage()};
            l.d((String)"AdLogParamsGenerate", (Object[])var4_8);
            return;
        }
    }

    /*
     * Exception decompiling
     */
    private boolean b() {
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

    private int c() {
        int n2 = TimeZone.getDefault().getRawOffset() / 3600000;
        if (n2 < -12) {
            n2 = -12;
        }
        if (n2 > 12) {
            n2 = 12;
        }
        return n2;
    }

    private String d() {
        if (DeviceUtils.b(this.c)) {
            return "tv";
        }
        if (DeviceUtils.a(this.c)) {
            return "android_pad";
        }
        return "android";
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @JProtect
    private String e() {
        StringBuilder stringBuilder = new StringBuilder();
        try {
            block9 : {
                String string2;
                block7 : {
                    block8 : {
                        block6 : {
                            if (!t.e()) break block6;
                            string2 = "MIUI-";
                            break block7;
                        }
                        if (!t.b()) break block8;
                        string2 = "FLYME-";
                        break block7;
                    }
                    String string3 = t.n();
                    if (t.a((String)string3)) {
                        stringBuilder.append("EMUI-");
                    }
                    if (TextUtils.isEmpty((CharSequence)string3)) break block9;
                    stringBuilder.append(string3);
                    string2 = "-";
                }
                stringBuilder.append(string2);
            }
            stringBuilder.append(Build.VERSION.INCREMENTAL);
            return stringBuilder.toString();
        }
        catch (Throwable throwable) {}
        return stringBuilder.toString();
    }

    public String a(List<a> list) {
        String string2 = list.size() > 0 && list.get(0) != null && ((a)list.get(0)).c() != null ? ((a)list.get(0)).c().optString("app_log_url") : "";
        return ac.e((String)string2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public List<a> a(List<a> list, boolean bl) {
        ArrayList arrayList = new ArrayList();
        Iterator iterator = list.iterator();
        while (iterator.hasNext()) {
            a a2 = (a)iterator.next();
            try {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = a2.c();
                jSONObject.putOpt("event", (Object)jSONObject2.optString("label"));
                long l2 = jSONObject2.optLong("event_ts", System.currentTimeMillis());
                jSONObject.putOpt("local_time_ms", (Object)l2);
                jSONObject.putOpt("datetime", (Object)f.c.format(new Date(l2)));
                JSONObject jSONObject3 = new JSONObject();
                Iterator iterator2 = jSONObject2.keys();
                while (iterator2.hasNext()) {
                    String string2 = (String)iterator2.next();
                    if (TextUtils.equals((CharSequence)string2, (CharSequence)"label")) continue;
                    jSONObject3.putOpt(string2, jSONObject2.opt(string2));
                }
                if (bl) {
                    jSONObject3.putOpt("_ad_staging_flag", (Object)3);
                }
                jSONObject.putOpt("params", (Object)jSONObject3);
                arrayList.add((Object)new f(a2.a, jSONObject));
            }
            catch (Exception exception) {
                l.e((String)"AdLogParamsGenerate", (String)exception.getMessage());
                continue;
            }
            break;
        }
        return arrayList;
    }

    /*
     * Exception decompiling
     */
    @JProtect
    public JSONObject a() {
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
    public JSONObject a(List<a> list, long l2, JSONObject jSONObject, boolean bl) {
        JSONObject jSONObject2 = new JSONObject();
        try {
            void var9_8;
            String string2;
            this.a((a)list.get(0), bl);
            jSONObject2.put("header", (Object)jSONObject);
            JSONArray jSONArray = new JSONArray();
            Iterator iterator = list.iterator();
            while (iterator.hasNext()) {
                jSONArray.put((Object)((a)iterator.next()).a(bl));
            }
            if (bl) {
                jSONObject2.put("event_v3", (Object)jSONArray);
                string2 = "magic_tag";
                String string3 = "ss_app_log";
            } else {
                string2 = "event";
            }
            jSONObject2.put(string2, (Object)var9_8);
            jSONObject2.put("_gen_time", l2);
            jSONObject2.put("local_time", l2 / 1000L);
            return jSONObject2;
        }
        catch (JSONException jSONException) {}
        return jSONObject2;
    }

    public List<a> b(List<a> list) {
        ArrayList arrayList = new ArrayList();
        for (a a2 : list) {
            try {
                JSONObject jSONObject = a2.c();
                jSONObject.putOpt("_ad_staging_flag", (Object)1);
                arrayList.add((Object)new a(a2.a, jSONObject));
            }
            catch (Exception exception) {
                l.e((String)"AdLogParamsGenerate", (String)exception.getMessage());
            }
        }
        return arrayList;
    }
}

