/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.net.Uri
 *  com.applovin.exoplayer2.k.aa
 *  java.io.IOException
 *  java.lang.Object
 *  java.lang.String
 *  java.util.List
 *  java.util.Map
 */
package com.applovin.exoplayer2.k;

import android.net.Uri;
import com.applovin.exoplayer2.k.aa;
import com.applovin.exoplayer2.k.g;
import com.applovin.exoplayer2.k.l;
import java.io.IOException;
import java.util.List;
import java.util.Map;

public interface i
extends g {
    public long a(l var1) throws IOException;

    public Uri a();

    public void a(aa var1);

    public Map<String, List<String>> b();

    public void c() throws IOException;

    public static interface a {
        public i a();
    }

}

