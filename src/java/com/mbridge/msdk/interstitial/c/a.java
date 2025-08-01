/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.content.Intent
 *  android.os.Handler
 *  android.os.Looper
 *  android.os.Message
 *  android.text.TextUtils
 *  com.mbridge.msdk.c.d
 *  com.mbridge.msdk.c.e
 *  com.mbridge.msdk.c.f
 *  com.mbridge.msdk.foundation.entity.CampaignEx
 *  com.mbridge.msdk.interstitial.a.a
 *  com.safedk.android.analytics.brandsafety.BrandSafetyUtils
 *  com.safedk.android.utils.Logger
 *  java.io.Serializable
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.Exception
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.util.HashMap
 *  java.util.Map
 */
package com.mbridge.msdk.interstitial.c;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.c.d;
import com.mbridge.msdk.c.e;
import com.mbridge.msdk.c.f;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.interstitial.view.MBInterstitialActivity;
import com.mbridge.msdk.out.InterstitialListener;
import com.mbridge.msdk.out.MBridgeIds;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.utils.Logger;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

public final class a {
    public static String a;
    public static Map<String, Integer> c;
    public static Map<String, Integer> d;
    public static Map<String, c> e;
    public boolean b = false;
    private String f = "InterstitialController";
    private Context g;
    private String h;
    private String i;
    private String j;
    private MBridgeIds k;
    private String l;
    private Handler m;
    private f n;
    private InterstitialListener o;
    private String p = "";
    private String q = "";
    private boolean r = false;

    static {
        c = new HashMap();
        d = new HashMap();
        e = new HashMap();
    }

