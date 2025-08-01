/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.text.TextUtils
 *  com.mbridge.msdk.c.d
 *  com.mbridge.msdk.c.f
 *  com.mbridge.msdk.foundation.entity.CampaignEx
 *  com.mbridge.msdk.foundation.entity.CampaignEx$c
 *  com.mbridge.msdk.videocommon.d.b
 *  com.mbridge.msdk.videocommon.d.c
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.lang.Throwable
 *  java.util.ArrayList
 *  java.util.Collection
 *  java.util.HashMap
 *  java.util.Iterator
 *  java.util.List
 *  java.util.Map
 *  java.util.Map$Entry
 *  java.util.Set
 *  java.util.concurrent.ConcurrentHashMap
 *  java.util.concurrent.CopyOnWriteArrayList
 *  java.util.concurrent.ExecutorService
 */
package com.mbridge.msdk.videocommon.download;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.c.f;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.ac;
import com.mbridge.msdk.foundation.tools.af;
import com.mbridge.msdk.foundation.tools.ak;
import com.mbridge.msdk.foundation.tools.w;
import com.mbridge.msdk.videocommon.d.b;
import com.mbridge.msdk.videocommon.download.a;
import com.mbridge.msdk.videocommon.download.c;
import com.mbridge.msdk.videocommon.download.d;
import com.mbridge.msdk.videocommon.download.g;
import com.mbridge.msdk.videocommon.download.h;
import com.mbridge.msdk.videocommon.download.m;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;

public final class n {
    f a;
    f b;
    private List<CampaignEx> c;
    private boolean d;
    private com.mbridge.msdk.videocommon.listener.a e;
    private String f;
    private ConcurrentHashMap<String, com.mbridge.msdk.videocommon.listener.a> g;
    private d h;
    private CopyOnWriteArrayList<Map<String, a>> i;
    private Context j;
    private ExecutorService k;
    private long l;
    private String m;
    private com.mbridge.msdk.videocommon.d.c n;
    private int o;
    private int p;
    private m q;
    private boolean r;

    /*
     * Exception decompiling
     */
    public n(Context var1, CampaignEx var2, ExecutorService var3, String var4, int var5) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl70 : ALOAD_0 : trying to set 1 previously set to 0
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
    public n(Context var1, List<CampaignEx> var2, ExecutorService var3, String var4, int var5) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl70 : ALOAD_0 : trying to set 1 previously set to 0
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

    private boolean a(int n2, CampaignEx campaignEx, String string2) {
        if (campaignEx.isDynamicView()) {
            return true;
        }
        if (campaignEx.getRsIgnoreCheckRule() != null && campaignEx.getRsIgnoreCheckRule().size() > 0 && campaignEx.getRsIgnoreCheckRule().contains((Object)1)) {
            aa.b("UnitCacheCtroller", "Is not check template download status");
            return true;
        }
        return TextUtils.isEmpty((CharSequence)string2) || campaignEx.getLoadTimeoutState() != 0 || g.a().b(string2) != null;
    }

    public static boolean a(a a2, int n2) {
        long l2 = a2.l();
        long l3 = a2.i();
        if (TextUtils.isEmpty((CharSequence)a2.e())) {
            aa.a("UnitCacheCtroller", "checkVideoDownload video done return true");
            return true;
        }
        if (n2 == 0) {
            if (a2.k() != null && !TextUtils.isEmpty((CharSequence)a2.k().getVideoUrlEncode())) {
                return true;
            }
        } else if (l3 > 0L && l2 * 100L >= l3 * (long)n2) {
            if (n2 == 100) {
                if (a2.j() == 5) {
                    return true;
                }
                a2.r();
                return false;
            }
            return true;
        }
        return false;
    }

