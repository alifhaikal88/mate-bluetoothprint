/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.text.TextUtils
 *  com.mbridge.msdk.c.d
 *  com.mbridge.msdk.c.f
 *  com.mbridge.msdk.foundation.download.DownloadProgress
 *  com.mbridge.msdk.foundation.download.MBDownloadManager
 *  com.mbridge.msdk.foundation.download.core.DownloadRequest
 *  com.mbridge.msdk.foundation.entity.CampaignEx
 *  com.mbridge.msdk.videocommon.d.a
 *  com.mbridge.msdk.videocommon.d.b
 *  com.mbridge.msdk.videocommon.d.c
 *  java.io.File
 *  java.io.Serializable
 *  java.lang.Boolean
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.Exception
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.lang.reflect.Method
 *  java.net.URL
 *  java.net.URLEncoder
 *  java.util.ArrayList
 *  java.util.concurrent.CopyOnWriteArrayList
 */
package com.mbridge.msdk.videocommon.download;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.c.f;
import com.mbridge.msdk.foundation.db.h;
import com.mbridge.msdk.foundation.db.p;
import com.mbridge.msdk.foundation.download.DownloadError;
import com.mbridge.msdk.foundation.download.DownloadMessage;
import com.mbridge.msdk.foundation.download.DownloadPriority;
import com.mbridge.msdk.foundation.download.DownloadProgress;
import com.mbridge.msdk.foundation.download.DownloadResourceType;
import com.mbridge.msdk.foundation.download.DownloadStatus;
import com.mbridge.msdk.foundation.download.MBDownloadManager;
import com.mbridge.msdk.foundation.download.OnDownloadStateListener;
import com.mbridge.msdk.foundation.download.OnProgressStateListener;
import com.mbridge.msdk.foundation.download.core.DownloadRequest;
import com.mbridge.msdk.foundation.download.core.DownloadRequestBuilder;
import com.mbridge.msdk.foundation.download.core.RequestBuilder;
import com.mbridge.msdk.foundation.download.utils.Objects;
import com.mbridge.msdk.foundation.download.utils.Utils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.n;
import com.mbridge.msdk.foundation.same.net.e;
import com.mbridge.msdk.foundation.same.report.k;
import com.mbridge.msdk.foundation.same.report.q;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.videocommon.d.b;
import com.mbridge.msdk.videocommon.d.c;
import com.mbridge.msdk.videocommon.download.d;
import java.io.File;
import java.io.Serializable;
import java.lang.reflect.Method;
import java.net.URL;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.concurrent.CopyOnWriteArrayList;

