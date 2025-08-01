/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.text.TextUtils
 *  com.apm.insight.ICommonParams
 *  com.apm.insight.k.a
 *  com.apm.insight.l.a
 *  com.apm.insight.l.g
 *  com.apm.insight.l.j
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.Set
 *  java.util.concurrent.ThreadPoolExecutor
 */
package com.apm.insight.runtime;

import android.content.Context;
import android.text.TextUtils;
import com.apm.insight.ICommonParams;
import com.apm.insight.e;
import com.apm.insight.i;
import com.apm.insight.j.b;
import com.apm.insight.l.a;
import com.apm.insight.l.g;
import com.apm.insight.l.j;
import com.apm.insight.runtime.d;
import com.apm.insight.runtime.f;
import com.apm.insight.runtime.p;
import java.util.Set;
import java.util.concurrent.ThreadPoolExecutor;

public class ConfigManager {
    public static final long BLOCK_MONITOR_INTERVAL = 1000L;
    private static final long BLOCK_MONITOR_MIN_INTERVAL = 10L;
    public static final String CONFIG_URL_SUFFIX = "/settings/get";
    public static final String EXCEPTION_URL_SUFFIX = "/monitor/collect/c/exception";
    public static final String JAVA_URL_SUFFIX = "/monitor/collect/c/crash";
    private static final long LAUNCH_CRASH_INTERVAL = 8000L;
    public static final String LAUNCH_URL_SUFFIX = "/monitor/collect/c/exception/dump_collection";
    public static final String LOG_TYPE_ALL_STACK = "npth_enable_all_thread_stack";
    public static final String NATIVE_URL_SUFFIX = "/monitor/collect/c/native_bin_crash";
    private String mAlogUploadUrl = "";
    private String mAsanReportUploadUrl = "";
    private boolean mBlockMonitorEnable = false;
    private long mBlockMonitorInterval = 1000L;
    private String mConfigUrl = "";
    private String mCoreDumpUrl = "";
    private e mEncryptImpl = new e(){

        @Override
        public byte[] a(byte[] arrby) {
            return g.a((byte[])arrby);
        }
    };
    private boolean mEnsureEnable = true;
    private boolean mEnsureWithLogcat = false;
    private String mExceptionUploadUrl = "";
    private boolean mIsDebugMode = false;
    private String mJavaCrashUploadUrl = "";
    private long mLaunchCrashInterval = 8000L;
    private String mLaunchCrashUploadUrl = "";
    private int mLogcatDumpCount = 512;
    private int mLogcatLevel = 1;
    private boolean mNativeCrashMiniDump = true;
    private String mNativeCrashUploadUrl = "";
    private String mNativeMemUrl = "";
    private ThreadPoolExecutor mThreadPoolExecutor;
    private boolean reportErrorEnable = true;

    public static void setDefaultCommonParams(ICommonParams iCommonParams, Context context) {
        i.a(new d(context, iCommonParams));
    }

    public static void updateDid(final String string2) {
        p.b().a(new Runnable(){

            public void run() {
                i.c().a(string2);
                b.d();
            }
        });
    }

    public String getAlogUploadUrl() {
        return this.mAlogUploadUrl;
    }

    public String getAsanReportUploadUrl() {
        return this.mAsanReportUploadUrl;
    }

    public long getBlockInterval() {
        return this.mBlockMonitorInterval;
    }

    public String getConfigUrl() {
        return this.mConfigUrl;
    }

    public String getCoreDumpUrl() {
        return this.mCoreDumpUrl;
    }

    public e getEncryptImpl() {
        return this.mEncryptImpl;
    }

    public String getExceptionUploadUrl() {
        return this.mExceptionUploadUrl;
    }

    public Set<String> getFilterThreadSet() {
        return j.a();
    }

    public String getJavaCrashUploadUrl() {
        return this.mJavaCrashUploadUrl;
    }

    public long getLaunchCrashInterval() {
        return this.mLaunchCrashInterval;
    }

    public String getLaunchCrashUploadUrl() {
        return this.mLaunchCrashUploadUrl;
    }

    public int getLogcatDumpCount() {
        return this.mLogcatDumpCount;
    }