    public a() {
        try {
            this.m = new Handler(Looper.getMainLooper()){

                /*
                 * Exception decompiling
                 */
                public final void handleMessage(Message var1) {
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
            return;
        }
        catch (Exception exception) {
            try {
                exception.printStackTrace();
                return;
            }
            catch (Exception exception2) {
                exception2.printStackTrace();
                return;
            }
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static int a(String string2) {
        if (TextUtils.isEmpty((CharSequence)string2)) return 0;
        Map<String, Integer> map = c;
        if (map == null) return 0;
        if (!map.containsKey((Object)string2)) return 0;
        Integer n2 = (Integer)c.get((Object)string2);
        if (n2 == null) return 0;
        try {
            return n2;
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        return 0;
    }

    private void a(CampaignEx campaignEx) {
        Context context;
        c c2 = new c();
        if (e != null && !TextUtils.isEmpty((CharSequence)this.h)) {
            e.put((Object)this.h, (Object)c2);
        }
        Intent intent = new Intent(this.g, MBInterstitialActivity.class);
        intent.addFlags(67108864);
        intent.addFlags(268435456);
        if (!TextUtils.isEmpty((CharSequence)this.h)) {
            intent.putExtra("unitId", this.h);
        }
        if (campaignEx != null) {
            this.q = campaignEx.getRequestId();
            intent.putExtra("campaign", (Serializable)campaignEx);
        }
        if ((context = this.g) != null) {
            a.safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intent);
        }
    }

    public static void a(String string2, int n2) {
        try {
            if (c != null && !TextUtils.isEmpty((CharSequence)string2)) {
                c.put((Object)string2, (Object)n2);
                return;
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void a(boolean bl) {
        try {
            com.mbridge.msdk.interstitial.a.a a2 = new com.mbridge.msdk.interstitial.a.a(this.g, this.h, this.i, this.j, bl);
            b b2 = new b(a2);
            a2.a(new a(a2, b2));
            Handler handler = this.m;
            if (handler != null) {
                handler.postDelayed((Runnable)b2, 30000L);
            }
            a2.b();
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            if (!bl) {
                this.b("can't show because unknow error");
            }
            return;
        }
    }

    static /* synthetic */ MBridgeIds b(a a2) {
        return a2.k;
    }

    private void b(String string2) {
        try {
            if (this.m != null) {
                Message message = Message.obtain();
                message.obj = string2;
                message.what = 2;
                this.m.sendMessage(message);
                return;
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void b(boolean bl) {
        try {
            com.mbridge.msdk.interstitial.a.a a2 = new com.mbridge.msdk.interstitial.a.a(this.g, this.h, this.i, this.j, true);
            CampaignEx campaignEx = a2.a();
            if (campaignEx != null) {
                this.a(campaignEx);
                return;
            }
            if (bl) {
                this.a(true);
                return;
            }
            this.c("no ads available can show");
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            if (this.o != null) {
                this.c("can't show because unknow error");
            }
            return;
        }
    }

    static /* synthetic */ String c(a a2) {
        return a2.l;
    }

    private void c(String string2) {
        try {
            if (this.m != null) {
                Message message = Message.obtain();
                message.obj = string2;
                message.what = 4;
                this.m.sendMessage(message);
                return;
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private void d() {
        f f2;
        this.e();
        this.n = f2 = d.a().e(com.mbridge.msdk.foundation.controller.b.d().h(), this.h);
        if (f2 != null) return;
        try {
            this.n = f.f((String)this.h);
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    private void e() {
        try {
            new e().a(this.g, null, null, this.h);
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return;
        }
    }

    static /* synthetic */ void e(a a2) {
        Handler handler = a2.m;
        if (handler != null) {
            handler.sendEmptyMessage(1);
        }
    }

    static /* synthetic */ void f(a a2) {
        Handler handler = a2.m;
        if (handler != null) {
            handler.sendEmptyMessage(3);
        }
    }

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context context, Intent intent) {
        Logger.d((String)"SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (intent == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick((Intent)intent, (String)"com.mintegral.msdk");
        context.startActivity(intent);
    }

    /*
     * Unable to fully structure code
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final void a() {
        block14 : {
            if (this.g == null) {
                this.b("context is null");
                return;
            }
            if (TextUtils.isEmpty((CharSequence)this.h)) {
                this.b("unitid is null");
                return;
            }
            if (!this.r) {
                this.b("init error");
                return;
            }
            this.d();
            var3_1 = this.n;
            ** if (var3_1 == null) goto lbl27
lbl-1000: // 1 sources:
            {
                var4_2 = var3_1.q();
                var5_3 = this.n.v();
                if (var4_2 <= 0) {
                    var4_2 = 1;
                }
                if (var5_3 <= 0) break block14;
lbl21: // 2 sources:
                do {
                    var6_4 = var5_3 * var4_2;
                    if (a.d != null && !TextUtils.isEmpty((CharSequence)this.h)) {
                        a.d.put((Object)this.h, (Object)var6_4);
                    }
                    ** GOTO lbl31
                    break;
                } while (true);
            }
lbl27: // 1 sources:
            ** GOTO lbl31
            {
                catch (Exception var2_5) {
                    try {
                        var2_5.printStackTrace();
lbl31: // 3 sources:
                        this.a(false);
                        return;
                    }
                    catch (Exception var1_6) {
                        var1_6.printStackTrace();
                        this.b("can't show because unknow error");
                        return;
                    }
                }
            }
        }
        var5_3 = 1;
        ** while (true)
    }

    public final void a(InterstitialListener interstitialListener) {
        this.o = interstitialListener;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final boolean a(Context context, Map<String, Object> map) {
        block7 : {
            try {
                this.r = false;
                if (map == null) {
                    return false;
                }
                break block7;
            }
            catch (Exception exception) {
                exception.printStackTrace();
                this.r = false;
            }
            return this.r;
        }
        if (context == null) {
            return false;
        }
        if (!map.containsKey((Object)"unit_id")) return false;
        if (!(map.get((Object)"unit_id") instanceof String)) {
            return false;
        }
        if (map.containsKey((Object)"catetory") && map.get((Object)"catetory") instanceof String) {
            this.j = (String)map.get((Object)"catetory");
        }
        this.h = (String)map.get((Object)"unit_id");
        this.g = context;
        if (map.containsKey((Object)MBridgeConstans.PLACEMENT_ID) && map.get((Object)MBridgeConstans.PLACEMENT_ID) != null) {
            this.i = (String)map.get((Object)MBridgeConstans.PLACEMENT_ID);
        }
        this.k = new MBridgeIds(this.i, this.h);
        this.r = true;
        return this.r;
    }

    public final String b() {
        if (this.b) {
            return this.q;
        }
        return this.p;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void c() {
        try {
            if (this.g == null) {
                this.c("context is null");
                return;
            }
            if (TextUtils.isEmpty((CharSequence)this.h)) {
                this.c("unitid is null");
                return;
            }
            if (!this.r) {
                this.c("init error");
                return;
            }
            MBridgeIds mBridgeIds = this.k;
            if (mBridgeIds != null) {
                this.l = mBridgeIds.getLocalRequestId();
            }
            this.d();
            this.b(true);
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            this.c("can't show because unknow error");
            return;
        }
    }

    public final class a {
        private com.mbridge.msdk.interstitial.a.a b;
        private b c;

        public a(com.mbridge.msdk.interstitial.a.a a3, b b2) {
            this.b = a3;
            this.c = b2;
        }

        /*
         * Enabled aggressive block sorting
         * Enabled unnecessary exception pruning
         * Enabled aggressive exception aggregation
         */
        public final void a(boolean bl, String string2) {
            try {
                a.this.p = string2;
                if (this.c == null) return;
                if (a.this.m != null) {
                    a.this.m.removeCallbacks((Runnable)this.c);
                }
                if (bl) {
                    a.this.b(false);
                    return;
                }
                if (a.this.o == null) return;
                a.e(a.this);
                return;
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
        }

        /*
         * Enabled aggressive block sorting
         * Enabled unnecessary exception pruning
         * Enabled aggressive exception aggregation
         */
        public final void b(boolean bl, String string2) {
            try {
                com.mbridge.msdk.interstitial.a.a a2 = this.b;
                if (a2 != null) {
                    a2.a(null);
                    this.b = null;
                }
                if (this.c == null) return;
                if (a.this.m != null) {
                    a.this.m.removeCallbacks((Runnable)this.c);
                }
                if (bl) {
                    if (a.this.o == null) return;
                    a.this.c(string2);
                    return;
                }
                if (a.this.o == null) return;
                a.this.b(string2);
                return;
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
        }
    }

    public final class b
    implements Runnable {
        private com.mbridge.msdk.interstitial.a.a b;

        public b(com.mbridge.msdk.interstitial.a.a a3) {
            this.b = a3;
        }

        /*
         * Enabled aggressive block sorting
         * Enabled unnecessary exception pruning
         * Enabled aggressive exception aggregation
         */
        public final void run() {
            try {
                com.mbridge.msdk.interstitial.a.a a2 = this.b;
                if (a2 == null) return;
                boolean bl = a2.c();
                if (bl) {
                    a.this.c("load timeout");
                } else if (a.this.o != null) {
                    a.this.b("load timeout");
                }
                this.b.a(null);
                this.b = null;
                return;
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
        }
    }

    public final class c {
        public final void a() {
            try {
                a.f(a.this);
                return;
            }
            catch (Exception exception) {
                exception.printStackTrace();
                return;
            }
        }

        public final void a(String string2) {
            try {
                a.this.c(string2);
                return;
            }
            catch (Exception exception) {
                exception.printStackTrace();
                return;
            }
        }

        public final void b() {
            try {
                if (a.this.m != null) {
                    a.this.m.sendEmptyMessage(7);
                    return;
                }
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
        }

        public final void c() {
            try {
                if (a.this.m != null) {
                    a.this.m.sendEmptyMessage(6);
                    return;
                }
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
        }
    }

}

