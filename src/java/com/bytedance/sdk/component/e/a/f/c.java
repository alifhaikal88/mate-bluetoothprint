/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.text.TextUtils
 *  com.bytedance.sdk.component.e.a.e.e
 *  com.bytedance.sdk.component.e.a.f
 *  com.bytedance.sdk.component.e.a.i
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.lang.Throwable
 *  java.security.SecureRandom
 *  java.util.List
 *  java.util.Random
 *  java.util.UUID
 *  java.util.concurrent.Executor
 */
package com.bytedance.sdk.component.e.a.f;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.bytedance.sdk.component.e.a.f;
import com.bytedance.sdk.component.e.a.f.b;
import com.bytedance.sdk.component.e.a.f.d;
import com.bytedance.sdk.component.e.a.f.e;
import com.bytedance.sdk.component.e.a.i;
import java.security.SecureRandom;
import java.util.List;
import java.util.Random;
import java.util.UUID;
import java.util.concurrent.Executor;

public class c
implements b {
    private final Context a;
    private final e b;

    public c(Context context, e e2) {
        this.a = context;
        this.b = e2;
    }

    private void a(List<d> list, String string) {
        if (list != null && list.size() != 0) {
            f f2 = i.e().m();
            for (d d2 : list) {
                if (f2 == null || f2.e() == null) continue;
                a a2 = new a(d2, string);
                f2.e().execute((Runnable)a2);
            }
        }
    }

    private static Random c() {
        if (Build.VERSION.SDK_INT >= 26) {
            try {
                SecureRandom secureRandom = SecureRandom.getInstanceStrong();
                return secureRandom;
            }
            catch (Throwable throwable) {
                return new SecureRandom();
            }
        }
        return new SecureRandom();
    }

    public Context a() {
        Context context = this.a;
        if (context == null) {
            context = i.e().d();
        }
        return context;
    }

    @Override
    public void a(final String string) {
        f f2 = i.e().m();
        if (f2 != null) {
            if (i.e().d() == null) {
                return;
            }
            if (!f2.d()) {
                return;
            }
            com.bytedance.sdk.component.e.a.e.e e2 = new com.bytedance.sdk.component.e.a.e.e("trackFailedUrls"){

                public void run() {
                    List<d> list = c.this.b.a();
                    c.this.a((List<d>)list, string);
                }
            };
            e2.a(1);
            if (f2.e() != null) {
                f2.e().execute((Runnable)e2);
            }
        }
    }

    @Override
    public void a(String string, List<String> list, boolean bl) {
        f f2 = i.e().m();
        if (f2 != null && i.e().d() != null) {
            if (f2.e() == null) {
                return;
            }
            if (!f2.d()) {
                return;
            }
            if (list != null && list.size() != 0) {
                for (String string2 : list) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(UUID.randomUUID().toString());
                    stringBuilder.append("_");
                    stringBuilder.append(System.currentTimeMillis());
                    a a2 = new a(new d(stringBuilder.toString(), string2, bl, 5), string);
                    f2.e().execute((Runnable)a2);
                }
            }
        }
    }

    private class a
    extends com.bytedance.sdk.component.e.a.e.e {
        private final d b;
        private final String c;

        private a(d d2, String string) {
            super("AdsStats");
            this.b = d2;
            this.c = string;
        }

        private String c(String string) {
            if (!TextUtils.isEmpty((CharSequence)string)) {
                if (string.contains((CharSequence)"{TS}") || string.contains((CharSequence)"__TS__")) {
                    long l2 = System.currentTimeMillis();
                    string = string.replace((CharSequence)"{TS}", (CharSequence)String.valueOf((long)l2)).replace((CharSequence)"__TS__", (CharSequence)String.valueOf((long)l2));
                }
                if ((string.contains((CharSequence)"{UID}") || string.contains((CharSequence)"__UID__")) && !TextUtils.isEmpty((CharSequence)this.c)) {
                    string = string.replace((CharSequence)"{UID}", (CharSequence)this.c).replace((CharSequence)"__UID__", (CharSequence)this.c);
                }
            }
            return string;
        }

        boolean a(String string) {
            return !TextUtils.isEmpty((CharSequence)string) && (string.startsWith("http://") || string.startsWith("https://"));
        }

        String b(String string) {
            if (!TextUtils.isEmpty((CharSequence)string)) {
                try {
                    string = string.replace((CharSequence)"[ss_random]", (CharSequence)String.valueOf((long)c.c().nextLong()));
                    String string2 = string.replace((CharSequence)"[ss_timestamp]", (CharSequence)String.valueOf((long)System.currentTimeMillis()));
                    return string2;
                }
                catch (Exception exception) {
                    exception.printStackTrace();
                }
            }
            return string;
        }

        /*
         * Exception decompiling
         */
        public void run() {
            // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
            // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl32 : ALOAD_0 : trying to set 1 previously set to 0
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
    }

}