    public int getLogcatLevel() {
        return this.mLogcatLevel;
    }

    public String getNativeCrashUploadUrl() {
        return this.mNativeCrashUploadUrl;
    }

    public String getNativeMemUrl() {
        return this.mNativeMemUrl;
    }

    public ThreadPoolExecutor getThreadPoolExecutor() {
        return this.mThreadPoolExecutor;
    }

    public boolean isApmExists() {
        return com.apm.insight.k.a.c();
    }

    public boolean isBlockMonitorEnable() {
        return this.mBlockMonitorEnable;
    }

    /*
     * Exception decompiling
     */
    public boolean isCrashIgnored(String var1) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl23.1 : ICONST_0 : trying to set 1 previously set to 0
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

    public boolean isDebugMode() {
        return this.mIsDebugMode;
    }

    public boolean isEnsureEnable() {
        return this.mEnsureEnable;
    }

    public boolean isEnsureWithLogcat() {
        return this.mEnsureWithLogcat;
    }

    public boolean isNativeCrashMiniDump() {
        return this.mNativeCrashMiniDump;
    }

    public boolean isReportErrorEnable() {
        return this.reportErrorEnable;
    }

    public void setAlogUploadUrl(String string2) {
        if (TextUtils.isEmpty((CharSequence)string2)) {
            return;
        }
        this.mAlogUploadUrl = string2;
    }

    public void setBlockMonitorEnable(boolean bl) {
        this.mBlockMonitorEnable = bl;
    }

    public void setBlockMonitorInterval(long l2) {
        this.mBlockMonitorInterval = l2;
    }

    public void setConfigUrl(String string2) {
        if (TextUtils.isEmpty((CharSequence)string2)) {
            return;
        }
        this.mConfigUrl = string2;
    }

    public void setCurrentProcessName(String string2) {
        a.a((String)string2);
    }

    public void setDebugMode(boolean bl) {
        this.mIsDebugMode = bl;
    }

    public void setEncryptImpl(e e2) {
        if (e2 != null) {
            this.mEncryptImpl = e2;
        }
    }

    public void setEnsureEnable(boolean bl) {
        this.mEnsureEnable = bl;
    }

    public void setEnsureWithLogcat(boolean bl) {
        this.mEnsureWithLogcat = bl;
    }

    public void setJavaCrashUploadUrl(String string2) {
        if (TextUtils.isEmpty((CharSequence)string2)) {
            return;
        }
        this.mJavaCrashUploadUrl = string2;
    }

    public void setLaunchCrashInterval(long l2) {
        if (l2 > 0L) {
            this.mLaunchCrashInterval = l2;
        }
    }

    public void setLaunchCrashUrl(String string2) {
        String string3;
        if (TextUtils.isEmpty((CharSequence)string2)) {
            return;
        }
        this.mExceptionUploadUrl = string2;
        int n2 = string2.indexOf("//");
        if (n2 == -1) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string2.substring(0, 1 + string2.indexOf("/")));
            stringBuilder.append("monitor/collect/c/exception/dump_collection");
            string3 = stringBuilder.toString();
        } else {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string2.substring(0, 1 + string2.indexOf("/", n2 + 2)));
            stringBuilder.append("monitor/collect/c/exception/dump_collection");
            string3 = stringBuilder.toString();
        }
        this.mLaunchCrashUploadUrl = string3;
    }

    public void setLogcatDumpCount(int n2) {
        if (n2 > 0) {
            this.mLogcatDumpCount = n2;
        }
    }

    public void setLogcatLevel(int n2) {
        if (n2 >= 0 && n2 <= 4) {
            this.mLogcatLevel = n2;
        }
    }

    public void setNativeCrashUrl(String string2) {
        if (TextUtils.isEmpty((CharSequence)string2)) {
            return;
        }
        this.mNativeCrashUploadUrl = string2;
    }

    public void setReportErrorEnable(boolean bl) {
        this.reportErrorEnable = bl;
    }

    public void setThreadPoolExecutor(ThreadPoolExecutor threadPoolExecutor) {
        this.mThreadPoolExecutor = threadPoolExecutor;
    }

}

