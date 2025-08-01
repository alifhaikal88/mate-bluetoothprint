/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.text.TextUtils
 *  com.bytedance.sdk.component.e.a.a.a.c
 *  com.bytedance.sdk.component.e.a.a.e
 *  com.bytedance.sdk.component.e.a.b.a.a
 *  com.bytedance.sdk.component.e.a.b.d
 *  com.bytedance.sdk.component.e.a.d.a
 *  com.bytedance.sdk.component.e.a.d.b.a
 *  com.bytedance.sdk.component.e.a.i
 *  java.lang.CharSequence
 *  java.lang.Iterable
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.ArrayList
 *  java.util.LinkedList
 *  java.util.List
 *  java.util.concurrent.atomic.AtomicLong
 */
package com.bytedance.sdk.component.e.a.a.a.a;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.component.e.a.a.a.a.c;
import com.bytedance.sdk.component.e.a.a.e;
import com.bytedance.sdk.component.e.a.b.d;
import com.bytedance.sdk.component.e.a.c.b;
import com.bytedance.sdk.component.e.a.i;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

public class a
extends c {
    protected List<String> a = new ArrayList();
    private final Context c;
    private com.bytedance.sdk.component.e.a.d.b.a d;

    public a(Context context, com.bytedance.sdk.component.e.a.d.b.a a2) {
        super(context);
        this.c = context;
        this.d = a2;
        if (a2 == null) {
            this.d = com.bytedance.sdk.component.e.a.d.b.a.c();
        }
    }

    private static String a(String string, String string2) {
        if (!TextUtils.isEmpty((CharSequence)string)) {
            return string;
        }
        return string2;
    }

    private static String a(String string, List<?> list, int n2, boolean bl) {
        String string2 = bl ? " IN " : " NOT IN ";
        String string3 = bl ? " OR " : " AND ";
        int n3 = Math.min((int)n2, (int)1000);
        int n4 = list.size();
        int n5 = n4 % n3 == 0 ? n4 / n3 : 1 + n4 / n3;
        StringBuilder stringBuilder = new StringBuilder();
        for (int i2 = 0; i2 < n5; ++i2) {
            int n6 = i2 * n3;
            String string4 = a.a(TextUtils.join((CharSequence)"','", (Iterable)list.subList(n6, Math.min((int)(n6 + n3), (int)n4))), "");
            if (i2 != 0) {
                stringBuilder.append(string3);
            }
            stringBuilder.append(string);
            stringBuilder.append(string2);
            stringBuilder.append("('");
            stringBuilder.append(string4);
            stringBuilder.append("')");
        }
        String string5 = stringBuilder.toString();
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append(string);
        stringBuilder2.append(string2);
        stringBuilder2.append("('')");
        return a.a(string5, stringBuilder2.toString());
    }

    public static String e() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("CREATE TABLE IF NOT EXISTS ");
        stringBuilder.append(i.e().b().b());
        stringBuilder.append(" (_id INTEGER PRIMARY KEY AUTOINCREMENT,");
        stringBuilder.append("id");
        stringBuilder.append(" TEXT UNIQUE,");
        stringBuilder.append("value");
        stringBuilder.append(" TEXT ,");
        stringBuilder.append("gen_time");
        stringBuilder.append(" TEXT , ");
        stringBuilder.append("retry");
        stringBuilder.append(" INTEGER default 0 , ");
        stringBuilder.append("encrypt");
        stringBuilder.append(" INTEGER default 0");
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    /*
     * Exception decompiling
     */
    public int a() {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl53.1 : ILOAD_2 : trying to set 0 previously set to 1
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

    /*
     * Exception decompiling
     */
    public List<com.bytedance.sdk.component.e.a.d.a> a(int var1, String var2) {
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

    public List<com.bytedance.sdk.component.e.a.d.a> a(String string) {
        com.bytedance.sdk.component.e.a.d.b.a a2 = this.d;
        if (a2 == null) {
            return new ArrayList();
        }
        return this.a(a2.b(), string);
    }

    protected void a(List<String> list) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.b());
        stringBuilder.append(" adevent repo delete: ");
        stringBuilder.append(list.size());
        com.bytedance.sdk.component.e.a.c.c.a("PADLT", stringBuilder.toString());
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("DELETE FROM ");
        stringBuilder2.append(this.b());
        stringBuilder2.append(" WHERE ");
        stringBuilder2.append(a.a("id", list, 1000, true));
        String string = stringBuilder2.toString();
        com.bytedance.sdk.component.e.a.a.a.c.a((Context)this.f(), (String)string);
        b.a(d.d.Y(), list.size());
        this.c(list);
    }

    public boolean a(int n2) {
        if (this.d == null) {
            return false;
        }
        int n3 = this.a();
        int n4 = this.d.a();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("");
        stringBuilder.append(this.b());
        stringBuilder.append(" check dbCount:");
        stringBuilder.append(n3);
        stringBuilder.append(" MaxCacheCount:");
        stringBuilder.append(n4);
        stringBuilder.append(" message:");
        stringBuilder.append(n2);
        com.bytedance.sdk.component.e.a.c.c.c(stringBuilder.toString());
        if (com.bytedance.sdk.component.e.a.c.a.b() && (n2 == 1 || n2 == 2)) {
            boolean bl = false;
            if (n3 >= 1) {
                bl = true;
            }
            return bl;
        }
        boolean bl = false;
        if (n3 >= n4) {
            bl = true;
        }
        return bl;
    }

    @Override
    public String b() {
        e e2 = i.e().b();
        if (e2 != null) {
            return e2.b();
        }
        return null;
    }

    public void b(List<com.bytedance.sdk.component.e.a.d.a> list) {
        if (list != null) {
            if (list.size() == 0) {
                return;
            }
            LinkedList linkedList = new LinkedList();
            for (com.bytedance.sdk.component.e.a.d.a a2 : list) {
                linkedList.add((Object)a2.c());
                com.bytedance.sdk.component.e.a.c.a.j(a2);
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(this.b());
            stringBuilder.append(" adevent repo delete: ");
            stringBuilder.append(linkedList.size());
            com.bytedance.sdk.component.e.a.c.c.a("PADLT", stringBuilder.toString());
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("DELETE FROM ");
            stringBuilder2.append(this.b());
            stringBuilder2.append(" WHERE ");
            stringBuilder2.append(a.a("id", linkedList, 1000, true));
            String string = stringBuilder2.toString();
            com.bytedance.sdk.component.e.a.a.a.c.a((Context)this.f(), (String)string);
            this.c((List<String>)linkedList);
        }
    }

    public byte c() {
        return 2;
    }

    public byte d() {
        return 0;
    }
}

