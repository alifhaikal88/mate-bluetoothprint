/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.net.Uri
 *  java.io.IOException
 *  java.io.InputStream
 *  java.lang.Object
 *  java.util.List
 */
package com.mbridge.msdk.playercommon.exoplayer2.offline;

import android.net.Uri;
import com.mbridge.msdk.playercommon.exoplayer2.offline.FilterableManifest;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.ParsingLoadable;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;

public final class FilteringManifestParser<T extends FilterableManifest<T, K>, K>
implements ParsingLoadable.Parser<T> {
    private final ParsingLoadable.Parser<T> parser;
    private final List<K> trackKeys;

    public FilteringManifestParser(ParsingLoadable.Parser<T> parser, List<K> list) {
        this.parser = parser;
        this.trackKeys = list;
    }

    @Override
    public final T parse(Uri uri, InputStream inputStream) throws IOException {
        FilterableManifest filterableManifest = (FilterableManifest)this.parser.parse(uri, inputStream);
        List<K> list = this.trackKeys;
        if (list != null) {
            if (list.isEmpty()) {
                return (T)filterableManifest;
            }
            filterableManifest = (FilterableManifest)filterableManifest.copy(this.trackKeys);
        }
        return (T)filterableManifest;
    }
}

