/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.exoplayer2.g.e.e
 *  java.lang.Object
 *  java.lang.String
 *  java.util.regex.Pattern
 */
package com.applovin.exoplayer2.e;

import com.applovin.exoplayer2.g.a;
import com.applovin.exoplayer2.g.e.e;
import com.applovin.exoplayer2.g.e.i;
import java.util.regex.Pattern;

public final class r {
    private static final Pattern c = Pattern.compile((String)"^ [0-9a-fA-F]{8} ([0-9a-fA-F]{8}) ([0-9a-fA-F]{8})");
    public int a = -1;
    public int b = -1;

    /*
     * Exception decompiling
     */
    private boolean a(String var1) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl36.1 : ICONST_0 : trying to set 1 previously set to 0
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

    public boolean a() {
        return this.a != -1 && this.b != -1;
    }

    public boolean a(int n2) {
        int n3 = n2 >> 12;
        int n4 = n2 & 4095;
        if (n3 <= 0 && n4 <= 0) {
            return false;
        }
        this.a = n3;
        this.b = n4;
        return true;
    }

    public boolean a(a a2) {
        for (int i2 = 0; i2 < a2.a(); ++i2) {
            a.a a3 = a2.a(i2);
            if (a3 instanceof e) {
                e e2 = (e)a3;
                if (!"iTunSMPB".equals((Object)e2.b) || !this.a(e2.c)) continue;
                return true;
            }
            if (!(a3 instanceof i)) continue;
            i i3 = (i)a3;
            if (!"com.apple.iTunes".equals((Object)i3.a) || !"iTunSMPB".equals((Object)i3.b) || !this.a(i3.c)) continue;
            return true;
        }
        return false;
    }
}

