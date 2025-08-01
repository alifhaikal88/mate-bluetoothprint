/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  java.io.Closeable
 *  java.io.File
 *  java.io.IOException
 *  java.io.InputStream
 *  java.io.RandomAccessFile
 *  java.lang.Class
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.ArrayList
 *  java.util.Iterator
 *  java.util.List
 *  java.util.concurrent.TimeUnit
 */
package com.bykv.vk.openvk.component.video.a.a.b;

import android.content.Context;
import com.bykv.vk.openvk.component.video.a.a.b.c;
import com.bykv.vk.openvk.component.video.api.e.a;
import com.bytedance.sdk.component.b.a.j;
import com.bytedance.sdk.component.b.a.l;
import com.bytedance.sdk.component.b.a.n;
import com.bytedance.sdk.component.b.a.o;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;

public class b {
    private Context a;
    private com.bykv.vk.openvk.component.video.api.c.c b;
    private volatile boolean c = false;
    private File d = null;
    private File e = null;
    private final List<a.a> f = new ArrayList();
    private volatile boolean g = false;

    public b(Context context, com.bykv.vk.openvk.component.video.api.c.c c2) {
        this.a = context;
        this.b = c2;
        this.d = com.bykv.vk.openvk.component.video.a.e.b.b(c2.b(), c2.n());
        this.e = com.bykv.vk.openvk.component.video.a.e.b.c(c2.b(), c2.n());
    }

    static /* synthetic */ void a(b b2, com.bykv.vk.openvk.component.video.api.c.c c2, int n2) {
        b2.b(c2, n2);
    }

