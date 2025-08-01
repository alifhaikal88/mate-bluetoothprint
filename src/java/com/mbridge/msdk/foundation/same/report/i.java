/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.util.Log
 *  com.mbridge.msdk.e.a
 *  com.mbridge.msdk.e.d
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.Iterator
 *  java.util.List
 *  java.util.Map
 *  org.json.JSONObject
 */
package com.mbridge.msdk.foundation.same.report;

import android.util.Log;
import com.mbridge.msdk.e.a;
import com.mbridge.msdk.e.d;
import com.mbridge.msdk.e.e;
import com.mbridge.msdk.e.m;
import com.mbridge.msdk.foundation.same.report.h;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

public final class i
implements d {
    private static String a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return "";
        }
        StringBuilder stringBuilder = new StringBuilder();
        Iterator iterator = jSONObject.keys();
        int n2 = 0;
        while (iterator.hasNext()) {
            String string2 = (String)iterator.next();
            if (++n2 <= -1 + jSONObject.length()) {
                stringBuilder.append(string2);
                stringBuilder.append("=");
                stringBuilder.append(jSONObject.opt(string2));
                stringBuilder.append("&");
                continue;
            }
            stringBuilder.append(string2);
            stringBuilder.append("=");
            stringBuilder.append(jSONObject.opt(string2));
        }
        return stringBuilder.toString();
    }

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    private static StringBuilder a(List<com.mbridge.msdk.e.i> list) {
        StringBuilder stringBuilder;
        JSONObject jSONObject;
        Throwable throwable2222;
        block11 : {
            stringBuilder = new StringBuilder();
            int n2 = 0;
            while (n2 < list.size()) {
                e e2;
                com.mbridge.msdk.e.i i2 = (com.mbridge.msdk.e.i)list.get(n2);
                if (i2 != null && (e2 = i2.c()) != null) {
                    block10 : {
                        jSONObject = e2.d();
                        h.a(jSONObject);
                        if (jSONObject == null) {
                            jSONObject = new JSONObject();
                        }
                        try {
                            long l2;
                            jSONObject.put("ts", e2.f());
                            int n3 = i2.d() - 1;
                            if (n3 >= 1) {
                                jSONObject.put("retryed", n3);
                            }
                            if ((l2 = e2.g()) > 0L) {
                                jSONObject.put("duration", l2);
                            }
                            break block10;
                        }
                        catch (Throwable throwable2222) {
                            break block11;
                        }
                        catch (Exception exception) {
                            if (!a.a) break block10;
                            Log.e((String)"TrackManager", (String)"decorateRequestParams: ", (Throwable)exception);
                        }
                    }
                    stringBuilder.append(i.a(jSONObject));
                    if (n2 < list.size() - 1) {
                        stringBuilder.append("\n");
                    }
                }
                ++n2;
            }
            return stringBuilder;
        }
        stringBuilder.append(i.a(jSONObject));
        throw throwable2222;
    }

    /*
     * Exception decompiling
     */
    public final Map<String, String> a(m var1, List<com.mbridge.msdk.e.i> var2, JSONObject var3) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl57.1 : ACONST_NULL : trying to set 0 previously set to 1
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

