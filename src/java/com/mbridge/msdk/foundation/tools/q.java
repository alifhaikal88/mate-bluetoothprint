/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.BroadcastReceiver
 *  android.content.Context
 *  android.content.Intent
 *  android.content.IntentFilter
 *  android.os.Bundle
 *  android.text.TextUtils
 *  com.mbridge.msdk.foundation.entity.CampaignEx
 *  com.mbridge.msdk.foundation.entity.j
 *  com.mbridge.msdk.foundation.same.f.b
 *  com.mbridge.msdk.foundation.same.net.e
 *  com.mbridge.msdk.foundation.same.net.f.d
 *  com.mbridge.msdk.foundation.same.net.g.d
 *  com.mbridge.msdk.foundation.same.report.k
 *  com.mbridge.msdk.foundation.same.report.q
 *  com.mbridge.msdk.foundation.tools.aa
 *  com.safedk.android.utils.Logger
 *  java.lang.Boolean
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuffer
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.HashMap
 *  java.util.concurrent.CopyOnWriteArrayList
 *  java.util.concurrent.ThreadPoolExecutor
 *  java.util.concurrent.atomic.AtomicBoolean
 */
package com.mbridge.msdk.foundation.tools;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.j;
import com.mbridge.msdk.foundation.same.net.e;
import com.mbridge.msdk.foundation.same.net.g.d;
import com.mbridge.msdk.foundation.same.report.k;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.u;
import com.mbridge.msdk.foundation.tools.w;
import com.safedk.android.utils.Logger;
import java.util.HashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicBoolean;

public final class q {
    private static volatile String d;
    private CopyOnWriteArrayList<CampaignEx> a = new CopyOnWriteArrayList();
    private volatile b b;
    private final AtomicBoolean c = new AtomicBoolean(false);
    private volatile Boolean e;
    private CampaignEx f;
    private int g = 0;
    private Context h;

