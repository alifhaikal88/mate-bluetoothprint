/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.net.Uri
 *  com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSourceInputStream
 *  com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSpec
 *  com.mbridge.msdk.playercommon.exoplayer2.upstream.Loader
 *  com.mbridge.msdk.playercommon.exoplayer2.upstream.Loader$Loadable
 *  com.mbridge.msdk.playercommon.exoplayer2.util.Util
 *  java.io.Closeable
 *  java.io.IOException
 *  java.io.InputStream
 *  java.lang.Object
 */
package com.mbridge.msdk.playercommon.exoplayer2.upstream;

import android.net.Uri;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSource;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSourceInputStream;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSpec;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.Loader;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;

public final class ParsingLoadable<T>
implements Loader.Loadable {
    private volatile long bytesLoaded;
    private final DataSource dataSource;
    public final DataSpec dataSpec;
    private final Parser<? extends T> parser;
    private volatile T result;
    public final int type;

    public ParsingLoadable(DataSource dataSource, Uri uri, int n2, Parser<? extends T> parser) {
        this(dataSource, new DataSpec(uri, 3), n2, parser);
    }

    public ParsingLoadable(DataSource dataSource, DataSpec dataSpec, int n2, Parser<? extends T> parser) {
        this.dataSource = dataSource;
        this.dataSpec = dataSpec;
        this.type = n2;
        this.parser = parser;
    }

    public static <T> T load(DataSource dataSource, Parser<? extends T> parser, Uri uri) throws IOException {
        ParsingLoadable<T> parsingLoadable = new ParsingLoadable<T>(dataSource, uri, 0, parser);
        parsingLoadable.load();
        return parsingLoadable.getResult();
    }

    public final long bytesLoaded() {
        return this.bytesLoaded;
    }

    public final void cancelLoad() {
    }

    public final T getResult() {
        return this.result;
    }

    public final void load() throws IOException {
        DataSourceInputStream dataSourceInputStream = new DataSourceInputStream(this.dataSource, this.dataSpec);
        try {
            dataSourceInputStream.open();
            this.result = this.parser.parse(this.dataSource.getUri(), (InputStream)dataSourceInputStream);
            return;
        }
        finally {
            this.bytesLoaded = dataSourceInputStream.bytesRead();
            Util.closeQuietly((Closeable)dataSourceInputStream);
        }
    }

    public static interface Parser<T> {
        public T parse(Uri var1, InputStream var2) throws IOException;
    }

}

