/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.net.Uri
 *  com.applovin.exoplayer2.k.aa
 *  com.applovin.exoplayer2.k.i
 *  java.io.IOException
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Collections
 *  java.util.List
 *  java.util.Map
 */
package com.applovin.exoplayer2.k;

import android.net.Uri;
import com.applovin.exoplayer2.k.aa;
import com.applovin.exoplayer2.k.i;
import com.applovin.exoplayer2.k.l;
import com.applovin.exoplayer2.l.a;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;

public final class z
implements i {
    private final i a;
    private long b;
    private Uri c;
    private Map<String, List<String>> d;

    public z(i i2) {
        this.a = a.b(i2);
        this.c = Uri.EMPTY;
        this.d = Collections.emptyMap();
    }

    public int a(byte[] arrby, int n2, int n3) throws IOException {
        int n4 = this.a.a(arrby, n2, n3);
        if (n4 != -1) {
            this.b += (long)n4;
        }
        return n4;
    }

    public long a(l l2) throws IOException {
        this.c = l2.a;
        this.d = Collections.emptyMap();
        long l3 = this.a.a(l2);
        this.c = a.b(this.a());
        this.d = this.b();
        return l3;
    }

    public Uri a() {
        return this.a.a();
    }

    public void a(aa aa2) {
        a.b(aa2);
        this.a.a(aa2);
    }

    public Map<String, List<String>> b() {
        return this.a.b();
    }

    public void c() throws IOException {
        this.a.c();
    }

    public long d() {
        return this.b;
    }

    public Uri e() {
        return this.c;
    }

    public Map<String, List<String>> f() {
        return this.d;
    }
}

