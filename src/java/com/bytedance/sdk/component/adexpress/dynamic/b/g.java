/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.graphics.Color
 *  android.text.TextUtils
 *  com.bytedance.sdk.component.adexpress.d
 *  com.bytedance.sdk.component.adexpress.dynamic.c.j
 *  java.lang.CharSequence
 *  java.lang.Float
 *  java.lang.Object
 *  java.lang.String
 */
package com.bytedance.sdk.component.adexpress.dynamic.b;

import android.graphics.Color;
import android.text.TextUtils;
import com.bytedance.sdk.component.adexpress.d;
import com.bytedance.sdk.component.adexpress.dynamic.b.e;
import com.bytedance.sdk.component.adexpress.dynamic.b.f;
import com.bytedance.sdk.component.adexpress.dynamic.c.j;

public class g {
    public int a;
    public String b;
    private f c;
    private e d;
    private String e;

    public g(e e2) {
        this.d = e2;
        this.a = e2.a();
        this.b = e2.c();
        this.e = e2.d();
        this.c = d.c() == 1 ? e2.g() : e2.e();
        if (d.b()) {
            this.c = e2.e();
        }
    }

    private boolean Y() {
        boolean bl = d.b();
        boolean bl2 = true;
        if (bl && (this.d.b().contains((CharSequence)"logo-union") || this.d.b().contains((CharSequence)"logounion") || this.d.b().contains((CharSequence)"logoad"))) {
            return bl2;
        }
        if (!"logo-union".equals((Object)this.d.b()) && !"logounion".equals((Object)this.d.b())) {
            if ("logoad".equals((Object)this.d.b())) {
                return bl2;
            }
            bl2 = false;
        }
        return bl2;
    }

    private boolean Z() {
        if (d.b()) {
            return false;
        }
        return !TextUtils.isEmpty((CharSequence)this.b) && this.b.contains((CharSequence)"adx:") || j.b();
    }

    public static int a(String string) {
        if (TextUtils.isEmpty((CharSequence)string)) {
            return -16777216;
        }
        if (string.equals((Object)"transparent")) {
            return 0;
        }
        if (string.charAt(0) == '#' && string.length() == 7) {
            return Color.parseColor((String)string);
        }
        if (string.charAt(0) == '#' && string.length() == 9) {
            return Color.parseColor((String)string);
        }
        if (!string.startsWith("rgba")) {
            return -16777216;
        }
        String[] arrstring = string.substring(1 + string.indexOf("("), string.indexOf(")")).split(",");
        if (arrstring != null && arrstring.length == 4) {
            float f2 = Float.parseFloat((String)arrstring[0]);
            float f3 = Float.parseFloat((String)arrstring[1]);
            float f4 = Float.parseFloat((String)arrstring[2]);
            return 0 | ((int)(0.5f + 255.0f * Float.parseFloat((String)arrstring[3])) << 24 | (int)f2 << 16 | (int)f3 << 8 | (int)f4);
        }
        return -16777216;
    }

    public static float[] b(String string) {
        String[] arrstring = string.substring(1 + string.indexOf("("), string.indexOf(")")).split(",");
        if (arrstring != null && arrstring.length == 4) {
            return new float[]{Float.parseFloat((String)arrstring[0]), Float.parseFloat((String)arrstring[1]), Float.parseFloat((String)arrstring[2]), Float.parseFloat((String)arrstring[3])};
        }
        return new float[]{0.0f, 0.0f, 0.0f, 0.0f};
    }

    public int A() {
        return this.c.c();
    }

    public int B() {
        return this.c.b();
    }

    public int C() {
        return this.c.e();
    }

    public int D() {
        return this.c.d();
    }

    public int E() {
        return this.c.i();
    }

    public String F() {
        return this.c.j();
    }

    public String G() {
        return this.c.H();
    }

    public boolean H() {
        return this.c.ad();
    }

    public int I() {
        return this.c.af();
    }

    public int J() {
        return this.c.ae();
    }

    public String K() {
        return this.c.F();
    }

    public int L() {
        return this.c.g();
    }

    public int M() {
        return this.c.au();
    }

    public int N() {
        return this.c.aA();
    }

    public int O() {
        return this.c.ao();
    }

    public int P() {
        return this.c.an();
    }

