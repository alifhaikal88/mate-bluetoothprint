/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  com.apm.insight.e
 *  com.apm.insight.i
 *  com.apm.insight.k.h
 *  com.apm.insight.k.j
 *  com.apm.insight.k.l
 *  com.apm.insight.l.k
 *  com.apm.insight.l.q
 *  java.io.ByteArrayOutputStream
 *  java.io.Closeable
 *  java.io.File
 *  java.io.IOException
 *  java.io.InputStream
 *  java.io.OutputStream
 *  java.io.UnsupportedEncodingException
 *  java.lang.CharSequence
 *  java.lang.Enum
 *  java.lang.IllegalArgumentException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.net.URL
 *  java.net.URLEncoder
 *  java.util.List
 *  java.util.Map
 *  java.util.zip.Deflater
 *  java.util.zip.GZIPOutputStream
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.apm.insight.k;

import android.text.TextUtils;
import com.apm.insight.Npth;
import com.apm.insight.i;
import com.apm.insight.k.h;
import com.apm.insight.k.j;
import com.apm.insight.k.l;
import com.apm.insight.l.k;
import com.apm.insight.l.q;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.net.URL;
import java.net.URLEncoder;
import java.util.List;
import java.util.Map;
import java.util.zip.Deflater;
import java.util.zip.GZIPOutputStream;
import org.json.JSONException;
import org.json.JSONObject;

public class e {
    public static boolean a;
    private static h b;

    public static l a(long l2, String string, byte[] arrby, a a2, String string2, boolean bl) {
        byte[] arrby2;
        String string3;
        block11 : {
            block12 : {
                byte[] arrby3;
                block14 : {
                    String string4;
                    StringBuilder stringBuilder;
                    block15 : {
                        block13 : {
                            String string5;
                            if (Npth.isStopUpload()) {
                                return new l(201);
                            }
                            if (string == null) {
                                return new l(201);
                            }
                            if (arrby == null) {
                                arrby = new byte[]{};
                            }
                            int n2 = arrby.length;
                            if (a.b == a2 && n2 > 128) {
                                arrby = e.b(arrby);
                                string5 = "gzip";
                            } else {
                                a a3 = a.c;
                                string5 = null;
                                if (a3 == a2) {
                                    string5 = null;
                                    if (n2 > 128) {
                                        arrby = e.a(arrby);
                                        string5 = "deflate";
                                    }
                                }
                            }
                            string3 = string5;
                            arrby2 = arrby;
                            if (arrby2 == null) {
                                return new l(202);
                            }
                            if (!bl) break block11;
                            arrby3 = i.i().getEncryptImpl().a(arrby2);
                            if (arrby3 == null) break block12;
                            if (!TextUtils.isEmpty((CharSequence)new URL(string).getQuery())) break block13;
                            string4 = "?";
                            if (string.endsWith(string4)) break block14;
                            stringBuilder = new StringBuilder();
                            break block15;
                        }
                        string4 = "&";
                        if (string.endsWith(string4)) break block14;
                        stringBuilder = new StringBuilder();
                    }
                    stringBuilder.append(string);
                    stringBuilder.append(string4);
                    string = stringBuilder.toString();
                }
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(string);
                stringBuilder.append("tt_data=a");
                string = stringBuilder.toString();
                string2 = "application/octet-stream;tt-data=a";
                arrby2 = arrby3;
            }
            return e.a(string, arrby2, string2, string3, "POST", true, true);
        }
        return e.a(string, arrby2, string2, string3, "POST", true, false);
    }

    public static l a(String string, String string2) {
        return e.a(string, string2, e.b());
    }

    public static l a(String string, String string2, boolean bl) {
        try {
            if (!TextUtils.isEmpty((CharSequence)string2) && !TextUtils.isEmpty((CharSequence)string)) {
                return e.a(0x200000L, string, string2.getBytes(), a.b, "application/json; charset=utf-8", bl);
            }
            l l2 = new l(201);
            return l2;
        }
        catch (Throwable throwable) {
            q.b((Throwable)throwable);
            return new l(207, throwable);
        }
    }

    public static /* varargs */ l a(String string, String string2, File ... arrfile) {
        return e.b(string, string2, arrfile);
    }

    private static l a(String string, byte[] arrby, String string2, String string3, String string4, boolean bl, boolean bl2) {
        return e.b(string, arrby, string2, string3, string4, bl, bl2);
    }

    /*
     * Exception decompiling
     */
    private static String a(String var0, Map var1) {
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

    public static void a(h h2) {
        b = h2;
    }

    public static boolean a() {
        return true;
    }

    /*
     * Exception decompiling
     */
    public static boolean a(String var0, String var1, String var2, String var3, List<String> var4) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl81.1 : ICONST_0 : trying to set 1 previously set to 0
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

    private static byte[] a(InputStream inputStream) {
        int n2;
        byte[] arrby;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] arrby2 = new byte[8192];
        while (-1 != (n2 = inputStream.read(arrby2))) {
            byteArrayOutputStream.write(arrby2, 0, n2);
        }
        inputStream.close();
        try {
            arrby = byteArrayOutputStream.toByteArray();
        }
        catch (Throwable throwable) {
            k.a((Closeable)byteArrayOutputStream);
            throw throwable;
        }
        k.a((Closeable)byteArrayOutputStream);
        return arrby;
    }

