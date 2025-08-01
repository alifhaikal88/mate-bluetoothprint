/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.apm.insight.c
 *  com.apm.insight.l.k
 *  com.apm.insight.l.o
 *  java.io.BufferedReader
 *  java.io.Closeable
 *  java.io.File
 *  java.io.FileReader
 *  java.io.Reader
 *  java.lang.Integer
 *  java.lang.NumberFormatException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 *  java.util.HashMap
 *  java.util.List
 *  org.json.JSONArray
 */
package com.apm.insight.nativecrash;

import com.apm.insight.l.k;
import com.apm.insight.l.o;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.File;
import java.io.FileReader;
import java.io.Reader;
import java.util.HashMap;
import java.util.List;
import org.json.JSONArray;

public class d {
    public static int a(String string2) {
        return new a(o.b((String)string2)).a();
    }

    public static JSONArray a(File file, File file2) {
        HashMap<String, List<String>> hashMap = new d(file).b();
        return new e(file2).a(hashMap);
    }

    public static int b(String string2) {
        return new f(o.c((String)string2)).a();
    }

    public static int c(String string2) {
        return new b(o.d((String)string2)).a();
    }

    public static class a
    extends c {
        a(File file) {
            super(file);
            this.b = "Total FD Count:";
            this.c = ":";
            this.d = -2;
        }
    }

    public static class b
    extends c {
        b(File file) {
            super(file);
            this.b = "VmSize:";
            this.c = "\\s+";
            this.d = -1;
        }
    }

    public static class c {
        protected File a;
        protected String b;
        protected String c;
        protected int d;

        public c(File file) {
            this.a = file;
        }

        /*
         * Enabled aggressive block sorting
         * Enabled unnecessary exception pruning
         * Enabled aggressive exception aggregation
         */
        public int a() {
            int n2;
            Throwable throwable;
            BufferedReader bufferedReader;
            block10 : {
                int n3;
                BufferedReader bufferedReader2;
                if (!this.a.exists()) return -1;
                if (!this.a.isFile()) {
                    return -1;
                }
                bufferedReader = null;
                try {
                    bufferedReader2 = new BufferedReader((Reader)new FileReader(this.a));
                    n3 = -1;
                }
                catch (Throwable throwable2) {
                    throwable = throwable2;
                    n2 = -1;
                    break block10;
                }
                try {
                    String string2;
                    while ((string2 = bufferedReader2.readLine()) != null && (n3 = this.a(string2)) == -1) {
                    }
                }
                catch (Throwable throwable3) {
                    n2 = n3;
                    bufferedReader = bufferedReader2;
                }
                k.a((Closeable)bufferedReader2);
                return n3;
            }
            try {
                com.apm.insight.c.a().a("NPTH_CATCH", throwable);
                return n2;
            }
            finally {
                if (bufferedReader != null) {
                    k.a(bufferedReader);
                }
            }
        }

        public int a(String string2) {
            int n2 = this.d;
            if (string2.startsWith(this.b)) {
                String[] arrstring = string2.split(this.c);
                try {
                    n2 = Integer.parseInt((String)arrstring[1].trim());
                }
                catch (NumberFormatException numberFormatException) {
                    com.apm.insight.c.a().a("NPTH_CATCH", (Throwable)numberFormatException);
                }
                if (n2 < 0) {
                    n2 = -2;
                }
            }
            return n2;
        }
    }

    public static class d
    extends c {
        d(File file) {
            super(file);
        }

        /*
         * Exception decompiling
         */
        public HashMap<String, List<String>> b() {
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
    }

    public static class e
    extends c {
        e(File file) {
            super(file);
        }

        /*
         * Exception decompiling
         */
        public JSONArray a(HashMap<String, List<String>> var1) {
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
    }

    public static class f
    extends c {
        f(File file) {
            super(file);
            this.b = "Total Threads Count:";
            this.c = ":";
            this.d = -2;
        }
    }

}

