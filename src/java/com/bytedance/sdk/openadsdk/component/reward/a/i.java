/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.Context
 *  android.content.res.Configuration
 *  android.content.res.Resources
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.util.Log
 *  android.view.View
 *  android.view.View$OnLayoutChangeListener
 *  android.view.View$OnSystemUiVisibilityChangeListener
 *  android.view.Window
 *  com.bytedance.sdk.component.utils.l
 *  com.bytedance.sdk.component.utils.x
 *  com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
 *  com.bytedance.sdk.openadsdk.component.reward.a.a
 *  com.bytedance.sdk.openadsdk.core.model.q
 *  com.bytedance.sdk.openadsdk.core.o
 *  com.bytedance.sdk.openadsdk.utils.ad
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.Throwable
 */
package com.bytedance.sdk.openadsdk.component.reward.a;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.Window;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.component.utils.x;
import com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.utils.ad;

public class i {
    protected int a = 0;
    private final com.bytedance.sdk.openadsdk.component.reward.a.a b;
    private boolean c = true;
    private a d;

    public i(com.bytedance.sdk.openadsdk.component.reward.a.a a2) {
        this.b = a2;
        this.c();
        try {
            this.a = ad.c((Context)a2.V, (float)ad.a());
            a2.V.requestWindowFeature(1);
            a2.V.getWindow().addFlags(16777344);
            if (a2.j == 2 || !ad.c((Activity)a2.V)) {
                a2.V.getWindow().addFlags(1024);
                return;
            }
        }
        catch (Throwable throwable) {
            Log.e((String)"TTAD.RFSM", (String)"init: ", (Throwable)throwable);
        }
    }

    static /* synthetic */ com.bytedance.sdk.openadsdk.component.reward.a.a a(i i2) {
        return i2.b;
    }

    private float[] b(int n2) {
        float f2;
        float f3;
        boolean bl;
        boolean bl2 = this.b.j == 1;
        if (bl2 != (bl = (f2 = this.f()) > (f3 = this.e()))) {
            float f4 = f2 + f3;
            f3 = f4 - f3;
            f2 = f4 - f3;
        }
        if (this.b.j == 1) {
            f2 -= (float)n2;
        } else {
            f3 -= (float)n2;
        }
        return new float[]{f3, f2};
    }

    private void c() {
        com.bytedance.sdk.openadsdk.component.reward.a.a a2 = this.b;
        a2.k = a2.a.al();
        if (26 == Build.VERSION.SDK_INT) {
            if (this.b.V.getResources().getConfiguration().orientation == 1) {
                this.b.j = 1;
                return;
            }
            this.b.j = 2;
            return;
        }
        com.bytedance.sdk.openadsdk.component.reward.a.a a3 = this.b;
        a3.j = a3.a.ak();
    }

    private void d() {
        if (this.b.j == 2) {
            if (this.b.n) {
                this.b.V.setRequestedOrientation(8);
                return;
            }
            this.b.V.setRequestedOrientation(0);
            return;
        }
        this.b.V.setRequestedOrientation(1);
    }

    private float e() {
        int n2 = ad.j((Context)this.b.V);
        return ad.c((Context)this.b.V, (float)n2);
    }

    private float f() {
        int n2 = ad.i((Context)this.b.V);
        return ad.c((Context)this.b.V, (float)n2);
    }

    public void a() {
        ad.a((Activity)this.b.V);
        this.b.V.getWindow().getDecorView().setOnSystemUiVisibilityChangeListener(new View.OnSystemUiVisibilityChangeListener(){

            public void onSystemUiVisibilityChange(int n2) {
                if (n2 == 0) {
                    try {
                        if (i.a((i)i.this).V.isFinishing()) {
                            return;
                        }
                        i.a((i)i.this).V.getWindow().getDecorView().postDelayed(new Runnable(){

                            public void run() {
                                ad.a((Activity)i.a((i)i.this).V);
                            }
                        }, 2500L);
                        return;
                    }
                    catch (Exception exception) {
                        l.e((String)"TTAD.RFSM", (String)exception.getMessage());
                    }
                }
            }

        });
    }

