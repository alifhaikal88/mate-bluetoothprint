/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.net.Uri
 *  java.io.IOException
 *  java.lang.String
 *  java.lang.Throwable
 *  java.util.List
 *  java.util.Map
 */
package com.applovin.exoplayer2.d;

import android.net.Uri;
import com.applovin.exoplayer2.k.l;
import java.io.IOException;
import java.util.List;
import java.util.Map;

public final class s
extends IOException {
    public final l a;
    public final Uri b;
    public final Map<String, List<String>> c;
    public final long d;

    public s(l l2, Uri uri, Map<String, List<String>> map, long l3, Throwable throwable) {
        super(throwable);
        this.a = l2;
        this.b = uri;
        this.c = map;
        this.d = l3;
    }
}

