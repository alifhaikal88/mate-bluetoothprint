/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.text.TextUtils
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.security.AccessController
 *  java.security.PrivilegedAction
 *  java.util.HashMap
 *  java.util.List
 *  java.util.Locale
 *  java.util.Map
 *  java.util.regex.Matcher
 *  java.util.regex.Pattern
 */
package com.bytedance.sdk.component.utils;

import android.content.Context;
import android.text.TextUtils;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class n {
    private static volatile n c;
    private Map<String, String> a;
    private volatile boolean b = false;
    private Context d;

    private n(Context context) {
        if (context != null && this.d == null) {
            this.d = context.getApplicationContext();
            this.a();
        }
        this.d = context;
    }

    static /* synthetic */ Context a(n n2) {
        return n2.d;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    static n a(Context context) {
        if (c != null) return c;
        Class<n> class_ = n.class;
        synchronized (n.class) {
            if (c != null) return c;
            c = new n(context);
            // ** MonitorExit[var2_1] (shouldn't be in output)
            return c;
        }
    }

    /*
     * Exception decompiling
     */
    public static String a(Context var0, String var1) {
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
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void a() {
        if (this.d == null) {
            return;
        }
        if (this.b) {
            return;
        }
        n n2 = this;
        synchronized (n2) {
            if (!this.b) {
                List list = (List)AccessController.doPrivileged((PrivilegedAction)new PrivilegedAction<List<String>>(){

                    /*
                     * Exception decompiling
                     */
                    public List<String> a() {
                        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
                        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl40.3 : FAKE_TRY : trying to set 0 previously set to 1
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

                    public /* synthetic */ Object run() {
                        return this.a();
                    }
                });
                this.a = new HashMap(list.size());
                String string = "";
                for (String string2 : list) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(string);
                    stringBuilder.append(string2);
                    String string3 = stringBuilder.toString();
                    if (string3.endsWith("\\")) {
                        string = string3.substring(0, string3.length() - 1);
                        continue;
                    }
                    this.f(string3);
                    string = "";
                }
                if (!string.isEmpty()) {
                    this.f(string);
                }
                this.b = true;
            }
            return;
        }
    }

    private void a(String string, String string2) {
        if (!(string == null || string.isEmpty() || string2 == null || string2.isEmpty() || this.a.containsKey((Object)string))) {
            this.a.put((Object)string, (Object)string2);
        }
    }

    private static boolean a(char c2) {
        return c2 > ' ' && c2 < '' && "()<>@,;:/[]?=\\\"".indexOf((int)c2) < 0;
    }

    private static String b(String string) {
        int n2 = string.indexOf(47);
        int n3 = string.indexOf(59);
        if (n2 < 0) {
            return null;
        }
        String string2 = string.substring(0, n2).trim().toLowerCase(Locale.ENGLISH);
        if (!n.c(string2)) {
            return null;
        }
        int n4 = n2 + 1;
        String string3 = n3 < 0 ? string.substring(n4) : string.substring(n4, n3);
        String string4 = string3.trim().toLowerCase(Locale.ENGLISH);
        if (!n.c(string4)) {
            return null;
        }
        StringBuilder stringBuilder = new StringBuilder(1 + (string2.length() + string4.length()));
        stringBuilder.append(string2);
        stringBuilder.append('/');
        stringBuilder.append(string4);
        return stringBuilder.toString();
    }

    private static boolean c(String string) {
        int n2 = string.length();
        if (n2 == 0) {
            return false;
        }
        for (int i2 = 0; i2 < n2; ++i2) {
            if (n.a(string.charAt(i2))) continue;
            return false;
        }
        return true;
    }

    private String d(String string) {
        String string2 = n.e(string);
        if (string2.isEmpty()) {
            return null;
        }
        this.a();
        Map<String, String> map = this.a;
        if (map != null) {
            String string3;
            if (map.isEmpty()) {
                return null;
            }
            do {
                if ((string3 = (String)this.a.get((Object)string2)) != null) continue;
                string2 = n.e(string2);
            } while (string3 == null && !string2.isEmpty());
            return string3;
        }
        return null;
    }

    private static String e(String string) {
        int n2;
        if (string != null && !string.isEmpty() && (n2 = string.indexOf(46)) >= 0 && n2 < -1 + string.length()) {
            return string.substring(n2 + 1);
        }
        return "";
    }

    private void f(String string) {
        block5 : {
            String string2;
            int n2;
            block6 : {
                Matcher matcher;
                String string3 = string.trim();
                if (string3.isEmpty()) break block5;
                int n3 = 0;
                if (string3.charAt(0) == '#') {
                    return;
                }
                string2 = string3.replaceAll("\\s*#.*", "");
                int n4 = string2.indexOf(61);
                n2 = 1;
                if (n4 <= 0) break block6;
                Matcher matcher2 = Pattern.compile((String)"\\btype=(\"\\p{Graph}+?/\\p{Graph}+?\"|\\p{Graph}+/\\p{Graph}+\\b)").matcher((CharSequence)string2);
                if (!matcher2.find()) break block5;
                String string4 = matcher2.group().substring(5);
                if (string4.charAt(0) == '\"') {
                    string4 = string4.substring(n2, string4.length() - n2);
                }
                if (!(matcher = Pattern.compile((String)"\\bexts=(\"[\\p{Graph}|\\p{Blank}]+?\"|\\p{Graph}+\\b)").matcher((CharSequence)string2)).find()) break block5;
                String string5 = matcher.group().substring(5);
                if (string5.charAt(0) == '\"') {
                    string5 = string5.substring(n2, string5.length() - n2);
                }
                String[] arrstring = string5.split("[\\p{Blank}|\\p{Punct}]+");
                int n5 = arrstring.length;
                while (n3 < n5) {
                    this.a(arrstring[n3], string4);
                    ++n3;
                }
                break block5;
            }
            String[] arrstring = string2.split("\\s+");
            while (n2 < arrstring.length) {
                int n6 = n2 + 1;
                this.a(arrstring[n2], arrstring[0]);
                n2 = n6;
            }
        }
    }

    public final String a(String string) {
        if (TextUtils.isEmpty((CharSequence)string)) {
            return null;
        }
        String string2 = this.d(string);
        if (TextUtils.isEmpty((CharSequence)string2)) {
            return null;
        }
        return n.b(string2);
    }

}

