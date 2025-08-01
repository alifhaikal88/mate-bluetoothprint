/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  com.bykv.vk.openvk.component.video.a.b.a
 *  com.bykv.vk.openvk.component.video.a.b.a.a
 *  com.bykv.vk.openvk.component.video.a.b.b.c
 *  com.bykv.vk.openvk.component.video.a.b.c.a
 *  com.bykv.vk.openvk.component.video.a.b.c.b
 *  com.bykv.vk.openvk.component.video.a.b.c.c
 *  com.bykv.vk.openvk.component.video.a.b.h
 *  com.bykv.vk.openvk.component.video.a.b.h$a
 *  com.bykv.vk.openvk.component.video.a.b.i
 *  com.bykv.vk.openvk.component.video.a.b.i$b
 *  com.bykv.vk.openvk.component.video.a.b.l
 *  com.bykv.vk.openvk.component.video.a.b.l$a
 *  java.io.IOException
 *  java.lang.Boolean
 *  java.lang.CharSequence
 *  java.lang.IllegalArgumentException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 *  java.net.SocketTimeoutException
 *  java.util.List
 */
package com.bykv.vk.openvk.component.video.a.b;

import android.text.TextUtils;
import com.bykv.vk.openvk.component.video.a.b.b.c;
import com.bykv.vk.openvk.component.video.a.b.h;
import com.bykv.vk.openvk.component.video.a.b.i;
import com.bykv.vk.openvk.component.video.a.b.l;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.util.List;

class b
extends com.bykv.vk.openvk.component.video.a.b.a {
    final Object m;
    final Object n;
    private final int o;
    private final b p;
    private volatile h.a q;
    private volatile com.bykv.vk.openvk.component.video.a.b.c.b r;

    b(a a2) {
        super(a2.d, a2.e);
        this.o = a2.g;
        this.p = a2.i;
        this.m = this;
        this.g = a2.a;
        this.h = a2.b;
        this.f = a2.f;
        this.j = a2.c;
        this.i = a2.h;
        this.n = a2.j;
    }

    /*
     * Exception decompiling
     */
    private void a(l.a var1_1) throws IOException, h.a, com.bykv.vk.openvk.component.video.a.b.c.a, com.bykv.vk.openvk.component.video.a.b.c.b {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [1[TRYBLOCK]], but top level block is 11[WHILELOOP]
        // org.benf.cfr.reader.b.a.a.j.a(Op04StructuredStatement.java:432)
        // org.benf.cfr.reader.b.a.a.j.d(Op04StructuredStatement.java:484)
        // org.benf.cfr.reader.b.a.a.i.a(Op03SimpleStatement.java:607)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:692)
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

    private boolean j() throws com.bykv.vk.openvk.component.video.a.b.c.a {
        while (this.j.a()) {
            this.e();
            l.a a2 = this.j.b();
            try {
                this.a(a2);
                return true;
            }
            catch (Throwable throwable) {
                return false;
            }
            catch (com.bykv.vk.openvk.component.video.a.b.c.b b2) {
                this.r = b2;
                return false;
            }
            catch (h.a a3) {
                this.q = a3;
                this.a(Boolean.valueOf((boolean)this.g()), this.g, (Throwable)a3);
                return false;
            }
            catch (IOException iOException) {
                if (iOException instanceof SocketTimeoutException) {
                    a2.b();
                }
                if (this.b()) continue;
                this.a(Boolean.valueOf((boolean)this.g()), this.g, (Throwable)iOException);
            }
            catch (com.bykv.vk.openvk.component.video.a.b.c.c c2) {
                a2.a();
                this.a(Boolean.valueOf((boolean)this.g()), this.g, (Throwable)c2);
            }
        }
        return false;
    }

    h.a h() {
        return this.q;
    }

    com.bykv.vk.openvk.component.video.a.b.c.b i() {
        return this.r;
    }

    /*
     * Exception decompiling
     */
    public void run() {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl12.1 : ALOAD_0 : trying to set 1 previously set to 0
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

    static final class a {
        String a;
        String b;
        l c;
        com.bykv.vk.openvk.component.video.a.b.a.a d;
        c e;
        List<i.b> f;
        int g;
        i h;
        b i;
        Object j;

        a() {
        }

        a a(int n2) {
            this.g = n2;
            return this;
        }

        a a(com.bykv.vk.openvk.component.video.a.b.a.a a2) {
            if (a2 != null) {
                this.d = a2;
                return this;
            }
            throw new IllegalArgumentException("cache == null");
        }

        a a(b b2) {
            this.i = b2;
            return this;
        }

        a a(c c2) {
            if (c2 != null) {
                this.e = c2;
                return this;
            }
            throw new IllegalArgumentException("db == null");
        }

        a a(i i2) {
            this.h = i2;
            return this;
        }

        a a(l l2) {
            if (l2 != null) {
                this.c = l2;
                return this;
            }
            throw new IllegalArgumentException("urls is empty");
        }

        a a(Object object) {
            this.j = object;
            return this;
        }

        a a(String string2) {
            if (!TextUtils.isEmpty((CharSequence)string2)) {
                this.a = string2;
                return this;
            }
            throw new IllegalArgumentException("rawKey == null");
        }

        a a(List<i.b> list) {
            this.f = list;
            return this;
        }

        b a() {
            if (this.d != null && this.e != null && !TextUtils.isEmpty((CharSequence)this.a) && !TextUtils.isEmpty((CharSequence)this.b) && this.c != null) {
                return new b(this);
            }
            throw new IllegalArgumentException();
        }

        a b(String string2) {
            if (!TextUtils.isEmpty((CharSequence)string2)) {
                this.b = string2;
                return this;
            }
            throw new IllegalArgumentException("key == null");
        }
    }

    public static interface b {
        public void a(b var1);
    }

}

