/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.adcolony.sdk.a
 *  com.adcolony.sdk.c0
 *  com.adcolony.sdk.e0
 *  com.adcolony.sdk.e0$a
 *  com.adcolony.sdk.e1
 *  com.adcolony.sdk.f1
 *  com.adcolony.sdk.h
 *  com.adcolony.sdk.h0
 *  com.adcolony.sdk.j0
 *  com.adcolony.sdk.v0
 *  com.adcolony.sdk.w0
 *  com.safedk.android.internal.partials.AdColonyFilesBridge
 *  java.io.BufferedReader
 *  java.io.BufferedWriter
 *  java.io.File
 *  java.io.FileOutputStream
 *  java.io.IOException
 *  java.io.InputStream
 *  java.io.InputStreamReader
 *  java.io.OutputStream
 *  java.io.OutputStreamWriter
 *  java.io.Reader
 *  java.io.Writer
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.OutOfMemoryError
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.nio.charset.Charset
 *  java.util.LinkedList
 *  java.util.zip.GZIPInputStream
 */
package com.adcolony.sdk;

import com.adcolony.sdk.c0;
import com.adcolony.sdk.e0;
import com.adcolony.sdk.e1;
import com.adcolony.sdk.f1;
import com.adcolony.sdk.h0;
import com.adcolony.sdk.j0;
import com.adcolony.sdk.v0;
import com.adcolony.sdk.w0;
import com.safedk.android.internal.partials.AdColonyFilesBridge;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Reader;
import java.io.Writer;
import java.nio.charset.Charset;
import java.util.LinkedList;
import java.util.zip.GZIPInputStream;

class w {
    private LinkedList<Runnable> a = new LinkedList();
    private boolean b;

    w() {
    }

    private void a() {
        this.b = false;
        if (!this.a.isEmpty()) {
            this.b = true;
            ((Runnable)this.a.removeLast()).run();
        }
    }

    private void a(Runnable runnable) {
        if (this.a.isEmpty() && !this.b) {
            this.b = true;
            runnable.run();
            return;
        }
        this.a.push((Object)runnable);
    }

    private boolean a(h0 h02) {
        f1 f12;
        block3 : {
            String string = c0.h((f1)h02.a(), (String)"filepath");
            com.adcolony.sdk.a.b().z().h();
            f12 = c0.b();
            try {
                if (!new File(string).mkdir()) break block3;
                c0.b((f1)f12, (String)"success", (boolean)true);
                h02.a(f12).c();
                return true;
            }
            catch (Exception exception) {
                c0.b((f1)f12, (String)"success", (boolean)false);
                h02.a(f12).c();
                return false;
            }
        }
        c0.b((f1)f12, (String)"success", (boolean)false);
        return false;
    }

    private boolean a(h0 h02, File file) {
        com.adcolony.sdk.a.b().z().h();
        f1 f12 = c0.b();
        if (this.a(file)) {
            c0.b((f1)f12, (String)"success", (boolean)true);
            h02.a(f12).c();
            return true;
        }
        c0.b((f1)f12, (String)"success", (boolean)false);
        h02.a(f12).c();
        return false;
    }

    private boolean a(String string) {
        return new File(string).exists();
    }

