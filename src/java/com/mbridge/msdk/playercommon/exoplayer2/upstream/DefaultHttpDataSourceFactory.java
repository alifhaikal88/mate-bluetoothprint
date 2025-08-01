/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.playercommon.exoplayer2.util.Predicate
 *  java.lang.String
 */
package com.mbridge.msdk.playercommon.exoplayer2.upstream;

import com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSource;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.DefaultHttpDataSource;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.HttpDataSource;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.TransferListener;
import com.mbridge.msdk.playercommon.exoplayer2.util.Predicate;

public final class DefaultHttpDataSourceFactory
extends HttpDataSource.BaseFactory {
    private final boolean allowCrossProtocolRedirects;
    private final int connectTimeoutMillis;
    private final TransferListener<? super DataSource> listener;
    private final int readTimeoutMillis;
    private final String userAgent;

    public DefaultHttpDataSourceFactory(String string2) {
        this(string2, null);
    }

    public DefaultHttpDataSourceFactory(String string2, TransferListener<? super DataSource> transferListener) {
        this(string2, transferListener, 8000, 8000, false);
    }

    public DefaultHttpDataSourceFactory(String string2, TransferListener<? super DataSource> transferListener, int n2, int n3, boolean bl) {
        this.userAgent = string2;
        this.listener = transferListener;
        this.connectTimeoutMillis = n2;
        this.readTimeoutMillis = n3;
        this.allowCrossProtocolRedirects = bl;
    }

    @Override
    protected final DefaultHttpDataSource createDataSourceInternal(HttpDataSource.RequestProperties requestProperties) {
        DefaultHttpDataSource defaultHttpDataSource = new DefaultHttpDataSource(this.userAgent, null, this.listener, this.connectTimeoutMillis, this.readTimeoutMillis, this.allowCrossProtocolRedirects, requestProperties);
        return defaultHttpDataSource;
    }
}

