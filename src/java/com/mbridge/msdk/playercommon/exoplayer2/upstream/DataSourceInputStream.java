/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSpec
 *  com.mbridge.msdk.playercommon.exoplayer2.util.Assertions
 *  java.io.IOException
 *  java.io.InputStream
 */
package com.mbridge.msdk.playercommon.exoplayer2.upstream;

import com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSource;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSpec;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import java.io.IOException;
import java.io.InputStream;

public final class DataSourceInputStream
extends InputStream {
    private boolean closed = false;
    private final DataSource dataSource;
    private final DataSpec dataSpec;
    private boolean opened = false;
    private final byte[] singleByteArray;
    private long totalBytesRead;

    public DataSourceInputStream(DataSource dataSource, DataSpec dataSpec) {
        this.dataSource = dataSource;
        this.dataSpec = dataSpec;
        this.singleByteArray = new byte[1];
    }

    private void checkOpened() throws IOException {
        if (!this.opened) {
            this.dataSource.open(this.dataSpec);
            this.opened = true;
        }
    }

    public final long bytesRead() {
        return this.totalBytesRead;
    }

    public final void close() throws IOException {
        if (!this.closed) {
            this.dataSource.close();
            this.closed = true;
        }
    }

    public final void open() throws IOException {
        this.checkOpened();
    }

    public final int read() throws IOException {
        if (this.read(this.singleByteArray) == -1) {
            return -1;
        }
        return 255 & this.singleByteArray[0];
    }

    public final int read(byte[] arrby) throws IOException {
        return this.read(arrby, 0, arrby.length);
    }

    public final int read(byte[] arrby, int n, int n2) throws IOException {
        Assertions.checkState((boolean)(true ^ this.closed));
        this.checkOpened();
        int n3 = this.dataSource.read(arrby, n, n2);
        if (n3 == -1) {
            return -1;
        }
        this.totalBytesRead += (long)n3;
        return n3;
    }
}

