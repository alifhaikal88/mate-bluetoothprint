/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.io.FilterInputStream
 *  java.io.IOException
 *  java.io.InputStream
 *  java.lang.Object
 *  java.util.zip.GZIPInputStream
 */
package com.google.api.client.http;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.GZIPInputStream;

final class GzipSupport {
    private GzipSupport() {
    }

    static GZIPInputStream newGzipInputStream(InputStream inputStream) throws IOException {
        return new GZIPInputStream((InputStream)new OptimisticAvailabilityInputStream(inputStream));
    }

    private static final class OptimisticAvailabilityInputStream
    extends FilterInputStream {
        private int lastRead = 0;

        OptimisticAvailabilityInputStream(InputStream inputStream) {
            super(inputStream);
        }

        public int available() throws IOException {
            if (this.lastRead > -1) {
                return Integer.MAX_VALUE;
            }
            return 0;
        }

        public int read() throws IOException {
            int n2;
            this.lastRead = n2 = super.read();
            return n2;
        }

        public int read(byte[] arrby) throws IOException {
            int n2;
            this.lastRead = n2 = super.read(arrby);
            return n2;
        }

        public int read(byte[] arrby, int n2, int n3) throws IOException {
            int n4;
            this.lastRead = n4 = super.read(arrby, n2, n3);
            return n4;
        }
    }

}

