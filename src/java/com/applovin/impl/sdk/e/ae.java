/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.impl.sdk.b.c
 *  com.applovin.impl.sdk.c.b
 *  com.applovin.impl.sdk.e.ab
 *  com.applovin.impl.sdk.network.b
 *  com.applovin.impl.sdk.network.b$d
 *  com.applovin.impl.sdk.o
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  org.json.JSONObject
 */
package com.applovin.impl.sdk.e;

import com.applovin.impl.sdk.b.c;
import com.applovin.impl.sdk.c.b;
import com.applovin.impl.sdk.e.ab;
import com.applovin.impl.sdk.network.b;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.y;
import org.json.JSONObject;

public abstract class ae
extends ab {
    protected ae(String string, o o2) {
        super(string, o2);
    }

    private void b(JSONObject jSONObject) {
        c c2 = this.c(jSONObject);
        this.a(c2);
        if (y.a()) {
            y y2 = this.h;
            String string = this.g;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Pending reward handled: ");
            stringBuilder.append((Object)c2);
            y2.b(string, stringBuilder.toString());
        }
    }

    /*
     * Exception decompiling
     */
    private c c(JSONObject var1) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl41 : ALOAD : trying to set 1 previously set to 0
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

    protected abstract void a(c var1);

    protected abstract boolean b();

    protected int h() {
        return (Integer)this.f.a(b.bL);
    }

    public void run() {
        this.a(this.i(), (b.d)new b.d<JSONObject>(){

            public void a(int n2, String string, JSONObject jSONObject) {
                if (ae.this.b()) {
                    if (y.a()) {
                        y y2 = ae.this.h;
                        String string2 = ae.this.g;
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("Reward validation failed with error code ");
                        stringBuilder.append(n2);
                        stringBuilder.append(" but task was cancelled already");
                        y2.e(string2, stringBuilder.toString());
                    }
                    return;
                }
                if (y.a()) {
                    y y3 = ae.this.h;
                    String string3 = ae.this.g;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Reward validation failed with code ");
                    stringBuilder.append(n2);
                    stringBuilder.append(" and error: ");
                    stringBuilder.append(string);
                    y3.e(string3, stringBuilder.toString());
                }
                ae.this.a(n2);
            }

            public void a(JSONObject jSONObject, int n2) {
                if (ae.this.b()) {
                    if (y.a()) {
                        y y2 = ae.this.h;
                        String string = ae.this.g;
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("Reward validation succeeded with code ");
                        stringBuilder.append(n2);
                        stringBuilder.append(" but task was cancelled already");
                        y2.e(string, stringBuilder.toString());
                    }
                    if (y.a()) {
                        y y3 = ae.this.h;
                        String string = ae.this.g;
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("Response: ");
                        stringBuilder.append((Object)jSONObject);
                        y3.e(string, stringBuilder.toString());
                    }
                    return;
                }
                if (y.a()) {
                    y y4 = ae.this.h;
                    String string = ae.this.g;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Reward validation succeeded with code ");
                    stringBuilder.append(n2);
                    stringBuilder.append(" and response: ");
                    stringBuilder.append((Object)jSONObject);
                    y4.b(string, stringBuilder.toString());
                }
                ae.this.b(jSONObject);
            }
        });
    }

}

