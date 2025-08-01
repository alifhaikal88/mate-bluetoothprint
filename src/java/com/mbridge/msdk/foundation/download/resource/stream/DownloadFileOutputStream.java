/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.io.IOException
 *  java.lang.IllegalAccessException
 *  java.lang.Object
 */
package com.mbridge.msdk.foundation.download.resource.stream;

import java.io.IOException;

public interface DownloadFileOutputStream {
    public void close() throws IOException;

    public void flushAndSync() throws IOException;

    public void seek(long var1) throws IOException, IllegalAccessException;

    public void setLength(long var1) throws IOException, IllegalAccessException;

    public void write(byte[] var1, int var2, int var3) throws IOException;
}

