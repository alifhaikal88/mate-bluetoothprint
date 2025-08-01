/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.text.TextUtils
 *  com.mbridge.msdk.foundation.same.report.r
 *  com.mbridge.msdk.reward.b.a
 *  com.mbridge.msdk.video.bt.module.b.a
 *  com.mbridge.msdk.video.bt.module.b.g
 *  com.mbridge.msdk.videocommon.listener.InterVideoOutListener
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 *  java.util.HashMap
 *  java.util.Map
 *  org.json.JSONObject
 */
package com.mbridge.msdk.out;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.controller.b;
import com.mbridge.msdk.foundation.same.report.r;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.af;
import com.mbridge.msdk.foundation.tools.y;
import com.mbridge.msdk.out.BaseExtraInterfaceForHandler;
import com.mbridge.msdk.video.bt.module.b.a;
import com.mbridge.msdk.video.bt.module.b.g;
import com.mbridge.msdk.videocommon.listener.InterVideoOutListener;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

public class MBBidRewardVideoHandler
implements BaseExtraInterfaceForHandler {
    private static final String AD_TYPE = "rv";
    private static final String TAG = "MBBidRewardVideoHandler";
    private com.mbridge.msdk.reward.b.a controller;
    private String unitId;

    public MBBidRewardVideoHandler(Context context, String string, String string2) {
        String string3;
        if (b.d().g() == null && context != null) {
            b.d().b(context);
        }
        if (!TextUtils.isEmpty((CharSequence)(string3 = af.g(string2)))) {
            af.a(string2, string3);
        }
        this.initMBBidRewardVideoHandler(string, string2);
    }

    public MBBidRewardVideoHandler(String string, String string2) {
        String string3 = af.g(string2);
        if (!TextUtils.isEmpty((CharSequence)string3)) {
            af.a(string2, string3);
        }
        this.initMBBidRewardVideoHandler(string, string2);
    }

    private void initMBBidRewardVideoHandler(String string, String string2) {
        this.unitId = string2;
        try {
            if (this.controller == null) {
                com.mbridge.msdk.reward.b.a a2;
                this.controller = a2 = new com.mbridge.msdk.reward.b.a();
                a2.a(false);
                this.controller.b(true);
            }
            this.controller.b(string, string2);
            return;
        }
        catch (Throwable throwable) {
            aa.b(TAG, throwable.getMessage(), throwable);
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void reportLoadEvent(String string, Map<String, String> map) {
        String string2;
        block3 : {
            try {
                if (!TextUtils.isEmpty((CharSequence)string)) {
                    String[] arrstring = string.split("_");
                    string2 = arrstring != null && arrstring.length >= 3 ? arrstring[2] : string;
                }
                string2 = SameMD5.getMD5(af.c());
                break block3;
            }
            catch (Exception exception) {}
            return;
        }
        String string3 = string2;
        map.put((Object)"local_rid", (Object)string3);
        r.a((String)string, (String)"2000123", (String)this.unitId, (String)string3, (String)"hb_reward_load", (int)94);
    }

    public void clearVideoCache() {
        try {
            if (this.controller != null) {
                y.a();
                return;
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    public String getRequestId() {
        com.mbridge.msdk.reward.b.a a2 = this.controller;
        if (a2 != null) {
            return a2.a();
        }
        return "";
    }

    public boolean isBidReady() {
        com.mbridge.msdk.reward.b.a a2 = this.controller;
        if (a2 != null) {
            boolean bl = a2.d(false);
            if (bl) {
                r.a().d(this.unitId, AD_TYPE, true);
                return bl;
            }
            r.a().e(this.unitId, AD_TYPE, true);
            return bl;
        }
        r.a().e(this.unitId, AD_TYPE, true);
        return false;
    }

    public void loadFromBid(String string) {
        HashMap hashMap = new HashMap();
        this.reportLoadEvent(string, (Map<String, String>)hashMap);
        r.a().a(this.unitId, AD_TYPE, true);
        com.mbridge.msdk.reward.b.a a2 = this.controller;
        if (a2 != null) {
            a2.a(true, string, (Map)hashMap);
        }
    }

    public void playVideoMute(int n2) {
        com.mbridge.msdk.reward.b.a a2 = this.controller;
        if (a2 != null) {
            a2.a(n2);
        }
    }

    public void setAlertDialogText(String string, String string2, String string3, String string4) {
        com.mbridge.msdk.reward.b.a a2 = this.controller;
        if (a2 != null) {
            a2.a(string, string2, string3, string4);
        }
    }

    @Override
    public void setExtraInfo(JSONObject jSONObject) {
        b.d().a(this.unitId, jSONObject);
    }

    public void setRewardPlus(boolean bl) {
        com.mbridge.msdk.reward.b.a a2 = this.controller;
        if (a2 != null) {
            a2.c(bl);
        }
    }

    public void setRewardVideoListener(g g2) {
        com.mbridge.msdk.reward.b.a a2 = this.controller;
        if (a2 != null) {
            a2.a((InterVideoOutListener)new a(g2));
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

    /*
     * Exception decompiling
     */
    public void showFromBid(String var1) {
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

    /*
     * Exception decompiling
     */
    public void showFromBid(String var1, String var2) {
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