    static /* synthetic */ void a(b b2, Closeable closeable) {
        b2.a(closeable);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void a(com.bykv.vk.openvk.component.video.api.c.c c2, int n2) {
        Class<a.a> class_ = a.a.class;
        synchronized (a.a.class) {
            Iterator iterator = this.f.iterator();
            while (iterator.hasNext()) {
                a.a a2 = (a.a)iterator.next();
                if (a2 == null) continue;
                a2.a(c2, n2);
            }
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void a(com.bykv.vk.openvk.component.video.api.c.c c2, int n2, String string2) {
        Class<a.a> class_ = a.a.class;
        synchronized (a.a.class) {
            Iterator iterator = this.f.iterator();
            while (iterator.hasNext()) {
                a.a a2 = (a.a)iterator.next();
                if (a2 == null) continue;
                a2.a(c2, n2, string2);
            }
            return;
        }
    }

    /*
     * Exception decompiling
     */
    private void a(Closeable var1) {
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

    static /* synthetic */ File b(b b2) {
        return b2.d;
    }

    static /* synthetic */ void b(b b2, com.bykv.vk.openvk.component.video.api.c.c c2, int n2) {
        b2.a(c2, n2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void b(com.bykv.vk.openvk.component.video.api.c.c c2, int n2) {
        Class<a.a> class_ = a.a.class;
        synchronized (a.a.class) {
            Iterator iterator = this.f.iterator();
            while (iterator.hasNext()) {
                a.a a2 = (a.a)iterator.next();
                if (a2 == null) continue;
                a2.b(c2, n2);
            }
            return;
        }
    }

    private boolean b() {
        if (this.e.exists()) {
            return true;
        }
        if (!this.b.j()) {
            if (this.d.length() >= (long)this.b.c()) {
                return true;
            }
            return this.b.a() > 0 && this.d.length() >= (long)this.b.a();
        }
        return false;
    }

    private void c() {
        j.a a2 = com.bykv.vk.openvk.component.video.api.c.d() != null ? com.bykv.vk.openvk.component.video.api.c.d().b() : new j.a("v_preload");
        a2.a(this.b.p(), TimeUnit.MILLISECONDS).b(this.b.q(), TimeUnit.MILLISECONDS).c(this.b.r(), TimeUnit.MILLISECONDS);
        j j2 = a2.a();
        l.a a3 = new l.a();
        final long l2 = this.d.length();
        int n2 = this.b.c();
        boolean bl = this.b.j();
        int n3 = this.b.a();
        if (n3 > 0) {
            if ((long)n3 >= this.b.i()) {
                bl = true;
            } else {
                n2 = n3;
            }
        }
        if (bl) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("bytes=");
            stringBuilder.append(l2);
            stringBuilder.append("-");
            a3.a("RANGE", stringBuilder.toString()).a(this.b.m()).a().b();
        } else {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("bytes=");
            stringBuilder.append(l2);
            stringBuilder.append("-");
            stringBuilder.append(n2);
            a3.a("RANGE", stringBuilder.toString()).a(this.b.m()).a().b();
        }
        j2.a(a3.b()).a(new com.bytedance.sdk.component.b.a.c(){

            /*
             * Unable to fully structure code
             * Enabled force condition propagation
             * Lifted jumps to return sites
             */
            @Override
            public void a(com.bytedance.sdk.component.b.a.b var1_1, n var2_2) throws IOException {
                block42 : {
                    block40 : {
                        block41 : {
                            block37 : {
                                block44 : {
                                    block47 : {
                                        block49 : {
                                            block48 : {
                                                block43 : {
                                                    block45 : {
                                                        block46 : {
                                                            block36 : {
                                                                block35 : {
                                                                    block34 : {
                                                                        block33 : {
                                                                            var3_3 = l2;
                                                                            var5_4 = 1;
                                                                            if (var2_2 == null) break block45;
                                                                            var22_5 = var2_2.d();
                                                                            if (var22_5) break block33;
                                                                            try {
                                                                                var40_6 = b.this;
                                                                                b.a(var40_6, b.a(var40_6), var2_2.c(), var2_2.e());
                                                                            }
                                                                            catch (Throwable var7_8) {
                                                                                var6_18 = " Preload size=";
                                                                                var8_19 = 601;
                                                                                var9_20 = null;
                                                                                var10_21 = null;
                                                                                var11_22 = null;
                                                                            }
                                                                            b.a(b.this, null);
                                                                            b.a(b.this, null);
                                                                            b.a(b.this, null);
                                                                            b.a(b.this, var2_2);
                                                                            var41_7 = new Object[4];
                                                                            var41_7[0] = "Pre finally ";
                                                                            var41_7[var5_4] = b.a(b.this).m();
                                                                            var41_7[2] = " Preload size=";
                                                                            var41_7[3] = b.a(b.this).c();
                                                                            com.bykv.vk.openvk.component.video.api.f.c.b("VideoPreload", var41_7);
lbl20: // 3 sources:
                                                                            do {
                                                                                c.a(b.a(b.this));
                                                                                return;
                                                                                break;
                                                                            } while (true);
                                                                            break block37;
                                                                        }
                                                                        var23_23 = var2_2.f();
                                                                        var20_24 = var2_2.f();
                                                                        if (!var22_5 || var20_24 == null) break block34;
                                                                        var6_18 = " Preload size=";
                                                                        try {
                                                                            var37_25 = l2 + var20_24.a();
                                                                            var39_26 = var20_24.c();
                                                                            var24_27 = var37_25;
                                                                            var10_21 = var39_26;
                                                                            break block35;
                                                                        }
                                                                        catch (Throwable var7_9) {
                                                                            var10_21 = null;
                                                                            var11_22 = null;
                                                                            break block36;
                                                                        }
                                                                    }
                                                                    var6_18 = " Preload size=";
                                                                    var10_21 = null;
                                                                    var24_27 = 0L;
                                                                }
                                                                if (var10_21 != null) break block46;
                                                                try {
                                                                    var35_28 = b.this;
                                                                    b.a(var35_28, b.a(var35_28), var2_2.c(), var2_2.e());
                                                                }
                                                                catch (Throwable var7_10) {
                                                                    var11_22 = null;
                                                                }
                                                                b.a(b.this, null);
                                                                b.a(b.this, (Closeable)var10_21);
                                                                b.a(b.this, var20_24);
                                                                b.a(b.this, var2_2);
                                                                var36_29 = new Object[4];
                                                                var36_29[0] = "Pre finally ";
                                                                var36_29[var5_4] = b.a(b.this).m();
                                                                var36_29[2] = var6_18;
                                                                var36_29[3] = b.a(b.this).c();
                                                                com.bykv.vk.openvk.component.video.api.f.c.b("VideoPreload", var36_29);
                                                                ** GOTO lbl20
                                                            }
lbl70: // 2 sources:
                                                            do {
                                                                var9_20 = var20_24;
                                                                var8_19 = 601;
                                                                break block37;
                                                                break;
                                                            } while (true);
                                                        }
                                                        var11_22 = new RandomAccessFile(b.b(b.this), "rw");
                                                        var26_30 = new byte[8192];
                                                        var27_31 = 0L;
                                                        var29_32 = 0;
lbl81: // 2 sources:
                                                        do {
                                                            block38 : {
                                                                block39 : {
                                                                    var30_33 = var10_21.read(var26_30, var29_32, 8192 - var29_32);
                                                                    if (var30_33 == -1) break block38;
                                                                    if (!b.c(b.this)) break block39;
                                                                    var32_35 = b.this;
                                                                    b.a(var32_35, b.a(var32_35), var2_2.c());
                                                                    b.a(b.this, (Closeable)var11_22);
                                                                    b.a(b.this, (Closeable)var10_21);
                                                                    b.a(b.this, var20_24);
                                                                    b.a(b.this, var2_2);
                                                                    var33_36 = new Object[4];
                                                                    var33_36[0] = "Pre finally ";
                                                                    var33_36[var5_4] = b.a(b.this).m();
                                                                    var33_36[2] = var6_18;
                                                                    var33_36[3] = b.a(b.this).c();
                                                                    com.bykv.vk.openvk.component.video.api.f.c.b("VideoPreload", var33_36);
                                                                    ** continue;
                                                                }
                                                                var29_32 += var30_33;
                                                                if ((var27_31 += (long)var30_33) % 8192L == 0L) break block40;
                                                                if (var27_31 != var24_27 - l2) break block41;
                                                                break block40;
lbl106: // 2 sources:
                                                                while (var31_34) {
                                                                    com.bykv.vk.openvk.component.video.a.e.b.a(var11_22, var26_30, Long.valueOf((long)var3_3).intValue(), var29_32, b.a(b.this).n());
                                                                    var3_3 += (long)var29_32;
                                                                    var29_32 = 0;
                                                                    break block42;
                                                                }
                                                                break block42;
                                                            }
                                                            try {
                                                                if (b.a(b.this).j() && var24_27 == b.b(b.this).length()) {
                                                                    b.d(b.this);
                                                                }
                                                                var34_37 = b.this;
                                                                b.b(var34_37, b.a(var34_37), var2_2.c());
                                                                var19_38 = var11_22;
                                                                break block43;
                                                            }
                                                            catch (Throwable var7_12) {
                                                                ** continue;
                                                            }
                                                            break;
                                                        } while (true);
                                                        catch (Throwable var7_13) {
                                                            var9_20 = var20_24;
                                                            var8_19 = 601;
                                                            break block44;
                                                        }
                                                        catch (Throwable var7_14) {
                                                            var6_18 = " Preload size=";
                                                            var9_20 = var23_23;
                                                            var8_19 = 601;
                                                        }
                                                        break block47;
                                                        catch (Throwable var7_15) {
                                                            var6_18 = " Preload size=";
                                                        }
                                                        break block48;
                                                    }
                                                    var6_18 = " Preload size=";
                                                    var17_39 = b.this;
                                                    var18_40 = b.a(var17_39);
                                                    var8_19 = 601;
                                                    try {
                                                        b.a(var17_39, var18_40, var8_19, "Network link failed.");
                                                        var19_38 = null;
                                                        var10_21 = null;
                                                        var20_24 = null;
                                                    }
                                                    catch (Throwable var7_16) {}
                                                }
                                                b.a(b.this, var19_38);
                                                b.a(b.this, var10_21);
                                                b.a(b.this, var20_24);
                                                b.a(b.this, var2_2);
                                                var21_41 = new Object[]{"Pre finally ", b.a(b.this).m(), var6_18, b.a(b.this).c()};
                                                com.bykv.vk.openvk.component.video.api.f.c.b("VideoPreload", var21_41);
lbl153: // 2 sources:
                                                do {
                                                    c.a(b.a(b.this));
                                                    return;
                                                    break;
                                                } while (true);
                                                break block49;
                                                catch (Throwable var7_17) {
                                                    // empty catch block
                                                }
                                            }
                                            var8_19 = 601;
                                        }
                                        var9_20 = null;
                                    }
                                    var10_21 = null;
                                }
                                var11_22 = null;
                            }
                            try {
                                var7_11.printStackTrace();
                                b.e(b.this);
                                var14_42 = b.this;
                                var15_43 = b.a(var14_42);
                                if (var2_2 == null) ** GOTO lbl186
                            }
                            catch (Throwable var12_45) {
                                b.a(b.this, var11_22);
                                b.a(b.this, var10_21);
                                b.a(b.this, var9_20);
                                b.a(b.this, var2_2);
                                var13_46 = new Object[]{"Pre finally ", b.a(b.this).m(), var6_18, b.a(b.this).c()};
                                com.bykv.vk.openvk.component.video.api.f.c.b("VideoPreload", var13_46);
                                c.a(b.a(b.this));
                                throw var12_45;
                            }
                            var8_19 = var2_2.c();
lbl186: // 2 sources:
                            b.a(var14_42, var15_43, var8_19, var7_11.getMessage());
                            b.a(b.this, (Closeable)var11_22);
                            b.a(b.this, (Closeable)var10_21);
                            b.a(b.this, var9_20);
                            b.a(b.this, var2_2);
                            var16_44 = new Object[]{"Pre finally ", b.a(b.this).m(), var6_18, b.a(b.this).c()};
                            com.bykv.vk.openvk.component.video.api.f.c.b("VideoPreload", var16_44);
                            ** while (true)
                        }
                        var31_34 = false;
                        ** GOTO lbl106
                    }
                    var31_34 = true;
                    ** GOTO lbl106
                }
                var5_4 = 1;
                ** while (true)
            }

            @Override
            public void a(com.bytedance.sdk.component.b.a.b b2, IOException iOException) {
                b b3 = b.this;
                b3.a(b3.b, 601, iOException.getMessage());
                c.a(b.this.b);
            }
        });
    }

    static /* synthetic */ boolean c(b b2) {
        return b2.c;
    }

    private void d() {
        try {
            this.e.delete();
            this.d.delete();
            return;
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
            return;
        }
    }

    static /* synthetic */ void d(b b2) {
        b2.e();
    }

    private void e() {
        try {
            if (this.d.renameTo(this.e)) {
                return;
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Error renaming file ");
            stringBuilder.append((Object)this.d);
            stringBuilder.append(" to ");
            stringBuilder.append((Object)this.e);
            stringBuilder.append(" for completion!");
            throw new IOException(stringBuilder.toString());
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
            com.bykv.vk.openvk.component.video.api.f.c.b("VideoPreload", throwable.getMessage());
            return;
        }
    }

    static /* synthetic */ void e(b b2) {
        b2.d();
    }

    public com.bykv.vk.openvk.component.video.api.c.c a() {
        return this.b;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(a.a a2) {
        if (this.g) {
            Class<a.a> class_ = a.a.class;
            synchronized (a.a.class) {
                this.f.add((Object)a2);
                // ** MonitorExit[var5_2] (shouldn't be in output)
                return;
            }
        }
        this.f.add((Object)a2);
        if (this.b()) {
            com.bykv.vk.openvk.component.video.api.f.c.b("VideoPreload", "Cache file is exist");
            this.b.g(1);
            this.a(this.b, 200);
            c.a(this.b);
            return;
        }
        this.g = true;
        this.b.g(0);
        this.c();
    }

    public void a(boolean bl) {
        this.c = bl;
    }

}

