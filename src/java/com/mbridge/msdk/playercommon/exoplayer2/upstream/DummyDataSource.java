/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.net.Uri
 *  com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSpec
 *  java.io.IOException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.UnsupportedOperationException
 */
package com.mbridge.msdk.playercommon.exoplayer2.upstream;

import android.net.Uri;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSource;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSpec;
import java.io.IOException;

public final class DummyDataSource
implements DataSource {
    public static final DataSource.Factory FACTORY;
    public static final DummyDataSource INSTANCE;

    static {
        INSTANCE = new DummyDataSource();
        FACTORY = new DataSource.Factory(){

            @Override
            public final DataSource createDataSource() {
                return new DummyDataSource();
            }
        };
    }

    private DummyDataSource() {
    }

    @Override
    public final void close() throws IOException {
    }

    @Override
    public final Uri getUri() {
        return null;
    }

    @Override
    public final long open(DataSpec dataSpec) throws IOException {
        throw new IOException("Dummy source");
    }

    @Override
    public final int read(byte[] arrby, int n2, int n3) throws IOException {
        throw new UnsupportedOperationException();
    }

}

