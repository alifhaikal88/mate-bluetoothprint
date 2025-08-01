/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.text.TextUtils
 *  android.widget.TextView
 *  java.lang.CharSequence
 *  java.lang.Double
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 *  java.util.Arrays
 *  java.util.Collection
 *  java.util.Collections
 *  java.util.HashSet
 *  java.util.Set
 *  org.json.JSONObject
 */
package com.bytedance.sdk.component.adexpress.dynamic.c;

import android.content.Context;
import android.text.TextUtils;
import android.widget.TextView;
import com.bytedance.sdk.component.adexpress.b.m;
import com.bytedance.sdk.component.adexpress.c.e;
import com.bytedance.sdk.component.adexpress.d;
import com.bytedance.sdk.component.adexpress.dynamic.b.h;
import com.bytedance.sdk.component.adexpress.dynamic.c.a;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import org.json.JSONObject;

public class j {
    private static final Set<String> a = Collections.unmodifiableSet((Set)new HashSet((Collection)Arrays.asList((Object[])new String[]{"dislike", "close", "close-fill", "webview-close"})));
    private static String b;

    private static a.c a(a.c c2, String string, String string2, String string3) {
        if (string.contains((CharSequence)"union")) {
            c2.a = 0.0f;
            c2.b = 0.0f;
            return c2;
        }
        if (TextUtils.isEmpty((CharSequence)string3)) {
            string3 = j.a(string);
        }
        if (TextUtils.isEmpty((CharSequence)string3)) {
            c2.a = 0.0f;
            c2.b = 0.0f;
            return c2;
        }
        return j.a(string3, string2);
    }

    public static a.c a(String string, String string2) {
        return j.a(string, string2, false);
    }

    /*
     * Exception decompiling
     */
    public static a.c a(String var0, String var1, String var2, boolean var3, boolean var4, int var5, h var6, double var7, int var9, double var10, String var12, m var13) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl833.1 : ALOAD : trying to set 1 previously set to 0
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

    public static a.c a(String string, String string2, boolean bl) {
        a.c c2 = new a.c();
        try {
            JSONObject jSONObject = new JSONObject(string2);
            int[] arrn = j.a(string, (float)j.b(string2), bl);
            c2.a = arrn[0];
            c2.b = arrn[1];
            if (jSONObject.optDouble("lineHeight", 1.0) == 0.0) {
                c2.b = 0.0f;
                return c2;
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        return c2;
    }

    public static String a() {
        return b;
    }

    public static String a(String string) {
        if (TextUtils.isEmpty((CharSequence)string)) {
            return "";
        }
        String[] arrstring = string.split("adx:");
        if (arrstring != null) {
            if (arrstring.length < 2) {
                return "";
            }
            return arrstring[1];
        }
        return "";
    }

    public static int[] a(String string, float f2, boolean bl) {
        int[] arrn = j.b(string, f2, bl);
        int[] arrn2 = new int[]{e.b(d.a(), arrn[0]), e.b(d.a(), arrn[1])};
        return arrn2;
    }

    public static double b(String string) {
        try {
            double d2 = Double.parseDouble((String)new JSONObject(string).optString("fontSize"));
            return d2;
        }
        catch (Throwable throwable) {
            return 0.0;
        }
    }

    public static boolean b() {
        return !TextUtils.isEmpty((CharSequence)b);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static int[] b(String string, float f2, boolean bl) {
        try {
            TextView textView = new TextView(d.a());
            textView.setTextSize(f2);
            textView.setText((CharSequence)string);
            textView.setIncludeFontPadding(false);
            if (bl) {
                textView.setSingleLine();
            }
            textView.measure(-2, -2);
            int[] arrn = new int[]{2 + textView.getMeasuredWidth(), 2 + textView.getMeasuredHeight()};
            return arrn;
        }
        catch (Exception exception) {
            return new int[]{0, 0};
        }
    }
}

