/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.content.SharedPreferences
 *  android.content.SharedPreferences$Editor
 *  java.lang.Object
 *  java.lang.String
 */
package com.splunk.mint;

import android.content.Context;
import android.content.SharedPreferences;
import com.splunk.mint.Properties;

class UidManager {
    private static final char[] DIGITS = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    private static final int UID_CORRECT_LENTH = 32;
    private static final String UID_ERROR_ID = "12345678901234567890123456789012";
    private static final String UID_FIELD = "UID_FIELD";
    private static final String UID_NOSAVED = "UID_NOSAVED";
    private static final String UID_PREFERENCES = "UIDPREFERENCES";

    UidManager() {
    }

    private static final char[] encodeHex(byte[] arrby) {
        int n = arrby.length;
        char[] arrc = new char[n << 1];
        int n2 = 0;
        for (int i = 0; i < n; ++i) {
            int n3 = n2 + 1;
            char[] arrc2 = DIGITS;
            arrc[n2] = arrc2[(240 & arrby[i]) >>> 4];
            n2 = n3 + 1;
            arrc[n3] = arrc2[15 & arrby[i]];
        }
        return arrc;
    }

    /*
     * Exception decompiling
     */
    private static final String generateUid() {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl65 : ALOAD : trying to set 1 previously set to 0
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

    protected static final String getUid(Context context) {
        SharedPreferences sharedPreferences;
        if (Properties.UID != null && Properties.UID.length() == 32) {
            return Properties.UID;
        }
        String string2 = context != null && (sharedPreferences = context.getSharedPreferences(UID_PREFERENCES, 0)) != null ? sharedPreferences.getString(UID_FIELD, UID_NOSAVED) : UID_ERROR_ID;
        if (string2.equals((Object)UID_NOSAVED) || string2.equals((Object)UID_ERROR_ID)) {
            string2 = UidManager.generateUid();
            UidManager.saveUid(context, string2);
        }
        return string2;
    }

    protected static void saveUid(Context context, String string2) {
        if (string2 != null && string2.length() == 32) {
            Properties.UID = string2;
            SharedPreferences sharedPreferences = context.getSharedPreferences(UID_PREFERENCES, 0);
            if (sharedPreferences != null) {
                sharedPreferences.edit().putString(UID_FIELD, string2).apply();
            }
        }
    }
}

