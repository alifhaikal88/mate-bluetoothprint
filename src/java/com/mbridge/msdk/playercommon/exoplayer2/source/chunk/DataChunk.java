/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.playercommon.exoplayer2.Format
 *  com.mbridge.msdk.playercommon.exoplayer2.source.chunk.Chunk
 *  com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSpec
 *  java.io.IOException
 *  java.lang.InterruptedException
 *  java.lang.Object
 *  java.util.Arrays
 */
package com.mbridge.msdk.playercommon.exoplayer2.source.chunk;

import com.mbridge.msdk.playercommon.exoplayer2.Format;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.Chunk;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSource;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSpec;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;
import java.io.IOException;
import java.util.Arrays;

public abstract class DataChunk
extends Chunk {
    private static final int READ_GRANULARITY = 16384;
    private byte[] data;
    private int limit;
    private volatile boolean loadCanceled;

    public DataChunk(DataSource dataSource, DataSpec dataSpec, int n2, Format format, int n3, Object object, byte[] arrby) {
        super(dataSource, dataSpec, n2, format, n3, object, -9223372036854775807L, -9223372036854775807L);
        this.data = arrby;
    }

    private void maybeExpandData() {
        byte[] arrby = this.data;
        if (arrby == null) {
            this.data = new byte[16384];
            return;
        }
        if (arrby.length < 16384 + this.limit) {
            this.data = Arrays.copyOf((byte[])arrby, (int)(16384 + arrby.length));
        }
    }

    public long bytesLoaded() {
        return this.limit;
    }

    public final void cancelLoad() {
        this.loadCanceled = true;
    }

    protected abstract void consume(byte[] var1, int var2) throws IOException;

    public byte[] getDataHolder() {
        return this.data;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void load() throws IOException, InterruptedException {
        try {
            this.dataSource.open(this.dataSpec);
            int n2 = 0;
            this.limit = 0;
            while (n2 != -1 && !this.loadCanceled) {
                this.maybeExpandData();
                n2 = this.dataSource.read(this.data, this.limit, 16384);
                if (n2 == -1) continue;
                this.limit = n2 + this.limit;
            }
            if (!this.loadCanceled) {
                this.consume(this.data, this.limit);
            }
            return;
        }
        finally {
            Util.closeQuietly(this.dataSource);
        }
    }
}

