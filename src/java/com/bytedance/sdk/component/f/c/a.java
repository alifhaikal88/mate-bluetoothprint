/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.content.SharedPreferences
 *  android.content.SharedPreferences$Editor
 *  android.location.Address
 *  android.net.Uri
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.os.Looper
 *  android.os.Message
 *  android.text.TextUtils
 *  java.io.IOException
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.lang.Throwable
 *  java.util.concurrent.BlockingQueue
 *  java.util.concurrent.LinkedBlockingQueue
 *  java.util.concurrent.ThreadPoolExecutor
 *  java.util.concurrent.TimeUnit
 *  java.util.concurrent.atomic.AtomicBoolean
 *  org.json.JSONObject
 */
package com.bytedance.sdk.component.f.c;

import android.content.Context;
import android.content.SharedPreferences;
import android.location.Address;
import android.net.Uri;
import android.os.Build;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.bytedance.sdk.component.f.a;
import com.bytedance.sdk.component.f.b.c;
import com.bytedance.sdk.component.f.c.b;
import com.bytedance.sdk.component.f.c.d;
import com.bytedance.sdk.component.f.c.e;
import com.bytedance.sdk.component.f.c.g;
import com.bytedance.sdk.component.utils.q;
import com.bytedance.sdk.component.utils.x;
import java.io.IOException;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

