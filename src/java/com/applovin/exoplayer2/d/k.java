/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.media.MediaDrmException
 *  com.applovin.exoplayer2.c.b
 *  java.lang.IllegalStateException
 *  java.lang.Object
 *  java.lang.String
 *  java.util.HashMap
 *  java.util.List
 *  java.util.Map
 */
package com.applovin.exoplayer2.d;

import android.media.MediaDrmException;
import com.applovin.exoplayer2.c.b;
import com.applovin.exoplayer2.d.e;
import com.applovin.exoplayer2.d.m;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class k
implements m {
    @Override
    public m.a a(byte[] arrby, List<e.a> list, int n2, HashMap<String, String> hashMap) {
        throw new IllegalStateException();
    }

    @Override
    public void a(m.b b2) {
    }

    @Override
    public void a(byte[] arrby) {
    }

    @Override
    public boolean a(byte[] arrby, String string) {
        throw new IllegalStateException();
    }

    @Override
    public byte[] a() throws MediaDrmException {
        throw new MediaDrmException("Attempting to open a session using a dummy ExoMediaDrm.");
    }

    @Override
    public byte[] a(byte[] arrby, byte[] arrby2) {
        throw new IllegalStateException();
    }

    @Override
    public m.d b() {
        throw new IllegalStateException();
    }

    @Override
    public void b(byte[] arrby) {
        throw new IllegalStateException();
    }

    @Override
    public void b(byte[] arrby, byte[] arrby2) {
        throw new IllegalStateException();
    }

    @Override
    public Map<String, String> c(byte[] arrby) {
        throw new IllegalStateException();
    }

    @Override
    public void c() {
    }

    @Override
    public int d() {
        return 1;
    }

    @Override
    public b d(byte[] arrby) {
        throw new IllegalStateException();
    }
}

