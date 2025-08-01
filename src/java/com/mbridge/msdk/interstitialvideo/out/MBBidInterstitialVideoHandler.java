/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.text.TextUtils
 *  com.mbridge.msdk.foundation.same.report.r
 *  com.mbridge.msdk.interstitialvideo.a.a
 *  com.mbridge.msdk.interstitialvideo.out.InterstitialVideoListener
 *  com.mbridge.msdk.reward.b.a
 *  com.mbridge.msdk.videocommon.listener.InterVideoOutListener
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 */
package com.mbridge.msdk.interstitialvideo.out;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.controller.b;
import com.mbridge.msdk.foundation.same.report.r;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.af;
import com.mbridge.msdk.foundation.tools.y;
import com.mbridge.msdk.interstitialvideo.a.a;
import com.mbridge.msdk.interstitialvideo.out.InterstitialVideoListener;
import com.mbridge.msdk.videocommon.listener.InterVideoOutListener;

public class MBBidInterstitialVideoHandler {
    private com.mbridge.msdk.reward.b.a a;
    private String b;

    public MBBidInterstitialVideoHandler(Context context, String string, String string2) {
        String string3;
        if (b.d().g() == null && context != null) {
            b.d().b(context);
        }
        if (!TextUtils.isEmpty((CharSequence)(string3 = af.g(string2)))) {
            af.a(string2, string3);
        }
        this.a(string, string2);
    }

    public MBBidInterstitialVideoHandler(String string, String string2) {
        this.a(string, string2);
    }

    private void a(String string, String string2) {
        this.b = string2;
        try {
            if (this.a == null) {
                com.mbridge.msdk.reward.b.a a2;
                this.a = a2 = new com.mbridge.msdk.reward.b.a();
                a2.a(true);
                this.a.b(true);
            }
            this.a.b(string, string2);
            return;
        }
        catch (Throwable throwable) {
            aa.b("MBBidRewardVideoHandler", throwable.getMessage(), throwable);
            return;
        }
    }

    public void clearVideoCache() {
        try {
            if (this.a != null) {
                y.a();
                return;
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    public String getRequestId() {
        com.mbridge.msdk.reward.b.a a2 = this.a;
        if (a2 != null) {
            return a2.a();
        }
        return "";
    }

    public boolean isBidReady() {
        com.mbridge.msdk.reward.b.a a2 = this.a;
        if (a2 != null) {
            boolean bl = a2.d(true);
            if (bl) {
                r.a().d(this.b, "iv", true);
                return bl;
            }
            r.a().e(this.b, "iv", true);
            return bl;
        }
        r.a().e(this.b, "iv", true);
        return false;
    }

    /*
     * Exception decompiling
     */
    public void loadFormSelfFilling() {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl21.1 : INVOKESTATIC : trying to set 1 previously set to 0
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
    public void loadFromBid(String var1) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl42.1 : INVOKESTATIC : trying to set 1 previously set to 0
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

    public void playVideoMute(int n2) {
        com.mbridge.msdk.reward.b.a a2 = this.a;
        if (a2 != null) {
            a2.a(n2);
        }
    }

    public void setAlertDialogText(String string, String string2, String string3, String string4) {
        com.mbridge.msdk.reward.b.a a2 = this.a;
        if (a2 != null) {
            a2.a(string, string2, string3, string4);
        }
    }

    public void setIVRewardEnable(int n2, double d2) {
        com.mbridge.msdk.reward.b.a a2 = this.a;
        if (a2 != null) {
            a2.a(n2, com.mbridge.msdk.foundation.same.a.q, (int)(d2 * 100.0));
        }
    }

    public void setIVRewardEnable(int n2, int n3) {
        com.mbridge.msdk.reward.b.a a2 = this.a;
        if (a2 != null) {
            a2.a(n2, com.mbridge.msdk.foundation.same.a.r, n3);
        }
    }

    public void setInterstitialVideoListener(InterstitialVideoListener interstitialVideoListener) {
        com.mbridge.msdk.reward.b.a a2 = this.a;
        if (a2 != null) {
            a2.a((InterVideoOutListener)new a(interstitialVideoListener, this.b, true));
        }
    }

    public void setRewardVideoListener(InterstitialVideoListener interstitialVideoListener) {
        com.mbridge.msdk.reward.b.a a2 = this.a;
        if (a2 != null) {
            a2.a((InterVideoOutListener)new a(interstitialVideoListener, this.b, true));
        }
    }

    /*
     * Exception decompiling
     */
    public void showFromBid() {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl19.1 : INVOKESTATIC : trying to set 1 previously set to 0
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
}

