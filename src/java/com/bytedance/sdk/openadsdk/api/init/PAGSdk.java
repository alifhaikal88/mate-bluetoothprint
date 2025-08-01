/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Application
 *  android.content.Context
 *  android.content.pm.ApplicationInfo
 *  android.content.pm.PackageManager
 *  android.content.pm.PackageManager$NameNotFoundException
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.os.SystemClock
 *  android.text.TextUtils
 *  android.util.AttributeSet
 *  android.webkit.WebView
 *  com.bykv.vk.openvk.component.video.a.a
 *  com.bykv.vk.openvk.component.video.api.a.b
 *  com.bykv.vk.openvk.component.video.api.c
 *  com.bykv.vk.openvk.component.video.api.f.c
 *  com.bytedance.sdk.component.adexpress.a.a.a
 *  com.bytedance.sdk.component.adexpress.a.b.d
 *  com.bytedance.sdk.component.b
 *  com.bytedance.sdk.component.b$a
 *  com.bytedance.sdk.component.b.a.j
 *  com.bytedance.sdk.component.d.n
 *  com.bytedance.sdk.component.f.a
 *  com.bytedance.sdk.component.f.c.a
 *  com.bytedance.sdk.component.g.c
 *  com.bytedance.sdk.component.g.f
 *  com.bytedance.sdk.component.g.h
 *  com.bytedance.sdk.component.g.i
 *  com.bytedance.sdk.component.g.j
 *  com.bytedance.sdk.component.utils.l
 *  com.bytedance.sdk.component.utils.s
 *  com.bytedance.sdk.component.widget.PangleWebView
 *  com.bytedance.sdk.component.widget.SSWebView
 *  com.bytedance.sdk.component.widget.SSWebView$c
 *  com.bytedance.sdk.openadsdk.ApmHelper
 *  com.bytedance.sdk.openadsdk.CacheDirFactory
 *  com.bytedance.sdk.openadsdk.InitConfig
 *  com.bytedance.sdk.openadsdk.api.factory.IADTypeLoaderFactory
 *  com.bytedance.sdk.openadsdk.api.factory.ISDKTypeFactory
 *  com.bytedance.sdk.openadsdk.api.factory.SDKTypeConfig
 *  com.bytedance.sdk.openadsdk.api.init.BiddingTokenCallback
 *  com.bytedance.sdk.openadsdk.api.init.PAGConfig
 *  com.bytedance.sdk.openadsdk.api.init.PAGInitHelper
 *  com.bytedance.sdk.openadsdk.b.a.a
 *  com.bytedance.sdk.openadsdk.b.a.d
 *  com.bytedance.sdk.openadsdk.b.a.f
 *  com.bytedance.sdk.openadsdk.core.e.c
 *  com.bytedance.sdk.openadsdk.core.h
 *  com.bytedance.sdk.openadsdk.core.k
 *  com.bytedance.sdk.openadsdk.core.l
 *  com.bytedance.sdk.openadsdk.core.m
 *  com.bytedance.sdk.openadsdk.core.nativeexpress.j
 *  com.bytedance.sdk.openadsdk.core.o
 *  com.bytedance.sdk.openadsdk.core.settings.c
 *  com.bytedance.sdk.openadsdk.core.settings.e
 *  com.bytedance.sdk.openadsdk.core.settings.h
 *  com.bytedance.sdk.openadsdk.core.settings.k
 *  com.bytedance.sdk.openadsdk.core.v
 *  com.bytedance.sdk.openadsdk.d.b
 *  com.bytedance.sdk.openadsdk.j.a
 *  com.bytedance.sdk.openadsdk.j.a.a
 *  com.bytedance.sdk.openadsdk.j.b
 *  com.bytedance.sdk.openadsdk.j.b.a
 *  com.bytedance.sdk.openadsdk.k.c
 *  com.bytedance.sdk.openadsdk.m.a
 *  com.bytedance.sdk.openadsdk.m.a$a
 *  com.bytedance.sdk.openadsdk.multipro.aidl.a
 *  com.bytedance.sdk.openadsdk.multipro.aidl.b
 *  com.bytedance.sdk.openadsdk.multipro.b
 *  com.bytedance.sdk.openadsdk.multipro.c
 *  com.bytedance.sdk.openadsdk.n.a.g
 *  com.bytedance.sdk.openadsdk.utils.aa
 *  com.bytedance.sdk.openadsdk.utils.ac
 *  com.bytedance.sdk.openadsdk.utils.i
 *  com.bytedance.sdk.openadsdk.utils.n
 *  com.com.bytedance.overseas.sdk.a.b
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.lang.Thread
 *  java.lang.ThreadGroup
 *  java.lang.Throwable
 *  java.util.Iterator
 *  java.util.List
 *  java.util.concurrent.ExecutorService
 *  java.util.concurrent.ThreadPoolExecutor
 *  java.util.concurrent.atomic.AtomicBoolean
 *  org.json.JSONObject
 */
