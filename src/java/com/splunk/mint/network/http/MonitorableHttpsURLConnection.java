/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.splunk.mint.network.Timer
 *  java.io.IOException
 *  java.io.InputStream
 *  java.io.OutputStream
 *  java.lang.Class
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.net.HttpURLConnection
 *  java.net.ProtocolException
 *  java.net.URL
 *  java.net.URLConnection
 *  java.security.Permission
 *  java.security.cert.Certificate
 *  java.util.List
 *  java.util.Map
 *  javax.net.ssl.HttpsURLConnection
 *  javax.net.ssl.SSLPeerUnverifiedException
 */
package com.splunk.mint.network.http;

import com.splunk.mint.Properties;
import com.splunk.mint.network.MonitorRegistry;
import com.splunk.mint.network.NetLogManager;
import com.splunk.mint.network.Timer;
import com.splunk.mint.network.io.InputStreamMonitor;
import com.splunk.mint.network.io.InputStreamMonitorKitKat;
import com.splunk.mint.network.io.OutputStreamMonitor;
import com.splunk.mint.network.socket.MonitoringSocketImpl;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.ProtocolException;
import java.net.URL;
import java.net.URLConnection;
import java.security.Permission;
import java.security.cert.Certificate;
import java.util.List;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLPeerUnverifiedException;

