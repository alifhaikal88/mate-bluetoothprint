/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  com.apm.insight.h.b
 *  com.apm.insight.i
 *  com.apm.insight.k.e
 *  com.apm.insight.l.i
 *  com.apm.insight.l.o
 *  com.apm.insight.l.q
 *  com.apm.insight.l.r
 *  com.apm.insight.runtime.p
 *  com.apm.insight.runtime.r
 *  java.io.File
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.System
 *  java.lang.Throwable
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.apm.insight.k;

import android.content.Context;
import com.apm.insight.h.b;
import com.apm.insight.i;
import com.apm.insight.k.e;
import com.apm.insight.l.o;
import com.apm.insight.l.q;
import com.apm.insight.l.r;
import com.apm.insight.runtime.p;
import java.io.File;
import org.json.JSONException;
import org.json.JSONObject;

public class d {
    private static volatile d a;
    private volatile Context b;

    private d(Context context) {
        this.b = context;
    }

    public static d a() {
        if (a == null) {
            a = new d(i.g());
        }
        return a;
    }

    public void a(JSONObject jSONObject) {
        if (jSONObject != null) {
            if (jSONObject.length() <= 0) {
                return;
            }
            try {
                String string = e.f();
                File file = new File(o.a((Context)this.b), o.c());
                com.apm.insight.l.i.a((File)file, (String)file.getName(), (String)string, (JSONObject)jSONObject, (boolean)e.b());
                if (e.a((String)string, (String)jSONObject.toString()).a()) {
                    com.apm.insight.l.i.a((File)file);
                    return;
                }
            }
            catch (Throwable throwable) {
                q.b((Throwable)throwable);
            }
        }
    }

    /*
     * Exception decompiling
     */
    public void a(JSONObject var1, long var2, boolean var4) {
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

    public boolean a(long l2, JSONObject jSONObject) {
        if (jSONObject != null) {
            boolean bl;
            block5 : {
                if (jSONObject.length() <= 0) {
                    return false;
                }
                String string = e.c();
                File file = new File(o.a((Context)this.b), o.a((String)i.e()));
                com.apm.insight.l.i.a((File)file, (String)file.getName(), (String)string, (JSONObject)jSONObject, (boolean)e.a());
                jSONObject.put("upload_scene", (Object)"direct");
                r.a((JSONObject)jSONObject);
                boolean bl2 = e.b((String)string, (String)jSONObject.toString()).a();
                bl = false;
                if (!bl2) break block5;
                try {
                    com.apm.insight.l.i.a((File)file);
                    bl = true;
                }
                catch (Throwable throwable) {
                    q.b((Throwable)throwable);
                }
            }
            return bl;
        }
        return false;
    }

    public boolean a(JSONObject jSONObject, File file, File file2) {
        try {
            String string = e.g();
            r.a((JSONObject)jSONObject);
            String string2 = jSONObject.toString();
            File[] arrfile = new File[]{file, file2, com.apm.insight.runtime.r.a((long)System.currentTimeMillis()), new File(b.a())};
            boolean bl = e.a((String)string, (String)string2, (File[])arrfile).a();
            return bl;
        }
        catch (Throwable throwable) {
            q.b((Throwable)throwable);
            return false;
        }
    }

    public void b(final JSONObject jSONObject) {
        if (jSONObject != null) {
            if (jSONObject.length() == 0) {
                return;
            }
            p.b().a(new Runnable(){

                public void run() {
                    String string = e.c();
                    try {
                        jSONObject.put("upload_scene", (Object)"direct");
                    }
                    catch (JSONException jSONException) {
                        jSONException.printStackTrace();
                    }
                    e.b((String)string, (String)jSONObject.toString());
                }
            });
        }
    }

}

