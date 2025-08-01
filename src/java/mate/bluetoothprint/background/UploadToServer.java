/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.util.Log
 *  java.io.DataOutputStream
 *  java.io.FileInputStream
 *  java.io.IOException
 *  java.io.InputStream
 *  java.io.OutputStream
 *  java.io.OutputStreamWriter
 *  java.io.PrintWriter
 *  java.io.Writer
 *  java.lang.CharSequence
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuffer
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.net.HttpURLConnection
 *  java.net.MalformedURLException
 *  java.net.URL
 *  java.net.URLConnection
 */
package mate.bluetoothprint.background;

import android.util.Log;
import java.io.DataOutputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.Writer;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;

public class UploadToServer
implements Runnable {
    String LINE_FEED;
    URL connectURL;
    FileInputStream fileInputStream;
    String fileName;
    String response;
    PrintWriter writer;

    /*
     * Exception decompiling
     */
    public UploadToServer(String var1, String var2) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl23 : ALOAD_0 : trying to set 1 previously set to 0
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

    public void addFormField(String string2, String string3) {
        PrintWriter printWriter = this.writer;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("--");
        stringBuilder.append("*****");
        printWriter.append((CharSequence)stringBuilder.toString()).append((CharSequence)this.LINE_FEED);
        PrintWriter printWriter2 = this.writer;
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("Content-Disposition: form-data; name=\"");
        stringBuilder2.append(string2);
        stringBuilder2.append("\"");
        printWriter2.append((CharSequence)stringBuilder2.toString()).append((CharSequence)this.LINE_FEED);
        this.writer.append((CharSequence)"Content-Type: text/plain; charset=UTF-8").append((CharSequence)this.LINE_FEED);
        this.writer.append((CharSequence)this.LINE_FEED);
        this.writer.append((CharSequence)string3).append((CharSequence)this.LINE_FEED);
        this.writer.flush();
    }

    public String doStart(FileInputStream fileInputStream) {
        this.fileInputStream = fileInputStream;
        this.thirdTry();
        return this.response;
    }

    public void run() {
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    void thirdTry() {
        try {
            Log.e((String)"3rd", (String)"Starting to bad things");
            HttpURLConnection httpURLConnection = (HttpURLConnection)this.connectURL.openConnection();
            httpURLConnection.setDoInput(true);
            httpURLConnection.setDoOutput(true);
            httpURLConnection.setUseCaches(false);
            httpURLConnection.setRequestMethod("POST");
            httpURLConnection.setRequestProperty("Connection", "Keep-Alive");
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("multipart/form-data;boundary=");
            stringBuilder.append("*****");
            httpURLConnection.setRequestProperty("Content-Type", stringBuilder.toString());
            OutputStream outputStream = httpURLConnection.getOutputStream();
            this.writer = new PrintWriter((Writer)new OutputStreamWriter(outputStream, "UTF-8"), true);
            this.addFormField("user", "Test123dsd");
            DataOutputStream dataOutputStream = new DataOutputStream(outputStream);
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("--");
            stringBuilder2.append("*****");
            stringBuilder2.append("\r\n");
            dataOutputStream.writeBytes(stringBuilder2.toString());
            StringBuilder stringBuilder3 = new StringBuilder();
            stringBuilder3.append("Content-Disposition: form-data; uid=\"2718\";name=\"uploadedfile\";filename=\"sample.db\"");
            stringBuilder3.append("\r\n");
            dataOutputStream.writeBytes(stringBuilder3.toString());
            dataOutputStream.writeBytes("\r\n");
            Log.e((String)"3rd", (String)"Headers are written");
            int n = Math.min((int)this.fileInputStream.available(), (int)1024);
            byte[] arrby = new byte[n];
            int n2 = this.fileInputStream.read(arrby, 0, n);
            while (n2 > 0) {
                dataOutputStream.write(arrby, 0, n);
                n = Math.min((int)this.fileInputStream.available(), (int)1024);
                n2 = this.fileInputStream.read(arrby, 0, n);
            }
            dataOutputStream.writeBytes("\r\n");
            StringBuilder stringBuilder4 = new StringBuilder();
            stringBuilder4.append("--");
            stringBuilder4.append("*****");
            stringBuilder4.append("--");
            stringBuilder4.append("\r\n");
            dataOutputStream.writeBytes(stringBuilder4.toString());
            Log.e((String)"3rd", (String)"File is written");
            this.fileInputStream.close();
            dataOutputStream.flush();
            InputStream inputStream = httpURLConnection.getInputStream();
            StringBuffer stringBuffer = new StringBuffer();
            do {
                int n3;
                if ((n3 = inputStream.read()) == -1) {
                    this.response = stringBuffer.toString();
                    dataOutputStream.close();
                    return;
                }
                stringBuffer.append((char)n3);
            } while (true);
        }
        catch (IOException iOException) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("error: ");
            stringBuilder.append(iOException.getMessage());
            Log.e((String)"3rd", (String)stringBuilder.toString(), (Throwable)iOException);
            return;
        }
        catch (MalformedURLException malformedURLException) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("error: ");
            stringBuilder.append(malformedURLException.getMessage());
            Log.e((String)"3rd", (String)stringBuilder.toString(), (Throwable)malformedURLException);
            return;
        }
    }
}