    public void a(x x2) {
        if (x2 == null) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 21) {
            x2.postDelayed(new Runnable(){

                public void run() {
                    try {
                        i.a((i)i.this).V.getWindow().getDecorView().findViewById(16908335).setVisibility(8);
                    }
                    catch (Exception exception) {}
                }
            }, 300L);
        }
    }

    /*
     * Exception decompiling
     */
    public void a(boolean var1) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl13 : ALOAD_0 : trying to set 1 previously set to 0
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

    public float[] a(int n2) {
        float[] arrf = new float[2];
        TTBaseVideoActivity tTBaseVideoActivity = this.b.V;
        View view = tTBaseVideoActivity.getWindow().getDecorView();
        arrf[0] = view.getWidth() - 2 * view.getPaddingLeft();
        arrf[1] = view.getHeight() - 2 * view.getPaddingTop();
        arrf[0] = ad.c((Context)tTBaseVideoActivity, (float)arrf[0]);
        arrf[1] = ad.c((Context)tTBaseVideoActivity, (float)arrf[1]);
        if (arrf[0] < 10.0f || arrf[1] < 10.0f) {
            l.b((String)"TTAD.RFSM", (String)"get root view size error, so run backup");
            arrf = this.b(this.a);
        }
        if (Build.VERSION.SDK_INT != 26) {
            int n3;
            if (Build.VERSION.SDK_INT == 27) {
                return arrf;
            }
            if (tTBaseVideoActivity.getResources() != null && tTBaseVideoActivity.getResources().getConfiguration() != null && (n3 = tTBaseVideoActivity.getResources().getConfiguration().orientation == 2 ? 2 : 1) != n2) {
                if (n2 == 2) {
                    if (arrf[0] < arrf[1]) {
                        float f2 = arrf[1];
                        arrf[1] = arrf[0];
                        arrf[0] = f2;
                        return arrf;
                    }
                } else if (arrf[0] > arrf[1]) {
                    float f3 = arrf[1];
                    arrf[1] = arrf[0];
                    arrf[0] = f3;
                }
            }
        }
        return arrf;
    }

    public void b() {
        if (this.d != null) {
            this.b.V.getWindow().getDecorView().removeOnLayoutChangeListener((View.OnLayoutChangeListener)this.d);
            this.d = null;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void b(x x2) {
        int n2;
        boolean bl;
        block5 : {
            block4 : {
                try {
                    boolean bl2 = this.c;
                    n2 = 1;
                    bl = bl2 && o.d().K() == n2;
                    if (!this.c || !ad.c((Activity)this.b.V) || Build.VERSION.SDK_INT < 19) break block4;
                    break block5;
                }
                catch (Exception exception) {}
                return;
            }
            n2 = 0;
        }
        if (n2 != 0 || bl) {
            if (this.d == null) {
                this.d = new a((boolean)n2, bl){
                    boolean a;
                    final /* synthetic */ boolean b;
                    final /* synthetic */ boolean c;
                    {
                        this.b = bl;
                        this.c = bl2;
                        super();
                    }

                    /*
                     * Exception decompiling
                     */
                    @Override
                    void a(int var1, int var2) {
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
                };
            }
            this.b.V.getWindow().getDecorView().addOnLayoutChangeListener((View.OnLayoutChangeListener)this.d);
        }
        this.c = false;
    }

    private static abstract class a
    implements View.OnLayoutChangeListener {
        private int a;
        private int b;

        private a() {
        }

        abstract void a(int var1, int var2);

        public void onLayoutChange(View view, int n2, int n3, int n4, int n5, int n6, int n7, int n8, int n9) {
            int n10 = n4 - n2;
            int n11 = n5 - n3;
            if (n10 != this.a || n11 != this.b) {
                this.a = n10;
                this.b = n11;
                this.a(n10, n11);
            }
        }
    }

}