package com.bytedance.sdk.openadsdk.api.init;

import android.app.Application;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.webkit.WebView;
import com.bytedance.sdk.component.adexpress.a.b.d;
import com.bytedance.sdk.component.b;
import com.bytedance.sdk.component.b.a.j;
import com.bytedance.sdk.component.g.f;
import com.bytedance.sdk.component.g.h;
import com.bytedance.sdk.component.g.i;
import com.bytedance.sdk.component.utils.s;
import com.bytedance.sdk.component.widget.PangleWebView;
import com.bytedance.sdk.component.widget.SSWebView;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.InitConfig;
import com.bytedance.sdk.openadsdk.api.factory.IADTypeLoaderFactory;
import com.bytedance.sdk.openadsdk.api.factory.ISDKTypeFactory;
import com.bytedance.sdk.openadsdk.api.factory.SDKTypeConfig;
import com.bytedance.sdk.openadsdk.api.init.BiddingTokenCallback;
import com.bytedance.sdk.openadsdk.api.init.PAGConfig;
import com.bytedance.sdk.openadsdk.api.init.PAGInitHelper;
import com.bytedance.sdk.openadsdk.b.c;
import com.bytedance.sdk.openadsdk.core.l;
import com.bytedance.sdk.openadsdk.core.m;
import com.bytedance.sdk.openadsdk.core.settings.e;
import com.bytedance.sdk.openadsdk.core.settings.k;
import com.bytedance.sdk.openadsdk.core.settings.o;
import com.bytedance.sdk.openadsdk.core.v;
import com.bytedance.sdk.openadsdk.j.a;
import com.bytedance.sdk.openadsdk.j.b;
import com.bytedance.sdk.openadsdk.m.a;
import com.bytedance.sdk.openadsdk.n.a.g;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.sdk.openadsdk.utils.aa;
import com.bytedance.sdk.openadsdk.utils.ac;
import com.bytedance.sdk.openadsdk.utils.n;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

public class PAGSdk {
    public static final int INIT_LOCAL_FAIL_CODE = 4000;
    private static long a;

    static {
        if (Build.VERSION.SDK_INT >= 19) {
            b.a.a((ExecutorService)aa.d());
        }
        aa.a((h)new h("tt_init_memory_data"){

            public void run() {
                PAGInitHelper.initMemoryData();
            }
        });
        l.a((long)System.currentTimeMillis());
        l.b();
        SSWebView.setWebViewProvider((SSWebView.c)new SSWebView.c(){

            /*
             * Enabled force condition propagation
             * Lifted jumps to return sites
             */
            public WebView createWebView(Context context, AttributeSet attributeSet, int n2) {
                if (n2 != 0) return new PangleWebView(context, attributeSet, n2);
                try {
                    return new PangleWebView(context, attributeSet);
                }
                catch (Exception exception) {
                    if (n2 != 0) return new PangleWebView(context, attributeSet, n2);
                    return new PangleWebView(context, attributeSet);
                }
            }
        });
        a = 0L;
    }

