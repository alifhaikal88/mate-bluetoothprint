/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.api.client.util.LoggingByteArrayOutputStream
 *  java.io.FilterInputStream
 *  java.io.IOException
 *  java.io.InputStream
 *  java.util.logging.Level
 *  java.util.logging.Logger
 */
package com.google.api.client.util;

import com.google.api.client.util.LoggingByteArrayOutputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.logging.Level;
import java.util.logging.Logger;

public class LoggingInputStream
extends FilterInputStream {
    private final LoggingByteArrayOutputStream logStream;

    public LoggingInputStream(InputStream inputStream, Logger logger, Level level, int n2) {
        super(inputStream);
        this.logStream = new LoggingByteArrayOutputStream(logger, level, n2);
    }

    public void close() throws IOException {
        this.logStream.close();
        super.close();
    }

    public final LoggingByteArrayOutputStream getLogStream() {
        return this.logStream;
    }

    public int read() throws IOException {
        int n2 = super.read();
        this.logStream.write(n2);
        return n2;
    }

    public int read(byte[] arrby, int n2, int n3) throws IOException {
        int n4 = super.read(arrby, n2, n3);
        if (n4 > 0) {
            this.logStream.write(arrby, n2, n4);
        }
        return n4;
    }
}