    private q() {
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private CampaignEx a(String string) {
        try {
            CampaignEx campaignEx = this.f;
            if (campaignEx != null && TextUtils.equals((CharSequence)campaignEx.getPackageName(), (CharSequence)string)) {
                return this.f;
            }
            CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList = this.a;
            if (copyOnWriteArrayList == null || copyOnWriteArrayList.size() <= 0) return null;
            {
                for (CampaignEx campaignEx2 : this.a) {
                    boolean bl;
                    if (campaignEx2 == null || !(bl = TextUtils.equals((CharSequence)campaignEx2.getPackageName(), (CharSequence)string))) continue;
                    return campaignEx2;
                }
                return null;
            }
        }
        catch (Exception exception) {
            aa.d((String)"MIMManager", (String)exception.getMessage());
        }
        return null;
    }

    public static q a() {
        return a.a;
    }

    static /* synthetic */ CopyOnWriteArrayList e(q q2) {
        return q2.a;
    }

    /*
     * Exception decompiling
     */
    private Boolean g() {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl29 : ACONST_NULL : trying to set 1 previously set to 0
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

    public final void a(final Context context) {
        this.h = context;
        com.mbridge.msdk.foundation.same.f.b.a().execute(new Runnable(){

            public final void run() {
                if (q.this.c.compareAndSet(false, true)) {
                    try {
                        q q2 = q.this;
                        q2.e = q2.g();
                    }
                    catch (Exception exception) {
                        aa.a((String)"MIMManager", (String)exception.getMessage());
                    }
                    if (q.this.e != null && q.this.e.booleanValue() && context != null) {
                        try {
                            q.this.b = new b();
                            IntentFilter intentFilter = new IntentFilter();
                            intentFilter.addAction(u.b("DFKwWgtuDkKwLZPwD+z8H+N/xj26Vjcdx5KyVj5GxVN="));
                            intentFilter.addAction(u.b("DFKwWgtuDkKwLZPwD+z8H+N/xj26Vjcdx5KanjKnxVN="));
                            intentFilter.addAction(u.b("DFKwWgtuDkKwLZPwD+z8H+N/xjQZxVfV+T2SZVe6V2xS5c5n"));
                            context.registerReceiver((BroadcastReceiver)q.this.b, intentFilter);
                            return;
                        }
                        catch (Exception exception) {
                            aa.a((String)"MIMManager", (String)exception.getMessage());
                        }
                    }
                }
            }
        });
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final void a(CampaignEx campaignEx) {
        if (this.e == null || campaignEx == null) return;
        try {
            if (!this.e.booleanValue()) return;
            this.f = campaignEx;
            this.a.add((Object)campaignEx);
            return;
        }
        catch (Exception exception) {
            aa.d((String)"MIMManager", (String)exception.getMessage());
        }
    }

    final CampaignEx b() {
        return this.f;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final void b(CampaignEx campaignEx) {
        if (this.e == null || campaignEx == null) return;
        if (!this.e.booleanValue()) return;
        this.f = null;
        try {
            this.a.remove((Object)campaignEx);
            return;
        }
        catch (Exception exception) {
            try {
                aa.a((String)"MIMManager", (String)exception.getMessage());
                return;
            }
            catch (Exception exception2) {
                aa.d((String)"MIMManager", (String)exception2.getMessage());
            }
        }
    }

    public final void c() {
        this.g = 1 + this.g;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    public final void d() {
        this.g = var1_1 = -1 + this.g;
        if (var1_1 > 0) return;
        var2_2 = this.h;
        if (this.b == null) return;
        if (var2_2 == null) return;
        var2_2.unregisterReceiver((BroadcastReceiver)this.b);
lbl8: // 2 sources:
        do {
            this.f = null;
            this.a.clear();
            this.a = null;
            this.b = null;
            this.h = null;
            return;
            break;
        } while (true);
        {
            catch (Throwable var4_3) {
            }
            catch (Exception var3_4) {}
            {
                aa.a((String)"MIMManager", (String)var3_4.getMessage());
                ** continue;
            }
        }
        this.f = null;
        this.a.clear();
        this.a = null;
        this.b = null;
        this.h = null;
        throw var4_3;
    }

    public final Boolean e() {
        return this.e;
    }

    public final String f() {
        String string;
        block3 : {
            string = "";
            try {
                if (d != null) break block3;
                return string;
            }
            catch (Exception exception) {}
        }
        Object[] arrobject = new Object[]{d};
        string = String.format((String)"[%s]", (Object[])arrobject);
        return string;
    }

    private static final class a {
        private static final q a = new q();
    }

    private static final class b
    extends BroadcastReceiver {
        private b() {
        }

        public final void onReceive(Context context, Intent intent) {
            Logger.d((String)"Mintegral|SafeDK: Execution> Lcom/mbridge/msdk/foundation/tools/q$b;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
            this.safedk_q$b_onReceive_95cc98ebc7d1dec78b2209f3271a3d9d(context, intent);
        }

        /*
         * Enabled aggressive block sorting
         * Enabled unnecessary exception pruning
         * Enabled aggressive exception aggregation
         */
        public void safedk_q$b_onReceive_95cc98ebc7d1dec78b2209f3271a3d9d(final Context context, Intent intent) {
            int n2;
            Runnable runnable;
            block14 : {
                Object object;
                block15 : {
                    String string = intent.getAction();
                    if (TextUtils.isEmpty((CharSequence)string)) {
                        return;
                    }
                    if (string.equals((Object)u.b("DFKwWgtuDkKwLZPwD+z8H+N/xj26Vjcdx5KyVj5GxVN="))) {
                        return;
                    }
                    if (string.equals((Object)u.b("DFKwWgtuDkKwLZPwD+z8H+N/xj26Vjcdx5KanjKnxVN="))) {
                        return;
                    }
                    if (string.equals((Object)u.b("DFKwWgtuDkKwLZPwD+z8H+N/xjQZxVfV+T2SZVe6V2xS5c5n"))) {
                        try {
                            Bundle bundle = intent.getExtras();
                            if (bundle == null) {
                                return;
                            }
                            n2 = bundle.getInt("statusCode", -1);
                            String string2 = bundle.getString("packageName", "");
                            if (n2 == -1) {
                                return;
                            }
                            if (TextUtils.isEmpty((CharSequence)string2)) {
                                return;
                            }
                            final CampaignEx campaignEx = a.a.a(string2);
                            if (campaignEx == null) {
                                return;
                            }
                            q q2 = a.a;
                            if (n2 != 3001) {
                                if (n2 != 3002) {
                                    if (n2 != 3008) {
                                        runnable = null;
                                        break block14;
                                    }
                                    object = new Runnable(){

                                        /*
                                         * Exception decompiling
                                         */
                                        public final void run() {
                                            // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
                                            // org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [0[TRYBLOCK]], but top level block is 5[CATCHBLOCK]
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
                                    };
                                    break block15;
                                }
                                object = new Runnable(){

                                    /*
                                     * Enabled force condition propagation
                                     * Lifted jumps to return sites
                                     */
                                    public final void run() {
                                        Context context2 = context;
                                        CampaignEx campaignEx2 = campaignEx;
                                        if (campaignEx2 == null) return;
                                        j j2 = campaignEx2.getNativeVideoTracking();
                                        if (j2 == null) return;
                                        String[] arrstring = j2.v();
                                        if (arrstring == null) return;
                                        int n2 = arrstring.length;
                                        for (int i2 = 0; i2 < n2; ++i2) {
                                            try {
                                                String string = arrstring[i2];
                                                com.mbridge.msdk.click.a.a(context2, campaignEx2, campaignEx2.getCampaignUnitId(), string, false, false);
                                            }
                                            catch (Exception exception) {
                                                try {
                                                    aa.d((String)"MIMManager", (String)exception.getMessage());
                                                    return;
                                                }
                                                catch (Exception exception2) {
                                                    aa.d((String)"MIMManager", (String)exception2.getMessage());
                                                    return;
                                                }
                                            }
                                        }
                                    }
                                };
                                break block15;
                            }
                            object = new Runnable(){

                                /*
                                 * Enabled force condition propagation
                                 * Lifted jumps to return sites
                                 */
                                public final void run() {
                                    Context context2 = context;
                                    CampaignEx campaignEx2 = campaignEx;
                                    if (campaignEx2 == null) return;
                                    j j2 = campaignEx2.getNativeVideoTracking();
                                    if (j2 == null) return;
                                    String[] arrstring = j2.u();
                                    if (arrstring == null) return;
                                    int n2 = arrstring.length;
                                    for (int i2 = 0; i2 < n2; ++i2) {
                                        try {
                                            String string = arrstring[i2];
                                            com.mbridge.msdk.click.a.a(context2, campaignEx2, campaignEx2.getCampaignUnitId(), string, false, false);
                                        }
                                        catch (Exception exception) {
                                            try {
                                                aa.d((String)"MIMManager", (String)exception.getMessage());
                                                return;
                                            }
                                            catch (Exception exception2) {
                                                aa.d((String)"MIMManager", (String)exception2.getMessage());
                                                return;
                                            }
                                        }
                                    }
                                }
                            };
                            break block15;
                        }
                        catch (Exception exception) {
                            aa.d((String)"MIMManager", (String)exception.getMessage());
                        }
                    }
                    return;
                }
                runnable = object;
            }
            if (runnable != null) {
                com.mbridge.msdk.foundation.same.f.b.a().execute(runnable);
            }
            q q3 = a.a;
            CampaignEx campaignEx = a.a.b();
            ThreadPoolExecutor threadPoolExecutor = com.mbridge.msdk.foundation.same.f.b.a();
            Runnable runnable2 = new Runnable("dm_page_status", campaignEx, n2){
                final /* synthetic */ String b;
                final /* synthetic */ CampaignEx c;
                final /* synthetic */ int d;
                {
                    this.b = string;
                    this.c = campaignEx;
                    this.d = n2;
                }

                /*
                 * Enabled aggressive block sorting
                 * Enabled unnecessary exception pruning
                 * Enabled aggressive exception aggregation
                 */
                public final void run() {
                    StringBuffer stringBuffer;
                    block9 : {
                        StringBuilder stringBuilder;
                        String string;
                        block11 : {
                            block10 : {
                                block8 : {
                                    try {
                                        if (context == null || TextUtils.isEmpty((CharSequence)this.b) || this.c == null) break block8;
                                        stringBuffer = new StringBuffer();
                                        stringBuffer.append("key=2000100&");
                                        stringBuffer.append("network_type=");
                                        stringBuffer.append(w.r(context));
                                        stringBuffer.append("&");
                                        if (!TextUtils.isEmpty((CharSequence)this.c.getRequestIdNotice())) {
                                            stringBuffer.append("rid_n=");
                                            stringBuffer.append(this.c.getRequestIdNotice());
                                            stringBuffer.append("&");
                                        }
                                        if (!TextUtils.isEmpty((CharSequence)this.c.getRequestId())) {
                                            stringBuffer.append("rid=");
                                            stringBuffer.append(this.c.getRequestId());
                                            stringBuffer.append("&");
                                        }
                                        if (TextUtils.isEmpty((CharSequence)this.c.getCampaignUnitId())) break block9;
                                        stringBuffer.append("unit_id=");
                                        stringBuffer.append(this.c.getCampaignUnitId());
                                        stringBuffer.append("&");
                                        string = (String)com.mbridge.msdk.foundation.controller.b.c.get((Object)this.c.getCampaignUnitId());
                                        stringBuilder = new StringBuilder();
                                        stringBuilder.append("u_stid=");
                                        if (string == null) break block10;
                                        break block11;
                                    }
                                    catch (Throwable throwable) {
                                        aa.d((String)"MIMManager", (String)throwable.getMessage());
                                    }
                                }
                                return;
                            }
                            string = "";
                        }
                        stringBuilder.append(string);
                        stringBuilder.append("&");
                        stringBuffer.append(stringBuilder.toString());
                    }
                    if (!TextUtils.isEmpty((CharSequence)this.c.getId())) {
                        stringBuffer.append("cid=");
                        stringBuffer.append(this.c.getId());
                        stringBuffer.append("&");
                    }
                    stringBuffer.append("status=");
                    stringBuffer.append(this.b);
                    stringBuffer.append("&");
                    stringBuffer.append("code=");
                    stringBuffer.append(this.d);
                    if (k.a().c()) {
                        k.a().a(stringBuffer.toString());
                        return;
                    }
                    try {
                        com.mbridge.msdk.foundation.same.report.d.a a2 = new com.mbridge.msdk.foundation.same.report.d.a(context);
                        d d2 = com.mbridge.msdk.foundation.same.report.q.a((String)stringBuffer.toString(), (Context)context);
                        a2.post(0, com.mbridge.msdk.foundation.same.net.f.d.a().a, d2, null);
                        return;
                    }
                    catch (Exception exception) {
                        exception.printStackTrace();
                        aa.d((String)"MIMManager", (String)exception.getMessage());
                        return;
                    }
                }
            };
            threadPoolExecutor.execute(runnable2);
        }
    }

}

