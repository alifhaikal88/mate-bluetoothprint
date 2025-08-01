/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.util.Log
 *  java.io.ByteArrayOutputStream
 *  java.io.Closeable
 *  java.io.File
 *  java.io.IOException
 *  java.io.InputStream
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 *  java.util.concurrent.ExecutorService
 */
package com.bytedance.sdk.component.d.c.a.a;

import android.util.Log;
import com.bytedance.sdk.component.d.c;
import com.bytedance.sdk.component.d.c.a.a.a;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.ExecutorService;

public class b
implements c {
    private long a;
    private a b;

    public b(File file, long l2, ExecutorService executorService) {
        this.a = l2;
        try {
            this.b = a.a(file, 20210302, 1, l2, executorService);
            return;
        }
        catch (IOException iOException) {
            Log.w((String)"LruCountDiskCache", (String)iOException.toString());
            return;
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public InputStream a(String string) {
        a a2 = this.b;
        if (a2 == null) {
            return null;
        }
        a.c c2 = a2.a(string);
        if (c2 == null) return null;
        try {
            return c2.a(0);
        }
        catch (IOException iOException) {
            Log.w((String)"LruCountDiskCache", (String)iOException.getMessage());
        }
        return null;
    }

    @Override
    public /* synthetic */ Object a(Object object) {
        return this.b((String)object);
    }

    /*
     * Exception decompiling
     */
    @Override
    public boolean a(String var1, byte[] var2) {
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

    @Override
    public /* synthetic */ boolean b(Object object) {
        return this.c((String)object);
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    public byte[] b(String var1_1) {
        block15 : {
            block14 : {
                block17 : {
                    block16 : {
                        block13 : {
                            var2_2 = this.b;
                            if (var2_2 == null) return null;
                            if (var1_1 == null) {
                                return null;
                            }
                            var9_3 = var2_2.a(var1_1);
                            if (var9_3 != null) break block13;
                            com.bytedance.sdk.component.d.c.c.b.a(null);
                            com.bytedance.sdk.component.d.c.c.b.a(null);
                            return null;
                        }
                        var4_4 = var9_3.a(0);
                        if (var4_4 == null) break block14;
                        var5_5 = new ByteArrayOutputStream();
                        try {
                            var11_6 = new byte[1024];
                            while ((var12_7 = var4_4.read(var11_6)) != -1) {
                                var5_5.write(var11_6, 0, var12_7);
                            }
                            break block15;
                        }
                        catch (IOException var3_9) {
                            break block16;
                        }
                        catch (Throwable var6_13) {
                            var7_17 = null;
                            var5_5 = null;
                            break block17;
                        }
                        catch (IOException var3_10) {
                            var4_4 = null;
                            var5_5 = null;
                            break block16;
                        }
                        catch (Throwable var6_16) {
                            var5_5 = null;
                            ** GOTO lbl-1000
                        }
                        catch (IOException var3_12) {
                            var5_5 = null;
                        }
                    }
                    try {
                        Log.w((String)"LruCountDiskCache", (String)var3_11.toString());
                    }
                    catch (Throwable var6_14) lbl-1000: // 2 sources:
                    {
                        var7_17 = var4_4;
                    }
                    com.bytedance.sdk.component.d.c.c.b.a((Closeable)var4_4);
                    com.bytedance.sdk.component.d.c.c.b.a(var5_5);
                    return null;
                }
                com.bytedance.sdk.component.d.c.c.b.a(var7_17);
                com.bytedance.sdk.component.d.c.c.b.a(var5_5);
                throw var6_15;
            }
            var5_5 = null;
        }
        var10_8 = var5_5.toByteArray();
        com.bytedance.sdk.component.d.c.c.b.a((Closeable)var4_4);
        com.bytedance.sdk.component.d.c.c.b.a((Closeable)var5_5);
        return var10_8;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    public boolean c(String string) {
        Throwable throwable2222;
        a.c c2;
        boolean bl;
        block4 : {
            c2 = this.b.a(string);
            bl = false;
            if (c2 == null) break block4;
            bl = true;
        }
        com.bytedance.sdk.component.d.c.c.b.a(c2);
        return bl;
        {
            catch (Throwable throwable2222) {
            }
            catch (IOException iOException) {}
            {
                Log.w((String)"LruCountDiskCache", (String)iOException.getMessage());
            }
            com.bytedance.sdk.component.d.c.c.b.a(null);
            return false;
        }
        com.bytedance.sdk.component.d.c.c.b.a(null);
        throw throwable2222;
    }
}

