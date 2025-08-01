/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.net.Uri
 *  android.text.TextUtils
 *  android.util.Patterns
 *  android.webkit.URLUtil
 *  com.mbridge.msdk.c.c
 *  com.mbridge.msdk.c.d
 *  java.io.IOException
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 *  java.util.HashMap
 *  java.util.Map
 *  java.util.concurrent.ConcurrentHashMap
 *  java.util.concurrent.ConcurrentMap
 *  java.util.concurrent.CopyOnWriteArrayList
 *  java.util.regex.Matcher
 *  java.util.regex.Pattern
 */
package com.mbridge.msdk.videocommon.download;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Patterns;
import android.webkit.URLUtil;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.DownloadError;
import com.mbridge.msdk.foundation.download.DownloadMessage;
import com.mbridge.msdk.foundation.download.OnDownloadStateListener;
import com.mbridge.msdk.foundation.download.resource.MBResourceManager;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.videocommon.download.e;
import com.mbridge.msdk.videocommon.download.h;
import com.mbridge.msdk.videocommon.download.k;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class g {
    private static g c;
    private CopyOnWriteArrayList<String> a = new CopyOnWriteArrayList();
    private ConcurrentMap<String, com.mbridge.msdk.videocommon.download.b> b = new ConcurrentHashMap();
    private k d = k.a();
    private h e = h.a.a;
    private boolean f = false;
    private final String g = "local_rid";
    private final String h = "down_type";

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private g() {
        com.mbridge.msdk.c.c c2 = com.mbridge.msdk.c.d.a().b(com.mbridge.msdk.foundation.controller.b.d().h());
        if (c2 == null) return;
        try {
            this.f = c2.i(1);
            return;
        }
        catch (Throwable throwable) {
            aa.b("H5DownLoadManager", throwable.getMessage(), throwable);
        }
    }

    public static g a() {
        Class<g> class_ = g.class;
        synchronized (g.class) {
            if (c == null) {
                c = new g();
            }
            g g2 = c;
            // ** MonitorExit[var2] (shouldn't be in output)
            return g2;
        }
    }

    /*
     * Exception decompiling
     */
    private void a(Map<String, String> var1, String var2, d var3) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl158 : RETURN : trying to set 1 previously set to 0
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

    public final String a(String string2) {
        k k2 = this.d;
        if (k2 != null) {
            return k2.a(string2);
        }
        return null;
    }

    /*
     * Exception decompiling
     */
    public final void a(String var1, a var2) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl137 : RETURN : trying to set 1 previously set to 0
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

    public final void a(Map<String, String> map, String string2, a a2) {
        try {
            String string3;
            if ((Patterns.WEB_URL.matcher((CharSequence)string2).matches() || URLUtil.isValidUrl((String)string2)) && !TextUtils.isEmpty((CharSequence)(string3 = Uri.parse((String)string2).getPath()))) {
                if (string3.toLowerCase().endsWith(".zip")) {
                    this.a(map, string2, a2);
                    return;
                }
                this.a(string2, a2);
                return;
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        if (a2 != null) {
            a2.a(string2, "The URL does not contain a path ");
        }
    }

    public final String b(String string2) {
        block5 : {
            block7 : {
                String string3;
                block6 : {
                    Uri uri;
                    if (!Patterns.WEB_URL.matcher((CharSequence)string2).matches() && !URLUtil.isValidUrl((String)string2) || TextUtils.isEmpty((CharSequence)(string3 = (uri = Uri.parse((String)string2)).getPath()))) break block5;
                    if (TextUtils.isEmpty((CharSequence)uri.getQueryParameter("urlDebug"))) break block6;
                    return string2;
                }
                if (string3.toLowerCase().endsWith(".zip")) {
                    return this.a(string2);
                }
                h h2 = this.e;
                if (h2 == null) break block7;
                try {
                    string2 = h2.a(string2);
                }
                catch (Exception exception) {
                    exception.printStackTrace();
                }
            }
            return string2;
        }
        return string2;
    }

    public final void b(String string2, a a2) {
        this.a((Map<String, String>)new HashMap(), string2, a2);
    }

    public static interface c {
        public void a();

        public void a(String var1);

        public void a(String var1, byte[] var2, String var3);
    }

}

