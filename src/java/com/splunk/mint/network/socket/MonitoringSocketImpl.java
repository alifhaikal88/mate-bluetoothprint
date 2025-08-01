/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.io.FileDescriptor
 *  java.io.IOException
 *  java.io.InputStream
 *  java.io.OutputStream
 *  java.lang.Boolean
 *  java.lang.Class
 *  java.lang.Exception
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.lang.Throwable
 *  java.net.InetAddress
 *  java.net.InetSocketAddress
 *  java.net.SocketAddress
 *  java.net.SocketException
 *  java.net.SocketImpl
 *  java.util.ArrayList
 *  java.util.HashMap
 *  java.util.List
 */
package com.splunk.mint.network.socket;

import com.splunk.mint.Logger;
import com.splunk.mint.Properties;
import com.splunk.mint.network.Metric;
import com.splunk.mint.network.MonitorRegistry;
import com.splunk.mint.network.NetLogManager;
import com.splunk.mint.network.io.InputStreamMonitor;
import com.splunk.mint.network.io.InputStreamMonitorKitKat;
import com.splunk.mint.network.io.OutputStreamMonitor;
import com.splunk.mint.network.util.Delegator;
import com.splunk.mint.network.util.ReflectionUtil;
import java.io.FileDescriptor;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.net.SocketException;
import java.net.SocketImpl;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class MonitoringSocketImpl
extends SocketImpl {
    public static final String ENCAPSULATED_SOCKET_IMPL = "java.net.PlainSocketImpl";
    private static final String[] HTTP_CLASSES;
    private static final String[] SYSTEM_PACKAGES;
    private final Delegator delegator = new Delegator((Object)this, SocketImpl.class, "java.net.PlainSocketImpl");
    private final boolean http = ReflectionUtil.callingClassAnyOf(HTTP_CLASSES);
    private InputStreamMonitor mInputStreamMonitor = null;
    private InputStreamMonitorKitKat mInputStreamMonitorKitKat = null;
    private OutputStreamMonitor mOutputStreamMonitor = null;
    private final String method = ReflectionUtil.extractCallingMethod(SYSTEM_PACKAGES);
    private String name = "NA";
    private String protocol = "NA";
    private boolean readingDone = false;
    private final MonitorRegistry registry;
    private long startTime;

    static {
        SYSTEM_PACKAGES = new String[]{"android", "java", "org.apache", "splunk", "libcore"};
        HTTP_CLASSES = new String[]{"HttpClient", "URLConnection", "HttpsURLConnectionImpl", "HttpURLConnectionImpl"};
    }

    public MonitoringSocketImpl(MonitorRegistry monitorRegistry) {
        this.registry = monitorRegistry;
    }

    /*
     * Exception decompiling
     */
    private void createActionEventFromCollectedStats(ArrayList<Metric<?>> var1, HashMap<String, List<String>> var2, HashMap<String, List<String>> var3, long var4, String var6, String var7) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl124 : INVOKESTATIC : trying to set 1 previously set to 0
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

    private void setProtocolFromPort(int n) {
        if (n == 80) {
            this.protocol = "HTTP";
            return;
        }
        if (n == 443) {
            this.protocol = "HTTPS";
        }
    }

    protected void accept(SocketImpl socketImpl) throws IOException {
        try {
            this.delegator.invoke(new Object[]{socketImpl});
            return;
        }
        catch (Exception exception) {
            if (exception instanceof IOException) {
                throw (IOException)((Object)exception);
            }
            this.createActionEventFromCollectedStats(this.registry.getMetricsForName(this.name), null, null, System.currentTimeMillis(), NetLogManager.exceptionToString(exception.getCause()), this.name);
            try {
                throw exception.getCause();
            }
            catch (Throwable throwable) {
                throwable.printStackTrace();
                return;
            }
        }
    }

    protected int available() throws IOException {
        try {
            int n = (Integer)this.delegator.invoke(new Object[0]);
            return n;
        }
        catch (Exception exception) {
            if (!(exception instanceof IOException)) {
                return 0;
            }
            throw (IOException)((Object)exception);
        }
    }

    protected void bind(InetAddress inetAddress, int n) throws IOException {
        this.name = inetAddress.getHostName();
        try {
            Delegator delegator = this.delegator;
            Object[] arrobject = new Object[]{inetAddress, n};
            delegator.invoke(arrobject);
        }
        catch (Exception exception) {
            if (exception instanceof IOException) {
                throw (IOException)((Object)exception);
            }
            this.createActionEventFromCollectedStats(this.registry.getMetricsForName(this.name), null, null, System.currentTimeMillis(), NetLogManager.exceptionToString(exception.getCause()), this.name);
            try {
                throw exception.getCause();
            }
            catch (Throwable throwable) {
                throwable.printStackTrace();
            }
        }
        this.startTime = System.currentTimeMillis();
    }

    protected void close() throws IOException {
        try {
            this.delegator.invoke(new Object[0]);
            return;
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Error closing socket impl: ");
            stringBuilder.append(exception.getMessage());
            Logger.logError(stringBuilder.toString());
            if (exception instanceof IOException) {
                throw (IOException)((Object)exception);
            }
            this.createActionEventFromCollectedStats(this.registry.getMetricsForName(this.name), null, null, System.currentTimeMillis(), NetLogManager.exceptionToString(exception.getCause()), this.name);
            try {
                throw exception.getCause();
            }
            catch (Throwable throwable) {
                throwable.printStackTrace();
                return;
            }
        }
    }

    protected void connect(String string2, int n) throws IOException {
        this.name = string2;
        try {
            Delegator delegator = this.delegator;
            Object[] arrobject = new Object[]{string2, n};
            delegator.invoke(arrobject);
        }
        catch (Exception exception) {
            if (exception instanceof IOException) {
                throw (IOException)((Object)exception);
            }
            this.createActionEventFromCollectedStats(this.registry.getMetricsForName(this.name), null, null, System.currentTimeMillis(), NetLogManager.exceptionToString(exception.getCause()), this.name);
            try {
                throw exception.getCause();
            }
            catch (Throwable throwable) {
                throwable.printStackTrace();
            }
        }
        this.startTime = System.currentTimeMillis();
        this.setProtocolFromPort(n);
    }

    protected void connect(InetAddress inetAddress, int n) throws IOException {
        this.name = inetAddress.getHostName();
        try {
            Delegator delegator = this.delegator;
            Class[] arrclass = new Class[]{InetAddress.class, Integer.TYPE};
            Delegator.DelegatorMethodFinder delegatorMethodFinder = delegator.delegateTo("connect", arrclass);
            Object[] arrobject = new Object[]{inetAddress, n};
            delegatorMethodFinder.invoke(arrobject);
        }
        catch (Exception exception) {
            if (exception instanceof IOException) {
                throw (IOException)((Object)exception);
            }
            this.createActionEventFromCollectedStats(this.registry.getMetricsForName(this.name), null, null, System.currentTimeMillis(), NetLogManager.exceptionToString(exception.getCause()), this.name);
            try {
                throw exception.getCause();
            }
            catch (Throwable throwable) {
                throwable.printStackTrace();
            }
        }
        this.startTime = System.currentTimeMillis();
        this.setProtocolFromPort(n);
    }

    protected void connect(SocketAddress socketAddress, int n) throws IOException {
        if (socketAddress instanceof InetSocketAddress) {
            InetSocketAddress inetSocketAddress = (InetSocketAddress)socketAddress;
            this.name = inetSocketAddress.getHostName();
            this.setProtocolFromPort(inetSocketAddress.getPort());
        } else {
            this.name = socketAddress.toString();
        }
        try {
            Delegator delegator = this.delegator;
            Object[] arrobject = new Object[]{socketAddress, n};
            delegator.invoke(arrobject);
        }
        catch (Exception exception) {
            if (exception instanceof IOException) {
                throw (IOException)((Object)exception);
            }
            this.createActionEventFromCollectedStats(this.registry.getMetricsForName(this.name), null, null, System.currentTimeMillis(), NetLogManager.exceptionToString(exception.getCause()), this.name);
            try {
                throw exception.getCause();
            }
            catch (Throwable throwable) {
                throwable.printStackTrace();
            }
        }
        this.startTime = System.currentTimeMillis();
    }

    protected void create(boolean bl) throws IOException {
        try {
            Delegator delegator = this.delegator;
            Object[] arrobject = new Object[]{bl};
            delegator.invoke(arrobject);
            return;
        }
        catch (Exception exception) {
            if (exception instanceof IOException) {
                throw (IOException)((Object)exception);
            }
            this.createActionEventFromCollectedStats(this.registry.getMetricsForName(this.name), null, null, System.currentTimeMillis(), NetLogManager.exceptionToString(exception.getCause()), this.name);
            try {
                throw exception.getCause();
            }
            catch (Throwable throwable) {
                throwable.printStackTrace();
                return;
            }
        }
    }

    protected FileDescriptor getFileDescriptor() {
        try {
            FileDescriptor fileDescriptor = (FileDescriptor)this.delegator.invoke(new Object[0]);
            return fileDescriptor;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    protected InetAddress getInetAddress() {
        try {
            InetAddress inetAddress = (InetAddress)this.delegator.invoke(new Object[0]);
            return inetAddress;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    protected InputStream getInputStream() throws IOException {
        Exception exception2;
        block6 : {
            InputStream inputStream;
            try {
                inputStream = (InputStream)this.delegator.invoke(new Object[0]);
            }
            catch (Exception exception2) {
                if (exception2 instanceof IOException) break block6;
                this.createActionEventFromCollectedStats(this.registry.getMetricsForName(this.name), null, null, System.currentTimeMillis(), NetLogManager.exceptionToString(exception2.getCause()), this.name);
                inputStream = null;
            }
            InputStreamMonitor inputStreamMonitor = null;
            if (inputStream != null) {
                if (Properties.isKitKat) {
                    if (this.mInputStreamMonitorKitKat == null) {
                        this.mInputStreamMonitorKitKat = new InputStreamMonitorKitKat(this.name, this.registry, inputStream, this);
                    }
                    return this.mInputStreamMonitorKitKat;
                }
                if (this.mInputStreamMonitor == null) {
                    this.mInputStreamMonitor = new InputStreamMonitor(this.name, this.registry, inputStream, this);
                }
                inputStreamMonitor = this.mInputStreamMonitor;
            }
            return inputStreamMonitor;
        }
        throw (IOException)((Object)exception2);
    }

    protected int getLocalPort() {
        try {
            int n = (Integer)this.delegator.invoke(new Object[0]);
            return n;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return -1;
        }
    }

    public String getMethod() {
        return this.method;
    }

    public Object getOption(int n) throws SocketException {
        try {
            Delegator delegator = this.delegator;
            Object[] arrobject = new Object[]{n};
            Object t = delegator.invoke(arrobject);
            return t;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    protected OutputStream getOutputStream() throws IOException {
        Exception exception2;
        block4 : {
            OutputStream outputStream;
            try {
                outputStream = (OutputStream)this.delegator.invoke(new Object[0]);
            }
            catch (Exception exception2) {
                if (exception2 instanceof IOException) break block4;
                exception2.printStackTrace();
                outputStream = null;
            }
            OutputStreamMonitor outputStreamMonitor = null;
            if (outputStream != null) {
                if (this.mOutputStreamMonitor == null) {
                    this.mOutputStreamMonitor = new OutputStreamMonitor(this.name, this.registry, outputStream);
                }
                outputStreamMonitor = this.mOutputStreamMonitor;
            }
            return outputStreamMonitor;
        }
        throw (IOException)((Object)exception2);
    }

    protected int getPort() {
        try {
            int n = (Integer)this.delegator.invoke(new Object[0]);
            return n;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return -1;
        }
    }

    public boolean isHttp() {
        return this.http;
    }

    protected void listen(int n) throws IOException {
        try {
            Delegator delegator = this.delegator;
            Object[] arrobject = new Object[]{n};
            delegator.invoke(arrobject);
            return;
        }
        catch (Exception exception) {
            if (!(exception instanceof IOException)) {
                exception.printStackTrace();
                return;
            }
            throw (IOException)((Object)exception);
        }
    }

    public void readingDone() {
        if (!this.readingDone) {
            this.readingDone = true;
            if (Properties.isKitKat) {
                if (this.mOutputStreamMonitor != null && this.mInputStreamMonitorKitKat != null) {
                    this.createActionEventFromCollectedStats(this.registry.getMetricsForName(this.name), this.mOutputStreamMonitor.getHeaders(), this.mInputStreamMonitorKitKat.getHeaders(), System.currentTimeMillis(), this.mInputStreamMonitorKitKat.exception, null);
                    return;
                }
            } else if (this.mOutputStreamMonitor != null && this.mInputStreamMonitor != null) {
                this.createActionEventFromCollectedStats(this.registry.getMetricsForName(this.name), this.mOutputStreamMonitor.getHeaders(), this.mInputStreamMonitor.getHeaders(), System.currentTimeMillis(), this.mInputStreamMonitor.exception, null);
            }
        }
    }

    protected void sendUrgentData(int n) throws IOException {
        try {
            Delegator delegator = this.delegator;
            Object[] arrobject = new Object[]{n};
            delegator.invoke(arrobject);
            return;
        }
        catch (Exception exception) {
            if (!(exception instanceof IOException)) {
                exception.printStackTrace();
                return;
            }
            throw (IOException)((Object)exception);
        }
    }

    public void setOption(int n, Object object) throws SocketException {
        try {
            Delegator delegator = this.delegator;
            Object[] arrobject = new Object[]{n, object};
            delegator.invoke(arrobject);
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return;
        }
    }

    protected void setPerformancePreferences(int n, int n2, int n3) {
        try {
            Delegator delegator = this.delegator;
            Object[] arrobject = new Object[]{n, n2, n3};
            delegator.invoke(arrobject);
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return;
        }
    }

    protected void shutdownInput() throws IOException {
        if (Properties.isKitKat) {
            InputStreamMonitorKitKat inputStreamMonitorKitKat = this.mInputStreamMonitorKitKat;
            if (inputStreamMonitorKitKat != null) {
                inputStreamMonitorKitKat.close();
            }
        } else {
            InputStreamMonitor inputStreamMonitor = this.mInputStreamMonitor;
            if (inputStreamMonitor != null) {
                inputStreamMonitor.close();
            }
        }
        try {
            this.delegator.invoke(new Object[0]);
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return;
        }
        catch (IOException iOException) {
            throw iOException;
        }
    }

    protected void shutdownOutput() throws IOException {
        OutputStreamMonitor outputStreamMonitor = this.mOutputStreamMonitor;
        if (outputStreamMonitor != null) {
            outputStreamMonitor.close();
        }
        try {
            this.delegator.invoke(new Object[0]);
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return;
        }
        catch (IOException iOException) {
            throw iOException;
        }
    }

    protected boolean supportsUrgentData() {
        try {
            boolean bl = (Boolean)this.delegator.invoke(new Object[0]);
            return bl;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return false;
        }
    }
}

