/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.net.Uri
 *  android.system.ErrnoException
 *  android.system.OsConstants
 *  android.text.TextUtils
 *  com.applovin.exoplayer2.k.e
 *  com.applovin.exoplayer2.k.j
 *  java.io.FileNotFoundException
 *  java.io.IOException
 *  java.io.RandomAccessFile
 *  java.lang.CharSequence
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.RuntimeException
 *  java.lang.SecurityException
 *  java.lang.String
 *  java.lang.Throwable
 */
package com.applovin.exoplayer2.k;

import android.net.Uri;
import android.system.ErrnoException;
import android.system.OsConstants;
import android.text.TextUtils;
import com.applovin.exoplayer2.k.e;
import com.applovin.exoplayer2.k.j;
import com.applovin.exoplayer2.k.l;
import com.applovin.exoplayer2.l.ai;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;

public final class s
extends e {
    private RandomAccessFile a;
    private Uri b;
    private long c;
    private boolean d;

    public s() {
        super(false);
    }

    private static RandomAccessFile a(Uri uri) throws b {
        int n2 = 2006;
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(com.applovin.exoplayer2.l.a.b(uri.getPath()), "r");
            return randomAccessFile;
        }
        catch (RuntimeException runtimeException) {
            throw new b(runtimeException, 2000);
        }
        catch (SecurityException securityException) {
            throw new b(securityException, n2);
        }
        catch (FileNotFoundException fileNotFoundException) {
            if (TextUtils.isEmpty((CharSequence)uri.getQuery()) && TextUtils.isEmpty((CharSequence)uri.getFragment())) {
                if (ai.a < 21 || !a.b(fileNotFoundException.getCause())) {
                    n2 = 2005;
                }
                throw new b(fileNotFoundException, n2);
            }
            Object[] arrobject = new Object[]{uri.getPath(), uri.getQuery(), uri.getFragment()};
            throw new b(String.format((String)"uri has query and/or fragment, which are not supported. Did you call Uri.parse() on a string containing '?' or '#'? Use Uri.fromFile(new File(path)) to avoid this. path=%s,query=%s,fragment=%s", (Object[])arrobject), fileNotFoundException, 1004);
        }
    }

    public int a(byte[] arrby, int n2, int n3) throws b {
        int n4;
        block4 : {
            if (n3 == 0) {
                return 0;
            }
            if (this.c == 0L) {
                return -1;
            }
            try {
                n4 = ai.a(this.a).read(arrby, n2, (int)Math.min((long)this.c, (long)n3));
                if (n4 <= 0) break block4;
            }
            catch (IOException iOException) {
                throw new b(iOException, 2000);
            }
            this.c -= (long)n4;
            this.a(n4);
        }
        return n4;
    }

    public long a(l l2) throws b {
        block2 : {
            RandomAccessFile randomAccessFile;
            Uri uri;
            this.b = uri = l2.a;
            this.b(l2);
            this.a = randomAccessFile = s.a(uri);
            try {
                randomAccessFile.seek(l2.g);
                long l3 = l2.h == -1L ? this.a.length() - l2.g : l2.h;
                this.c = l3;
                if (l3 < 0L) break block2;
            }
            catch (IOException iOException) {
                throw new b(iOException, 2000);
            }
            this.d = true;
            this.c(l2);
            return this.c;
        }
        throw new b(null, null, 2008);
    }

    public Uri a() {
        return this.b;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    public void c() throws b {
        Throwable throwable2222;
        block4 : {
            this.b = null;
            RandomAccessFile randomAccessFile = this.a;
            if (randomAccessFile == null) break block4;
            randomAccessFile.close();
        }
        this.a = null;
        if (!this.d) return;
        this.d = false;
        this.d();
        return;
        {
            catch (Throwable throwable2222) {
            }
            catch (IOException iOException) {}
            {
                throw new b(iOException, 2000);
            }
        }
        this.a = null;
        if (!this.d) throw throwable2222;
        this.d = false;
        this.d();
        throw throwable2222;
    }

    private static final class a {
        private static boolean b(Throwable throwable) {
            return throwable instanceof ErrnoException && ((ErrnoException)throwable).errno == OsConstants.EACCES;
        }
    }

    public static class b
    extends j {
        public b(String string, Throwable throwable, int n2) {
            super(string, throwable, n2);
        }

        public b(Throwable throwable, int n2) {
            super(throwable, n2);
        }
    }

}

