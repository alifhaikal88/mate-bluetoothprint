/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.io.IOException
 *  java.io.OutputStream
 */
package com.bykv.vk.openvk.preload.geckox.buffer.stream;

import java.io.IOException;
import java.io.OutputStream;

public abstract class b
extends OutputStream {
    public abstract void write(long var1, int var3) throws IOException;

    public abstract void write(long var1, byte[] var3) throws IOException;

    public abstract void write(long var1, byte[] var3, int var4, int var5) throws IOException;
}

