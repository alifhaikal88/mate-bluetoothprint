/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.net.Uri
 *  com.applovin.exoplayer2.e.j
 *  com.applovin.exoplayer2.e.u
 *  com.applovin.exoplayer2.k.g
 *  java.io.IOException
 *  java.lang.Object
 *  java.lang.String
 *  java.util.List
 *  java.util.Map
 */
package com.applovin.exoplayer2.h;

import android.net.Uri;
import com.applovin.exoplayer2.e.j;
import com.applovin.exoplayer2.e.u;
import com.applovin.exoplayer2.k.g;
import java.io.IOException;
import java.util.List;
import java.util.Map;

public interface s {
    public int a(u var1) throws IOException;

    public void a();

    public void a(long var1, long var3);

    public void a(g var1, Uri var2, Map<String, List<String>> var3, long var4, long var6, j var8) throws IOException;

    public void b();

    public long c();

    public static interface a {
        public s createProgressiveMediaExtractor();
    }

}

