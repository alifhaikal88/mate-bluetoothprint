/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.api.client.util.Preconditions
 *  java.io.ByteArrayOutputStream
 *  java.io.IOException
 *  java.io.InputStream
 *  java.io.OutputStream
 *  java.lang.Deprecated
 *  java.lang.Object
 *  java.lang.String
 *  java.net.HttpURLConnection
 *  java.net.URL
 *  java.util.ArrayList
 *  java.util.LinkedHashMap
 *  java.util.List
 *  java.util.Map
 */
package com.google.api.client.testing.http.javanet;

import com.google.api.client.util.Preconditions;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class MockHttpURLConnection
extends HttpURLConnection {
    @Deprecated
    public static final byte[] ERROR_BUF;
    @Deprecated
    public static final byte[] INPUT_BUF;
    private boolean doOutputCalled;
    private InputStream errorStream = null;
    private Map<String, List<String>> headers = new LinkedHashMap();
    private InputStream inputStream = null;
    private OutputStream outputStream = new ByteArrayOutputStream(0);
    private boolean setFixedLengthStreamingModeIntCalled = false;
    private boolean setFixedLengthStreamingModeLongCalled = false;

    static {
        INPUT_BUF = new byte[1];
        ERROR_BUF = new byte[5];
    }

    public MockHttpURLConnection(URL uRL) {
        super(uRL);
    }

    public MockHttpURLConnection addHeader(String string, String string2) {
        Preconditions.checkNotNull((Object)string);
        Preconditions.checkNotNull((Object)string2);
        if (this.headers.containsKey((Object)string)) {
            ((List)this.headers.get((Object)string)).add((Object)string2);
            return this;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add((Object)string2);
        this.headers.put((Object)string, (Object)arrayList);
        return this;
    }

    public void connect() throws IOException {
    }

    public void disconnect() {
    }

    public final boolean doOutputCalled() {
        return this.doOutputCalled;
    }

    public int getChunkLength() {
        return this.chunkLength;
    }

    public InputStream getErrorStream() {
        return this.errorStream;
    }

    public String getHeaderField(String string) {
        List list = (List)this.headers.get((Object)string);
        if (list == null) {
            return null;
        }
        return (String)list.get(0);
    }

    public Map<String, List<String>> getHeaderFields() {
        return this.headers;
    }

    public InputStream getInputStream() throws IOException {
        if (this.responseCode < 400) {
            return this.inputStream;
        }
        throw new IOException();
    }

    public OutputStream getOutputStream() throws IOException {
        OutputStream outputStream = this.outputStream;
        if (outputStream != null) {
            return outputStream;
        }
        return super.getOutputStream();
    }

    public int getResponseCode() throws IOException {
        return this.responseCode;
    }

    public boolean isSetFixedLengthStreamingModeIntCalled() {
        return this.setFixedLengthStreamingModeIntCalled;
    }

    public boolean isSetFixedLengthStreamingModeLongCalled() {
        return this.setFixedLengthStreamingModeLongCalled;
    }

    public void setDoOutput(boolean bl) {
        this.doOutputCalled = true;
    }

    public MockHttpURLConnection setErrorStream(InputStream inputStream) {
        Preconditions.checkNotNull((Object)inputStream);
        if (this.errorStream == null) {
            this.errorStream = inputStream;
        }
        return this;
    }

    public void setFixedLengthStreamingMode(int n2) {
        this.setFixedLengthStreamingModeIntCalled = true;
        super.setFixedLengthStreamingMode(n2);
    }

    public void setFixedLengthStreamingMode(long l2) {
        this.setFixedLengthStreamingModeLongCalled = true;
        super.setFixedLengthStreamingMode(l2);
    }

    public MockHttpURLConnection setInputStream(InputStream inputStream) {
        Preconditions.checkNotNull((Object)inputStream);
        if (this.inputStream == null) {
            this.inputStream = inputStream;
        }
        return this;
    }

    public MockHttpURLConnection setOutputStream(OutputStream outputStream) {
        this.outputStream = outputStream;
        return this;
    }

    public MockHttpURLConnection setResponseCode(int n2) {
        boolean bl = n2 >= -1;
        Preconditions.checkArgument((boolean)bl);
        this.responseCode = n2;
        return this;
    }

    public boolean usingProxy() {
        return false;
    }
}