public final class MonitorableHttpsURLConnection
extends HttpsURLConnection {
    private final String connectionName;
    private InputStreamMonitor mInputStreamMonitor = null;
    private InputStreamMonitorKitKat mInputStreamMonitorKitKat = null;
    private OutputStreamMonitor mOutputStreamMonitor = null;
    private URLConnection original;
    private final MonitorRegistry registry;
    private final Timer timer;

    public MonitorableHttpsURLConnection(MonitorRegistry monitorRegistry, URLConnection uRLConnection) {
        super(uRLConnection.getURL());
        this.registry = monitorRegistry;
        this.original = uRLConnection;
        this.connectionName = this.url.toString();
        this.timer = new Timer(this.connectionName);
        NetLogManager.getInstance().startNetworkCall(uRLConnection.getURL().toExternalForm(), uRLConnection.getURL().toExternalForm(), System.currentTimeMillis(), "HTTPS");
    }

    public void addRequestProperty(String string2, String string3) {
        this.original.addRequestProperty(string2, string3);
    }

    public void connect() throws IOException {
        try {
            this.timer.start();
            this.original.connect();
            NetLogManager.getInstance().startNetworkCall(this.original.getURL().toExternalForm(), this.original.getURL().toExternalForm(), System.currentTimeMillis(), "HTTPS");
            return;
        }
        catch (IOException iOException) {
            NetLogManager.getInstance().cancelNetworkCall(this.registry, this.url.toExternalForm(), System.currentTimeMillis(), "HTTPS", iOException.getMessage());
            throw iOException;
        }
    }

    public void disconnect() {
        int n = NetLogManager.getStatusCodeFromURLConnection(this.original);
        NetLogManager.getInstance().endNetworkCall(this.registry, this.url.toExternalForm(), System.currentTimeMillis(), n);
        URLConnection uRLConnection = this.original;
        if (uRLConnection instanceof HttpURLConnection) {
            ((HttpURLConnection)uRLConnection).disconnect();
        }
    }

    public boolean getAllowUserInteraction() {
        return this.original.getAllowUserInteraction();
    }

    public String getCipherSuite() {
        URLConnection uRLConnection = this.original;
        if (uRLConnection instanceof HttpsURLConnection) {
            return ((HttpsURLConnection)uRLConnection).getCipherSuite();
        }
        return "";
    }

    public int getConnectTimeout() {
        return this.original.getConnectTimeout();
    }

    public Object getContent() throws IOException {
        try {
            Object object = this.original.getContent();
            return object;
        }
        catch (IOException iOException) {
            NetLogManager.getInstance().cancelNetworkCall(this.registry, this.url.toExternalForm(), System.currentTimeMillis(), "HTTPS", iOException.getMessage());
            throw iOException;
        }
    }

    public Object getContent(Class[] arrclass) throws IOException {
        try {
            Object object = this.original.getContent(arrclass);
            return object;
        }
        catch (IOException iOException) {
            NetLogManager.getInstance().cancelNetworkCall(this.registry, this.url.toExternalForm(), System.currentTimeMillis(), "HTTPS", iOException.getMessage());
            throw iOException;
        }
    }

    public String getContentEncoding() {
        return this.original.getContentEncoding();
    }

    public int getContentLength() {
        return this.original.getContentLength();
    }

    public String getContentType() {
        return this.original.getContentType();
    }

    public long getDate() {
        return this.original.getDate();
    }

    public boolean getDefaultUseCaches() {
        return this.original.getDefaultUseCaches();
    }

    public boolean getDoInput() {
        return this.original.getDoInput();
    }

    public boolean getDoOutput() {
        return this.original.getDoOutput();
    }

    public InputStream getErrorStream() {
        URLConnection uRLConnection = this.original;
        if (uRLConnection instanceof HttpsURLConnection) {
            return ((HttpsURLConnection)uRLConnection).getErrorStream();
        }
        return null;
    }

    public long getExpiration() {
        return this.original.getExpiration();
    }

    public String getHeaderField(int n) {
        return this.original.getHeaderField(n);
    }

    public String getHeaderField(String string2) {
        return this.original.getHeaderField(string2);
    }

    public long getHeaderFieldDate(String string2, long l) {
        return this.original.getHeaderFieldDate(string2, l);
    }

    public int getHeaderFieldInt(String string2, int n) {
        return this.original.getHeaderFieldInt(string2, n);
    }

    public String getHeaderFieldKey(int n) {
        return this.original.getHeaderFieldKey(n);
    }

    public Map<String, List<String>> getHeaderFields() {
        return this.original.getHeaderFields();
    }

    public long getIfModifiedSince() {
        return this.original.getIfModifiedSince();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public InputStream getInputStream() throws IOException {
        try {
            boolean bl = Properties.isKitKat;
            if (bl) {
                if (this.mInputStreamMonitorKitKat != null) return this.mInputStreamMonitorKitKat;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(this.original.getURL().toString());
                stringBuilder.append("-in");
                this.mInputStreamMonitorKitKat = new InputStreamMonitorKitKat(stringBuilder.toString(), this.registry, this.original.getInputStream(), null);
                return this.mInputStreamMonitorKitKat;
            }
            if (this.mInputStreamMonitor != null) return this.mInputStreamMonitor;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(this.original.getURL().toString());
            stringBuilder.append("-in");
            this.mInputStreamMonitor = new InputStreamMonitor(stringBuilder.toString(), this.registry, this.original.getInputStream(), null);
            return this.mInputStreamMonitor;
        }
        catch (IOException iOException) {
            NetLogManager.getInstance().cancelNetworkCall(this.registry, this.url.toExternalForm(), System.currentTimeMillis(), "HTTPS", iOException.getMessage());
            throw iOException;
        }
    }

    public boolean getInstanceFollowRedirects() {
        URLConnection uRLConnection = this.original;
        if (uRLConnection instanceof HttpsURLConnection) {
            return ((HttpsURLConnection)uRLConnection).getInstanceFollowRedirects();
        }
        return true;
    }

    public long getLastModified() {
        return this.original.getLastModified();
    }

    public Certificate[] getLocalCertificates() {
        URLConnection uRLConnection = this.original;
        if (uRLConnection instanceof HttpsURLConnection) {
            return ((HttpsURLConnection)uRLConnection).getLocalCertificates();
        }
        return null;
    }

    public OutputStream getOutputStream() throws IOException {
        try {
            if (this.mOutputStreamMonitor == null) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(this.original.getURL().toString());
                stringBuilder.append("-out");
                this.mOutputStreamMonitor = new OutputStreamMonitor(stringBuilder.toString(), this.registry, this.original.getOutputStream());
            }
            OutputStreamMonitor outputStreamMonitor = this.mOutputStreamMonitor;
            return outputStreamMonitor;
        }
        catch (IOException iOException) {
            NetLogManager.getInstance().cancelNetworkCall(this.registry, this.url.toExternalForm(), System.currentTimeMillis(), "HTTPS", iOException.getMessage());
            throw iOException;
        }
    }

    public Permission getPermission() throws IOException {
        try {
            Permission permission = this.original.getPermission();
            return permission;
        }
        catch (IOException iOException) {
            NetLogManager.getInstance().cancelNetworkCall(this.registry, this.url.toExternalForm(), System.currentTimeMillis(), "HTTPS", iOException.getMessage());
            throw iOException;
        }
    }

    public int getReadTimeout() {
        return this.original.getReadTimeout();
    }

    public String getRequestMethod() {
        URLConnection uRLConnection = this.original;
        if (uRLConnection instanceof HttpsURLConnection) {
            return ((HttpsURLConnection)uRLConnection).getRequestMethod();
        }
        return "GET";
    }

    public Map<String, List<String>> getRequestProperties() {
        return this.original.getRequestProperties();
    }

    public String getRequestProperty(String string2) {
        return this.original.getRequestProperty(string2);
    }

    public int getResponseCode() throws IOException {
        URLConnection uRLConnection = this.original;
        if (uRLConnection instanceof HttpsURLConnection) {
            return ((HttpsURLConnection)uRLConnection).getResponseCode();
        }
        return -1;
    }

    public String getResponseMessage() throws IOException {
        URLConnection uRLConnection = this.original;
        if (uRLConnection instanceof HttpsURLConnection) {
            return ((HttpsURLConnection)uRLConnection).getResponseMessage();
        }
        return "";
    }

    public Certificate[] getServerCertificates() throws SSLPeerUnverifiedException {
        URLConnection uRLConnection = this.original;
        if (uRLConnection instanceof HttpsURLConnection) {
            return ((HttpsURLConnection)uRLConnection).getServerCertificates();
        }
        return null;
    }

    public URL getURL() {
        return this.original.getURL();
    }

    public boolean getUseCaches() {
        return this.original.getUseCaches();
    }

    public void setAllowUserInteraction(boolean bl) {
        this.original.setAllowUserInteraction(bl);
    }

    public void setChunkedStreamingMode(int n) {
        URLConnection uRLConnection = this.original;
        if (uRLConnection instanceof HttpsURLConnection) {
            ((HttpsURLConnection)uRLConnection).setChunkedStreamingMode(n);
        }
    }

    public void setConnectTimeout(int n) {
        this.original.setConnectTimeout(n);
    }

    public void setDefaultUseCaches(boolean bl) {
        this.original.setDefaultUseCaches(bl);
    }

    public void setDoInput(boolean bl) {
        this.original.setDoInput(bl);
    }

    public void setDoOutput(boolean bl) {
        this.original.setDoOutput(bl);
    }

    public void setFixedLengthStreamingMode(int n) {
        URLConnection uRLConnection = this.original;
        if (uRLConnection instanceof HttpsURLConnection) {
            ((HttpsURLConnection)uRLConnection).setFixedLengthStreamingMode(n);
        }
    }

    public void setIfModifiedSince(long l) {
        this.original.setIfModifiedSince(l);
    }

    public void setInstanceFollowRedirects(boolean bl) {
        URLConnection uRLConnection = this.original;
        if (uRLConnection instanceof HttpsURLConnection) {
            ((HttpsURLConnection)uRLConnection).setInstanceFollowRedirects(bl);
        }
    }

    public void setReadTimeout(int n) {
        this.original.setReadTimeout(n);
    }

    public void setRequestMethod(String string2) throws ProtocolException {
        URLConnection uRLConnection = this.original;
        if (uRLConnection instanceof HttpsURLConnection) {
            ((HttpsURLConnection)uRLConnection).setRequestMethod(string2);
        }
    }

    public void setRequestProperty(String string2, String string3) {
        this.original.setRequestProperty(string2, string3);
    }

    public void setUseCaches(boolean bl) {
        this.original.setUseCaches(bl);
    }

    public boolean usingProxy() {
        URLConnection uRLConnection = this.original;
        if (uRLConnection instanceof HttpsURLConnection) {
            return ((HttpsURLConnection)uRLConnection).usingProxy();
        }
        return false;
    }
}

