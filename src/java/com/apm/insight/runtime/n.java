/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.text.TextUtils
 *  com.apm.insight.c
 *  com.apm.insight.d
 *  com.apm.insight.i
 *  com.apm.insight.l.i
 *  com.apm.insight.l.l
 *  com.apm.insight.l.o
 *  com.apm.insight.l.q
 *  java.io.File
 *  java.lang.CharSequence
 *  java.lang.IllegalArgumentException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.Iterator
 *  org.json.JSONArray
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.apm.insight.runtime;

import android.content.Context;
import android.text.TextUtils;
import com.apm.insight.c;
import com.apm.insight.d;
import com.apm.insight.i;
import com.apm.insight.l.l;
import com.apm.insight.l.o;
import com.apm.insight.l.q;
import com.apm.insight.runtime.a;
import com.apm.insight.runtime.f;
import java.io.File;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class n {
    protected static JSONObject a = new JSONObject();

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            String string = a.a(jSONObject);
            File file = new File(o.j((Context)i.g()), "apminsight/configCrash/configNative");
            if (string != null) {
                JSONObject jSONObject2;
                a = jSONObject2 = new JSONObject(string);
                com.apm.insight.l.i.a((File)file, (JSONObject)n.b(jSONObject2), (boolean)false);
                return;
            }
            a = new JSONObject();
            return;
        }
        catch (Throwable throwable) {
            c.a().a("NPTH_CATCH", throwable);
            return;
        }
        catch (JSONException jSONException) {}
    }

    public static boolean a(String string, f f2) {
        JSONObject jSONObject;
        if (a == null) {
            return false;
        }
        if (f2 == null) {
            f2 = new f();
        }
        if ((jSONObject = a.optJSONObject(string)) == null) {
            return false;
        }
        if (n.a(jSONObject.optJSONArray("disable"), f2)) {
            return false;
        }
        return n.a(jSONObject.optJSONArray("enable"), f2);
    }

    private static boolean a(JSONArray jSONArray, f f2) {
        if (l.a((JSONArray)jSONArray)) {
            return false;
        }
        for (int i2 = 0; i2 < jSONArray.length(); ++i2) {
            JSONObject jSONObject = jSONArray.optJSONObject(i2);
            if (jSONObject == null) {
                d d2 = c.a();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("err config: ");
                stringBuilder.append((Object)jSONArray);
                d2.a("NPTH_CATCH", (Throwable)new IllegalArgumentException(stringBuilder.toString()));
                continue;
            }
            if (!n.a(jSONObject, f2)) continue;
            return true;
        }
        return false;
    }

    /*
     * Enabled aggressive block sorting
     */
    private static boolean a(JSONObject jSONObject, f f2) {
        Iterator iterator = jSONObject.keys();
        boolean bl = false;
        do {
            String string;
            block7 : {
                StringBuilder stringBuilder;
                block6 : {
                    block5 : {
                        if (!iterator.hasNext()) {
                            return bl;
                        }
                        string = (String)iterator.next();
                        if (TextUtils.isEmpty((CharSequence)string)) continue;
                        bl = true;
                        if (!string.startsWith("header_")) break block5;
                        if (n.a(jSONObject.optJSONObject(string), f2.b(string.substring(7)))) continue;
                        stringBuilder = new StringBuilder();
                        break block6;
                    }
                    if (!string.startsWith("java_")) break block7;
                    if (n.a(jSONObject.optJSONObject(string), f2.a(string.substring(5)))) continue;
                    stringBuilder = new StringBuilder();
                }
                stringBuilder.append("not match ");
                stringBuilder.append(string);
                q.a((Object)stringBuilder.toString());
                return false;
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("no rules match ");
            stringBuilder.append(string);
            q.a((Object)stringBuilder.toString());
        } while (true);
    }

    private static boolean a(JSONObject jSONObject, Object object) {
        JSONArray jSONArray = jSONObject.optJSONArray("values");
        if (jSONArray.length() == 0) {
            return false;
        }
        String string = jSONObject.optString("op");
        String string2 = String.valueOf((Object)object);
        if (string.equals((Object)"=")) {
            return string2.equals((Object)String.valueOf((Object)jSONArray.opt(0)));
        }
        if (string.equals((Object)"in")) {
            for (int i2 = 0; i2 < jSONArray.length(); ++i2) {
                if (!String.valueOf((Object)jSONArray.opt(i2)).equals((Object)string2)) continue;
                return true;
            }
        }
        return false;
    }

    private static JSONArray b(JSONArray jSONArray, f f2) {
        JSONArray jSONArray2 = new JSONArray();
        if (l.a((JSONArray)jSONArray)) {
            return jSONArray2;
        }
        for (int i2 = 0; i2 < jSONArray.length(); ++i2) {
            JSONObject jSONObject = jSONArray.optJSONObject(i2);
            if (jSONObject == null) {
                d d2 = c.a();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("err config: ");
                stringBuilder.append((Object)jSONArray);
                d2.a("NPTH_CATCH", (Throwable)new IllegalArgumentException(stringBuilder.toString()));
                continue;
            }
            if (!n.a(jSONObject, f2)) continue;
            jSONArray2.put((Object)jSONObject);
        }
        return jSONArray2;
    }

    /*
     * Exception decompiling
     */
    public static JSONObject b(JSONObject var0) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl12 : ALOAD_1 : trying to set 1 previously set to 0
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
}