public final class a
implements Serializable {
    private DownloadRequest A;
    private int B;
    private boolean C;
    private int D;
    private File E;
    private int F;
    private int G;
    private int H;
    private int I;
    private boolean J;
    private f K;
    private c L;
    private f M;
    private boolean N;
    private boolean O;
    private boolean P;
    private boolean Q;
    private String R;
    private OnDownloadStateListener S;
    private OnProgressStateListener T;
    private OnDownloadStateListener U;
    private OnProgressStateListener V;
    private boolean a;
    private boolean b;
    private int c;
    private int d;
    private boolean e;
    private volatile int f;
    private CopyOnWriteArrayList<d> g;
    private com.mbridge.msdk.videocommon.listener.a h;
    private com.mbridge.msdk.videocommon.listener.a i;
    private CampaignEx j;
    private String k;
    private Context l;
    private long m;
    private String n;
    private String o;
    private long p;
    private String q;
    private boolean r;
    private long s;
    private int t;
    private boolean u;
    private p v;
    private boolean w;
    private String x;
    private DownloadRequest y;
    private DownloadMessage z;

    /*
     * Exception decompiling
     */
    public a(Context var1, CampaignEx var2, String var3, int var4) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl515 : ILOAD : trying to set 1 previously set to 0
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

    private DownloadRequest<?> a(DownloadMessage downloadMessage, OnDownloadStateListener onDownloadStateListener, OnProgressStateListener onProgressStateListener) {
        return ((DownloadRequestBuilder)((DownloadRequestBuilder)MBDownloadManager.getInstance().download(downloadMessage).withReadTimeout(this.G)).withConnectTimeout(this.I)).withWriteTimeout(this.H).withDownloadPriority(DownloadPriority.HIGH).withHttpRetryCounter(1).withDirectoryPathInternal(this.o).withDownloadStateListener(onDownloadStateListener).withProgressStateListener(onProgressStateListener).with("do_us_fi_re", Boolean.toString((boolean)this.J)).with("local_rid", this.R).with("down_type", "4").build();
    }

    /*
     * Exception decompiling
     */
    private void a(int var1, String var2) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl106.1 : INVOKESTATIC : trying to set 1 previously set to 0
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

    private void a(long l2, int n2) {
        CopyOnWriteArrayList<d> copyOnWriteArrayList;
        this.p = l2;
        int n3 = this.t;
        long l3 = (long)n3 * this.m;
        if (100L * l2 >= l3 && !this.u && n2 != 4) {
            if (n3 == 100 && n2 != 5) {
                this.f = 5;
                return;
            }
            this.u = true;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("UpdateListener : state: ");
            stringBuilder.append(n2);
            stringBuilder.append(" progress : ");
            stringBuilder.append(l2);
            aa.d("CampaignDownLoadTask", stringBuilder.toString());
            String string2 = this.p();
            if (TextUtils.isEmpty((CharSequence)string2)) {
                com.mbridge.msdk.videocommon.listener.a a2;
                com.mbridge.msdk.videocommon.listener.a a3 = this.h;
                if (a3 != null) {
                    a3.a(this.n);
                }
                if ((a2 = this.i) != null) {
                    a2.a(this.n);
                }
            } else {
                com.mbridge.msdk.videocommon.listener.a a4;
                com.mbridge.msdk.videocommon.listener.a a5 = this.h;
                if (a5 != null) {
                    StringBuilder stringBuilder2 = new StringBuilder();
                    stringBuilder2.append("file is not effective ");
                    stringBuilder2.append(string2);
                    a5.a(stringBuilder2.toString(), this.n);
                }
                if ((a4 = this.i) != null) {
                    StringBuilder stringBuilder3 = new StringBuilder();
                    stringBuilder3.append("file is not effective ");
                    stringBuilder3.append(string2);
                    a4.a(stringBuilder3.toString(), this.n);
                }
            }
        }
        if (!this.b && l2 > 0L) {
            this.b = true;
            if (this.v == null) {
                this.v = p.a(h.a(com.mbridge.msdk.foundation.controller.b.d().g()));
            }
            this.v.a(this.n, l2, this.f);
        }
        if ((copyOnWriteArrayList = this.g) != null) {
            for (d d2 : copyOnWriteArrayList) {
                if (d2 == null) continue;
                d2.a(l2, n2);
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static void a(n n2, CampaignEx campaignEx) {
        try {
            com.mbridge.msdk.videocommon.d.a a2;
            c c2 = b.a().a(com.mbridge.msdk.foundation.controller.b.d().h(), campaignEx.getCampaignUnitId());
            if (c2 != null) {
                n2.l(c2.l());
            }
            if ((a2 = b.a().b()) == null) return;
            n2.k(a2.c());
            return;
        }
        catch (Exception exception) {
            aa.d("CampaignDownLoadTask", exception.getMessage());
        }
    }

    private int b(CampaignEx campaignEx) {
        int n2;
        if (campaignEx == null) {
            return 100;
        }
        if (campaignEx.getReady_rate() != -1) {
            n2 = campaignEx.getReady_rate();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("ready_rate(campaign): ");
            stringBuilder.append(n2);
            aa.a("CampaignDownLoadTask", stringBuilder.toString());
        } else {
            n2 = this.c(campaignEx);
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("ready_rate(reward_unit_setting): ");
            stringBuilder.append(n2);
            aa.a("CampaignDownLoadTask", stringBuilder.toString());
        }
        try {
            int n3 = Math.max((int)n2, (int)0);
            return n3;
        }
        catch (Exception exception) {
            return 100;
        }
    }

    private int c(CampaignEx campaignEx) {
        if (campaignEx == null) {
            return 100;
        }
        try {
            if (campaignEx.getAdType() == 298) {
                if (this.K == null) {
                    this.K = com.mbridge.msdk.c.d.a().c(com.mbridge.msdk.foundation.controller.b.d().h(), this.k);
                }
                return this.K.f();
            }
            if (campaignEx.getAdType() == 42) {
                if (this.M == null) {
                    this.M = com.mbridge.msdk.c.d.a().e(com.mbridge.msdk.foundation.controller.b.d().h(), this.k);
                }
                return this.d(null);
            }
            if (this.L == null) {
                this.L = b.a().a(com.mbridge.msdk.foundation.controller.b.d().h(), this.k, false);
            }
            int n2 = this.L.r();
            return n2;
        }
        catch (Throwable throwable) {
            aa.b("CampaignDownLoadTask", throwable.getMessage(), throwable);
            return 100;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void c(String string2) {
        if (!TextUtils.isEmpty((CharSequence)string2)) {
            try {
                if (k.a().c()) {
                    k.a().a(string2);
                    return;
                }
                com.mbridge.msdk.foundation.same.report.d.a a2 = new com.mbridge.msdk.foundation.same.report.d.a(com.mbridge.msdk.foundation.controller.b.d().g());
                com.mbridge.msdk.foundation.same.net.g.d d2 = q.a(string2, com.mbridge.msdk.foundation.controller.b.d().g(), this.k);
                CampaignEx campaignEx = this.j;
                if (campaignEx != null && campaignEx.getAdType() != 42) {
                    d2.a("r_stid", b.a().b().b());
                }
                a2.post(0, com.mbridge.msdk.foundation.same.net.f.d.a().a, d2, null);
                return;
            }
            catch (Exception exception) {
                aa.d("CampaignDownLoadTask", exception.getMessage());
            }
        }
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

    private String f(int n2) {
        if (!(this.j == null || TextUtils.isEmpty((CharSequence)this.k) || TextUtils.isEmpty((CharSequence)this.j.getRequestId()) || TextUtils.isEmpty((CharSequence)this.j.getVideoUrlEncode()))) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("key=");
            stringBuilder.append("2000077");
            stringBuilder.append("&");
            stringBuilder.append("unit_id=");
            stringBuilder.append(this.k);
            stringBuilder.append("&");
            stringBuilder.append("rid=");
            stringBuilder.append(this.j.getRequestId());
            stringBuilder.append("&");
            stringBuilder.append("rid_n=");
            stringBuilder.append(this.j.getRequestIdNotice());
            stringBuilder.append("&");
            stringBuilder.append("package_name=");
            stringBuilder.append(com.mbridge.msdk.foundation.controller.b.d().b());
            stringBuilder.append("&");
            stringBuilder.append("app_id=");
            stringBuilder.append(com.mbridge.msdk.foundation.controller.b.d().h());
            stringBuilder.append("&");
            stringBuilder.append("video_url=");
            stringBuilder.append(URLEncoder.encode((String)this.j.getVideoUrlEncode()));
            stringBuilder.append("&");
            stringBuilder.append("process_size=");
            stringBuilder.append(this.p);
            stringBuilder.append("&");
            stringBuilder.append("file_size=");
            stringBuilder.append(this.m);
            stringBuilder.append("&");
            stringBuilder.append("ready_rate=");
            stringBuilder.append(this.t);
            stringBuilder.append("&");
            stringBuilder.append("cd_rate=");
            stringBuilder.append(this.d);
            stringBuilder.append("&");
            stringBuilder.append("cid=");
            stringBuilder.append(this.j.getId());
            stringBuilder.append("&");
            stringBuilder.append("type=");
            stringBuilder.append(this.f);
            stringBuilder.append("&");
            stringBuilder.append("video_download_status=");
            stringBuilder.append(n2);
            return stringBuilder.toString();
        }
        return "";
    }

    /*
     * Exception decompiling
     */
    private void t() {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl39 : ALOAD_0 : trying to set 1 previously set to 0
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

    private void u() {
        try {
            Class class_ = Class.forName((String)"com.mbridge.msdk.reward.b.a");
            Object object = class_.newInstance();
            Method method = class_.getMethod("insertExcludeId", new Class[]{String.class, CampaignEx.class});
            Object[] arrobject = new Object[]{this.k, this.j};
            method.invoke(object, arrobject);
            Class class_2 = Class.forName((String)"com.mbridge.msdk.mbnative.controller.NativeController");
            Object object2 = class_2.newInstance();
            Method method2 = class_2.getMethod("insertExcludeId", new Class[]{String.class, CampaignEx.class});
            Object[] arrobject2 = new Object[]{this.k, this.j};
            method2.invoke(object2, arrobject2);
            return;
        }
        catch (Exception exception) {
            aa.d("CampaignDownLoadTask", exception.getMessage());
            return;
        }
    }

    public final void a(int n2) {
        this.c = n2;
    }

    public final void a(int n2, int n3) {
        this.f = n2;
        if (this.v == null) {
            this.v = p.a(h.a(com.mbridge.msdk.foundation.controller.b.d().g()));
        }
        this.v.a(this.n, n3, n2);
    }

    public final void a(long l2, boolean bl) {
        p p2;
        long l3;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("setStateToDone \uff1a mProgressSize ");
        stringBuilder.append(this.p);
        stringBuilder.append("  progressSize ");
        stringBuilder.append(l2);
        stringBuilder.append("  ");
        stringBuilder.append(this.B);
        stringBuilder.append("%   FileSize : ");
        stringBuilder.append(this.m);
        stringBuilder.append("  ");
        stringBuilder.append(this.j.getAppName());
        aa.d("CampaignDownLoadTask", stringBuilder.toString());
        int n2 = this.t;
        long l4 = 0L;
        if (n2 == 100 && this.c != 3 && l2 != this.m && !bl) {
            File file = new File(this.q);
            if (Objects.exists(file, this.o, this.x)) {
                l4 = file.length();
            }
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("progressSize = ");
            stringBuilder2.append(l2);
            stringBuilder2.append(" fileSize = ");
            stringBuilder2.append(this.m);
            stringBuilder2.append(" ");
            stringBuilder2.append(bl);
            stringBuilder2.append(" absFileSize = ");
            stringBuilder2.append(l4);
            aa.d("CampaignDownLoadTask", stringBuilder2.toString());
            this.a("File size is not match witch download size.");
            return;
        }
        this.f = 5;
        if (l2 == this.m) {
            this.a(1, "");
        }
        if ((l3 = this.m) != l4 && (p2 = this.v) != null) {
            p2.b(this.n, l3);
        }
        this.b = false;
        this.a(l2, this.f);
    }

    public final void a(CampaignEx campaignEx) {
        this.j = campaignEx;
        if (campaignEx != null) {
            this.R = campaignEx.getCurrentLRid();
        }
    }

    public final void a(d d2) {
        CopyOnWriteArrayList<d> copyOnWriteArrayList = this.g;
        if (copyOnWriteArrayList != null) {
            copyOnWriteArrayList.add((Object)d2);
        }
    }

    public final void a(com.mbridge.msdk.videocommon.listener.a a2) {
        this.h = a2;
    }

    public final void a(String string2) {
        com.mbridge.msdk.videocommon.listener.a a2;
        com.mbridge.msdk.videocommon.listener.a a3 = this.h;
        if (a3 != null) {
            a3.a(string2, this.n);
        }
        if ((a2 = this.i) != null) {
            a2.a(string2, this.n);
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Video download stop : ");
        stringBuilder.append(string2);
        aa.d("CampaignDownLoadTask", stringBuilder.toString());
        if (this.f != 4 && this.f != 2 && this.f != 5) {
            this.f = 4;
            CampaignEx campaignEx = this.j;
            if (campaignEx != null && campaignEx.getRsIgnoreCheckRule() != null && this.j.getRsIgnoreCheckRule().size() > 0 && this.j.getRsIgnoreCheckRule().contains((Object)0)) {
                aa.b("CampaignDownLoadTask", "Is not check video download status");
                return;
            }
            this.a(this.p, this.f);
        }
    }

    public final void a(boolean bl) {
        this.N = bl;
    }

    public final boolean a() {
        return this.N;
    }

    public final void b(int n2) {
        this.d = n2;
    }

    public final void b(com.mbridge.msdk.videocommon.listener.a a2) {
        this.i = a2;
    }

    public final void b(String string2) {
        this.u();
        this.a(2, string2);
        this.f = 4;
    }

    public final void b(boolean bl) {
        this.O = bl;
    }

    public final boolean b() {
        return this.O;
    }

    public final void c(int n2) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("set ready rate: ");
        stringBuilder.append(n2);
        aa.a("CampaignDownLoadTask", stringBuilder.toString());
        this.t = n2;
    }

    public final void c(boolean bl) {
        this.P = bl;
    }

    public final boolean c() {
        return this.P;
    }

    public final void d(int n2) {
        this.D = n2;
    }

    public final void d(boolean bl) {
        this.Q = bl;
    }

    public final boolean d() {
        return this.Q;
    }

    public final String e() {
        return this.n;
    }

    public final void e(int n2) {
        this.F = n2;
    }

    public final void e(boolean bl) {
        this.w = bl;
    }

    public final void f(boolean bl) {
        this.r = bl;
    }

    public final boolean f() {
        return this.w;
    }

    public final long g() {
        return this.s;
    }

    public final String h() {
        return this.q;
    }

    public final long i() {
        return this.m;
    }

    public final int j() {
        return this.f;
    }

    public final CampaignEx k() {
        return this.j;
    }

    public final long l() {
        return this.p;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void m() {
        block20 : {
            aa.d("CampaignDownLoadTask", "startForLoadRefactor()");
            try {
                if (TextUtils.isEmpty((CharSequence)this.n)) {
                    com.mbridge.msdk.videocommon.listener.a a2 = this.h;
                    if (a2 == null) return;
                    {
                        a2.a(this.n);
                        return;
                    }
                }
                if (this.n != null) {
                    aa.d("CampaignDownLoadTask", new URL(this.n).getPath());
                }
                if (this.c != 3) break block20;
            }
            catch (Throwable throwable) {
                com.mbridge.msdk.videocommon.listener.a a3 = this.h;
                if (a3 == null) return;
                {
                    a3.a("VideoUrl is not illegal, Please check it.", "");
                }
                return;
            }
            aa.d("CampaignDownLoadTask", "startForLoadRefactor: Dlnet is 3, Will callback.");
            com.mbridge.msdk.videocommon.listener.a a4 = this.h;
            if (a4 == null) return;
            {
                a4.a(this.n);
            }
            return;
        }
        if (this.t == 0 && this.F == 2) {
            aa.d("CampaignDownLoadTask", "Can not start download because readyRate is 0 and videoCtnType is 2");
            com.mbridge.msdk.videocommon.listener.a a5 = this.h;
            if (a5 == null) return;
            {
                a5.a(this.n);
            }
            return;
        }
        try {
            if (this.f == 5 && Utils.getDownloadRate(this.m, this.p) >= this.t) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(this.o);
                stringBuilder.append(this.x);
                if (Objects.exists(new File(stringBuilder.toString()), this.o, this.x)) {
                    StringBuilder stringBuilder2 = new StringBuilder();
                    stringBuilder2.append(this.o);
                    stringBuilder2.append(this.x);
                    this.q = stringBuilder2.toString();
                    com.mbridge.msdk.videocommon.listener.a a6 = this.h;
                    if (a6 == null) return;
                    {
                        a6.a(this.n);
                    }
                    return;
                }
            }
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("startForLoadRefactor: ");
            stringBuilder.append(exception.getMessage());
            aa.d("CampaignDownLoadTask", stringBuilder.toString());
        }
        boolean bl = this.a && this.F == 2 && this.t != 100;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("start: ready rate is ");
        stringBuilder.append(this.t);
        stringBuilder.append(" and video ctn type is ");
        stringBuilder.append(this.F);
        stringBuilder.append(" and isUseNewDownloadReadyRate ");
        stringBuilder.append(bl);
        aa.d("CampaignDownLoadTask", stringBuilder.toString());
        if (bl) {
            DownloadRequest downloadRequest = this.A;
            if (downloadRequest != null) {
                downloadRequest.start();
                return;
            }
            DownloadRequest downloadRequest2 = this.y;
            if (downloadRequest2 == null) return;
            {
                downloadRequest2.start();
                return;
            }
        } else {
            DownloadRequest downloadRequest = this.y;
            if (downloadRequest != null) {
                downloadRequest.start();
                return;
            }
            DownloadRequest downloadRequest3 = this.A;
            if (downloadRequest3 == null) return;
            {
                downloadRequest3.start();
            }
        }
    }

    public final void n() {
        int n2;
        block12 : {
            aa.d("CampaignDownLoadTask", "start()");
            try {
                if (TextUtils.isEmpty((CharSequence)this.n)) {
                    return;
                }
                if (this.n != null) {
                    aa.d("CampaignDownLoadTask", new URL(this.n).getPath());
                }
                if ((n2 = this.t) != 0 || this.F != 2) break block12;
            }
            catch (Throwable throwable) {
                com.mbridge.msdk.videocommon.listener.a a2;
                com.mbridge.msdk.videocommon.listener.a a3 = this.h;
                if (a3 != null) {
                    a3.a("VideoUrl is not illegal, Please check it.", "");
                }
                if ((a2 = this.i) != null) {
                    a2.a("VideoUrl is not illegal, Please check it.", "");
                }
                return;
            }
            aa.d("CampaignDownLoadTask", "Can not start download because readyRate is 0 and videoCtnType is 2");
            return;
        }
        boolean bl = this.a && this.F == 2 && n2 != 100;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("start: ready rate is ");
        stringBuilder.append(this.t);
        stringBuilder.append(" and video ctn type is ");
        stringBuilder.append(this.F);
        stringBuilder.append(" and isUseNewDownloadReadyRate ");
        stringBuilder.append(bl);
        aa.d("CampaignDownLoadTask", stringBuilder.toString());
        if (bl) {
            DownloadRequest downloadRequest = this.A;
            if (downloadRequest != null) {
                downloadRequest.start();
                return;
            }
            DownloadRequest downloadRequest2 = this.y;
            if (downloadRequest2 != null) {
                downloadRequest2.start();
                return;
            }
        } else {
            DownloadRequest downloadRequest = this.y;
            if (downloadRequest != null) {
                downloadRequest.start();
                return;
            }
            DownloadRequest downloadRequest3 = this.A;
            if (downloadRequest3 != null) {
                downloadRequest3.start();
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void o() {
        int n2;
        block7 : {
            n2 = 1;
            try {
                this.C = n2;
                if (this.F == n2) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Can not call resume(), because videoCtnType = ");
                    stringBuilder.append(this.F);
                    aa.d("CampaignDownLoadTask", stringBuilder.toString());
                    return;
                }
                if (this.c == 3) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Can not call resume(), because dlnet = ");
                    stringBuilder.append(this.c);
                    aa.d("CampaignDownLoadTask", stringBuilder.toString());
                    return;
                }
                aa.d("CampaignDownLoadTask", "resume()");
                if (this.a && this.F == 2 && this.t != 100) break block7;
            }
            catch (Exception exception) {
                aa.d("CampaignDownLoadTask", exception.getMessage());
                return;
            }
            n2 = 0;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("resume: ready rate is ");
        stringBuilder.append(this.t);
        stringBuilder.append(" and video ctn type is ");
        stringBuilder.append(this.F);
        stringBuilder.append(" and isUseNewDownloadReadyRate ");
        stringBuilder.append((boolean)n2);
        aa.d("CampaignDownLoadTask", stringBuilder.toString());
        if (this.z == null) {
            DownloadMessage<Object> downloadMessage;
            this.z = downloadMessage = new DownloadMessage<Object>(new Object(), this.n, this.x, 100, DownloadResourceType.DOWNLOAD_RESOURCE_TYPE_VIDEO);
        }
        if (n2) {
            DownloadRequest<?> downloadRequest;
            DownloadMessage<Object> downloadMessage = new DownloadMessage<Object>(new Object(), this.n, this.x, 100, DownloadResourceType.DOWNLOAD_RESOURCE_TYPE_VIDEO);
            this.A = downloadRequest = this.a(downloadMessage, this.S, this.T);
            downloadRequest.start();
        } else {
            DownloadRequest<?> downloadRequest;
            DownloadMessage<Object> downloadMessage = new DownloadMessage<Object>(new Object(), this.n, this.x, 100, DownloadResourceType.DOWNLOAD_RESOURCE_TYPE_VIDEO);
            this.y = downloadRequest = this.a(downloadMessage, this.U, this.V);
            downloadRequest.start();
        }
        this.c(this.f(2));
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final String p() {
        String string2;
        block8 : {
            block5 : {
                block6 : {
                    block7 : {
                        int n2 = this.c;
                        string2 = "";
                        if (n2 == 3) {
                            return string2;
                        }
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append(this.o);
                        stringBuilder.append(this.x);
                        String string3 = stringBuilder.toString();
                        File file = new File(string3);
                        try {
                            if (Objects.exists(file, this.o, this.x)) {
                                if (!file.isFile()) break block5;
                                if (!file.canRead()) break block6;
                                if (file.length() <= 0L) break block7;
                                this.q = string3;
                                break block8;
                            }
                            string2 = "file is not exist ";
                        }
                        catch (Throwable throwable) {
                            aa.d("CampaignDownLoadTask", throwable.getMessage());
                            string2 = throwable.getMessage();
                        }
                        break block8;
                    }
                    string2 = "file length is 0 ";
                    break block8;
                }
                string2 = "file can not read ";
                break block8;
            }
            string2 = "file is not file ";
        }
        if (this.f == 5 && !TextUtils.isEmpty((CharSequence)string2)) {
            this.t();
        }
        return string2;
    }

    public final void q() {
        if (this.g != null) {
            this.g = null;
        }
    }

    /*
     * Exception decompiling
     */
    public final void r() {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl32 : ALOAD_0 : trying to set 1 previously set to 0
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

    public final String s() {
        try {
            File file = new File(this.q);
            if (Objects.exists(file, this.o, this.x) && file.isFile()) {
                String string2 = this.q;
                return string2;
            }
        }
        catch (Exception exception) {
            aa.d("CampaignDownLoadTask", exception.getMessage());
        }
        return this.n;
    }

}