    private static void a(final Context context, final boolean bl, final InitConfig initConfig, final long l2, final long l3) {
        b.a();
        a a2 = new a(){

            public com.bytedance.sdk.openadsdk.j.a.a getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                try {
                    boolean bl2 = com.bytedance.sdk.openadsdk.core.h.b().c();
                    jSONObject.put("duration", l2);
                    jSONObject.put("sdk_init_time", l3);
                    jSONObject.put("is_async", true);
                    jSONObject.put("is_multi_process", initConfig.isSupportMultiProcess());
                    jSONObject.put("is_debug", PAGSdk.b(initConfig));
                    jSONObject.put("is_use_texture_view", initConfig.isUseTextureView());
                    jSONObject.put("is_activate_init", bl2);
                    jSONObject.put("minSdkVersion", ac.l((Context)context));
                    jSONObject.put("targetSdkVersion", ac.k((Context)context));
                    jSONObject.put("apm_is_init", ApmHelper.isIsInit());
                    jSONObject.put("is_success", bl);
                    com.bytedance.sdk.openadsdk.core.h.b().b(false);
                }
                catch (Exception exception) {
                    com.bytedance.sdk.component.utils.l.c((String)"TTAD.PAGSdk", (String)"run: ", (Throwable)exception);
                }
                return com.bytedance.sdk.openadsdk.j.a.b.b().a("pangle_sdk_init").b(jSONObject.toString());
            }
        };
        b.a((String)"pangle_sdk_init", (boolean)false, (a)a2);
    }

    private static void a(InitConfig initConfig, PAGInitCallback pAGInitCallback) {
        l.a((int)2);
        if (pAGInitCallback != null) {
            if (initConfig instanceof PAGConfig) {
                PAGSdk.b(4000, "resources not found, if you use aab please call PAGConfig.setPackageName");
                return;
            }
            PAGSdk.b(4000, "resources not found, if you use aab please call TTAdConfig.setPackageName");
        }
    }

    public static void addPAGInitCallback(PAGInitCallback pAGInitCallback) {
        if (pAGInitCallback == null) {
            return;
        }
        if (l.d() != 0) {
            return;
        }
        PAGInitHelper.CALLBACK_LIST.add((Object)pAGInitCallback);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    private static void b(int n2, String string2) {
        l.a((int)2);
        try {
            List list;
            List list2 = list = PAGInitHelper.CALLBACK_LIST;
            // MONITORENTER : list2
        }
        catch (Throwable throwable) {
            com.bytedance.sdk.component.utils.l.d((String)throwable.getMessage());
            return;
        }
        Iterator iterator = PAGInitHelper.CALLBACK_LIST.iterator();
        do {
            if (!iterator.hasNext()) {
                // MONITOREXIT : list2
                return;
            }
            PAGInitCallback pAGInitCallback = (PAGInitCallback)iterator.next();
            if (pAGInitCallback == null) continue;
            iterator.remove();
            pAGInitCallback.fail(n2, string2);
        } while (true);
    }

    private static void b(Context context, InitConfig initConfig) {
        long l2;
        try {
            if (PAGSdk.isInitSuccess()) {
                PAGSdk.d();
                return;
            }
            PAGSdk.e(context, initConfig);
            o.ai().u();
            l2 = SystemClock.elapsedRealtime() - a;
            PAGSdk.d();
            PAGSdk.f(context, initConfig);
        }
        catch (Throwable throwable) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("init Pangle throwable ");
            stringBuilder.append(throwable.getMessage());
            com.bytedance.sdk.component.utils.l.c((String)"TTAD.PAGSdk", (String)stringBuilder.toString());
            com.bytedance.sdk.component.utils.l.e((String)"TTAD.PAGSdk", (String)throwable.getMessage());
            long l3 = SystemClock.elapsedRealtime() - a;
            PAGSdk.b(4000, throwable.getMessage());
            l2 = l3;
        }
        long l4 = SystemClock.elapsedRealtime() - a;
        PAGSdk.a(context, PAGSdk.isInitSuccess(), initConfig, l4, l2);
        Object[] arrobject = new Object[]{"init Pangle exec init sdk sdkInitTime=", l2, " duration=", l4};
        com.bytedance.sdk.component.utils.l.b((String)"TTAD.PAGSdk", (Object[])arrobject);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static void b(final Context context, final InitConfig initConfig, PAGInitCallback pAGInitCallback) {
        block16 : {
            Context context2;
            a = SystemClock.elapsedRealtime();
            com.bytedance.sdk.openadsdk.core.o.a((Context)context);
            if (pAGInitCallback != null) {
                List list;
                List list2 = list = PAGInitHelper.CALLBACK_LIST;
                synchronized (list2) {
                    if (!PAGInitHelper.CALLBACK_LIST.contains((Object)pAGInitCallback)) {
                        PAGInitHelper.CALLBACK_LIST.add((Object)pAGInitCallback);
                        if (l.d() == 3) {
                            return;
                        }
                    }
                }
            }
            if (PAGSdk.isInitSuccess()) {
                PAGSdk.d();
                return;
            }
            l.a((int)3);
            if (context == null) {
                PAGSdk.b(4000, "Context is null, please check. ");
                return;
            }
            if (!(context instanceof Application) && (context2 = context.getApplicationContext()) != null) {
                context = context2;
            }
            if (initConfig == null) {
                PAGSdk.b(4000, "PAGConfig is null, please check.");
                return;
            }
            PAGSdk.d(context, initConfig);
            ApmHelper.initApm((Context)context, (InitConfig)initConfig);
            try {
                com.bytedance.sdk.openadsdk.core.h.a((com.bytedance.sdk.openadsdk.core.k)new com.bytedance.sdk.openadsdk.core.k(){

                    public void fail(int n2, String string2) {
                        PAGSdk.b(n2, string2);
                    }

                    public void success() {
                        PAGSdk.d();
                    }
                });
            }
            catch (Throwable throwable) {
                PAGSdk.b(4000, "Internal Error, setting exception. ");
                return;
            }
            try {
                s.a((Context)com.bytedance.sdk.openadsdk.core.o.a(), (String)"tt_ad_logo_txt");
                if (s.d((Context)context, (String)"tt_ad_logo_new") != 0) break block16;
                PAGSdk.a(initConfig, pAGInitCallback);
                return;
            }
            catch (Throwable throwable) {
                PAGSdk.a(initConfig, pAGInitCallback);
                return;
            }
        }
        if (PAGSdk.isInitSuccess()) {
            if (pAGInitCallback != null) {
                PAGSdk.d();
            }
            return;
        }
        SDKTypeConfig.setSdkTypeFactory((ISDKTypeFactory)new ISDKTypeFactory(new com.bytedance.sdk.openadsdk.c.a()){
            final /* synthetic */ com.bytedance.sdk.openadsdk.c.a a;
            {
                this.a = a2;
            }

            public IADTypeLoaderFactory createADTypeLoaderFactory(String string2) {
                return this.a;
            }
        });
        if (!initConfig.isSupportMultiProcess()) {
            PAGSdk.b(context, initConfig);
            return;
        }
        com.bytedance.sdk.openadsdk.multipro.aidl.a.a().a(new com.bytedance.sdk.openadsdk.multipro.aidl.b(){

            public void onServiceConnected() {
                l.b().post(new Runnable(){

                    public void run() {
                        PAGSdk.b(context, initConfig);
                    }
                });
            }

        });
        com.bytedance.sdk.openadsdk.multipro.aidl.a.a().c();
    }

    private static boolean b(InitConfig initConfig) {
        return ((PAGConfig)initConfig).getDebugLog();
    }

    /*
     * Exception decompiling
     */
    private static void c() {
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
    private static void c(Context var0, InitConfig var1) {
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

    private static void c(InitConfig initConfig) {
        if (!TextUtils.isEmpty((CharSequence)initConfig.getData())) {
            com.bytedance.sdk.openadsdk.core.h.b().b(initConfig.getData());
        }
        com.bytedance.sdk.openadsdk.core.h.b().d(PAGSdk.b(initConfig));
    }

    public static void closeMultiWebViewFileLock() {
        com.bytedance.sdk.openadsdk.multipro.c.a();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    private static void d() {
        l.a((int)1);
        try {
            List list;
            List list2 = list = PAGInitHelper.CALLBACK_LIST;
            // MONITORENTER : list2
        }
        catch (Throwable throwable) {
            com.bytedance.sdk.component.utils.l.d((String)throwable.getMessage());
            return;
        }
        Iterator iterator = PAGInitHelper.CALLBACK_LIST.iterator();
        do {
            if (!iterator.hasNext()) {
                // MONITOREXIT : list2
                return;
            }
            PAGInitCallback pAGInitCallback = (PAGInitCallback)iterator.next();
            if (pAGInitCallback == null) continue;
            iterator.remove();
            pAGInitCallback.success();
        } while (true);
    }

    private static void d(Context context, InitConfig initConfig) {
        if (!TextUtils.isEmpty((CharSequence)initConfig.getPackageName())) {
            s.a((String)initConfig.getPackageName());
        } else {
            s.a(null);
        }
        com.bytedance.sdk.openadsdk.core.o.a((Context)context);
        if (initConfig.isSupportMultiProcess()) {
            com.bytedance.sdk.openadsdk.multipro.b.a();
        } else {
            com.bytedance.sdk.openadsdk.multipro.b.b();
        }
        com.bytedance.sdk.openadsdk.core.nativeexpress.j.a();
    }

    private static void e(Context context, InitConfig initConfig) {
        if (!k.a()) {
            return;
        }
        f.c((int)-1);
        f.a((com.bytedance.sdk.component.g.j)new com.bytedance.sdk.component.g.j(){

            public i createThreadFactory(int n2, String string2) {
                return new i(n2, string2){

                    public Thread newThread(Runnable runnable) {
                        int n2 = o.ai().ah();
                        if (n2 >= -524288 && n2 < 0) {
                            Thread thread = new Thread(this.a, runnable, this.b, (long)n2);
                            if (thread.isDaemon()) {
                                thread.setDaemon(false);
                            }
                            if (this.c > 10 || this.c < 1) {
                                this.c = 5;
                            }
                            thread.setPriority(this.c);
                            return thread;
                        }
                        return super.newThread(runnable);
                    }
                };
            }

        });
        com.bytedance.sdk.openadsdk.multipro.c.a((Context)context);
        ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor)aa.d();
        com.bytedance.sdk.component.f.c.a.a((ThreadPoolExecutor)threadPoolExecutor);
        com.bytedance.sdk.openadsdk.d.b.a((ThreadPoolExecutor)threadPoolExecutor);
        l.b.set(true);
        try {
            com.bytedance.sdk.component.adexpress.a.a.a.a().a((com.bytedance.sdk.component.d.n)new com.bytedance.sdk.openadsdk.f.a());
        }
        catch (Exception exception) {
            com.bytedance.sdk.component.utils.l.e((String)"TTAD.PAGSdk", (String)exception.getMessage());
        }
        PAGSdk.c(initConfig);
        PAGSdk.c(context, initConfig);
        com.bykv.vk.openvk.component.video.api.f.c.a((String)"PangleSDK-5509");
        com.bytedance.sdk.component.utils.l.a((String)"PangleSDK-5509");
        com.bykv.vk.openvk.component.video.api.c.a((Context)context, null);
        com.bykv.vk.openvk.component.video.api.c.a((int)2);
        com.bykv.vk.openvk.component.video.api.c.a((boolean)initConfig.isSupportMultiProcess());
        com.bykv.vk.openvk.component.video.api.c.a((j)com.bytedance.sdk.openadsdk.k.c.a().b().e());
        if (Build.VERSION.SDK_INT < 23) {
            com.bykv.vk.openvk.component.video.a.a.a((Context)context);
        }
    }

    private static void f(final Context context, final InitConfig initConfig) {
        SystemClock.elapsedRealtime();
        aa.a((h)new h("init_sync"){

            /*
             * Enabled aggressive block sorting
             * Enabled unnecessary exception pruning
             * Enabled aggressive exception aggregation
             */
            public void run() {
                new com.bytedance.sdk.openadsdk.utils.i();
                d.a((int)(10 * n.a()));
                com.bytedance.sdk.openadsdk.b.a.d.a((Context)context, (boolean)initConfig.isSupportMultiProcess());
                m.a().b();
                com.bytedance.sdk.openadsdk.core.e.c.a();
                com.bytedance.sdk.openadsdk.m.a.a((a.a)new a.a(){

                    public void onGdprChanged(int n2) {
                        PAGConfig.setGDPRConsent((int)n2);
                    }
                });
                o.a = o.c(context);
                g.b();
                com.bykv.vk.openvk.component.video.a.a.a((JSONObject)com.bytedance.sdk.openadsdk.core.o.d().ac());
                com.bykv.vk.openvk.component.video.a.a.a((com.bykv.vk.openvk.component.video.api.a.b)CacheDirFactory.getICacheDir((int)0));
                e e2 = com.bytedance.sdk.openadsdk.core.o.d();
                if (!e2.V()) {
                    e e3 = e2;
                    synchronized (e3) {
                        if (!e2.V()) {
                            e2.b();
                            e2.D();
                        }
                    }
                }
                DeviceUtils.i();
                PAGInitHelper.maybeAsyncInitTask((Context)context);
                PAGSdk.getBiddingToken();
                f.a((boolean)true);
                f.a((com.bytedance.sdk.component.g.c)new com.bytedance.sdk.openadsdk.j.b.a());
                DeviceUtils.i(context);
                DeviceUtils.j(context);
                com.com.bytedance.overseas.sdk.a.b.a((Context)context);
                com.bytedance.sdk.openadsdk.b.a.a.b();
                com.bytedance.sdk.openadsdk.b.a.f.a();
                com.bytedance.sdk.openadsdk.core.settings.c.a();
                b.c();
                ac.n((Context)context);
                c.a();
                PAGSdk.c();
            }

        });
    }

    public static String getApplicationName(Context context) {
        try {
            PackageManager packageManager = context.getApplicationContext().getPackageManager();
            String string2 = (String)packageManager.getApplicationLabel(packageManager.getApplicationInfo(context.getPackageName(), 128));
            return string2;
        }
        catch (PackageManager.NameNotFoundException nameNotFoundException) {
            return "";
        }
    }

    public static String getBiddingToken() {
        if (com.bytedance.sdk.openadsdk.core.o.a() == null) {
            return "";
        }
        if (v.a() != null) {
            return v.a().e();
        }
        return "";
    }

    public static String getBiddingToken(Context context) {
        com.bytedance.sdk.openadsdk.core.o.a((Context)context);
        return PAGSdk.getBiddingToken();
    }

    public static String getBiddingToken(Context context, String string2) {
        com.bytedance.sdk.openadsdk.core.o.a((Context)context);
        return PAGSdk.getBiddingToken(string2);
    }

    public static String getBiddingToken(String string2) {
        if (com.bytedance.sdk.openadsdk.core.o.a() == null) {
            return "";
        }
        if (v.a() != null) {
            return v.a().c(string2);
        }
        return "";
    }

    public static void getBiddingToken(final BiddingTokenCallback biddingTokenCallback) {
        if (biddingTokenCallback == null) {
            return;
        }
        aa.a((h)new h("getBiddingToken"){

            public void run() {
                biddingTokenCallback.onBiddingTokenCollected(PAGSdk.getBiddingToken());
            }
        }, (int)10);
    }

    public static void getBiddingToken(final String string2, final BiddingTokenCallback biddingTokenCallback) {
        if (biddingTokenCallback == null) {
            return;
        }
        aa.a((h)new h("getBiddingToken"){

            public void run() {
                biddingTokenCallback.onBiddingTokenCollected(PAGSdk.getBiddingToken(string2));
            }
        }, (int)10);
    }

    public static String getSDKVersion() {
        if (v.a() != null) {
            return v.a().d();
        }
        return "";
    }

    public static void init(final Context context, final PAGConfig pAGConfig, final PAGInitCallback pAGInitCallback) {
        l.b().post(new Runnable(){

            public void run() {
                PAGSdk.b(context, (InitConfig)pAGConfig, pAGInitCallback);
            }
        });
    }

    public static boolean isInitSuccess() {
        return l.d() == 1;
    }

    public static boolean onlyVerityPlayable(String string2, int n2, String string3, String string4, String string5) {
        if (v.a() != null) {
            return v.a().a(string2, n2, string3, string4, string5);
        }
        return false;
    }

    public static void setAabPackageName(String string2) {
        if (!TextUtils.isEmpty((CharSequence)string2)) {
            s.a((String)string2);
        }
    }

    public static void setAdRevenue(JSONObject jSONObject) {
        if (jSONObject != null && com.bytedance.sdk.openadsdk.core.o.d().r()) {
            if (!PAGSdk.isInitSuccess()) {
                return;
            }
            b.a().a(jSONObject);
        }
    }

    public static interface PAGInitCallback {
        public void fail(int var1, String var2);

        public void success();
    }

}

