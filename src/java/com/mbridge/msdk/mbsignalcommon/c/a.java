/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Class
 *  java.lang.ClassLoader
 *  java.lang.Exception
 *  java.lang.IllegalAccessException
 *  java.lang.IllegalArgumentException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.lang.reflect.InvocationTargetException
 *  java.lang.reflect.Method
 */
package com.mbridge.msdk.mbsignalcommon.c;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public final class a {
    private static a a;

    public static <T> c<T> a(ClassLoader classLoader, String string2) throws b.a {
        try {
            c c2 = new c(classLoader.loadClass(string2));
            return c2;
        }
        catch (Exception exception) {
            a.b(new b.a(exception));
            return new c(null);
        }
    }

    static /* synthetic */ void a(b.a a2) throws b.a {
        a.b(a2);
    }

    private static void b(b.a a2) throws b.a {
        a a3 = a;
        if (a3 != null && a3.a(a2)) {
            return;
        }
        throw a2;
    }

    public static interface a {
        public boolean a(b.a var1);
    }

    public static abstract class b {

        public static final class a
        extends Throwable {
            private Class<?> a;
            private String b;

            public a(Exception exception) {
                super((Throwable)exception);
            }

            public a(String string2) {
                super(string2);
            }

            public final void a(Class<?> class_) {
                this.a = class_;
            }

            public final void a(String string2) {
                this.b = string2;
            }

            public final String toString() {
                if (this.getCause() != null) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(this.getClass().getName());
                    stringBuilder.append(": ");
                    stringBuilder.append((Object)this.getCause());
                    return stringBuilder.toString();
                }
                return super.toString();
            }
        }

    }

    public static final class c<C> {
        protected Class<C> a;

        public c(Class<C> class_) {
            this.a = class_;
        }

        public final /* varargs */ d a(String string2, Class<?> ... arrclass) throws b.a {
            return new d(this.a, string2, arrclass, 0);
        }
    }

    public static final class d {
        protected final Method a;

        /*
         * Exception decompiling
         */
        d(Class<?> var1_1, String var2_2, Class<?>[] var3_3, int var4_4) throws b.a {
            // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
            // org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [7[UNCONDITIONALDOLOOP]], but top level block is 0[TRYBLOCK]
            // org.benf.cfr.reader.b.a.a.j.a(Op04StructuredStatement.java:432)
            // org.benf.cfr.reader.b.a.a.j.d(Op04StructuredStatement.java:484)
            // org.benf.cfr.reader.b.a.a.i.a(Op03SimpleStatement.java:607)
            // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:692)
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

        public final /* varargs */ Object a(Object object, Object ... arrobject) throws IllegalArgumentException, InvocationTargetException {
            try {
                Object object2 = this.a.invoke(object, arrobject);
                return object2;
            }
            catch (IllegalAccessException illegalAccessException) {
                illegalAccessException.printStackTrace();
                return null;
            }
        }

        public final Method a() {
            return this.a;
        }
    }

}

