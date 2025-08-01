/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.exoplayer2.common.base.Predicate
 *  java.io.IOException
 *  java.io.InterruptedIOException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.net.SocketTimeoutException
 *  java.util.Collections
 *  java.util.HashMap
 *  java.util.List
 *  java.util.Map
 */
package com.applovin.exoplayer2.k;

import com.applovin.exoplayer2.common.base.Ascii;
import com.applovin.exoplayer2.common.base.Predicate;
import com.applovin.exoplayer2.k.i;
import com.applovin.exoplayer2.k.j;
import com.applovin.exoplayer2.k.l;
import com.applovin.exoplayer2.k.t$$ExternalSyntheticLambda0;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public interface t
extends i {
    public static final Predicate<String> a = t$$ExternalSyntheticLambda0.INSTANCE;

    public static final class a
    extends c {
        public a(IOException iOException, l l2) {
            super("Cleartext HTTP traffic not permitted. See https://exoplayer.dev/issues/cleartext-not-permitted", iOException, l2, 2007, 1);
        }
    }

    public static interface b
    extends i.a {
        @Override
        public /* synthetic */ i a();

        public t c();
    }

    public static class c
    extends j {
        public final l b;
        public final int c;

        public c(l l2, int n2, int n3) {
            super(c.a(n2, n3));
            this.b = l2;
            this.c = n3;
        }

        public c(IOException iOException, l l2, int n2, int n3) {
            super((Throwable)iOException, c.a(n2, n3));
            this.b = l2;
            this.c = n3;
        }

        public c(String string2, l l2, int n2, int n3) {
            super(string2, c.a(n2, n3));
            this.b = l2;
            this.c = n3;
        }

        public c(String string2, IOException iOException, l l2, int n2, int n3) {
            super(string2, (Throwable)iOException, c.a(n2, n3));
            this.b = l2;
            this.c = n3;
        }

        private static int a(int n2, int n3) {
            if (n2 == 2000 && n3 == 1) {
                n2 = 2001;
            }
            return n2;
        }

        public static c a(IOException iOException, l l2, int n2) {
            String string2 = iOException.getMessage();
            int n3 = iOException instanceof SocketTimeoutException ? 2002 : (iOException instanceof InterruptedIOException ? 1004 : (string2 != null && Ascii.toLowerCase(string2).matches("cleartext.*not permitted.*") ? 2007 : 2001));
            if (n3 == 2007) {
                return new a(iOException, l2);
            }
            return new c(iOException, l2, n3, n2);
        }
    }

    public static final class d
    extends c {
        public final String d;

        public d(String string2, l l2) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Invalid content type: ");
            stringBuilder.append(string2);
            super(stringBuilder.toString(), l2, 2003, 1);
            this.d = string2;
        }
    }

    public static final class e
    extends c {
        public final int d;
        public final String e;
        public final Map<String, List<String>> f;
        public final byte[] g;

        public e(int n2, String string2, IOException iOException, Map<String, List<String>> map, l l2, byte[] arrby) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Response code: ");
            stringBuilder.append(n2);
            super(stringBuilder.toString(), iOException, l2, 2004, 1);
            this.d = n2;
            this.e = string2;
            this.f = map;
            this.g = arrby;
        }
    }

    public static final class f {
        private final Map<String, String> a = new HashMap();
        private Map<String, String> b;

        public Map<String, String> a() {
            f f2 = this;
            synchronized (f2) {
                if (this.b == null) {
                    this.b = Collections.unmodifiableMap((Map)new HashMap(this.a));
                }
                Map<String, String> map = this.b;
                return map;
            }
        }
    }

}

