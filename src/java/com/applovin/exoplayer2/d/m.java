/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.media.DeniedByServerException
 *  android.media.MediaCryptoException
 *  android.media.MediaDrmException
 *  android.media.NotProvisionedException
 *  com.applovin.exoplayer2.c.b
 *  java.lang.Object
 *  java.lang.String
 *  java.util.HashMap
 *  java.util.List
 *  java.util.Map
 *  java.util.UUID
 */
package com.applovin.exoplayer2.d;

import android.media.DeniedByServerException;
import android.media.MediaCryptoException;
import android.media.MediaDrmException;
import android.media.NotProvisionedException;
import com.applovin.exoplayer2.d.e;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public interface m {
    public a a(byte[] var1, List<e.a> var2, int var3, HashMap<String, String> var4) throws NotProvisionedException;

    public void a(b var1);

    public void a(byte[] var1);

    public boolean a(byte[] var1, String var2);

    public byte[] a() throws MediaDrmException;

    public byte[] a(byte[] var1, byte[] var2) throws NotProvisionedException, DeniedByServerException;

    public d b();

    public void b(byte[] var1) throws DeniedByServerException;

    public void b(byte[] var1, byte[] var2);

    public Map<String, String> c(byte[] var1);

    public void c();

    public int d();

    public com.applovin.exoplayer2.c.b d(byte[] var1) throws MediaCryptoException;

    public static final class a {
        private final byte[] a;
        private final String b;
        private final int c;

        public a(byte[] arrby, String string, int n2) {
            this.a = arrby;
            this.b = string;
            this.c = n2;
        }

        public byte[] a() {
            return this.a;
        }

        public String b() {
            return this.b;
        }
    }

    public static interface b {
        public void a(m var1, byte[] var2, int var3, int var4, byte[] var5);
    }

    public static interface c {
        public m acquireExoMediaDrm(UUID var1);
    }

    public static final class d {
        private final byte[] a;
        private final String b;

        public d(byte[] arrby, String string) {
            this.a = arrby;
            this.b = string;
        }

        public byte[] a() {
            return this.a;
        }

        public String b() {
            return this.b;
        }
    }

}

