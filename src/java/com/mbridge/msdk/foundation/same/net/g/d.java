/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  java.io.File
 *  java.io.UnsupportedEncodingException
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.net.URLEncoder
 *  java.util.Iterator
 *  java.util.LinkedHashMap
 *  java.util.Map
 *  java.util.Map$Entry
 *  java.util.Set
 *  org.json.JSONObject
 */
package com.mbridge.msdk.foundation.same.net.g;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.same.net.c.a;
import com.mbridge.msdk.foundation.tools.aa;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;

public final class d {
    public static String a = "a";
    public static String b = "d";
    public static String c = "e";
    public static String d = "f";
    public static String e = "g";
    public static String f = "h";
    public static String g = "i";
    public static String h = "coppa";
    private static final String i = "d";
    private Map<String, String> j = new LinkedHashMap();
    private Map<String, a> k = new LinkedHashMap();

    public final String a() {
        StringBuilder stringBuilder = new StringBuilder();
        try {
            for (Map.Entry entry : this.j.entrySet()) {
                if (stringBuilder.length() > 0) {
                    stringBuilder.append('&');
                }
                stringBuilder.append(URLEncoder.encode((String)((String)entry.getKey()), (String)"UTF-8"));
                stringBuilder.append("=");
                stringBuilder.append(URLEncoder.encode((String)((String)entry.getValue()), (String)"UTF-8"));
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        return stringBuilder.toString();
    }

    public final void a(String string) {
        this.j.remove((Object)string);
        this.k.remove((Object)string);
    }

    public final void a(String string, String string2) {
        if (!TextUtils.isEmpty((CharSequence)string) && string2 != null) {
            this.j.put((Object)string, (Object)string2);
        }
    }

    /*
     * Exception decompiling
     */
    public final JSONObject b() {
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

    public final Map<String, String> c() {
        return this.j;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final String toString() {
        StringBuilder stringBuilder = new StringBuilder(28);
        try {
            boolean bl;
            Iterator iterator = this.j.entrySet().iterator();
            while (bl = iterator.hasNext()) {
                Map.Entry entry = (Map.Entry)iterator.next();
                if (stringBuilder.length() > 0) {
                    stringBuilder.append('&');
                }
                stringBuilder.append(URLEncoder.encode((String)((String)entry.getKey()), (String)"UTF-8"));
                stringBuilder.append('=');
                stringBuilder.append(URLEncoder.encode((String)((String)entry.getValue()), (String)"UTF-8"));
            }
            for (Map.Entry entry : this.k.entrySet()) {
                if (stringBuilder.length() > 0) {
                    stringBuilder.append('&');
                }
                stringBuilder.append(URLEncoder.encode((String)((String)entry.getKey()), (String)"UTF-8"));
                stringBuilder.append('=');
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("FILE_NAME_");
                stringBuilder2.append(((a)entry.getValue()).a().getName());
                stringBuilder.append(URLEncoder.encode((String)stringBuilder2.toString(), (String)"UTF-8"));
            }
            return stringBuilder.toString();
        }
        catch (UnsupportedEncodingException unsupportedEncodingException) {
            aa.d(i, unsupportedEncodingException.getMessage());
        }
        return stringBuilder.toString();
    }
}

