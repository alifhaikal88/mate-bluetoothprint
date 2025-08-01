/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.api.client.util.LoggingByteArrayOutputStream
 *  java.io.FilterOutputStream
 *  java.io.IOException
 *  java.io.OutputStream
 *  java.util.logging.Level
 *  java.util.logging.Logger
 */
package com.google.api.client.util;

import com.google.api.client.util.LoggingByteArrayOutputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.logging.Level;
import java.util.logging.Logger;

public class LoggingOutputStream
extends FilterOutputStream {
    private final LoggingByteArrayOutputStream logStream;

    public LoggingOutputStream(OutputStream outputStream, Logger logger, Level level, int n2) {
        super(outputStream);
        this.logStream = new LoggingByteArrayOutputStream(logger, level, n2);
    }

    public void close() throws IOException {
        this.logStream.close();
        super.close();
    }

    public final LoggingByteArrayOutputStream getLogStream() {
        return this.logStream;
    }

    public void write(int n2) throws IOException {
        this.out.write(n2);
        this.logStream.write(n2);
    }

    public void write(byte[] arrby, int n2, int n3) throws IOException {
        this.out.write(arrby, n2, n3);
        this.logStream.write(arrby, n2, n3);
    }
}

