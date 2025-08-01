/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.splunk.mint.network.Counter
 *  java.io.IOException
 *  java.io.InputStream
 *  java.lang.Byte
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuffer
 *  java.lang.StringBuilder
 *  java.util.ArrayList
 *  java.util.HashMap
 *  java.util.List
 */
package com.splunk.mint.network.io;

import com.splunk.mint.network.Counter;
import com.splunk.mint.network.Metric;
import com.splunk.mint.network.MonitorRegistry;
import com.splunk.mint.network.NetLogManager;
import com.splunk.mint.network.socket.MonitoringSocketImpl;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class InputStreamMonitorKitKat
extends InputStream {
    private static final String IN_POSTFIX = "-bytes-in";
    private static final int MAX_POSSIBLE_HEADER_LENGTH = 50;
    private StringBuffer body;
    private List<Byte> chars;
    boolean contentLengthFound = false;
    private final Counter counter;
    public String exception = null;
    private boolean finishedReadingHeaders = false;
    HashMap<String, List<String>> headers = new HashMap(2);
    MonitoringSocketImpl monSocIm;
    private final InputStream original;
    boolean statusCodeFound = false;

    public InputStreamMonitorKitKat(String string2, MonitorRegistry monitorRegistry, InputStream inputStream, MonitoringSocketImpl monitoringSocketImpl) {
        this.original = inputStream;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(IN_POSTFIX);
        this.counter = new Counter(stringBuilder.toString());
        this.chars = new ArrayList();
        this.body = new StringBuffer();
        this.monSocIm = monitoringSocketImpl;
        this.finishedReadingHeaders = false;
        monitorRegistry.add((Metric<?>)this.counter);
    }

    private void updateBody() {
        byte[] arrby = new byte[this.chars.size()];
        for (int i = 0; i < arrby.length; ++i) {
            arrby[i] = (Byte)this.chars.get(i);
        }
        this.chars.clear();
        this.body.append(new String(arrby));
        if (this.body.toString().contains((CharSequence)"\r\n\r\n")) {
            this.finishedReadingHeaders = true;
            this.tryToReadHeaders();
        }
    }

    public void close() throws IOException {
        this.original.close();
    }

    public HashMap<String, List<String>> getHeaders() {
        return this.headers;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public int read() throws IOException {
        try {
            int n = this.original.read();
            if (n > -1) {
                this.counter.inc();
            }
            if (!this.finishedReadingHeaders) {
                this.chars.add((Object)((byte)n));
                this.updateBody();
            }
            return n;
        }
        catch (IOException iOException) {
            this.exception = NetLogManager.exceptionToString(iOException);
            throw iOException;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public int read(byte[] arrby) throws IOException {
        try {
            int n = this.original.read(arrby);
            if (n > -1) {
                this.counter.inc((long)n);
            }
            if (this.finishedReadingHeaders) return n;
            for (int i = 0; i < arrby.length; ++i) {
                this.chars.add((Object)arrby[i]);
            }
            this.updateBody();
            return n;
        }
        catch (IOException iOException) {
            this.exception = NetLogManager.exceptionToString(iOException);
            throw iOException;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public int read(byte[] arrby, int n, int n2) throws IOException {
        try {
            int n3 = this.original.read(arrby, n, n2);
            if (n3 > -1) {
                this.counter.inc((long)n3);
            }
            if (this.finishedReadingHeaders) return n3;
            while (n < n2) {
                this.chars.add((Object)arrby[n]);
                ++n;
            }
            this.updateBody();
            return n3;
        }
        catch (IOException iOException) {
            this.exception = NetLogManager.exceptionToString(iOException);
            throw iOException;
        }
    }

    /*
     * Exception decompiling
     */
    public void tryToReadHeaders() {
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
}

