/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  com.bykv.vk.openvk.component.video.a.a.a.c
 *  com.bykv.vk.openvk.component.video.api.c
 *  com.bykv.vk.openvk.component.video.api.f.c
 *  com.bytedance.sdk.component.b.a.b
 *  com.bytedance.sdk.component.b.a.c
 *  com.bytedance.sdk.component.b.a.j
 *  com.bytedance.sdk.component.b.a.j$a
 *  com.bytedance.sdk.component.b.a.n
 *  java.io.File
 *  java.io.IOException
 *  java.io.RandomAccessFile
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.lang.Throwable
 *  java.net.SocketTimeoutException
 *  java.util.concurrent.TimeUnit
 */
package com.bykv.vk.openvk.component.video.a.a.a;

import android.content.Context;
import com.bykv.vk.openvk.component.video.a.a.a.c;
import com.bytedance.sdk.component.b.a.j;
import com.bytedance.sdk.component.b.a.l;
import com.bytedance.sdk.component.b.a.n;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.net.SocketTimeoutException;
import java.util.concurrent.TimeUnit;

public class b
implements c {
    private volatile long a;
    private final Object b;
    private File c;
    private File d;
    private long e;
    private volatile long f;
    private volatile boolean g;
    private volatile boolean h;
    private RandomAccessFile i;
    private final com.bykv.vk.openvk.component.video.api.c.c j;

    /*
     * Exception decompiling
     */
    public b(Context var1, com.bykv.vk.openvk.component.video.api.c.c var2) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl93 : RETURN : trying to set 1 previously set to 0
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

    static /* synthetic */ boolean a(b b2) {
        return b2.h;
    }

    static /* synthetic */ long b(b b2) {
        return b2.e;
    }

    static /* synthetic */ long c(b b2) {
        return b2.a;
    }

    static /* synthetic */ com.bykv.vk.openvk.component.video.api.c.c d(b b2) {
        return b2.j;
    }

    private boolean d() {
        return this.d.exists();
    }

    private long e() {
        if (this.d()) {
            return this.d.length();
        }
        return this.c.length();
    }

    static /* synthetic */ Object e(b b2) {
        return b2.b;
    }

    static /* synthetic */ RandomAccessFile f(b b2) {
        return b2.i;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    private void f() throws IOException {
        Object object;
        Object object2 = object = this.b;
        // MONITORENTER : object2
        if (this.d()) {
            Object[] arrobject = new Object[]{"complete: isCompleted ", this.j.m(), this.j.n()};
            com.bykv.vk.openvk.component.video.api.f.c.b((String)"CSJ_MediaDLPlay", (Object[])arrobject);
            // MONITOREXIT : object2
            return;
        }
        try {
            if (!this.c.renameTo(this.d)) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Error renaming file ");
                stringBuilder.append((Object)this.c);
                stringBuilder.append(" to ");
                stringBuilder.append((Object)this.d);
                stringBuilder.append(" for completion!");
                throw new IOException(stringBuilder.toString());
            }
            RandomAccessFile randomAccessFile = this.i;
            if (randomAccessFile != null) {
                randomAccessFile.close();
            }
            this.i = new RandomAccessFile(this.d, "rw");
            Object[] arrobject = new Object[]{"complete: rename ", this.j.n(), this.j.m()};
            com.bykv.vk.openvk.component.video.api.f.c.b((String)"CSJ_MediaDLPlay", (Object[])arrobject);
            return;
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
            com.bykv.vk.openvk.component.video.api.f.c.b((String)"CSJ_MediaDLPlay", (String)throwable.getMessage());
            // MONITOREXIT : object2
            return;
        }
    }

    static /* synthetic */ long g(b b2) {
        return b2.f;
    }

    static /* synthetic */ File h(b b2) {
        return b2.c;
    }

    static /* synthetic */ void i(b b2) throws IOException {
        b2.f();
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    public int a(long var1_1, byte[] var3_2, int var4_3, int var5_4) throws IOException {
        try {
            if (var1_1 == this.a) {
                return -1;
            }
            var8_7 = 0;
            var9_8 = 0;
            do lbl-1000: // 2 sources:
            {
                if (this.g != false) return -1;
                var19_6 = var10_9 = this.b;
                // MONITORENTER : var19_6
                break;
            } while (true);
        }
        catch (Throwable var6_12) {
            if (var6_12 instanceof IOException == false) throw new IOException();
            throw (IOException)var6_12;
        }
        {
            var12_10 = this.e();
            if (var1_1 < var12_10) {
                var14_11 = new StringBuilder();
                var14_11.append("read:  read ");
                var14_11.append(var1_1);
                var14_11.append(" success");
                com.bykv.vk.openvk.component.video.api.f.c.b((String)"CSJ_MediaDLPlay", (String)var14_11.toString());
                this.i.seek(var1_1);
                var9_8 = this.i.read(var3_2, var4_3, var5_4);
            } else {
                var18_5 = new Object[]{"read: wait at ", var1_1, "  file size = ", var12_10};
                com.bykv.vk.openvk.component.video.api.f.c.b((String)"CSJ_MediaDLPlay", (Object[])var18_5);
                var8_7 += 33;
                this.b.wait(33L);
            }
            // MONITOREXIT : var19_6
            if (var9_8 <= 0) continue;
            return var9_8;
            ** while (var8_7 < 20000)
        }
lbl35: // 2 sources:
        throw new SocketTimeoutException();
    }

    public void a() {
        j.a a2 = com.bykv.vk.openvk.component.video.api.c.d() != null ? com.bykv.vk.openvk.component.video.api.c.d().b() : new j.a("v_cache");
        a2.a((long)this.j.p(), TimeUnit.MILLISECONDS).b((long)this.j.q(), TimeUnit.MILLISECONDS).c((long)this.j.r(), TimeUnit.MILLISECONDS);
        j j2 = a2.a();
        Object[] arrobject = new Object[]{"RANGE, bytes=", this.e, " file hash=", this.j.n()};
        com.bykv.vk.openvk.component.video.api.f.c.b((String)"CSJ_MediaDLPlay", (Object[])arrobject);
        l.a a3 = new l.a();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("bytes=");
        stringBuilder.append(this.e);
        stringBuilder.append("-");
        j2.a(a3.a("RANGE", stringBuilder.toString()).a(this.j.m()).a().b()).a(new com.bytedance.sdk.component.b.a.c(){

            /*
             * Exception decompiling
             */
            public void a(com.bytedance.sdk.component.b.a.b var1_1, n var2_2) throws IOException {
                // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
                // java.lang.IndexOutOfBoundsException: Index: 0, Size: 0
                // java.util.ArrayList.get(ArrayList.java:437)
                // org.benf.cfr.reader.b.a.a.b.ao.a(RemoveDeterministicJumps.java:76)
                // org.benf.cfr.reader.b.a.a.b.ao.a(RemoveDeterministicJumps.java:34)
                // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:443)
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
                b.this.h = false;
                b.this.a = -1L;
            }
        });
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void b() {
        try {
            File file;
            File file2;
            if (!this.g) {
                this.i.close();
            }
            if ((file = this.c) != null) {
                file.setLastModified(System.currentTimeMillis());
            }
            if ((file2 = this.d) != null) {
                file2.setLastModified(System.currentTimeMillis());
            }
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
        }
        this.g = true;
    }

    /*
     * Exception decompiling
     */
    public long c() throws IOException {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Started 3 blocks at once
        // org.benf.cfr.reader.b.a.a.j.b(Op04StructuredStatement.java:409)
        // org.benf.cfr.reader.b.a.a.j.d(Op04StructuredStatement.java:487)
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

}