    public static byte[] a(String string, Map<String, String> map, byte[] arrby) {
        try {
            byte[] arrby2 = e.a(0x200000L, e.a(string, map), arrby, a.b, "application/json; charset=utf-8", false).b();
            return arrby2;
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
            return null;
        }
    }

    private static byte[] a(byte[] arrby) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(8192);
        Deflater deflater = new Deflater();
        deflater.setInput(arrby);
        deflater.finish();
        byte[] arrby2 = new byte[8192];
        while (!deflater.finished()) {
            byteArrayOutputStream.write(arrby2, 0, deflater.deflate(arrby2));
        }
        deflater.end();
        return byteArrayOutputStream.toByteArray();
    }

    public static l b(String string, String string2) {
        return e.a(string, string2, e.a());
    }

    public static /* varargs */ l b(String string, String string2, File ... arrfile) {
        if (Npth.isStopUpload()) {
            return new l(201);
        }
        j j2 = new j(e.c(string, "have_dump=true&encrypt=true"), "UTF-8", true);
        j2.a("json", string2, true);
        j2.a("file", arrfile);
        String string3 = j2.a();
        try {
            l l2 = new l(0, new JSONObject(string3));
            return l2;
        }
        catch (JSONException jSONException) {
            try {
                l l3 = new l(0, (Throwable)jSONException);
                return l3;
            }
            catch (IOException iOException) {
                iOException.printStackTrace();
                return new l(207);
            }
        }
    }

    /*
     * Exception decompiling
     */
    private static l b(String var0, byte[] var1, String var2, String var3, String var4, boolean var5, boolean var6) {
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

    public static boolean b() {
        return true;
    }

    private static byte[] b(byte[] arrby) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(8192);
        GZIPOutputStream gZIPOutputStream = new GZIPOutputStream((OutputStream)byteArrayOutputStream);
        try {
            gZIPOutputStream.write(arrby);
        }
        catch (Throwable throwable) {
            try {
                q.b((Throwable)throwable);
                return null;
            }
            finally {
                gZIPOutputStream.close();
            }
        }
        gZIPOutputStream.close();
        return byteArrayOutputStream.toByteArray();
    }

    private static l c(byte[] arrby) {
        return new l(204, arrby);
    }

    public static String c() {
        return i.i().getJavaCrashUploadUrl();
    }

    private static String c(String string, String string2) {
        try {
            if (TextUtils.isEmpty((CharSequence)new URL(string).getQuery())) {
                if (!string.endsWith("?")) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(string);
                    stringBuilder.append("?");
                    string = stringBuilder.toString();
                }
            } else if (!string.endsWith("&")) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(string);
                stringBuilder.append("&");
                string = stringBuilder.toString();
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string);
            stringBuilder.append(string2);
            string = stringBuilder.toString();
        }
        catch (Throwable throwable) {}
        return string;
    }

    public static String d() {
        return i.i().getAlogUploadUrl();
    }

    private static String d(String string, String string2) {
        if (string2 == null) {
            string2 = "UTF-8";
        }
        try {
            String string3 = URLEncoder.encode((String)string, (String)string2);
            return string3;
        }
        catch (UnsupportedEncodingException unsupportedEncodingException) {
            throw new IllegalArgumentException((Throwable)unsupportedEncodingException);
        }
    }

    public static String e() {
        return i.i().getLaunchCrashUploadUrl();
    }

    public static String f() {
        return i.i().getExceptionUploadUrl();
    }

    public static String g() {
        return i.i().getNativeCrashUploadUrl();
    }

    public static final class a
    extends Enum<a> {
        public static final /* enum */ a a;
        public static final /* enum */ a b;
        public static final /* enum */ a c;
        private static final /* synthetic */ a[] e;
        final int d;

        static {
            a a2;
            a a3;
            a a4;
            a = a2 = new a(0);
            b = a3 = new a(1);
            c = a4 = new a(2);
            e = new a[]{a2, a3, a4};
        }

        private a(int n3) {
            this.d = n3;
        }

        public static a valueOf(String string) {
            return (a)Enum.valueOf(a.class, (String)string);
        }

        public static a[] values() {
            return (a[])e.clone();
        }
    }

    public static final class b
    extends Enum<b> {
        public static final /* enum */ b a;
        public static final /* enum */ b b;
        public static final /* enum */ b c;
        public static final /* enum */ b d;
        public static final /* enum */ b e;
        public static final /* enum */ b f;
        public static final /* enum */ b g;
        public static final /* enum */ b h;
        public static final /* enum */ b i;
        public static final /* enum */ b j;
        public static final /* enum */ b k;
        private static final /* synthetic */ b[] m;
        final int l;

        static {
            b b2;
            b b3;
            b b4;
            b b5;
            b b6;
            b b7;
            b b8;
            b b9;
            b b10;
            b b11;
            b b12;
            a = b5 = new b(0);
            b = b7 = new b(1);
            c = b3 = new b(2);
            d = b4 = new b(3);
            e = b8 = new b(4);
            f = b11 = new b(5);
            g = b2 = new b(6);
            h = b12 = new b(7);
            i = b10 = new b(8);
            j = b6 = new b(9);
            k = b9 = new b(10);
            m = new b[]{b5, b7, b3, b4, b8, b11, b2, b12, b10, b6, b9};
        }

        private b(int n3) {
            this.l = n3;
        }

        public static b valueOf(String string) {
            return (b)Enum.valueOf(b.class, (String)string);
        }

        public static b[] values() {
            return (b[])m.clone();
        }
    }

}