    public boolean Q() {
        return this.c.ap();
    }

    public String R() {
        return this.c.B();
    }

    public String S() {
        return this.c.aq();
    }

    public String T() {
        return this.c.aB();
    }

    public boolean U() {
        return this.c.m();
    }

    public boolean V() {
        return this.c.D();
    }

    public String W() {
        return this.c.C();
    }

    public int X() {
        return this.c.E();
    }

    public int a() {
        return (int)this.c.n();
    }

    public void a(float f2) {
        this.c.a(f2);
    }

    public boolean a(int n2) {
        e e2 = this.d;
        if (e2 == null) {
            return false;
        }
        this.c = n2 == 1 ? e2.g() : e2.e();
        f f2 = this.c;
        boolean bl = false;
        if (f2 != null) {
            bl = true;
        }
        return bl;
    }

    public int b() {
        return (int)this.c.q();
    }

    public int c() {
        return (int)this.c.o();
    }

    public int d() {
        return (int)this.c.p();
    }

    public float e() {
        return this.c.r();
    }

    public String f() {
        if (this.a == 0) {
            return this.b;
        }
        return "";
    }

    public int g() {
        return g.a(this.c.v());
    }

    public int h() {
        String string = this.c.u();
        if ("left".equals((Object)string)) {
            return 17;
        }
        if ("center".equals((Object)string)) {
            return 4;
        }
        if ("right".equals((Object)string)) {
            return 3;
        }
        return 2;
    }

    public int i() {
        int n2 = this.h();
        if (n2 == 4) {
            return 17;
        }
        if (n2 == 3) {
            return 8388613;
        }
        return 8388611;
    }

    public String j() {
        int n2 = this.a;
        if (n2 != 2 && n2 != 13) {
            return "";
        }
        return this.b;
    }

    public String k() {
        if (this.a == 1) {
            return this.b;
        }
        return "";
    }

    public String l() {
        return this.e;
    }

    /*
     * Exception decompiling
     */
    public double m() {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl19.1 : LDC2_W : trying to set 0 previously set to 1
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

    public double n() {
        return this.c.s();
    }

    public float o() {
        return this.c.k();
    }

    public int p() {
        return g.a(this.c.y());
    }

    public float q() {
        return this.c.l();
    }

    public int r() {
        return this.c.av();
    }

    public int s() {
        return this.c.ax();
    }

    public boolean t() {
        return this.c.aw();
    }

    public String u() {
        return this.c.x();
    }

    public boolean v() {
        return this.c.K();
    }

    public int w() {
        return this.c.L();
    }

    public int x() {
        String string = this.c.G();
        if (!("skip-with-time-skip-btn".equals((Object)this.d.b()) || "skip".equals((Object)this.d.b()) || TextUtils.equals((CharSequence)"skip-with-countdowns-skip-btn", (CharSequence)this.d.b()))) {
            if (!"skip-with-time-countdown".equals((Object)this.d.b())) {
                if ("skip-with-time".equals((Object)this.d.b())) {
                    return 0;
                }
                if (this.a == 10 && TextUtils.equals((CharSequence)this.c.H(), (CharSequence)"click")) {
                    return 5;
                }
                if (this.Y() && this.Z()) {
                    return 0;
                }
                if (this.Y()) {
                    return 7;
                }
                if ("feedback-dislike".equals((Object)this.d.b())) {
                    return 3;
                }
                if (!TextUtils.isEmpty((CharSequence)string)) {
                    if (string.equals((Object)"none")) {
                        return 0;
                    }
                    if (!(string.equals((Object)"video") || this.d.a() == 7 && TextUtils.equals((CharSequence)string, (CharSequence)"normal"))) {
                        if (string.equals((Object)"normal")) {
                            return 1;
                        }
                        if (string.equals((Object)"creative")) {
                            return 2;
                        }
                        if ("slide".equals((Object)this.c.H())) {
                            return 2;
                        }
                        return 0;
                    }
                    if (d.b() && this.d.e() != null && this.d.e().az()) {
                        return 11;
                    }
                    return 4;
                }
            }
            return 0;
        }
        return 6;
    }

    public int y() {
        return g.a(this.c.w());
    }

    public double z() {
        return this.c.h();
    }
}

