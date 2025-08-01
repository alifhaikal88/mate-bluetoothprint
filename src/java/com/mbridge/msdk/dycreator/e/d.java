/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  android.view.View
 *  com.mbridge.msdk.dycreator.baseview.inter.InterBase
 *  com.mbridge.msdk.dycreator.f.a.a
 *  com.mbridge.msdk.dycreator.wrapper.DyOption
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 */
package com.mbridge.msdk.dycreator.e;

import android.text.TextUtils;
import android.view.View;
import com.mbridge.msdk.dycreator.baseview.inter.InterBase;
import com.mbridge.msdk.dycreator.f.a.a;
import com.mbridge.msdk.dycreator.wrapper.DyOption;

public final class d {
    /*
     * Exception decompiling
     */
    public static Object a(Object var0, String var1) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl24 : ALOAD_0 : trying to set 1 previously set to 0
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

    public static String a(boolean bl, int n2, String string2, String string3) {
        if (TextUtils.isEmpty((CharSequence)string2)) {
            string2 = "";
        }
        if (!TextUtils.isEmpty((CharSequence)string3) && string3.contains((CharSequence)"zh")) {
            if (bl) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(string2);
                stringBuilder.append(n2);
                stringBuilder.append("s");
                return stringBuilder.toString();
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(n2);
            stringBuilder.append("s ");
            stringBuilder.append(string2);
            return stringBuilder.toString();
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(" ");
        stringBuilder.append(n2);
        stringBuilder.append("s");
        return stringBuilder.toString();
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static void a(String string2, View view, boolean bl) {
        if (view == null || !(view instanceof InterBase) || TextUtils.isEmpty((CharSequence)string2)) return;
        String[] arrstring = string2.split("\\|");
        if (arrstring == null) return;
        if (arrstring.length < 2 || TextUtils.isEmpty((CharSequence)arrstring[0]) || !arrstring[0].startsWith("visible") || TextUtils.isEmpty((CharSequence)arrstring[1]) || !arrstring[1].equals((Object)"parent") || !bl) return;
        try {
            view.setVisibility(8);
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static boolean a(View view, a a2) {
        if (view == null) return true;
        if (!(view instanceof InterBase)) return true;
        if (a2 == null) return true;
        String string2 = ((InterBase)view).getActionDes();
        if (TextUtils.isEmpty((CharSequence)string2)) return true;
        String[] arrstring = string2.split("\\|");
        if (arrstring == null) return true;
        try {
            if (arrstring.length < 2) return true;
            if (TextUtils.isEmpty((CharSequence)arrstring[0])) return true;
            if (!arrstring[0].startsWith("click")) return true;
            if (TextUtils.isEmpty((CharSequence)arrstring[1])) return true;
            if (!arrstring[1].equals((Object)"alecfc")) return true;
            if (a2.getEffectData() == null) return true;
            return a2.getEffectData().isClickScreen();
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        return true;
    }
}

