/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.content.res.Configuration
 *  android.content.res.Resources
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.text.TextUtils
 *  com.ironsource.d.a
 *  com.ironsource.environment.a
 *  com.ironsource.environment.a$1
 *  com.ironsource.environment.c
 *  com.ironsource.environment.c.d
 *  com.ironsource.environment.h
 *  com.ironsource.environment.k
 *  com.ironsource.environment.thread.IronSourceThreadManager
 *  java.lang.Boolean
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Float
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.util.Locale
 *  java.util.Map
 *  java.util.concurrent.ConcurrentHashMap
 *  java.util.concurrent.atomic.AtomicBoolean
 *  org.json.JSONObject
 */
package com.ironsource.environment.c;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.text.TextUtils;
import com.ironsource.environment.a;
import com.ironsource.environment.c;
import com.ironsource.environment.c.d;
import com.ironsource.environment.h;
import com.ironsource.environment.k;
import com.ironsource.environment.thread.IronSourceThreadManager;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

public final class b {
    final ConcurrentHashMap<String, Object> a = new ConcurrentHashMap();
    final AtomicBoolean b = new AtomicBoolean(false);
    private final AtomicBoolean c = new AtomicBoolean(false);

    private b() {
    }

    /* synthetic */ b(byte by) {
        this();
    }

    private void a(String string2) {
        try {
            this.a.remove((Object)string2);
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return;
        }
    }

    private boolean b(String string2) {
        try {
            boolean bl = this.a.containsKey((Object)string2);
            return bl;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return false;
        }
    }

    private void c(Context context) {
        String string2;
        String string3;
        String string4;
        String string5;
        if (context == null) {
            return;
        }
        this.d(context);
        String string6 = h.B((Context)context);
        if (!TextUtils.isEmpty((CharSequence)string6)) {
            this.a("asid", string6);
        } else if (this.b("asid")) {
            this.a("asid");
        }
        String string7 = context.getResources().getConfiguration().locale.getLanguage();
        if (!TextUtils.isEmpty((CharSequence)string7)) {
            this.a("lang", string7.toUpperCase());
        }
        if (!TextUtils.isEmpty((CharSequence)(string4 = h.c()))) {
            this.a("tz", string4);
        }
        if (!TextUtils.isEmpty((CharSequence)(string5 = com.ironsource.d.a.a((Context)context))) && !string5.equals((Object)"none")) {
            this.a("connt", string5);
        }
        if (Build.VERSION.SDK_INT >= 23) {
            this.a("vpn", com.ironsource.d.a.c((Context)context));
        }
        if (!TextUtils.isEmpty((CharSequence)(string2 = h.j((Context)context)))) {
            this.a("icc", string2);
        }
        this.a("vol", (Object)Float.valueOf((float)h.l((Context)context)));
        this.a("dfs", String.valueOf((long)h.p()));
        this.a("scrnw", h.k());
        this.a("scrnh", h.l());
        this.a("ltime", String.valueOf((long)h.a()));
        this.a("tzoff", String.valueOf((int)h.b()));
        this.a("mcc", a.1.c((Context)context));
        this.a("mnc", a.1.d((Context)context));
        this.a("sdcrd", h.d());
        this.a("chrg", h.e((Context)context));
        this.a("chrgt", h.f((Context)context));
        this.a("apm", h.g((Context)context));
        this.a("owp", h.h((Context)context));
        this.a("rt", h.j());
        this.a("sscl", String.valueOf((float)h.o()));
        this.a("bat", h.v((Context)context));
        this.a("lpm", h.w((Context)context));
        this.a("apor", h.n((Context)context));
        this.a("ua", h.q());
        int n2 = h.E((Context)context);
        if (n2 >= 0) {
            this.a("tca", n2);
        }
        if ((string3 = h.F((Context)context)) != null) {
            this.a("tcs", string3);
        }
    }

    private void d(Context context) {
        if (this.b.get()) {
            return;
        }
        try {
            this.b.set(true);
            IronSourceThreadManager.INSTANCE.postMediationBackgroundTask(new Runnable(this, context){
                private /* synthetic */ Context a;
                private /* synthetic */ b b;
                {
                    this.b = b2;
                    this.a = context;
                }

                /*
                 * Exception decompiling
                 */
                public final void run() {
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
            });
            return;
        }
        catch (Exception exception) {
            this.b.set(false);
            return;
        }
    }

    protected final JSONObject a(Context context) {
        this.c(context);
        return new JSONObject((Map)d.a(this.a));
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    void a(String string2, Object object) {
        block5 : {
            int n2;
            if (string2 != null) {
                if (object == null) {
                    return;
                }
                try {
                    if (object instanceof Boolean) {
                        n2 = (Boolean)object != false ? 1 : 0;
                    }
                    break block5;
                }
                catch (Exception exception) {
                    exception.printStackTrace();
                }
            }
            return;
            object = n2;
        }
        this.a.put((Object)string2, object);
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    protected final void b(Context var1_1) {
        if (var1_1 == null) ** GOTO lbl29
        try {
            if (!this.c.getAndSet(true)) {
                this.a("auid", h.y((Context)var1_1));
                this.a("model", h.g());
                this.a("make", h.h());
                this.a("os", h.i());
                var3_2 = h.e();
                if (var3_2 != null) {
                    this.a("osv", var3_2.replaceAll("[^0-9/.]", ""));
                    this.a("osvf", var3_2);
                }
                this.a("apilvl", String.valueOf((int)h.f()));
                var4_3 = h.i((Context)var1_1);
                if (!TextUtils.isEmpty((CharSequence)var4_3)) {
                    this.a("carrier", var4_3);
                }
                if (!TextUtils.isEmpty((CharSequence)(var5_4 = c.d((Context)var1_1)))) {
                    this.a("instlr", var5_4);
                }
                if (!TextUtils.isEmpty((CharSequence)(var6_5 = h.A((Context)var1_1)))) {
                    this.a("dt", var6_5);
                }
                this.a("bid", var1_1.getPackageName());
                this.a("mem", String.valueOf((long)h.d((Context)var1_1)));
                this.a("tkv", "2.0");
                this.a("tsu", c.b((Context)var1_1));
                this.a("tai", c.a((Context)var1_1));
                this.a("apv", c.c((Context)var1_1));
                this.a("ptype", a.1.f((Context)var1_1));
                this.a("simop", a.1.e((Context)var1_1));
                this.a("stid", (Object)k.b((Context)var1_1));
            }
lbl29: // 4 sources:
            this.c(var1_1);
            return;
        }
        catch (Exception var2_6) {
            var2_6.printStackTrace();
            return;
        }
    }

    static final class a {
        static volatile b a = new b(0);
    }

}

