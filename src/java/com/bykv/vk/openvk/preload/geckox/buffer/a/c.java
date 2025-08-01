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

final class c
implements a {
    private long a;
    private long b;
    private RandomAccessFile c;
    private AtomicBoolean d = new AtomicBoolean(false);
    private File e;

    c(long l2, File file) throws IOException {
        this.a = l2;
        this.e = file;
        file.getParentFile().mkdirs();
        try {
            RandomAccessFile randomAccessFile;
            this.c = randomAccessFile = new RandomAccessFile(file, "rw");
            randomAccessFile.setLength(l2);
            return;
        }
        catch (Exception exception) {
            CloseableUtils.close((Closeable)this.c);
            StringBuilder stringBuilder = new StringBuilder("create raf swap failed! path: ");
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
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    public final int a(byte[] arrby, int n2, int n3) throws IOException {
        if (this.d.get()) throw new IOException("released!");
        if (arrby == null) return 0;
        if (arrby.length == 0) return 0;
        if (n3 <= 0) {
            return 0;
        }
        if (n2 < 0) return 0;
        if (n2 >= arrby.length) {
            return 0;
        }
        if (n2 + n3 > arrby.length) {
            n3 = arrby.length - n2;
        }
        c c2 = this;
        // MONITORENTER : c2
        long l2 = this.b;
        long l3 = this.a;
        if (l2 == l3) {
            // MONITOREXIT : c2
            return 0;
        }
        if (l2 + (long)n3 > l3) {
            n3 = (int)(l3 - l2);
        }
        this.c.write(arrby, n2, n3);
        this.b += (long)n3;
        // MONITOREXIT : c2
        return n3;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final long a(long l2) throws IOException {
        c c2 = this;
        synchronized (c2) {
            if (this.d.get()) throw new IOException("released!");
            int n2 = (int)l2;
            if ((long)n2 == l2) {
                int n3 = this.c.skipBytes(n2);
                this.b = this.c.getFilePointer();
                return n3;
            }
            throw new IOException("too large:".concat(String.valueOf((long)l2)));
        }
    }

    public final void a() throws IOException {
        if (!this.d.get()) {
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
        if (this.d.get()) throw new IOException("released!");
        if (arrby == null) return 0;
        if (n3 <= 0) return 0;
        if (n2 < 0) return 0;
        if (n2 >= arrby.length) {
            return 0;
        }
        if (n2 + n3 > arrby.length) {
            n3 = arrby.length - n2;
        }
        c c2 = this;
        synchronized (c2) {
            int n4;
            long l2 = this.b;
            long l3 = this.a;
            if (l2 == l3) {
                return -1;
            }
            if (l2 + (long)n3 > l3) {
                n3 = (int)(l3 - l2);
            }
            if ((n4 = this.c.read(arrby, n2, n3)) == -1) {
                return -1;
            }
            this.b += (long)n4;
            return n4;
        }
    }

    public final long b() {
        return this.a;
    }

    /*
     * Enabled aggressive block sorting
     */
    public final void b(long l2) throws IOException {
        if (this.d.get()) {
            IOException iOException = new IOException("released!");
            throw iOException;
        }
        long l3 = 0L;
        if (l2 < l3 || l2 > (l3 = this.a)) {
            l2 = l3;
        }
        this.b = l2;
        this.c.seek(l2);
    }

    public final long c() throws IOException {
        if (!this.d.get()) {
            return this.b;
        }
        throw new IOException("released!");
    }

    public final int d() throws IOException {
        byte[] arrby = new byte[1];
        if (this.b(arrby) == 0) {
            return -1;
        }
        return arrby[0];
    }

    public final void e() {
        if (this.d.getAndSet(true)) {
            return;
        }
        CloseableUtils.close((Closeable)this.c);
    }

    public final File f() {
        return this.e;
    }
}

