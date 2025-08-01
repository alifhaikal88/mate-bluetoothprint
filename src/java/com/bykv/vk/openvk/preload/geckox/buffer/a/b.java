/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.bykv.vk.openvk.preload.geckox.buffer.a
 *  com.bykv.vk.openvk.preload.geckox.utils.CloseableUtils
 *  java.io.Closeable
 *  java.io.File
 *  java.io.IOException
 *  java.io.RandomAccessFile
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.concurrent.atomic.AtomicBoolean
 */
package com.bykv.vk.openvk.preload.geckox.buffer.a;

import com.bykv.vk.openvk.preload.geckox.buffer.a;
import com.bykv.vk.openvk.preload.geckox.utils.CloseableUtils;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.concurrent.atomic.AtomicBoolean;

final class b
implements a {
    private RandomAccessFile a;
    private AtomicBoolean b = new AtomicBoolean(false);
    private File c;

    b(File file) throws IOException {
        this.c = file;
        file.getParentFile().mkdirs();
        try {
            this.a = new RandomAccessFile(file, "rw");
            return;
        }
        catch (Exception exception) {
            CloseableUtils.close((Closeable)this.a);
            StringBuilder stringBuilder = new StringBuilder("create raf mSwap failed! path: ");
            stringBuilder.append(file.getAbsolutePath());
            stringBuilder.append(" caused by: ");
            stringBuilder.append(exception.getMessage());
            throw new IOException(stringBuilder.toString(), (Throwable)exception);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final int a(byte[] arrby, int n2, int n3) throws IOException {
        if (this.b.get()) {
            throw new IOException("released!");
        }
        if (arrby != null && arrby.length != 0) {
            if (n3 <= 0) {
                return 0;
            }
            if (n2 >= 0) {
                if (n2 >= arrby.length) {
                    return 0;
                }
                if (n2 + n3 > arrby.length) {
                    n3 = arrby.length - n2;
                }
                b b2 = this;
                synchronized (b2) {
                    this.a.write(arrby, n2, n3);
                    return n3;
                }
            }
        }
        return 0;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final long a(long l2) throws IOException {
        b b2 = this;
        synchronized (b2) {
            if (this.b.get()) throw new IOException("released!");
            int n2 = (int)l2;
            if ((long)n2 == l2) {
                int n3 = this.a.skipBytes(n2);
                return n3;
            }
            throw new IOException("too large:".concat(String.valueOf((long)l2)));
        }
    }

    public final void a() throws IOException {
        if (!this.b.get()) {
            return;
        }
        throw new IOException("released!");
    }

    public final void a(int n2) throws IOException {
        byte[] arrby = new byte[]{(byte)n2};
        this.a(arrby);
    }

    public final void a(byte[] arrby) throws IOException {
        this.a(arrby, 0, arrby.length);
    }

    public final int b(byte[] arrby) throws IOException {
        return this.b(arrby, 0, arrby.length);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final int b(byte[] arrby, int n2, int n3) throws IOException {
        if (this.b.get()) throw new IOException("released!");
        if (arrby == null) return 0;
        if (n3 <= 0) return 0;
        if (n2 < 0) return 0;
        if (n2 >= arrby.length) {
            return 0;
        }
        if (n2 + n3 > arrby.length) {
            n3 = arrby.length - n2;
        }
        b b2 = this;
        synchronized (b2) {
            return this.a.read(arrby, n2, n3);
        }
    }

    public final long b() throws IOException {
        return this.a.length();
    }

    public final void b(long l2) throws IOException {
        if (!this.b.get()) {
            if (l2 < 0L) {
                l2 = 0L;
            }
            this.a.seek(l2);
            return;
        }
        throw new IOException("released!");
    }

    public final long c() throws IOException {
        if (!this.b.get()) {
            return this.a.getFilePointer();
        }
        throw new IOException("released!");
    }

    public final int d() throws IOException {
        byte[] arrby = new byte[1];
        if (this.b(arrby) <= 0) {
            return -1;
        }
        return arrby[0];
    }

    public final void e() {
        if (this.b.getAndSet(true)) {
            return;
        }
        CloseableUtils.close((Closeable)this.a);
    }

    public final File f() {
        return this.c;
    }
}

