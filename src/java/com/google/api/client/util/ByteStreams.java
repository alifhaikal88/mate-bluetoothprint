/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.io.FilterInputStream
 *  java.io.IOException
 *  java.io.InputStream
 *  java.io.OutputStream
 *  java.lang.Deprecated
 *  java.lang.IndexOutOfBoundsException
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.String
 */
package com.google.api.client.util;

import com.google.api.client.util.Preconditions;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

@Deprecated
public final class ByteStreams {
    private static final int BUF_SIZE = 4096;

    private ByteStreams() {
    }

    public static long copy(InputStream inputStream, OutputStream outputStream) throws IOException {
        Preconditions.checkNotNull(inputStream);
        Preconditions.checkNotNull(outputStream);
        byte[] arrby = new byte[4096];
        long l2 = 0L;
        int n2;
        while ((n2 = inputStream.read(arrby)) != -1) {
            outputStream.write(arrby, 0, n2);
            l2 += (long)n2;
        }
        return l2;
    }

    public static InputStream limit(InputStream inputStream, long l2) {
        return new LimitedInputStream(inputStream, l2);
    }

    public static int read(InputStream inputStream, byte[] arrby, int n2, int n3) throws IOException {
        IndexOutOfBoundsException indexOutOfBoundsException;
        Preconditions.checkNotNull(inputStream);
        Preconditions.checkNotNull(arrby);
        if (n3 >= 0) {
            int n4;
            int n5;
            for (n5 = 0; n5 < n3; n5 += n4) {
                n4 = inputStream.read(arrby, n2 + n5, n3 - n5);
                if (n4 != -1) continue;
                return n5;
            }
            return n5;
        }
        indexOutOfBoundsException = new IndexOutOfBoundsException("len is negative");
        throw indexOutOfBoundsException;
    }

    private static final class LimitedInputStream
    extends FilterInputStream {
        private long left;
        private long mark = -1L;

        LimitedInputStream(InputStream inputStream, long l2) {
            super(inputStream);
            Preconditions.checkNotNull(inputStream);
            boolean bl = l2 >= 0L;
            Preconditions.checkArgument(bl, "limit must be non-negative");
            this.left = l2;
        }

        public int available() throws IOException {
            return (int)Math.min((long)this.in.available(), (long)this.left);
        }

        public void mark(int n2) {
            LimitedInputStream limitedInputStream = this;
            synchronized (limitedInputStream) {
                this.in.mark(n2);
                this.mark = this.left;
                return;
            }
        }

        public int read() throws IOException {
            if (this.left == 0L) {
                return -1;
            }
            int n2 = this.in.read();
            if (n2 != -1) {
                --this.left;
            }
            return n2;
        }

        public int read(byte[] arrby, int n2, int n3) throws IOException {
            long l2 = this.left;
            if (l2 == 0L) {
                return -1;
            }
            int n4 = (int)Math.min((long)n3, (long)l2);
            int n5 = this.in.read(arrby, n2, n4);
            if (n5 != -1) {
                this.left -= (long)n5;
            }
            return n5;
        }

        public void reset() throws IOException {
            LimitedInputStream limitedInputStream = this;
            synchronized (limitedInputStream) {
                if (this.in.markSupported()) {
                    if (this.mark != -1L) {
                        this.in.reset();
                        this.left = this.mark;
                        return;
                    }
                    throw new IOException("Mark not set");
                }
                throw new IOException("Mark not supported");
            }
        }

        public long skip(long l2) throws IOException {
            long l3 = Math.min((long)l2, (long)this.left);
            long l4 = this.in.skip(l3);
            this.left -= l4;
            return l4;
        }
    }

}

