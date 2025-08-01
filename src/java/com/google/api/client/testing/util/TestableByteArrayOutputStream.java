/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.io.ByteArrayOutputStream
 *  java.io.IOException
 */
package com.google.api.client.testing.util;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

public class TestableByteArrayOutputStream
extends ByteArrayOutputStream {
    private boolean closed;

    public void close() throws IOException {
        this.closed = true;
    }

    public final byte[] getBuffer() {
        return this.buf;
    }

    public final boolean isClosed() {
        return this.closed;
    }
}