public class a
implements x.a {
    private static boolean h;
    private static ThreadPoolExecutor i;
    final x a = com.bytedance.sdk.component.g.a.a.a().a(this, "tt-net");
    private final boolean b;
    private volatile boolean c = false;
    private boolean d = true;
    private boolean e = false;
    private long f = 0L;
    private long g = 0L;
    private AtomicBoolean j = new AtomicBoolean(false);
    private final Context k;
    private volatile boolean l = false;
    private com.bytedance.sdk.component.f.a m;
    private int n;

    public a(Context context, int n2) {
        this.k = context;
        this.b = q.a(context);
        this.n = n2;
    }

    private String a(String string2) {
        if (TextUtils.isEmpty((CharSequence)string2)) {
            return null;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("https://");
        stringBuilder.append(string2);
        stringBuilder.append("/get_domains/v4/");
        return stringBuilder.toString();
    }

    private void a(final int n2) {
        String[] arrstring = this.f();
        if (arrstring != null && arrstring.length > n2) {
            String string2 = arrstring[n2];
            if (TextUtils.isEmpty((CharSequence)string2)) {
                this.b(102);
                return;
            }
            try {
                String string3 = this.a(string2);
                if (TextUtils.isEmpty((CharSequence)string3)) {
                    this.b(102);
                    return;
                }
                com.bytedance.sdk.component.f.b.b b2 = this.i().c();
                b2.a(string3);
                this.a(b2);
                b2.a(new com.bytedance.sdk.component.f.a.a(){

                    /*
                     * Exception decompiling
                     */
                    @Override
                    public void a(c var1, com.bytedance.sdk.component.f.b var2) {
                        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
                        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl33.1 : LDC : trying to set 1 previously set to 0
                        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:203)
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

                    @Override
                    public void a(c c2, IOException iOException) {
                        a.this.a(1 + n2);
                    }
                });
                return;
            }
            catch (Throwable throwable) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("try app config exception: ");
                stringBuilder.append((Object)throwable);
                com.bytedance.sdk.component.f.d.b.b("AppConfig", stringBuilder.toString());
                return;
            }
        }
        this.b(102);
    }

    public static void a(Context context, int n2) {
        if (!h) {
            return;
        }
        a a2 = g.a().a(n2, context);
        if (a2 != null) {
            if (q.a(context)) {
                a2.a(true);
                return;
            }
            a2.a();
        }
    }

    private void a(com.bytedance.sdk.component.f.b.b b2) {
        if (b2 == null) {
            return;
        }
        b b3 = g.a().a(this.n).d();
        Address address = null;
        if (b3 != null) {
            address = g.a().a(this.n).d().a(this.k);
        }
        if (address != null && address.hasLatitude() && address.hasLongitude()) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(address.getLatitude());
            stringBuilder.append("");
            b2.a("latitude", stringBuilder.toString());
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append(address.getLongitude());
            stringBuilder2.append("");
            b2.a("longitude", stringBuilder2.toString());
            String string2 = address.getLocality();
            if (!TextUtils.isEmpty((CharSequence)string2)) {
                b2.a("city", Uri.encode((String)string2));
            }
        }
        if (this.c) {
            b2.a("force", "1");
        }
        try {
            String string3 = Build.VERSION.SDK_INT < 21 ? Build.CPU_ABI : Build.SUPPORTED_ABIS[0];
            b2.a("abi", string3);
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
        }
        if (g.a().a(this.n).d() != null) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(g.a().a(this.n).d().a());
            stringBuilder.append("");
            b2.a("aid", stringBuilder.toString());
            b2.a("device_platform", g.a().a(this.n).d().c());
            b2.a("channel", g.a().a(this.n).d().b());
            StringBuilder stringBuilder3 = new StringBuilder();
            stringBuilder3.append(g.a().a(this.n).d().d());
            stringBuilder3.append("");
            b2.a("version_code", stringBuilder3.toString());
            b2.a("custom_info_1", g.a().a(this.n).d().e());
        }
    }

    public static void a(ThreadPoolExecutor threadPoolExecutor) {
        i = threadPoolExecutor;
    }

    static /* synthetic */ boolean a(a a2, Object object) throws Exception {
        return a2.a(object);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean a(Object object) throws Exception {
        JSONObject jSONObject;
        if (object instanceof String) {
            String string2 = (String)object;
            if (TextUtils.isEmpty((CharSequence)string2)) {
                return false;
            }
            jSONObject = new JSONObject(string2);
            if (!"success".equals((Object)jSONObject.getString("message"))) {
                return false;
            }
        } else {
            if (!(object instanceof JSONObject)) return false;
            jSONObject = (JSONObject)object;
        }
        if (jSONObject == null) {
            return false;
        }
        JSONObject jSONObject2 = jSONObject.getJSONObject("data");
        a a2 = this;
        synchronized (a2) {
            SharedPreferences.Editor editor = this.k.getSharedPreferences("ss_app_config", 0).edit();
            editor.putLong("last_refresh_time", System.currentTimeMillis());
            editor.apply();
        }
        if (g.a().a(this.n).h() == null) return true;
        g.a().a(this.n).h().a(jSONObject2);
        return true;
    }

    private void b(int n2) {
        x x2 = this.a;
        if (x2 != null) {
            x2.sendEmptyMessage(n2);
        }
    }

    static /* synthetic */ void b(a a2, int n2) {
        a2.b(n2);
    }

    public static void b(boolean bl) {
        h = bl;
    }

    private void d(boolean bl) {
        if (this.e) {
            return;
        }
        if (this.d) {
            this.d = false;
            this.f = 0L;
            this.g = 0L;
        }
        long l2 = bl ? 360000L : 43200000L;
        long l3 = System.currentTimeMillis();
        if (!(l3 - this.f <= l2 || l3 - this.g <= 120000L && this.l)) {
            this.c();
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static ThreadPoolExecutor g() {
        if (i != null) return i;
        Class<a> class_ = a.class;
        synchronized (a.class) {
            ThreadPoolExecutor threadPoolExecutor;
            if (i != null) return i;
            i = threadPoolExecutor = new ThreadPoolExecutor(2, 2, 20L, TimeUnit.SECONDS, (BlockingQueue)new LinkedBlockingQueue());
            threadPoolExecutor.allowCoreThreadTimeOut(true);
            // ** MonitorExit[var2] (shouldn't be in output)
            return i;
        }
    }

    private boolean h() {
        String[] arrstring = this.f();
        if (arrstring != null) {
            if (arrstring.length == 0) {
                return false;
            }
            this.a(0);
        }
        return false;
    }

    private com.bytedance.sdk.component.f.a i() {
        if (this.m == null) {
            this.m = new a.a().a(10L, TimeUnit.SECONDS).b(10L, TimeUnit.SECONDS).c(10L, TimeUnit.SECONDS).a();
        }
        return this.m;
    }

    public void a() {
        this.a(false);
    }

    @Override
    public void a(Message message) {
        int n2 = message.what;
        if (n2 != 101) {
            if (n2 != 102) {
                return;
            }
            this.e = false;
            if (this.d) {
                this.a();
            }
            com.bytedance.sdk.component.f.d.b.b("TNCManager", "doRefresh, error");
            this.j.set(false);
            return;
        }
        this.e = false;
        this.f = System.currentTimeMillis();
        com.bytedance.sdk.component.f.d.b.b("TNCManager", "doRefresh, succ");
        if (this.d) {
            this.a();
        }
        this.j.set(false);
    }

    /*
     * Exception decompiling
     */
    public void a(boolean var1) {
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
     * Exception decompiling
     */
    void b() {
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

    void c(boolean bl) {
        com.bytedance.sdk.component.f.d.b.b("TNCManager", "doRefresh, actual request");
        this.d();
        this.e = true;
        if (!bl) {
            this.a.sendEmptyMessage(102);
            return;
        }
        try {
            this.h();
            return;
        }
        catch (Exception exception) {
            this.j.set(false);
            return;
        }
    }

    public boolean c() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("doRefresh: updating state ");
        stringBuilder.append(this.j.get());
        com.bytedance.sdk.component.f.d.b.b("TNCManager", stringBuilder.toString());
        a.g().execute(new Runnable(){

            public void run() {
                boolean bl = com.bytedance.sdk.component.f.d.e.a(a.this.k);
                if (bl) {
                    a.this.g = System.currentTimeMillis();
                    if (!a.this.j.compareAndSet(false, true)) {
                        com.bytedance.sdk.component.f.d.b.b("TNCManager", "doRefresh, already running");
                        return;
                    }
                    a.this.c(bl);
                }
            }
        });
        return true;
    }

    /*
     * Exception decompiling
     */
    public void d() {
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

    public void e() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        try {
            if (this.b) {
                this.d();
                return;
            }
            this.b();
        }
        catch (Throwable throwable) {}
    }

    public String[] f() {
        String[] arrstring = g.a().a(this.n).d() != null ? g.a().a(this.n).d().f() : null;
        if (arrstring == null || arrstring.length <= 0) {
            arrstring = new String[]{};
        }
        return arrstring;
    }

}

