/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  com.bytedance.sdk.component.b.a.b
 *  com.bytedance.sdk.component.b.a.c
 *  com.bytedance.sdk.component.b.a.j
 *  com.bytedance.sdk.component.b.a.l
 *  com.bytedance.sdk.component.b.a.l$a
 *  com.bytedance.sdk.component.b.a.n
 *  com.bytedance.sdk.component.f.a.a
 *  com.bytedance.sdk.component.f.b
 *  java.io.File
 *  java.io.IOException
 *  java.lang.CharSequence
 *  java.lang.IllegalArgumentException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.lang.Throwable
 *  java.util.Map
 */
package com.bytedance.sdk.component.f.b;

import android.text.TextUtils;
import com.bytedance.sdk.component.b.a.j;
import com.bytedance.sdk.component.b.a.l;
import com.bytedance.sdk.component.b.a.n;
import com.bytedance.sdk.component.f.b;
import com.bytedance.sdk.component.f.b.c;
import java.io.File;
import java.io.IOException;
import java.util.Map;

public class a
extends c {
    public File a;
    public File b;

    public a(j j2) {
        super(j2);
    }

    static /* synthetic */ long a(Map map) {
        return a.f((Map<String, String>)map);
    }

    static /* synthetic */ boolean b(Map map) {
        return a.e((Map<String, String>)map);
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    private void c() {
        try {
            this.a.delete();
            ** GOTO lbl-1000
        }
        catch (Throwable v0) {
            try lbl-1000: // 2 sources:
            {
                this.b.delete();
                return;
            }
            catch (Throwable v1) {}
        }
    }

    static /* synthetic */ boolean c(Map map) {
        return a.g((Map<String, String>)map);
    }

    private static boolean e(Map<String, String> map) {
        if (TextUtils.equals((CharSequence)((CharSequence)map.get((Object)"Accept-Ranges")), (CharSequence)"bytes")) {
            return true;
        }
        if (TextUtils.equals((CharSequence)((CharSequence)map.get((Object)"accept-ranges")), (CharSequence)"bytes")) {
            return true;
        }
        String string = (String)map.get((Object)"Content-Range");
        if (TextUtils.isEmpty((CharSequence)string)) {
            string = (String)map.get((Object)"content-range");
        }
        return string != null && string.startsWith("bytes");
    }

    /*
     * Exception decompiling
     */
    private static long f(Map<String, String> var0) {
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

    private static boolean g(Map<String, String> map) {
        return TextUtils.equals((CharSequence)((CharSequence)map.get((Object)"Content-Encoding")), (CharSequence)"gzip");
    }

    /*
     * Exception decompiling
     */
    public b a() {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl527 : ACONST_NULL : trying to set 1 previously set to 0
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

    protected void a(long l2, long l3, com.bytedance.sdk.component.f.a.a a2) {
        if (a2 != null) {
            a2.a((c)this, l2, l3);
        }
    }

    public void a(final com.bytedance.sdk.component.f.a.a a2) {
        File file = this.a;
        if (file != null && this.b != null) {
            boolean bl = file.exists();
            final long l2 = 0L;
            if (bl && this.a.length() != l2 && a2 != null) {
                long l3 = System.currentTimeMillis();
                b b2 = new b(true, 200, "Success", null, null, l3, l3);
                b2.a(this.a);
                a2.a((c)this, b2);
                return;
            }
            long l4 = this.b.length();
            if (l4 >= l2) {
                l2 = l4;
            }
            l.a a3 = new l.a();
            a3.a((Object)this.b());
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("bytes=");
            stringBuilder.append(l2);
            stringBuilder.append("-");
            this.b("Range", stringBuilder.toString());
            if (TextUtils.isEmpty((CharSequence)this.f)) {
                a2.a((c)this, new IOException("Url is Empty"));
                return;
            }
            try {
                a3.a(this.f);
            }
            catch (IllegalArgumentException illegalArgumentException) {
                a2.a((c)this, new IOException("Url is not a valid HTTP or HTTPS URL"));
                return;
            }
            this.a(a3);
            l l5 = a3.a().b();
            this.c.a(l5).a(new com.bytedance.sdk.component.b.a.c(){

                /*
                 * Exception decompiling
                 */
                public void a(com.bytedance.sdk.component.b.a.b var1, n var2) throws IOException {
                    // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
                    // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl538 : FAKE_TRY : trying to set 1 previously set to 0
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

                public void a(com.bytedance.sdk.component.b.a.b b2, IOException iOException) {
                    com.bytedance.sdk.component.f.a.a a22 = a2;
                    if (a22 != null) {
                        a22.a((c)a.this, iOException);
                    }
                    a.this.c();
                }
            });
            return;
        }
        if (a2 != null) {
            a2.a((c)this, new IOException("File info is null, please exec setFileInfo(String dir, String fileName)"));
        }
    }

    public void a(String string, String string2) {
        File file = new File(string);
        if (file.isFile()) {
            file.delete();
        }
        if (!file.exists()) {
            file.mkdirs();
        }
        this.a = new File(string, string2);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(".temp");
        this.b = new File(string, stringBuilder.toString());
    }

}

