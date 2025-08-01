/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.apm.insight.l.i
 *  java.io.BufferedReader
 *  java.io.File
 *  java.io.FileInputStream
 *  java.io.IOException
 *  java.io.InputStream
 *  java.io.InputStreamReader
 *  java.io.OutputStream
 *  java.io.Reader
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.net.HttpURLConnection
 *  java.net.URL
 *  java.net.URLConnection
 *  java.util.ArrayList
 *  java.util.Iterator
 *  java.util.Map
 *  java.util.Map$Entry
 *  java.util.Set
 */
package com.apm.insight.k;

import com.apm.insight.k.f;
import com.apm.insight.k.m;
import com.apm.insight.l.i;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.Reader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

public class j {
    private final String a;
    private HttpURLConnection b;
    private String c;
    private boolean d;
    private f e;
    private m f;

    public j(String string, String string2, boolean bl) {
        HttpURLConnection httpURLConnection;
        String string3;
        this.c = string2;
        this.d = bl;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("AAA");
        stringBuilder.append(System.currentTimeMillis());
        stringBuilder.append("AAA");
        this.a = string3 = stringBuilder.toString();
        this.b = httpURLConnection = (HttpURLConnection)new URL(string).openConnection();
        httpURLConnection.setUseCaches(false);
        this.b.setDoOutput(true);
        this.b.setDoInput(true);
        this.b.setRequestMethod("POST");
        HttpURLConnection httpURLConnection2 = this.b;
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("multipart/form-data; boundary=");
        stringBuilder2.append(string3);
        httpURLConnection2.setRequestProperty("Content-Type", stringBuilder2.toString());
        if (bl) {
            this.b.setRequestProperty("Content-Encoding", "gzip");
            this.f = new m(this.b.getOutputStream());
            return;
        }
        this.e = new f(this.b.getOutputStream());
    }

    public String a() {
        IOException iOException;
        ArrayList arrayList = new ArrayList();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("\r\n--");
        stringBuilder.append(this.a);
        stringBuilder.append("--");
        stringBuilder.append("\r\n");
        byte[] arrby = stringBuilder.toString().getBytes();
        if (this.d) {
            this.f.write(arrby);
            this.f.b();
            this.f.a();
        } else {
            this.e.write(arrby);
            this.e.flush();
            this.e.a();
        }
        int n2 = this.b.getResponseCode();
        if (n2 == 200) {
            String string;
            BufferedReader bufferedReader = new BufferedReader((Reader)new InputStreamReader(this.b.getInputStream()));
            while ((string = bufferedReader.readLine()) != null) {
                arrayList.add((Object)string);
            }
            bufferedReader.close();
            this.b.disconnect();
            StringBuilder stringBuilder2 = new StringBuilder();
            Iterator iterator = arrayList.iterator();
            while (iterator.hasNext()) {
                stringBuilder2.append((String)iterator.next());
            }
            return stringBuilder2.toString();
        }
        StringBuilder stringBuilder3 = new StringBuilder();
        stringBuilder3.append("Server returned non-OK status: ");
        stringBuilder3.append(n2);
        iOException = new IOException(stringBuilder3.toString());
        throw iOException;
    }

    public void a(String string, File file, Map<String, String> map) {
        int n2;
        String string2 = file.getName();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("--");
        stringBuilder.append(this.a);
        stringBuilder.append("\r\n");
        stringBuilder.append("Content-Disposition: form-data; name=\"");
        stringBuilder.append(string);
        stringBuilder.append("\"; filename=\"");
        stringBuilder.append(string2);
        stringBuilder.append("\"");
        for (Map.Entry entry : map.entrySet()) {
            stringBuilder.append("; ");
            stringBuilder.append((String)entry.getKey());
            stringBuilder.append("=\"");
            stringBuilder.append((String)entry.getValue());
            stringBuilder.append("\"");
        }
        stringBuilder.append("\r\n");
        stringBuilder.append("Content-Transfer-Encoding: binary");
        stringBuilder.append("\r\n");
        stringBuilder.append("\r\n");
        if (this.d) {
            this.f.write(stringBuilder.toString().getBytes());
        } else {
            this.e.write(stringBuilder.toString().getBytes());
        }
        FileInputStream fileInputStream = new FileInputStream(file);
        byte[] arrby = new byte[8192];
        while ((n2 = fileInputStream.read(arrby)) != -1) {
            if (this.d) {
                this.f.write(arrby, 0, n2);
                continue;
            }
            this.e.write(arrby, 0, n2);
        }
        fileInputStream.close();
        if (this.d) {
            this.f.write("\r\n".getBytes());
            return;
        }
        this.e.write("\r\n".getBytes());
        this.e.flush();
    }

    public void a(String string, String string2) {
        this.a(string, string2, false);
    }

    /*
     * Exception decompiling
     */
    public void a(String var1, String var2, boolean var3) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl68.1 : ALOAD_2 : trying to set 1 previously set to 0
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

    public /* varargs */ void a(String string, File ... arrfile) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("--");
        stringBuilder.append(this.a);
        stringBuilder.append("\r\n");
        stringBuilder.append("Content-Disposition: form-data; name=\"");
        stringBuilder.append(string);
        stringBuilder.append("\"; filename=\"");
        stringBuilder.append(string);
        stringBuilder.append("\"");
        stringBuilder.append("\r\n");
        stringBuilder.append("Content-Transfer-Encoding: binary");
        stringBuilder.append("\r\n");
        stringBuilder.append("\r\n");
        if (this.d) {
            this.f.write(stringBuilder.toString().getBytes());
        } else {
            this.e.write(stringBuilder.toString().getBytes());
        }
        Object object = this.d ? this.f : this.e;
        i.a((OutputStream)object, (File[])arrfile);
        if (this.d) {
            this.f.write("\r\n".getBytes());
            return;
        }
        this.e.write("\r\n".getBytes());
        this.e.flush();
    }
}

