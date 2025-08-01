/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.net.Uri
 *  com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSpec
 *  java.io.IOException
 *  java.lang.Object
 */
package com.mbridge.msdk.playercommon.exoplayer2.upstream;

import android.net.Uri;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSpec;
import java.io.IOException;

public interface DataSource {
    public void close() throws IOException;

    public Uri getUri();

    public long open(DataSpec var1) throws IOException;

    public int read(byte[] var1, int var2, int var3) throws IOException;

    public static interface Factory {
        public DataSource createDataSource();
    }

}

