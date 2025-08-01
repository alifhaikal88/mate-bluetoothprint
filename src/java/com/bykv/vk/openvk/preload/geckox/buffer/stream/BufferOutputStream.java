/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.bykv.vk.openvk.preload.geckox.buffer.a
 *  com.bykv.vk.openvk.preload.geckox.buffer.stream.b
 *  java.io.IOException
 */
package com.bykv.vk.openvk.preload.geckox.buffer.stream;

import com.bykv.vk.openvk.preload.geckox.buffer.a;
import com.bykv.vk.openvk.preload.geckox.buffer.stream.b;
import java.io.IOException;

public class BufferOutputStream
extends b {
    private a mBuffer;

    public BufferOutputStream(a a2) {
        this.mBuffer = a2;
    }

    public void close() throws IOException {
        this.flush();
    }

    public void flush() throws IOException {
    }

    public void write(int n2) throws IOException {
        this.mBuffer.a(n2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void write(long l2, int n2) throws IOException {
        BufferOutputStream bufferOutputStream = this;
        synchronized (bufferOutputStream) {
            this.mBuffer.b(l2);
            this.mBuffer.a(n2);
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void write(long l2, byte[] arrby) throws IOException {
        BufferOutputStream bufferOutputStream = this;
        synchronized (bufferOutputStream) {
            this.mBuffer.b(l2);
            this.mBuffer.a(arrby);
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void write(long l2, byte[] arrby, int n2, int n3) throws IOException {
        BufferOutputStream bufferOutputStream = this;
        synchronized (bufferOutputStream) {
            this.mBuffer.b(l2);
            this.mBuffer.a(arrby, n2, n3);
            return;
        }
    }

    public void write(byte[] arrby) throws IOException {
        this.mBuffer.a(arrby);
    }

    public void write(byte[] arrby, int n2, int n3) throws IOException {
        this.mBuffer.a(arrby, n2, n3);
    }
}

