/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  java.lang.CharSequence
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.ArrayList
 *  java.util.HashMap
 *  java.util.List
 *  java.util.Map
 *  org.json.JSONArray
 */
package com.bytedance.sdk.component.adexpress.dynamic.b;

import android.text.TextUtils;
import com.bytedance.sdk.component.adexpress.dynamic.b.e;
import com.bytedance.sdk.component.adexpress.dynamic.b.f;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;

public class h {
    private String a;
    private float b;
    private float c;
    private float d;
    private float e;
    private float f;
    private float g;
    private float h;
    private e i;
    private List<h> j;
    private h k;
    private List<List<h>> l;
    private String m;
    private Map<Integer, String> n = new HashMap();

    public String a() {
        return this.m;
    }

    public String a(int n2) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.i.b());
        stringBuilder.append(":");
        stringBuilder.append(this.a);
        if (this.i.e() != null) {
            stringBuilder.append(":");
            stringBuilder.append(this.i.e().at());
        }
        stringBuilder.append(":");
        stringBuilder.append(n2);
        return stringBuilder.toString();
    }

    public void a(float f2) {
        this.d = f2;
    }

    public void a(e e2) {
        this.i = e2;
    }

    public void a(h h2) {
        this.k = h2;
    }

    public void a(String string) {
        this.m = string;
    }

    public void a(List<h> list) {
        this.j = list;
    }

    /*
     * Exception decompiling
     */
    public void a(JSONArray var1) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl28.1 : RETURN : trying to set 1 previously set to 0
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

    public Map<Integer, String> b() {
        return this.n;
    }

    public void b(float f2) {
        this.e = f2;
    }

    public void b(String string) {
        this.a = string;
    }

    public void b(List<List<h>> list) {
        this.l = list;
    }

    public String c() {
        return this.a;
    }

    public void c(float f2) {
        this.b = f2;
    }

    public void c(String string) {
        this.i.e().f(string);
    }

    public float d() {
        return this.d;
    }

    public void d(float f2) {
        this.c = f2;
    }

    public float e() {
        return this.e;
    }

    public void e(float f2) {
        this.f = f2;
    }

    public float f() {
        return this.b;
    }

    public void f(float f2) {
        this.g = f2;
    }

    public float g() {
        return this.c;
    }

    public void g(float f2) {
        this.h = f2;
    }

    public float h() {
        return this.f;
    }

    public float i() {
        return this.g;
    }

    public e j() {
        return this.i;
    }

    public List<h> k() {
        return this.j;
    }

    public h l() {
        return this.k;
    }

    public int m() {
        f f2 = this.i.e();
        return f2.O() + f2.P();
    }

    public int n() {
        f f2 = this.i.e();
        return f2.M() + f2.N();
    }

    public float o() {
        f f2 = this.i.e();
        return (float)this.m() + f2.o() + f2.p() + 2.0f * f2.l();
    }

    public float p() {
        f f2 = this.i.e();
        return (float)this.n() + f2.q() + f2.n() + 2.0f * f2.l();
    }

    public List<List<h>> q() {
        return this.l;
    }

    public boolean r() {
        List<h> list = this.j;
        return list == null || list.size() <= 0;
        {
        }
    }

    public void s() {
        List<List<h>> list = this.l;
        if (list != null) {
            if (list.size() <= 0) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            for (List list2 : this.l) {
                if (list2 == null || list2.size() <= 0) continue;
                arrayList.add((Object)list2);
            }
            this.l = arrayList;
        }
    }

    public boolean t() {
        return TextUtils.equals((CharSequence)this.i.e().A(), (CharSequence)"flex");
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("DynamicLayoutUnit{id='");
        stringBuilder.append(this.a);
        stringBuilder.append('\'');
        stringBuilder.append(", x=");
        stringBuilder.append(this.b);
        stringBuilder.append(", y=");
        stringBuilder.append(this.c);
        stringBuilder.append(", width=");
        stringBuilder.append(this.f);
        stringBuilder.append(", height=");
        stringBuilder.append(this.g);
        stringBuilder.append(", remainWidth=");
        stringBuilder.append(this.h);
        stringBuilder.append(", rootBrick=");
        stringBuilder.append((Object)this.i);
        stringBuilder.append(", childrenBrickUnits=");
        stringBuilder.append(this.j);
        stringBuilder.append('}');
        return stringBuilder.toString();
    }

    public String u() {
        return this.i.e().w();
    }

    public boolean v() {
        return this.i.e().ai() < 0 || this.i.e().aj() < 0 || this.i.e().ag() < 0 || this.i.e().ah() < 0;
        {
        }
    }
}

