/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Handler
 *  android.os.Looper
 *  android.text.TextUtils
 *  android.util.Log
 *  com.bykv.vk.openvk.component.video.a.b.b.a
 *  com.bykv.vk.openvk.component.video.a.b.b.c
 *  com.bykv.vk.openvk.component.video.a.b.e.a
 *  com.bykv.vk.openvk.component.video.a.b.i
 *  com.bykv.vk.openvk.component.video.a.b.i$b
 *  com.bytedance.sdk.component.g.f
 *  com.bytedance.sdk.component.g.h
 *  java.io.Closeable
 *  java.io.File
 *  java.io.FilenameFilter
 *  java.io.InputStream
 *  java.io.RandomAccessFile
 *  java.lang.CharSequence
 *  java.lang.Integer
 *  java.lang.Math
 *  java.lang.NumberFormatException
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Thread
 *  java.lang.Throwable
 *  java.net.ServerSocket
 *  java.net.Socket
 *  java.nio.charset.Charset
 *  java.util.ArrayList
 *  java.util.Collection
 *  java.util.List
 *  java.util.Map
 *  java.util.Map$Entry
 *  java.util.Set
 *  java.util.regex.Matcher
 *  java.util.regex.Pattern
 */
package com.bykv.vk.openvk.component.video.a.c;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.bykv.vk.openvk.component.video.a.b.b.c;
import com.bykv.vk.openvk.component.video.a.b.e;
import com.bykv.vk.openvk.component.video.a.b.i;
import com.bytedance.sdk.component.g.f;
import com.bytedance.sdk.component.g.h;
import java.io.Closeable;
import java.io.File;
import java.io.FilenameFilter;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class a {
    public static final Charset a;
    private static final Handler b;

    static {
        b = new Handler(Looper.getMainLooper());
        a = Charset.forName((String)"UTF-8");
    }

    /*
     * Exception decompiling
     */
    public static int a() {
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

    public static int a(com.bykv.vk.openvk.component.video.a.b.e.a a2) {
        String string2;
        int n2;
        if (a2 == null) {
            return -1;
        }
        if (a2.a() == 200) {
            return a.a(a2.a("Content-Length", null), -1);
        }
        if (a2.a() == 206 && !TextUtils.isEmpty((CharSequence)(string2 = a2.a("Content-Range", null))) && (n2 = string2.lastIndexOf("/")) >= 0 && n2 < -1 + string2.length()) {
            return a.a(string2.substring(n2 + 1), -1);
        }
        return -1;
    }

    public static int a(String string2, int n2) {
        if (TextUtils.isEmpty((CharSequence)string2)) {
            return n2;
        }
        try {
            int n3 = Integer.parseInt((String)string2);
            return n3;
        }
        catch (NumberFormatException numberFormatException) {
            return n2;
        }
    }

    /*
     * Exception decompiling
     */
    public static com.bykv.vk.openvk.component.video.a.b.b.a a(com.bykv.vk.openvk.component.video.a.b.e.a var0, c var1, String var2, int var3) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl69 : NEW : trying to set 1 previously set to 0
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

    public static String a(int n2, int n3) {
        String string2 = a.b(n2, n3);
        if (string2 == null) {
            return null;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("bytes=");
        stringBuilder.append(string2);
        return stringBuilder.toString();
    }

    public static String a(com.bykv.vk.openvk.component.video.a.b.b.a a2, int n2) {
        StringBuilder stringBuilder = new StringBuilder();
        if (n2 <= 0) {
            stringBuilder.append("HTTP/1.1 200 OK");
            stringBuilder.append("\r\n");
        } else {
            stringBuilder.append("HTTP/1.1 206 Partial Content");
            stringBuilder.append("\r\n");
        }
        stringBuilder.append("Accept-Ranges: bytes");
        stringBuilder.append("\r\n");
        stringBuilder.append("Content-Type: ");
        stringBuilder.append(a2.b);
        stringBuilder.append("\r\n");
        if (n2 <= 0) {
            stringBuilder.append("Content-Length: ");
            stringBuilder.append(a2.c);
            stringBuilder.append("\r\n");
        } else {
            stringBuilder.append("Content-Range: bytes ");
            stringBuilder.append(n2);
            stringBuilder.append("-");
            stringBuilder.append(-1 + a2.c);
            stringBuilder.append("/");
            stringBuilder.append(a2.c);
            stringBuilder.append("\r\n");
            stringBuilder.append("Content-Length: ");
            stringBuilder.append(a2.c - n2);
            stringBuilder.append("\r\n");
        }
        stringBuilder.append("Connection: close");
        stringBuilder.append("\r\n");
        stringBuilder.append("\r\n");
        String string2 = stringBuilder.toString();
        if (e.c) {
            Log.i((String)"TAG_PROXY_WRITE_TO_MP", (String)string2);
        }
        return string2;
    }

    /*
     * Enabled aggressive block sorting
     */
    public static String a(com.bykv.vk.openvk.component.video.a.b.e.a a2, int n2) {
        int n3;
        if (a2 == null) return null;
        if (!a2.b()) {
            return null;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(a2.e().toUpperCase());
        stringBuilder.append(' ');
        stringBuilder.append(a2.a());
        stringBuilder.append(' ');
        stringBuilder.append(a2.f());
        stringBuilder.append("\r\n");
        if (e.c) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append(a2.e().toUpperCase());
            stringBuilder2.append(" ");
            stringBuilder2.append(a2.a());
            stringBuilder2.append(" ");
            stringBuilder2.append(a2.f());
            Log.i((String)"TAG_PROXY_headers", (String)stringBuilder2.toString());
        }
        List<i.b> list = a.a((List<i.b>)a2.c());
        boolean bl = true;
        if (list != null) {
            int n4 = list.size();
            for (int i2 = 0; i2 < n4; ++i2) {
                i.b b2 = (i.b)list.get(i2);
                if (b2 == null) continue;
                String string2 = b2.a;
                String string3 = b2.b;
                stringBuilder.append(string2);
                stringBuilder.append(": ");
                stringBuilder.append(string3);
                stringBuilder.append("\r\n");
                if (!"Content-Range".equalsIgnoreCase(string2) && (!"Accept-Ranges".equalsIgnoreCase(string2) || !"bytes".equalsIgnoreCase(string3))) continue;
                bl = false;
            }
        }
        if (bl && (n3 = a.a(a2)) > 0) {
            stringBuilder.append("Content-Range: bytes ");
            stringBuilder.append(Math.max((int)n2, (int)0));
            stringBuilder.append("-");
            stringBuilder.append(n3 - 1);
            stringBuilder.append("/");
            stringBuilder.append(n3);
            stringBuilder.append("\r\n");
        }
        stringBuilder.append("Connection: close");
        stringBuilder.append("\r\n");
        stringBuilder.append("\r\n");
        String string4 = stringBuilder.toString();
        if (!e.c) return string4;
        Log.i((String)"TAG_PROXY_WRITE_TO_MP", (String)string4);
        return string4;
    }

    public static String a(com.bykv.vk.openvk.component.video.a.b.e.a a2, boolean bl, boolean bl2) {
        String string2;
        if (a2 == null) {
            if (e.c) {
                Log.e((String)"TAG_PROXY_Response", (String)"response null");
            }
            return "response null";
        }
        if (!a2.b()) {
            if (e.c) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("response code: ");
                stringBuilder.append(a2.a());
                Log.e((String)"TAG_PROXY_Response", (String)stringBuilder.toString());
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("response code: ");
            stringBuilder.append(a2.a());
            return stringBuilder.toString();
        }
        String string3 = a2.a("Content-Type", null);
        if (!a.c(string3)) {
            if (e.c) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Content-Type: ");
                stringBuilder.append(string3);
                Log.e((String)"TAG_PROXY_Response", (String)stringBuilder.toString());
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Content-Type: ");
            stringBuilder.append(string3);
            return stringBuilder.toString();
        }
        int n2 = a.a(a2);
        if (n2 <= 0) {
            if (e.c) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Content-Length: ");
                stringBuilder.append(n2);
                Log.e((String)"TAG_PROXY_Response", (String)stringBuilder.toString());
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Content-Length: ");
            stringBuilder.append(n2);
            return stringBuilder.toString();
        }
        if (bl && ((string2 = a2.a("Accept-Ranges", null)) == null || !string2.contains((CharSequence)"bytes"))) {
            if (e.c) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Accept-Ranges: ");
                stringBuilder.append(string2);
                Log.e((String)"TAG_PROXY_Response", (String)stringBuilder.toString());
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Accept-Ranges: ");
            stringBuilder.append(string2);
            return stringBuilder.toString();
        }
        if (bl2 && a2.d() == null) {
            if (e.c) {
                Log.e((String)"TAG_PROXY_Response", (String)"response body null");
            }
            return "response body null";
        }
        return null;
    }

    public static List<i.b> a(List<i.b> list) {
        if (list != null && list.size() != 0) {
            boolean bl = e.c;
            int n2 = 0;
            if (bl) {
                int n3 = list.size();
                for (int i2 = 0; i2 < n3; ++i2) {
                    i.b b2 = (i.b)list.get(i2);
                    if (b2 == null) continue;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(b2.a);
                    stringBuilder.append(": ");
                    stringBuilder.append(b2.a);
                    Log.i((String)"TAG_PROXY_PRE_FILTER", (String)stringBuilder.toString());
                }
            }
            ArrayList arrayList = new ArrayList();
            for (i.b b3 : list) {
                if (!"Host".equals((Object)b3.a) && !"Keep-Alive".equals((Object)b3.a) && !"Connection".equals((Object)b3.a) && !"Proxy-Connection".equals((Object)b3.a)) continue;
                arrayList.add((Object)b3);
            }
            list.removeAll((Collection)arrayList);
            if (e.c) {
                int n4 = list.size();
                while (n2 < n4) {
                    i.b b4 = (i.b)list.get(n2);
                    if (b4 != null) {
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append(b4.a);
                        stringBuilder.append(": ");
                        stringBuilder.append(b4.b);
                        Log.i((String)"TAG_PROXY_POST_FILTER", (String)stringBuilder.toString());
                    }
                    ++n2;
                }
            }
            return list;
        }
        return null;
    }

    public static List<i.b> a(Map<String, String> map) {
        if (map != null) {
            if (map.isEmpty()) {
                return null;
            }
            try {
                Set set = map.entrySet();
                ArrayList arrayList = new ArrayList();
                for (Map.Entry entry : set) {
                    arrayList.add((Object)new i.b((String)entry.getKey(), (String)entry.getValue()));
                }
                return arrayList;
            }
            catch (Throwable throwable) {
                throwable.printStackTrace();
            }
        }
        return null;
    }

    public static /* varargs */ List<String> a(String ... arrstring) {
        ArrayList arrayList = null;
        if (arrstring != null) {
            if (arrstring.length == 0) {
                return null;
            }
            ArrayList arrayList2 = new ArrayList(arrstring.length);
            for (String string2 : arrstring) {
                if (!a.a(string2)) continue;
                arrayList2.add((Object)string2);
            }
            if (arrayList2.isEmpty()) {
                return null;
            }
            arrayList = arrayList2;
        }
        return arrayList;
    }

    public static void a(h h2) {
        if (h2 != null) {
            if (a.b()) {
                f.b((h)h2);
                if (e.c) {
                    Log.e((String)"TAG_PROXY_UTIL", (String)"invoke in pool thread");
                    return;
                }
            } else {
                h2.run();
                if (e.c) {
                    Log.e((String)"TAG_PROXY_UTIL", (String)"invoke calling thread");
                }
            }
        }
    }

    /*
     * Exception decompiling
     */
    public static void a(Closeable var0) {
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
    public static void a(RandomAccessFile var0) {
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

    public static void a(Runnable runnable) {
        if (runnable != null) {
            if (a.b()) {
                runnable.run();
                return;
            }
            b.post(runnable);
        }
    }

    /*
     * Exception decompiling
     */
    public static void a(ServerSocket var0) {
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
    public static void a(Socket var0) {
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

    public static boolean a(String string2) {
        return string2 != null && (string2.startsWith("http://") || string2.startsWith("https://"));
    }

    public static int b(String string2) {
        return a.a(string2, 0);
    }

    public static String b(int n2, int n3) {
        if (n2 >= 0 && n3 > 0) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(n2);
            stringBuilder.append("-");
            stringBuilder.append(n3);
            return stringBuilder.toString();
        }
        if (n2 > 0) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(n2);
            stringBuilder.append("-");
            return stringBuilder.toString();
        }
        if (n2 < 0 && n3 > 0) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("-");
            stringBuilder.append(n3);
            return stringBuilder.toString();
        }
        return null;
    }

    public static String b(List<i.b> list) {
        if (list != null && list.size() != 0) {
            StringBuilder stringBuilder = new StringBuilder();
            int n2 = list.size();
            for (int i2 = 0; i2 < n2; ++i2) {
                i.b b2 = (i.b)list.get(0);
                if (b2 == null) continue;
                stringBuilder.append(b2.a);
                stringBuilder.append(": ");
                stringBuilder.append(b2.b);
                stringBuilder.append("\r\n");
            }
            return stringBuilder.toString();
        }
        return "";
    }

    public static String b(Map<String, String> map) {
        if (map != null && map.size() != 0) {
            StringBuilder stringBuilder = new StringBuilder();
            for (Map.Entry entry : map.entrySet()) {
                stringBuilder.append(entry.getKey());
                stringBuilder.append(": ");
                stringBuilder.append(entry.getValue());
                stringBuilder.append("\r\n");
            }
            return stringBuilder.toString();
        }
        return "";
    }

    public static boolean b() {
        return Thread.currentThread() == Looper.getMainLooper().getThread();
    }

    public static boolean c(String string2) {
        return string2 != null && (string2.startsWith("video/") || "application/octet-stream".equals((Object)string2) || "binary/octet-stream".equals((Object)string2));
    }

}