    private static boolean a(a a2, int n2, boolean bl) {
        long l2 = a2.l();
        long l3 = a2.i();
        if (TextUtils.isEmpty((CharSequence)a2.e())) {
            aa.a("UnitCacheCtroller", "checkVideoDownload video done return true");
            return true;
        }
        CampaignEx campaignEx = a2.k();
        if (campaignEx != null) {
            if (campaignEx.getRsIgnoreCheckRule() != null && campaignEx.getRsIgnoreCheckRule().size() > 0 && campaignEx.getRsIgnoreCheckRule().contains((Object)0)) {
                aa.b("UnitCacheCtroller", "Is not check video download status");
                return true;
            }
            if (campaignEx.getIsTimeoutCheckVideoStatus() == 1 && campaignEx.getVideoCheckType() == 1) {
                return true;
            }
            if (bl && campaignEx.getVideoCheckType() == 1) {
                if (n2 == 0) {
                    return true;
                }
                if ((l3 != 0L || l2 != 0L) && l2 >= l3 * (long)(n2 / 100)) {
                    campaignEx.setIsTimeoutCheckVideoStatus(1);
                    return true;
                }
            }
        }
        return n.a(a2, n2);
    }

    private boolean a(String string2, CampaignEx campaignEx) {
        block8 : {
            block7 : {
                block6 : {
                    if (campaignEx.getRsIgnoreCheckRule() == null || campaignEx.getRsIgnoreCheckRule().size() <= 0 || !campaignEx.getRsIgnoreCheckRule().contains((Object)2)) break block6;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Is not check endCard download status : ");
                    stringBuilder.append(string2);
                    aa.b("UnitCacheCtroller", stringBuilder.toString());
                    return true;
                }
                if (!campaignEx.isDynamicView() || af.j(string2)) break block7;
                return true;
            }
            if (!ak.a(string2)) break block8;
            return true;
        }
        try {
            boolean bl = this.b(string2, campaignEx);
            if (bl) {
                return true;
            }
        }
        catch (Throwable throwable) {
            aa.b("UnitCacheCtroller", throwable.getMessage(), throwable);
        }
        return false;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean a(CopyOnWriteArrayList<Map<String, a>> copyOnWriteArrayList) {
        try {
            for (Map map : copyOnWriteArrayList) {
                if (map == null) continue;
                Iterator iterator = map.entrySet().iterator();
                while (iterator.hasNext()) {
                    int n2 = ((a)((Map.Entry)iterator.next()).getValue()).j();
                    if (n2 != 1) continue;
                    return true;
                }
            }
            return false;
        }
        catch (Throwable throwable) {
            if (!MBridgeConstans.DEBUG) return false;
            throwable.printStackTrace();
        }
        return false;
    }

    private int b(CampaignEx campaignEx) {
        int n2 = -1;
        if (campaignEx != null) {
            if (campaignEx.getReady_rate() != n2) {
                return campaignEx.getReady_rate();
            }
            n2 = this.e(campaignEx);
        }
        return n2;
    }

    /*
     * Exception decompiling
     */
    private void b(List<CampaignEx> var1) {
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

    private boolean b(String string2, CampaignEx campaignEx) {
        if (!campaignEx.isMraid()) {
            if (TextUtils.isEmpty((CharSequence)string2)) {
                return true;
            }
            if (campaignEx.getLoadTimeoutState() == 1 && !this.c(campaignEx)) {
                return true;
            }
            if (campaignEx.getRsIgnoreCheckRule() != null && campaignEx.getRsIgnoreCheckRule().size() > 0 && campaignEx.getRsIgnoreCheckRule().contains((Object)2)) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Is not check endCard download status : ");
                stringBuilder.append(string2);
                aa.b("UnitCacheCtroller", stringBuilder.toString());
                return true;
            }
            if (ak.b(g.a().b(string2))) {
                return true;
            }
            return ak.b(h.a.a.b(string2));
        }
        return true;
    }

    private boolean c(CampaignEx campaignEx) {
        block4 : {
            if (campaignEx != null) {
                try {
                    int n2 = campaignEx.getPlayable_ads_without_video();
                    if (n2 == 2) {
                        return true;
                    }
                }
                catch (Throwable throwable) {
                    if (!MBridgeConstans.DEBUG) break block4;
                    throwable.printStackTrace();
                }
            }
        }
        return false;
    }

    /*
     * Exception decompiling
     */
    private int d(CampaignEx var1) {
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

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    private void d() {
        if (this.r && this.q != null) {
            return;
        }
        if (ac.a().a("u_n_c_e_d", true)) {
            return;
        }
        CopyOnWriteArrayList<Map<String, a>> copyOnWriteArrayList = this.i;
        if (copyOnWriteArrayList == null) {
            return;
        }
        try {}
        catch (Throwable throwable) {
            throwable.printStackTrace();
            return;
        }
        CopyOnWriteArrayList<Map<String, a>> copyOnWriteArrayList2 = copyOnWriteArrayList;
        // MONITORENTER : copyOnWriteArrayList2
        long l2 = System.currentTimeMillis();
        int n2 = 0;
        do {
            if (n2 >= this.i.size()) {
                // MONITOREXIT : copyOnWriteArrayList2
                return;
            }
            Map map = (Map)this.i.get(n2);
            Iterator iterator = map.entrySet().iterator();
            while (iterator.hasNext()) {
                a a2 = (a)((Map.Entry)iterator.next()).getValue();
                if (a2 == null) continue;
                if (l2 - a2.g() > 1000L * this.l && a2.j() == 1) {
                    a2.b("download timeout");
                    a2.a(this.o);
                    a2.r();
                    this.i.remove((Object)map);
                    --n2;
                }
                if (a2.j() == 1 || a2.j() == 5 || a2.j() == 0) continue;
                a2.r();
                this.i.remove((Object)map);
                --n2;
            }
            ++n2;
        } while (true);
    }

    private int e(CampaignEx campaignEx) {
        try {
            if (campaignEx.getAdType() == 298) {
                if (this.b == null) {
                    this.b = com.mbridge.msdk.c.d.a().c(com.mbridge.msdk.foundation.controller.b.d().h(), this.m);
                }
                return this.b.f();
            }
            if (campaignEx.getAdType() == 42) {
                return this.d(null);
            }
            if (this.n == null) {
                this.n = b.a().a(com.mbridge.msdk.foundation.controller.b.d().h(), this.m, false);
            }
            int n2 = this.n.r();
            return n2;
        }
        catch (Throwable throwable) {
            aa.b("UnitCacheCtroller", throwable.getMessage(), throwable);
            return 100;
        }
    }

    /*
     * Exception decompiling
     */
    private void e() {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl65 : RETURN : trying to set 0 previously set to 1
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
    public final a a(int var1_1, boolean var2_2) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [2[TRYBLOCK]], but top level block is 20[FORLOOP]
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

    /*
     * Exception decompiling
     */
    public final a a(String var1) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl51 : ALOAD : trying to set 1 previously set to 0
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
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final List<a> a(String var1_1, int var2_2, boolean var3_3, List<CampaignEx> var4_4, boolean var5_5) {
        if (this.r && (var44_6 = this.q) != null) {
            return var44_6.a(var4_4, var5_5);
        }
        var6_7 = new ArrayList();
        var7_8 = this.i;
        if (var7_8 == null) {
            return var6_7;
        }
        var45_9 = var7_8;
        synchronized (var45_9) {
            var10_10 = System.currentTimeMillis();
            block9 : for (var12_11 = 0; var12_11 < this.i.size(); ++var12_11) {
                var13_12 = (Map)this.i.get(var12_11);
                var14_13 = var13_12.entrySet().iterator();
lbl14: // 2 sources:
                do {
                    if (!var14_13.hasNext()) continue block9;
                    var17_14 = (a)((Map.Entry)var14_13.next()).getValue();
                    if (var17_14 == null || var17_14.k() == null) break block30;
                    var21_17 = var17_14.k();
                    var22_18 = var4_4.iterator();
                    var23_19 = false;
                    while (var22_18.hasNext()) {
                        var43_27 = (CampaignEx)var22_18.next();
                        if (var21_17 == null || var43_27 == null || TextUtils.isEmpty((CharSequence)var21_17.getRequestId()) || TextUtils.isEmpty((CharSequence)var43_27.getRequestId()) || !var21_17.getId().equals((Object)var43_27.getId()) || !var21_17.getRequestId().equals((Object)var43_27.getRequestId())) continue;
                        if (!TextUtils.isEmpty((CharSequence)var43_27.getLocalRequestId())) {
                            var21_17.setLocalRequestId(var43_27.getLocalRequestId());
                        }
                        if (!TextUtils.isEmpty((CharSequence)var43_27.getNLRid())) {
                            var21_17.setNLRid(var43_27.getNLRid());
                        }
                        var23_19 = true;
                    }
                    if (!var23_19 || var3_3 && !var21_17.isBidCampaign() || !var3_3 && var21_17.isBidCampaign()) break block30;
                    var24_20 = var21_17.getendcard_url();
                    var25_21 = var21_17.getVideoUrlEncode();
                    var26_22 = "";
                    if (var21_17 != null && var21_17.getRewardTemplateMode() != null) {
                        var26_22 = var21_17.getRewardTemplateMode().e();
                    }
                    var21_17.getRewardTemplateMode();
                    var20_16 = var14_13;
                    if (var2_2 == 94 || var2_2 == 287) {
                        if (!TextUtils.isEmpty((CharSequence)var26_22) && !var26_22.contains((CharSequence)"cmpt=1") && !this.a(var2_2, var21_17, var26_22)) break block31;
                        if (this.b(var24_20, var21_17)) {
                            if (var17_14.f()) {
                                var17_14.q();
                                break block31;
                            }
                            if (ak.a(var25_21)) {
                                var6_7.add((Object)var17_14);
                                break block31;
                            }
                            if (n.a(var17_14, this.b(var21_17), var5_5)) {
                                var6_7.add((Object)var17_14);
                                break block31;
                            }
                        }
                    }
                    var28_23 = TextUtils.isEmpty((CharSequence)var17_14.p());
                    var29_24 = var17_14.j();
                    if (var29_24 == 5) {
                        if (var17_14.f()) {
                            var17_14.q();
                            this.i.remove((Object)var13_12);
                            --var12_11;
                            var14_13 = var20_16;
                            continue;
                        }
                        if (!var28_23) {
                            var17_14.a(0, 0);
                            if (var2_2 == 95) {
                                var6_7.add((Object)var17_14);
                            }
                        } else {
                            if (!this.a(var24_20, var21_17)) {
                                return null;
                            }
                            var6_7.add((Object)var17_14);
                        }
                        break block31;
                    }
                    if (ac.a().a("u_n_c_e_d", true)) break block32;
                    var35_25 = var17_14.g();
                    if (var17_14.j() != 1) break block33;
                    break;
                } while (true);
            }
            ** GOTO lbl118
            {
                block35 : {
                    block36 : {
                        block32 : {
                            block34 : {
                                block33 : {
                                    block31 : {
                                        block30 : {
                                            var37_26 = var10_10 - var35_25;
                                            var18_15 = var10_10;
                                            if (var37_26 <= 1000L * this.l) break block34;
                                            var17_14.b("download timeout");
                                            var17_14.r();
                                            this.i.remove((Object)var13_12);
                                            --var12_11;
                                            if (var2_2 != 1 && var2_2 != 94) break block34;
                                            break block35;
                                        }
                                        var18_15 = var10_10;
                                        var20_16 = var14_13;
                                        break block35;
                                    }
                                    var18_15 = var10_10;
                                    break block35;
                                }
                                var18_15 = var10_10;
                            }
                            if (var29_24 == 4 || var29_24 == 2) {
                                this.i.remove((Object)var13_12);
                                var17_14.r();
                                --var12_11;
                                break block35;
                            }
                            break block36;
                        }
                        var18_15 = var10_10;
                    }
                    if (var29_24 != 1) ** GOTO lbl108
                    if (var17_14.f()) break block35;
                    if (!MBridgeConstans.IS_DOWANLOAD_FINSH_PLAY && n.a(var17_14, this.b(var21_17), var5_5) && this.a(var24_20, var21_17)) {
                        var6_7.add((Object)var17_14);
                        break block35;
                    }
lbl108: // 3 sources:
                    if (var2_2 != 94 && var2_2 != 287 || !n.a(var17_14, this.b(var21_17), var5_5) || !this.a(var24_20, var21_17)) break block35;
                    var6_7.add((Object)var17_14);
                }
                var14_13 = var20_16;
                var10_10 = var18_15;
                ** continue;
                {
                    catch (Throwable var9_28) {
                        break;
                    }
                    catch (Exception var8_29) {}
                    {
                        var8_29.printStackTrace();
lbl118: // 2 sources:
                        return var6_7;
                        break;
                    }
                }
            }
            throw var9_28;
        }
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    public final void a() {
        if (this.r && (var40_1 = this.q) != null) {
            var40_1.a();
            return;
        }
        this.d();
        var1_2 = this.i;
        if (var1_2 == null) return;
        var41_3 = var1_2;
        // MONITORENTER : var41_3
        if (!this.a(this.i)) {
            this.d = true;
        }
        var3_4 = this.i.iterator();
        block4 : do lbl-1000: // 3 sources:
        {
            if (!var3_4.hasNext()) {
                // MONITOREXIT : var41_3
                return;
            }
            var4_5 = (Map)var3_4.next();
            if (var4_5 == null) ** GOTO lbl-1000
            var5_6 = var4_5.entrySet().iterator();
            do {
                block28 : {
                    block27 : {
                        if (!var5_6.hasNext()) continue block4;
                        var6_7 = (a)((Map.Entry)var5_6.next()).getValue();
                        if (var6_7 == null || var6_7.f()) continue;
                        if (this.p == 95) {
                            this.d = true;
                        }
                        var7_8 = var6_7.j();
                        var8_9 = var6_7.k();
                        if (var8_9 != null && var7_8 == 0) {
                            var7_8 = c.getInstance().b(var8_9.getId(), var8_9.getVideoUrlEncode());
                        }
                        var9_10 = var7_8;
                        var6_7.a(new com.mbridge.msdk.videocommon.listener.a(){

                            @Override
                            public final void a(String string2) {
                                com.mbridge.msdk.videocommon.listener.a a2;
                                if (n.this.e != null) {
                                    n.this.e.a(string2);
                                }
                                if (n.this.g != null && n.this.g.size() > 0 && var8_9 != null && (a2 = (com.mbridge.msdk.videocommon.listener.a)n.this.g.get((Object)var8_9.getRequestId())) != null) {
                                    a2.a(string2);
                                }
                            }

                            @Override
                            public final void a(String string2, String string3) {
                                CampaignEx campaignEx;
                                com.mbridge.msdk.videocommon.listener.a a2;
                                if (n.this.e != null) {
                                    n.this.e.a(string2, string3);
                                }
                                if ((campaignEx = var8_9) != null && campaignEx.getRsIgnoreCheckRule() != null && var8_9.getRsIgnoreCheckRule().size() > 0 && var8_9.getRsIgnoreCheckRule().contains((Object)0)) {
                                    aa.b("UnitCacheCtroller", "Is not check video download status");
                                    return;
                                }
                                if (n.this.g != null && n.this.g.size() > 0 && var8_9 != null && (a2 = (com.mbridge.msdk.videocommon.listener.a)n.this.g.get((Object)var8_9.getRequestId())) != null) {
                                    a2.a(string2, string3);
                                }
                            }
                        });
                        var10_11 = this.b(var8_9);
                        if (this.p == 1) {
                            if (this.a == null) {
                                this.a = f.d((String)this.m);
                            }
                            var10_11 = this.d(var8_9);
                        }
                        var11_12 = var10_11;
                        var6_7.c(var11_12);
                        var12_13 = this.p;
                        if (var12_13 == 94 || var12_13 == 287 || var12_13 == 95) break block27;
                        if (var12_13 != 298) ** GOTO lbl-1000
                        if (this.b == null) {
                            this.b = com.mbridge.msdk.c.d.a().c(com.mbridge.msdk.foundation.controller.b.d().h(), this.m);
                        }
                        if ((var38_30 = this.b) != null) {
                            var14_15 = var38_30.g();
                        } else lbl-1000: // 2 sources:
                        {
                            var14_15 = 0;
                        }
                        if (this.p == 1) {
                            if (this.a == null) {
                                this.a = com.mbridge.msdk.c.d.a().c(com.mbridge.msdk.foundation.controller.b.d().h(), this.m);
                            }
                            if ((var39_31 = this.a) != null) {
                                var14_15 = var39_31.g();
                            }
                        }
                        break block28;
                    }
                    if (this.n == null) {
                        var34_26 = b.a();
                        var35_27 = com.mbridge.msdk.foundation.controller.b.d().h();
                        var36_28 = this.m;
                        var37_29 = this.p == 287;
                        this.n = var34_26.a(var35_27, var36_28, var37_29);
                    }
                    var14_15 = (var13_14 = this.n) != null ? var13_14.s() : 0;
                }
                var6_7.b(var14_15);
                var15_16 = var8_9 != null ? var8_9.getVideoCtnType() : 1;
                var6_7.e(var15_16);
                var16_17 = new StringBuilder();
                var16_17.append("ready_rate : ");
                var16_17.append(var11_12);
                var16_17.append(" cd_rate : ");
                var16_17.append(var14_15);
                var16_17.append(" videoCtnType : ");
                var16_17.append(var15_16);
                aa.d("UnitCacheCtroller", var16_17.toString());
                if (n.a(var6_7, this.b(var8_9))) {
                    var25_20 = this.e;
                    if (var25_20 != null && ((var26_21 = this.p) == 297 || var26_21 == 298)) {
                        var25_20.a(var8_9.getVideoUrlEncode());
                    }
                    if ((var27_22 = this.g) != null && var27_22.size() > 0 && (var28_23 = (com.mbridge.msdk.videocommon.listener.a)this.g.get((Object)var8_9.getRequestId())) != null && var8_9 != null) {
                        try {
                            if (var8_9.getCurrentLRid().equals((Object)this.f)) {
                                var30_25 = new HashMap();
                                var30_25.put((Object)"type", (Object)"4");
                                var30_25.put((Object)"cache", (Object)"1");
                                var30_25.put((Object)"update", (Object)"1");
                                com.mbridge.msdk.foundation.same.report.m.a().a("2000153", var8_9, (Map<String, String>)var30_25);
                            }
                        }
                        catch (Exception var29_24) {
                            aa.d("UnitCacheCtroller", var29_24.getMessage());
                        }
                        var28_23.a(var8_9.getVideoUrlEncode());
                    }
                }
                if (var9_10 == 1 || var9_10 == 5 && n.a(var6_7, var11_12) || var9_10 == 4) continue;
                if (w.r(this.j) != 9 && this.o == 2) {
                    // MONITOREXIT : var41_3
                    return;
                }
                if (var9_10 != 2 && !this.d) continue;
                var6_7.a(this.h);
                if (n.a(var6_7, var11_12)) {
                    var24_19 = this.p;
                    if (var24_19 != 94 && var24_19 != 287) continue;
                    var6_7.n();
                    continue;
                }
                var23_18 = this.p;
                if (var23_18 == 1 || var23_18 == 95 || var23_18 == 298) {
                    this.d = false;
                }
                var6_7.n();
            } while (true);
            break;
        } while (true);
    }

    public final void a(CampaignEx campaignEx) {
        m m2;
        if (this.r && (m2 = this.q) != null) {
            m2.a(campaignEx);
            return;
        }
        List<CampaignEx> list = this.c;
        if (list != null && campaignEx != null) {
            list.add((Object)campaignEx);
        }
        this.b(this.c);
    }

    public final void a(com.mbridge.msdk.videocommon.listener.a a2) {
        m m2;
        if (this.r && (m2 = this.q) != null) {
            m2.a(a2);
            return;
        }
        this.e = a2;
    }

    public final void a(String string2, com.mbridge.msdk.videocommon.listener.a a2) {
        m m2;
        if (this.r && (m2 = this.q) != null) {
            m2.a(string2, a2);
            return;
        }
        if (this.g == null) {
            this.g = new ConcurrentHashMap();
        }
        if (a2 != null && !TextUtils.isEmpty((CharSequence)string2)) {
            this.g.put((Object)string2, (Object)a2);
        }
    }

    public final void a(List<CampaignEx> list) {
        m m2;
        if (this.r && (m2 = this.q) != null) {
            m2.a(list);
            return;
        }
        List<CampaignEx> list2 = this.c;
        if (list2 != null && list != null) {
            list2.addAll(list);
        }
        this.b(this.c);
    }

    public final boolean a(List<CampaignEx> list, String string2) {
        if (list != null) {
            if (list.size() == 0) {
                return false;
            }
            for (int i2 = 0; i2 < list.size(); ++i2) {
                CampaignEx campaignEx = (CampaignEx)list.get(i2);
                if (campaignEx == null) {
                    return false;
                }
                if (n.a(new a(com.mbridge.msdk.foundation.controller.b.d().g(), campaignEx, string2, this.o), this.b(campaignEx), false) && this.a(campaignEx.getendcard_url(), campaignEx)) {
                    continue;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public final a b(int n2, boolean bl) {
        m m2;
        if (this.r && (m2 = this.q) != null) {
            return m2.c();
        }
        try {
            a a2 = this.a(n2, bl);
            return a2;
        }
        catch (Throwable throwable) {
            aa.b("UnitCacheCtroller", throwable.getMessage(), throwable);
            return null;
        }
    }

    /*
     * Exception decompiling
     */
    public final void b() {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl72.1 : RETURN : trying to set 0 previously set to 1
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
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    public final void b(String string2) {
        CopyOnWriteArrayList<Map<String, a>> copyOnWriteArrayList;
        m m2;
        if (this.r && (m2 = this.q) != null) {
            m2.b(string2);
            return;
        }
        try {
            CopyOnWriteArrayList<Map<String, a>> copyOnWriteArrayList2;
            CopyOnWriteArrayList<Map<String, a>> copyOnWriteArrayList3 = copyOnWriteArrayList2 = this.i;
            // MONITORENTER : copyOnWriteArrayList3
        }
        catch (Exception exception) {
            return;
        }
        if (!TextUtils.isEmpty((CharSequence)string2) && (copyOnWriteArrayList = this.i) != null && copyOnWriteArrayList.size() > 0) {
            for (Map map : this.i) {
                if (map == null) continue;
                for (Map.Entry entry : map.entrySet()) {
                    if (entry == null || !TextUtils.equals((CharSequence)((CharSequence)entry.getKey()), (CharSequence)string2)) continue;
                    this.i.remove((Object)map);
                }
            }
        }
        // MONITOREXIT : copyOnWriteArrayList3
        return;
    }

    public final CopyOnWriteArrayList<Map<String, a>> c() {
        m m2;
        if (this.r && (m2 = this.q) != null) {
            return m2.d();
        }
        return this.i;
    }

}

