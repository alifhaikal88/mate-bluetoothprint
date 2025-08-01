/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.bykv.vk.openvk.preload.a.d.a
 *  com.bykv.vk.openvk.preload.a.d.b
 *  com.bykv.vk.openvk.preload.a.d.c
 *  com.bykv.vk.openvk.preload.a.d.d
 *  com.bykv.vk.openvk.preload.a.k
 *  com.bykv.vk.openvk.preload.a.l
 *  com.bykv.vk.openvk.preload.a.m
 *  com.bykv.vk.openvk.preload.a.o
 *  com.bykv.vk.openvk.preload.a.r
 *  com.bykv.vk.openvk.preload.a.t
 *  java.io.EOFException
 *  java.io.IOException
 *  java.io.Writer
 *  java.lang.Appendable
 *  java.lang.CharSequence
 *  java.lang.NumberFormatException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 */
package com.bykv.vk.openvk.preload.a.b;

import com.bykv.vk.openvk.preload.a.b.a.n;
import com.bykv.vk.openvk.preload.a.d.b;
import com.bykv.vk.openvk.preload.a.d.c;
import com.bykv.vk.openvk.preload.a.d.d;
import com.bykv.vk.openvk.preload.a.l;
import com.bykv.vk.openvk.preload.a.m;
import com.bykv.vk.openvk.preload.a.o;
import com.bykv.vk.openvk.preload.a.r;
import com.bykv.vk.openvk.preload.a.t;
import java.io.EOFException;
import java.io.IOException;
import java.io.Writer;

public final class k {
    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static com.bykv.vk.openvk.preload.a.k a(com.bykv.vk.openvk.preload.a.d.a a2) throws o {
        boolean bl;
        try {
            try {
                a2.f();
            }
            catch (EOFException eOFException) {
                bl = true;
            }
            try {
                return (com.bykv.vk.openvk.preload.a.k)n.X.a(a2);
            }
            catch (EOFException eOFException) {
                bl = false;
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new r((Throwable)numberFormatException);
        }
        catch (IOException iOException) {
            throw new l((Throwable)iOException);
        }
        catch (d d2) {
            throw new r((Throwable)d2);
        }
        if (!bl) void var1_4;
        throw new r((Throwable)var1_4);
        return m.a;
    }

    public static Writer a(Appendable appendable) {
        if (appendable instanceof Writer) {
            return (Writer)appendable;
        }
        return new a(appendable);
    }

    public static void a(com.bykv.vk.openvk.preload.a.k k2, c c2) throws IOException {
        n.X.a(c2, (Object)k2);
    }

    static final class com.bykv.vk.openvk.preload.a.b.k$a
    extends Writer {
        private final Appendable a;
        private final a b = new a();

        com.bykv.vk.openvk.preload.a.b.k$a(Appendable appendable) {
            this.a = appendable;
        }

        public final void close() {
        }

        public final void flush() {
        }

        public final void write(int n2) throws IOException {
            this.a.append((char)n2);
        }

        public final void write(char[] arrc, int n2, int n3) throws IOException {
            this.b.a = arrc;
            this.a.append((CharSequence)this.b, n2, n3 + n2);
        }

        static final class a
        implements CharSequence {
            char[] a;

            a() {
            }

            public final char charAt(int n2) {
                return this.a[n2];
            }

            public final int length() {
                return this.a.length;
            }

            public final CharSequence subSequence(int n2, int n3) {
                return new String(this.a, n2, n3 - n2);
            }
        }

    }

}

