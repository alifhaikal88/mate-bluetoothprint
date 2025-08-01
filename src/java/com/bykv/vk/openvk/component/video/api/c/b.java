/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  com.bykv.vk.openvk.component.video.api.f.b
 *  java.lang.CharSequence
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.String
 *  org.json.JSONObject
 */
package com.bykv.vk.openvk.component.video.api.c;

import android.text.TextUtils;
import org.json.JSONObject;

public class b {
    private int a;
    private int b;
    private long c;
    private double d;
    private String e;
    private String f;
    private String g;
    private String h;
    private String i;
    private String j;
    private double k;
    private int l;
    private int m;
    private float n = -1.0f;
    private int o = 0;
    private int p = 0;
    private int q = 0;
    private int r = 0;
    private int s = 307200;
    private int t = 1;

    /*
     * Exception decompiling
     */
    public static String b1699434667889dc(String var0) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Extractable last case doesn't follow previous
        // org.benf.cfr.reader.b.a.a.b.as.a(SwitchReplacer.java:478)
        // org.benf.cfr.reader.b.a.a.b.as.a(SwitchReplacer.java:61)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:372)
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

    public int a() {
        return this.l;
    }

    public void a(double d2) {
        this.d = d2;
    }

    public void a(int n2) {
        this.l = n2;
    }

    public void a(long l2) {
        this.c = l2;
    }

    public void a(String string2) {
        this.e = string2;
    }

    public int b() {
        return this.a;
    }

    public void b(int n2) {
        this.a = n2;
    }

    public void b(String string2) {
        this.f = string2;
    }

    public int c() {
        return this.b;
    }

    public void c(int n2) {
        this.b = n2;
    }

    public void c(String string2) {
        this.g = string2;
    }

    public int d() {
        return this.m;
    }

    public void d(int n2) {
        this.m = n2;
    }

    public void d(String string2) {
        this.h = string2;
    }

    public long e() {
        return this.c;
    }

    public void e(int n2) {
        this.s = n2;
    }

    public void e(String string2) {
        this.i = string2;
    }

    public double f() {
        return this.d;
    }

    public void f(int n2) {
        this.q = n2;
    }

    public void f(String string2) {
        this.j = string2;
    }

    public double g() {
        return this.k;
    }

    public void g(int n2) {
        this.r = n2;
    }

    public float h() {
        return this.n;
    }

    public void h(int n2) {
        this.o = n2;
    }

    public String i() {
        return this.e;
    }

    public void i(int n2) {
        this.p = n2;
    }

    public String j() {
        return this.f;
    }

    public void j(int n2) {
        this.t = Math.min((int)4, (int)Math.max((int)1, (int)n2));
    }

    public String k() {
        return this.g;
    }

    public String l() {
        return this.h;
    }

    public String m() {
        return this.i;
    }

    public String n() {
        if (TextUtils.isEmpty((CharSequence)this.j)) {
            this.j = com.bykv.vk.openvk.component.video.api.f.b.a((String)this.g);
        }
        return this.j;
    }

    public int o() {
        long l2;
        long l3;
        if (this.s < 0) {
            this.s = 307200;
        }
        if ((l3 = (long)this.s) > (l2 = this.c)) {
            this.s = (int)l2;
        }
        return this.s;
    }

    public int p() {
        return this.q;
    }

    public int q() {
        return this.r;
    }

    /*
     * Exception decompiling
     */
    public JSONObject r() {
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

    public int s() {
        return this.o;
    }

    public int t() {
        return this.p;
    }

    public boolean u() {
        return this.r == 1;
    }

    public boolean v() {
        return this.q == 0;
    }

    public int w() {
        return this.t;
    }
}

