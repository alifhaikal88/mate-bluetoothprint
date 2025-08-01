/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.io.IOException
 *  java.io.InputStream
 *  java.net.HttpURLConnection
 */
package com.bytedance.sdk.component.b.a.a.a;

import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;

public class e
extends InputStream {
    InputStream a;
    HttpURLConnection b;

    public e(InputStream inputStream, HttpURLConnection httpURLConnection) {
        this.a = inputStream;
        this.b = httpURLConnection;
    }

    public int available() throws IOException {
        InputStream inputStream = this.a;
        if (inputStream != null) {
            return inputStream.available();
        }
        return 0;
    }

    public void close() throws IOException {
        HttpURLConnection httpURLConnection;
        InputStream inputStream = this.a;
        if (inputStream != null) {
            inputStream.close();
            this.a = null;
        }
        if ((httpURLConnection = this.b) != null) {
            httpURLConnection.disconnect();
            this.b = null;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void mark(int n2) {
        e e2 = this;
        synchronized (e2) {
            InputStream inputStream = this.a;
            if (inputStream != null) {
                inputStream.mark(n2);
            }
            return;
        }
    }

    public boolean markSupported() {
        InputStream inputStream = this.a;
        if (inputStream != null) {
            return inputStream.markSupported();
        }
        return false;
    }

    public int read() throws IOException {
        InputStream inputStream = this.a;
        if (inputStream != null) {
            return inputStream.read();
        }
        return 0;
    }

    public int read(byte[] arrby) throws IOException {
        InputStream inputStream = this.a;
        if (inputStream != null) {
            return inputStream.read(arrby);
        }
        return 0;
    }

    public int read(byte[] arrby, int n2, int n3) throws IOException {
        InputStream inputStream = this.a;
        if (inputStream != null) {
            return inputStream.read(arrby, n2, n3);
        }
        return 0;
    }

    public void reset() throws IOException {
        InputStream inputStream = this.a;
        if (inputStream != null) {
            inputStream.reset();
        }
    }

    public long skip(long l2) throws IOException {
        InputStream inputStream = this.a;
        if (inputStream != null) {
            return inputStream.skip(l2);
        }
        return 0L;
    }
}

