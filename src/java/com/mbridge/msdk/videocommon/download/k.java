/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.net.Uri
 *  android.text.TextUtils
 *  com.mbridge.msdk.foundation.same.b.e
 *  java.io.File
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.List
 */
package com.mbridge.msdk.videocommon.download;

import android.net.Uri;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.same.b.c;
import com.mbridge.msdk.foundation.same.b.e;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.foundation.tools.al;
import com.mbridge.msdk.foundation.tools.x;
import com.mbridge.msdk.foundation.tools.y;
import java.io.File;
import java.util.List;

public final class k {
    private static String a = "ResourceManager";
    private String b = e.b((c)c.e);

    private k() {
    }

    public static k a() {
        return a.a;
    }

    private String a(String string2, String string3, File file) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.b);
        stringBuilder.append("/");
        stringBuilder.append(SameMD5.getMD5(al.a(string2)));
        String string4 = y.a(string3, stringBuilder.toString());
        if (TextUtils.isEmpty((CharSequence)string4)) {
            string4 = y.b(file);
        }
        return string4;
    }

    /*
     * Exception decompiling
     */
    public final String a(String var1) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl119 : FAKE_TRY : trying to set 1 previously set to 0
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

    public final String a(String string2, byte[] arrby) {
        k k2 = this;
        synchronized (k2) {
            String string3;
            block15 : {
                String string4;
                block14 : {
                    string4 = "unknow exception ";
                    if (arrby != null) {
                        try {
                            if (arrby.length <= 0) break block14;
                            StringBuilder stringBuilder = new StringBuilder();
                            stringBuilder.append(this.b);
                            stringBuilder.append("/");
                            stringBuilder.append(SameMD5.getMD5(al.a(string2)));
                            stringBuilder.append(".zip");
                            String string5 = stringBuilder.toString();
                            File file = new File(string5);
                            if (y.a(arrby, file)) {
                                Uri uri = Uri.parse((String)string2);
                                List list = uri.getQueryParameters("nc");
                                if (list != null && list.size() != 0) {
                                    string4 = this.a(string2, string5, file);
                                } else {
                                    String string6;
                                    List list2 = uri.getQueryParameters("md5filename");
                                    if (list2 != null && list2.size() > 0 && !TextUtils.isEmpty((CharSequence)(string6 = (String)list2.get(0))) && string6.equals((Object)x.a(file))) {
                                        string4 = this.a(string2, string5, file);
                                    }
                                }
                            }
                            if (TextUtils.isEmpty((CharSequence)string4)) break block14;
                            y.b(file);
                        }
                        catch (Exception exception) {
                            if (MBridgeConstans.DEBUG) {
                                exception.printStackTrace();
                            }
                            string3 = exception.getMessage();
                            break block15;
                        }
                    }
                }
                string3 = string4;
            }
            return string3;
            finally {
            }
        }
    }

    private static final class a {
        public static k a = new k();
    }

}

