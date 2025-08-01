/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.net.Uri
 *  com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSpec
 *  com.mbridge.msdk.playercommon.exoplayer2.util.Assertions
 *  java.io.IOException
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 */
package com.mbridge.msdk.playercommon.exoplayer2.upstream;

import android.net.Uri;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSource;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSpec;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import java.io.IOException;

public final class ByteArrayDataSource
implements DataSource {
    private int bytesRemaining;
    private final byte[] data;
    private int readPosition;
    private Uri uri;

    public ByteArrayDataSource(byte[] arrby) {
        Assertions.checkNotNull((Object)arrby);
        boolean bl = arrby.length > 0;
        Assertions.checkArgument((boolean)bl);
        this.data = arrby;
    }

    @Override
    public final void close() throws IOException {
        this.uri = null;
    }

    @Override
    public final Uri getUri() {
        return this.uri;
    }

    @Override
    public final long open(DataSpec dataSpec) throws IOException {
        int n2;
        this.uri = dataSpec.uri;
        this.readPosition = (int)dataSpec.position;
        long l2 = dataSpec.length == -1L ? (long)this.data.length - dataSpec.position : dataSpec.length;
        this.bytesRemaining = n2 = (int)l2;
        if (n2 > 0 && n2 + this.readPosition <= this.data.length) {
            return n2;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Unsatisfiable range: [");
        stringBuilder.append(this.readPosition);
        stringBuilder.append(", ");
        stringBuilder.append(dataSpec.length);
        stringBuilder.append("], length: ");
        stringBuilder.append(this.data.length);
        throw new IOException(stringBuilder.toString());
    }

    @Override
    public final int read(byte[] arrby, int n2, int n3) throws IOException {
        if (n3 == 0) {
            return 0;
        }
        int n4 = this.bytesRemaining;
        if (n4 == 0) {
            return -1;
        }
        int n5 = Math.min((int)n3, (int)n4);
        System.arraycopy((Object)this.data, (int)this.readPosition, (Object)arrby, (int)n2, (int)n5);
        this.readPosition = n5 + this.readPosition;
        this.bytesRemaining -= n5;
        return n5;
    }
}