    private boolean b(h0 h02) {
        String string = c0.h((f1)h02.a(), (String)"filepath");
        com.adcolony.sdk.a.b().z().h();
        f1 f12 = c0.b();
        try {
            boolean bl = this.a(string);
            c0.b((f1)f12, (String)"result", (boolean)bl);
            c0.b((f1)f12, (String)"success", (boolean)true);
            h02.a(f12).c();
            return bl;
        }
        catch (Exception exception) {
            c0.b((f1)f12, (String)"result", (boolean)false);
            c0.b((f1)f12, (String)"success", (boolean)false);
            h02.a(f12).c();
            exception.printStackTrace();
            return false;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean c(h0 h02) {
        f1 f12 = h02.a();
        String string = c0.h((f1)f12, (String)"filepath");
        com.adcolony.sdk.a.b().z().h();
        f1 f13 = c0.b();
        try {
            int n = c0.d((f1)f12, (String)"offset");
            int n2 = c0.d((f1)f12, (String)"size");
            boolean bl = c0.b((f1)f12, (String)"gunzip");
            String string2 = c0.h((f1)f12, (String)"output_filepath");
            w0 w02 = new w0((InputStream)AdColonyFilesBridge.fileInputStreamCtor((String)string), n, n2);
            if (bl) {
                w02 = new GZIPInputStream((InputStream)w02, 1024);
            }
            if (string2.equals((Object)"")) {
                int n3;
                StringBuilder stringBuilder = new StringBuilder(w02.available());
                byte[] arrby = new byte[1024];
                while ((n3 = w02.read(arrby, 0, 1024)) >= 0) {
                    stringBuilder.append(new String(arrby, 0, n3, "ISO-8859-1"));
                }
                c0.b((f1)f13, (String)"size", (int)stringBuilder.length());
                c0.a((f1)f13, (String)"data", (String)stringBuilder.toString());
            } else {
                int n4;
                FileOutputStream fileOutputStream = AdColonyFilesBridge.fileOutputStreamCtor((String)string2);
                byte[] arrby = new byte[1024];
                int n5 = 0;
                while ((n4 = w02.read(arrby, 0, 1024)) >= 0) {
                    fileOutputStream.write(arrby, 0, n4);
                    n5 += n4;
                }
                fileOutputStream.close();
                c0.b((f1)f13, (String)"size", (int)n5);
            }
            w02.close();
            c0.b((f1)f13, (String)"success", (boolean)true);
            h02.a(f13).c();
            return true;
        }
        catch (OutOfMemoryError outOfMemoryError) {
            new e0.a().a("Out of memory error - disabling AdColony.").a(e0.h);
            com.adcolony.sdk.a.b().b(true);
            c0.b((f1)f13, (String)"success", (boolean)false);
            h02.a(f13).c();
            return false;
        }
        catch (IOException iOException) {
            c0.b((f1)f13, (String)"success", (boolean)false);
            h02.a(f13).c();
            return false;
        }
    }

    private boolean d(h0 h02) {
        String string = c0.h((f1)h02.a(), (String)"filepath");
        com.adcolony.sdk.a.b().z().h();
        f1 f12 = c0.b();
        String[] arrstring = new File(string).list();
        if (arrstring != null) {
            e1 e12 = c0.a();
            for (String string2 : arrstring) {
                f1 f13 = c0.b();
                c0.a((f1)f13, (String)"filename", (String)string2);
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(string);
                stringBuilder.append(string2);
                if (new File(stringBuilder.toString()).isDirectory()) {
                    c0.b((f1)f13, (String)"is_folder", (boolean)true);
                } else {
                    c0.b((f1)f13, (String)"is_folder", (boolean)false);
                }
                c0.a((e1)e12, (f1)f13);
            }
            c0.b((f1)f12, (String)"success", (boolean)true);
            c0.a((f1)f12, (String)"entries", (e1)e12);
            h02.a(f12).c();
            return true;
        }
        c0.b((f1)f12, (String)"success", (boolean)false);
        h02.a(f12).c();
        return false;
    }

    private String e(h0 h02) {
        f1 f12 = h02.a();
        String string = c0.h((f1)f12, (String)"filepath");
        String string2 = c0.h((f1)f12, (String)"encoding");
        boolean bl = string2 != null && string2.equals((Object)"utf8");
        com.adcolony.sdk.a.b().z().h();
        f1 f13 = c0.b();
        try {
            StringBuilder stringBuilder = this.a(string, bl);
            c0.b((f1)f13, (String)"success", (boolean)true);
            c0.a((f1)f13, (String)"data", (String)stringBuilder.toString());
            h02.a(f13).c();
            String string3 = stringBuilder.toString();
            return string3;
        }
        catch (IOException iOException) {
            c0.b((f1)f13, (String)"success", (boolean)false);
            h02.a(f13).c();
            return "";
        }
    }

    private boolean f(h0 h02) {
        f1 f12;
        block3 : {
            f1 f13 = h02.a();
            String string = c0.h((f1)f13, (String)"filepath");
            String string2 = c0.h((f1)f13, (String)"new_filepath");
            com.adcolony.sdk.a.b().z().h();
            f12 = c0.b();
            try {
                if (!new File(string).renameTo(new File(string2))) break block3;
                c0.b((f1)f12, (String)"success", (boolean)true);
                h02.a(f12).c();
                return true;
            }
            catch (Exception exception) {
                c0.b((f1)f12, (String)"success", (boolean)false);
                h02.a(f12).c();
                return false;
            }
        }
        c0.b((f1)f12, (String)"success", (boolean)false);
        h02.a(f12).c();
        return false;
    }

    private boolean g(h0 h02) {
        f1 f12 = h02.a();
        String string = c0.h((f1)f12, (String)"filepath");
        String string2 = c0.h((f1)f12, (String)"data");
        boolean bl = c0.h((f1)f12, (String)"encoding").equals((Object)"utf8");
        com.adcolony.sdk.a.b().z().h();
        f1 f13 = c0.b();
        try {
            this.a(string, string2, bl);
            c0.b((f1)f13, (String)"success", (boolean)true);
            h02.a(f13).c();
            return true;
        }
        catch (IOException iOException) {
            c0.b((f1)f13, (String)"success", (boolean)false);
            h02.a(f13).c();
            return false;
        }
    }

    /*
     * Exception decompiling
     */
    private boolean h(h0 var1) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl234 : NEW : trying to set 0 previously set to 1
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

    StringBuilder a(String string, boolean bl) throws IOException {
        String string2;
        File file = new File(string);
        StringBuilder stringBuilder = new StringBuilder((int)file.length());
        BufferedReader bufferedReader = bl ? new BufferedReader((Reader)new InputStreamReader((InputStream)AdColonyFilesBridge.fileInputStreamCtor((String)file.getAbsolutePath()), com.adcolony.sdk.h.a)) : new BufferedReader((Reader)new InputStreamReader((InputStream)AdColonyFilesBridge.fileInputStreamCtor((String)file.getAbsolutePath())));
        while ((string2 = bufferedReader.readLine()) != null) {
            stringBuilder.append(string2);
            stringBuilder.append("\n");
        }
        bufferedReader.close();
        return stringBuilder;
    }

    void a(String string, String string2, boolean bl) throws IOException {
        BufferedWriter bufferedWriter = bl ? new BufferedWriter((Writer)new OutputStreamWriter((OutputStream)AdColonyFilesBridge.fileOutputStreamCtor((String)string), com.adcolony.sdk.h.a)) : new BufferedWriter((Writer)new OutputStreamWriter((OutputStream)AdColonyFilesBridge.fileOutputStreamCtor((String)string)));
        bufferedWriter.write(string2);
        bufferedWriter.flush();
        bufferedWriter.close();
    }

    boolean a(File file) {
        block6 : {
            try {
                if (file.isDirectory()) {
                    if (file.list().length == 0) {
                        return file.delete();
                    }
                    String[] arrstring = file.list();
                    if (arrstring.length > 0) {
                        return this.a(new File(file, arrstring[0]));
                    }
                    if (file.list().length == 0) {
                        return file.delete();
                    }
                    break block6;
                }
                boolean bl = file.delete();
                return bl;
            }
            catch (Exception exception) {
                return false;
            }
        }
        return false;
    }

    void b() {
        com.adcolony.sdk.a.a((String)"FileSystem.save", (j0)new j0(){

            public void a(final h0 h02) {
                w.this.a(new Runnable(){

                    public void run() {
                        w.this.g(h02);
                        w.this.a();
                    }
                });
            }

        });
        com.adcolony.sdk.a.a((String)"FileSystem.delete", (j0)new j0(){

            public void a(final h0 h02) {
                w.this.a(new Runnable(){

                    public void run() {
                        File file = new File(c0.h((f1)h02.a(), (String)"filepath"));
                        w.this.a(h02, file);
                        w.this.a();
                    }
                });
            }

        });
        com.adcolony.sdk.a.a((String)"FileSystem.listing", (j0)new j0(){

            public void a(final h0 h02) {
                w.this.a(new Runnable(){

                    public void run() {
                        w.this.d(h02);
                        w.this.a();
                    }
                });
            }

        });
        com.adcolony.sdk.a.a((String)"FileSystem.load", (j0)new j0(){

            public void a(final h0 h02) {
                w.this.a(new Runnable(){

                    public void run() {
                        w.this.e(h02);
                        w.this.a();
                    }
                });
            }

        });
        com.adcolony.sdk.a.a((String)"FileSystem.rename", (j0)new j0(){

            public void a(final h0 h02) {
                w.this.a(new Runnable(){

                    public void run() {
                        w.this.f(h02);
                        w.this.a();
                    }
                });
            }

        });
        com.adcolony.sdk.a.a((String)"FileSystem.exists", (j0)new j0(){

            public void a(final h0 h02) {
                w.this.a(new Runnable(){

                    public void run() {
                        w.this.b(h02);
                        w.this.a();
                    }
                });
            }

        });
        com.adcolony.sdk.a.a((String)"FileSystem.extract", (j0)new j0(){

            public void a(final h0 h02) {
                w.this.a(new Runnable(){

                    public void run() {
                        w.this.c(h02);
                        w.this.a();
                    }
                });
            }

        });
        com.adcolony.sdk.a.a((String)"FileSystem.unpack_bundle", (j0)new j0(){

            public void a(final h0 h02) {
                w.this.a(new Runnable(){

                    public void run() {
                        w.this.h(h02);
                        w.this.a();
                    }
                });
            }

        });
        com.adcolony.sdk.a.a((String)"FileSystem.create_directory", (j0)new j0(){

            public void a(final h0 h02) {
                w.this.a(new Runnable(){

                    public void run() {
                        w.this.a(h02);
                        w.this.a();
                    }
                });
            }

        });
    }

}

