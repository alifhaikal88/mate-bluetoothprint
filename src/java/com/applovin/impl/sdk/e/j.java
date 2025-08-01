/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.impl.sdk.ae
 *  com.applovin.impl.sdk.c.b
 *  com.applovin.impl.sdk.e.d
 *  com.applovin.impl.sdk.e.r
 *  com.applovin.impl.sdk.e.r$b
 *  com.applovin.impl.sdk.e.x
 *  com.applovin.impl.sdk.network.c
 *  com.applovin.impl.sdk.o
 *  com.applovin.sdk.AppLovinPostbackListener
 *  java.lang.Boolean
 *  java.lang.IllegalArgumentException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 */
package com.applovin.impl.sdk.e;

import com.applovin.impl.sdk.ae;
import com.applovin.impl.sdk.c.b;
import com.applovin.impl.sdk.e.d;
import com.applovin.impl.sdk.e.r;
import com.applovin.impl.sdk.e.x;
import com.applovin.impl.sdk.l;
import com.applovin.impl.sdk.network.c;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.sdk.y;
import com.applovin.sdk.AppLovinPostbackListener;

public class j
extends d {
    private final com.applovin.impl.sdk.network.l a;
    private final AppLovinPostbackListener b;
    private final r.b c;

    public j(com.applovin.impl.sdk.network.l l2, r.b b2, o o2, AppLovinPostbackListener appLovinPostbackListener) {
        super("TaskDispatchPostback", o2);
        if (l2 != null) {
            this.a = l2;
            this.b = appLovinPostbackListener;
            this.c = b2;
            return;
        }
        throw new IllegalArgumentException("No request specified");
    }

    private void a() {
        x<Object> x2 = new x<Object>((c)this.a, this.d()){
            final String a;
            {
                this.a = j.this.a.a();
            }

            public void a(int n2, String string, Object object) {
                if (y.a()) {
                    y y2 = this.h;
                    String string2 = this.g;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Failed to dispatch postback. Error code: ");
                    stringBuilder.append(n2);
                    stringBuilder.append(" URL: ");
                    stringBuilder.append(this.a);
                    y2.e(string2, stringBuilder.toString());
                }
                if (j.this.b != null) {
                    j.this.b.onPostbackFailure(this.a, n2);
                }
                if (j.this.a.s()) {
                    this.f.X().a(j.this.a.t(), this.a, n2, object, string, false);
                }
            }

            /*
             * Exception decompiling
             */
            public void a(Object var1, int var2) {
                // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
                // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl10 : ALOAD_3 : trying to set 1 previously set to 0
                // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:203)
                // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:1489)
                // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:308)
                // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:182)
                // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:127)
                // org.benf.cfr.reader.entities.attributes.f.c(AttributeCode.java:96)
                // org.benf.cfr.reader.entities.g.p(Method.java:396)
                // org.benf.cfr.reader.entities.d.e(ClassFile.java:890)
                // org.benf.cfr.reader.entities.d.c(ClassFile.java:773)
                // org.benf.cfr.reader.entities.d.e(ClassFile.java:870)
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
        };
        x2.a(this.c);
        this.d().G().a((d)x2);
    }

    public void run() {
        if (!StringUtils.isValidString(this.a.a())) {
            AppLovinPostbackListener appLovinPostbackListener;
            if (y.a()) {
                this.h.c(this.g, "Requested URL is not valid; nothing to do...");
            }
            if ((appLovinPostbackListener = this.b) != null) {
                appLovinPostbackListener.onPostbackFailure(this.a.a(), -900);
            }
            return;
        }
        if (this.a.u()) {
            AppLovinPostbackListener appLovinPostbackListener = new AppLovinPostbackListener(){

                public void onPostbackFailure(String string, int n2) {
                    j.this.a();
                }

                public void onPostbackSuccess(String string) {
                    if (j.this.b != null) {
                        j.this.b.onPostbackSuccess(j.this.a.a());
                    }
                }
            };
            if (((Boolean)this.d().a(b.gG)).booleanValue()) {
                this.d().W().a(this.a, appLovinPostbackListener);
                return;
            }
            com.applovin.impl.adview.d.a(this.a, this.d(), appLovinPostbackListener);
            return;
        }
        this.a();
    }

}

