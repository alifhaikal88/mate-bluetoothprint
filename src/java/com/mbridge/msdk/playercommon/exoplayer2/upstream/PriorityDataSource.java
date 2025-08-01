/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.net.Uri
 *  com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSpec
 *  com.mbridge.msdk.playercommon.exoplayer2.util.Assertions
 *  com.mbridge.msdk.playercommon.exoplayer2.util.PriorityTaskManager
 *  java.io.IOException
 *  java.lang.Object
 */
package com.mbridge.msdk.playercommon.exoplayer2.upstream;

import android.net.Uri;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSource;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSpec;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import com.mbridge.msdk.playercommon.exoplayer2.util.PriorityTaskManager;
import java.io.IOException;

public final class PriorityDataSource
implements DataSource {
    private final int priority;
    private final PriorityTaskManager priorityTaskManager;
    private final DataSource upstream;

    public PriorityDataSource(DataSource dataSource, PriorityTaskManager priorityTaskManager, int n2) {
        this.upstream = (DataSource)Assertions.checkNotNull((Object)dataSource);
        this.priorityTaskManager = (PriorityTaskManager)Assertions.checkNotNull((Object)priorityTaskManager);
        this.priority = n2;
    }

    @Override
    public final void close() throws IOException {
        this.upstream.close();
    }

    @Override
    public final Uri getUri() {
        return this.upstream.getUri();
    }

    @Override
    public final long open(DataSpec dataSpec) throws IOException {
        this.priorityTaskManager.proceedOrThrow(this.priority);
        return this.upstream.open(dataSpec);
    }

    @Override
    public final int read(byte[] arrby, int n2, int n3) throws IOException {
        this.priorityTaskManager.proceedOrThrow(this.priority);
        return this.upstream.read(arrby, n2, n3);
    }
}

