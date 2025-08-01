/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.io.EOFException
 *  java.io.IOException
 *  java.lang.AssertionError
 *  java.lang.CloneNotSupportedException
 *  java.lang.Cloneable
 *  java.lang.IllegalAccessError
 *  java.lang.IllegalArgumentException
 *  java.lang.IllegalStateException
 *  java.lang.Integer
 *  java.lang.Long
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.nio.ByteBuffer
 *  java.nio.channels.ByteChannel
 *  java.nio.charset.Charset
 */
package com.bytedance.sdk.component.b.a.b;

import com.bytedance.sdk.component.b.a.b.b;
import com.bytedance.sdk.component.b.a.b.c;
import com.bytedance.sdk.component.b.a.b.d;
import com.bytedance.sdk.component.b.a.b.e;
import com.bytedance.sdk.component.b.a.b.f;
import com.bytedance.sdk.component.b.a.b.g;
import com.bytedance.sdk.component.b.a.b.i;
import java.io.EOFException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;

public final class a
implements b,
c,
Cloneable,
ByteChannel {
    private static final byte[] c = new byte[]{48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 97, 98, 99, 100, 101, 102};
    e a;
    long b;

    public int a(byte[] arrby, int n2, int n3) {
        i.a(arrby.length, (long)n2, (long)n3);
        e e2 = this.a;
        if (e2 == null) {
            return -1;
        }
        int n4 = Math.min((int)n3, (int)(e2.c - e2.b));
        System.arraycopy((Object)e2.a, (int)e2.b, (Object)arrby, (int)n2, (int)n4);
        e2.b = n4 + e2.b;
        this.b -= (long)n4;
        if (e2.b == e2.c) {
            this.a = e2.b();
            f.a(e2);
        }
        return n4;
    }

    public a a(int n2) {
        if (n2 < 128) {
            this.b(n2);
            return this;
        }
        if (n2 < 2048) {
            this.b(192 | n2 >> 6);
            this.b(128 | n2 & 63);
            return this;
        }
        if (n2 < 65536) {
            if (n2 >= 55296 && n2 <= 57343) {
                this.b(63);
                return this;
            }
            this.b(224 | n2 >> 12);
            this.b(128 | 63 & n2 >> 6);
            this.b(128 | n2 & 63);
            return this;
        }
        if (n2 <= 1114111) {
            this.b(240 | n2 >> 18);
            this.b(128 | 63 & n2 >> 12);
            this.b(128 | 63 & n2 >> 6);
            this.b(128 | n2 & 63);
            return this;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Unexpected code point: ");
        stringBuilder.append(Integer.toHexString((int)n2));
        throw new IllegalArgumentException(stringBuilder.toString());
    }

    public a a(String string) {
        return this.a(string, 0, string.length());
    }

    /*
     * Enabled aggressive block sorting
     */
    public a a(String string, int n2, int n3) {
        if (string == null) {
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException("string == null");
            throw illegalArgumentException;
        }
        if (n2 < 0) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("beginIndex < 0: ");
            stringBuilder.append(n2);
            throw new IllegalArgumentException(stringBuilder.toString());
        }
        if (n3 < n2) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("endIndex < beginIndex: ");
            stringBuilder.append(n3);
            stringBuilder.append(" < ");
            stringBuilder.append(n2);
            throw new IllegalArgumentException(stringBuilder.toString());
        }
        if (n3 > string.length()) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("endIndex > string.length: ");
            stringBuilder.append(n3);
            stringBuilder.append(" > ");
            stringBuilder.append(string.length());
            throw new IllegalArgumentException(stringBuilder.toString());
        }
        while (n2 < n3) {
            int n4;
            char c2;
            e e2;
            int n5;
            int n6;
            char c3 = string.charAt(n2);
            if (c3 < '') {
                e2 = this.c(1);
                byte[] arrby = e2.a;
                n4 = e2.c - n2;
                n5 = Math.min((int)n3, (int)(8192 - n4));
                n6 = n2 + 1;
                arrby[n2 + n4] = (byte)c3;
            } else {
                if (c3 < '\u0800') {
                    this.b(192 | c3 >> 6);
                    this.b(128 | c3 & 63);
                } else {
                    if (c3 >= '\ud800' && c3 <= '\udfff') {
                        int n7 = n2 + 1;
                        char c4 = n7 < n3 ? string.charAt(n7) : (char)'\u0000';
                        if (c3 <= '\udbff' && c4 >= '\udc00' && c4 <= '\udfff') {
                            int n8 = 65536 + ((c3 & -55297) << 10 | -56321 & c4);
                            this.b(240 | n8 >> 18);
                            this.b(128 | 63 & n8 >> 12);
                            this.b(128 | 63 & n8 >> 6);
                            this.b(128 | n8 & 63);
                            n2 += 2;
                            continue;
                        }
                        this.b(63);
                        n2 = n7;
                        continue;
                    }
                    this.b(224 | c3 >> 12);
                    this.b(128 | 63 & c3 >> 6);
                    this.b(128 | c3 & 63);
                }
                ++n2;
                continue;
            }
            while (n6 < n5 && (c2 = string.charAt(n6)) < '') {
                int n9 = n6 + 1;
                arrby[n6 + n4] = (byte)c2;
                n6 = n9;
            }
            int n10 = n4 + n6 - e2.c;
            e2.c = n10 + e2.c;
            this.b += (long)n10;
            n2 = n6;
        }
        return this;
    }

    public a a(String string, int n2, int n3, Charset charset) {
        if (string != null) {
            if (n2 >= 0) {
                if (n3 >= n2) {
                    if (n3 <= string.length()) {
                        if (charset != null) {
                            if (charset.equals((Object)i.a)) {
                                return this.a(string, n2, n3);
                            }
                            byte[] arrby = string.substring(n2, n3).getBytes(charset);
                            return this.b(arrby, 0, arrby.length);
                        }
                        throw new IllegalArgumentException("charset == null");
                    }
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("endIndex > string.length: ");
                    stringBuilder.append(n3);
                    stringBuilder.append(" > ");
                    stringBuilder.append(string.length());
                    throw new IllegalArgumentException(stringBuilder.toString());
                }
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("endIndex < beginIndex: ");
                stringBuilder.append(n3);
                stringBuilder.append(" < ");
                stringBuilder.append(n2);
                throw new IllegalArgumentException(stringBuilder.toString());
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("beginIndex < 0: ");
            stringBuilder.append(n2);
            throw new IllegalAccessError(stringBuilder.toString());
        }
        throw new IllegalArgumentException("string == null");
    }

    public String a(long l2, Charset charset) throws EOFException {
        i.a(this.b, 0L, l2);
        if (charset != null) {
            if (l2 <= Integer.MAX_VALUE) {
                if (l2 == 0L) {
                    return "";
                }
                e e2 = this.a;
                if (l2 + (long)e2.b > (long)e2.c) {
                    return new String(this.a(l2), charset);
                }
                String string = new String(e2.a, e2.b, (int)l2, charset);
                e2.b = (int)(l2 + (long)e2.b);
                this.b -= l2;
                if (e2.b == e2.c) {
                    this.a = e2.b();
                    f.a(e2);
                }
                return string;
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("byteCount > Integer.MAX_VALUE: ");
            stringBuilder.append(l2);
            throw new IllegalArgumentException(stringBuilder.toString());
        }
        throw new IllegalArgumentException("charset == null");
    }

    public void a(byte[] arrby) throws EOFException {
        int n2;
        for (int i2 = 0; i2 < arrby.length; i2 += n2) {
            n2 = this.a(arrby, i2, arrby.length - i2);
            if (n2 != -1) {
                continue;
            }
            throw new EOFException();
        }
    }

    public boolean a() {
        return this.b == 0L;
    }

    public byte[] a(long l2) throws EOFException {
        i.a(this.b, 0L, l2);
        if (l2 <= Integer.MAX_VALUE) {
            byte[] arrby = new byte[(int)l2];
            this.a(arrby);
            return arrby;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("byteCount > Integer.MAX_VALUE: ");
        stringBuilder.append(l2);
        throw new IllegalArgumentException(stringBuilder.toString());
    }

    public byte b() {
        if (this.b != 0L) {
            e e2 = this.a;
            int n2 = e2.b;
            int n3 = e2.c;
            byte[] arrby = e2.a;
            int n4 = n2 + 1;
            byte by = arrby[n2];
            --this.b;
            if (n4 == n3) {
                this.a = e2.b();
                f.a(e2);
                return by;
            }
            e2.b = n4;
            return by;
        }
        throw new IllegalStateException("size == 0");
    }

    public a b(int n2) {
        e e2 = this.c(1);
        byte[] arrby = e2.a;
        int n3 = e2.c;
        e2.c = n3 + 1;
        arrby[n3] = (byte)n2;
        this.b = 1L + this.b;
        return this;
    }

    public a b(long l2) {
        if (l2 == 0L) {
            return this.b(48);
        }
        int n2 = 1 + Long.numberOfTrailingZeros((long)Long.highestOneBit((long)l2)) / 4;
        e e2 = this.c(n2);
        byte[] arrby = e2.a;
        int n3 = e2.c;
        for (int i2 = -1 + (n2 + e2.c); i2 >= n3; --i2) {
            arrby[i2] = c[(int)(15L & l2)];
            l2 >>>= 4;
        }
        e2.c = n2 + e2.c;
        this.b += (long)n2;
        return this;
    }

    public a b(byte[] arrby, int n2, int n3) {
        IllegalArgumentException illegalArgumentException;
        if (arrby != null) {
            long l2 = arrby.length;
            long l3 = n2;
            long l4 = n3;
            i.a(l2, l3, l4);
            int n4 = n3 + n2;
            while (n2 < n4) {
                e e2 = this.c(1);
                int n5 = Math.min((int)(n4 - n2), (int)(8192 - e2.c));
                System.arraycopy((Object)arrby, (int)n2, (Object)e2.a, (int)e2.c, (int)n5);
                n2 += n5;
                e2.c = n5 + e2.c;
            }
            this.b = l4 + this.b;
            return this;
        }
        illegalArgumentException = new IllegalArgumentException("source == null");
        throw illegalArgumentException;
    }

    e c(int n2) {
        if (n2 >= 1 && n2 <= 8192) {
            e e2 = this.a;
            if (e2 == null) {
                e e3;
                this.a = e3 = f.a();
                e3.g = e3;
                e3.f = e3;
                return e3;
            }
            e e4 = e2.g;
            if (n2 + e4.c > 8192 || !e4.e) {
                e4 = e4.a(f.a());
            }
            return e4;
        }
        throw new IllegalArgumentException();
    }

    public String c() {
        try {
            String string = this.a(this.b, i.a);
            return string;
        }
        catch (EOFException eOFException) {
            throw new AssertionError((Object)eOFException);
        }
    }

    public /* synthetic */ Object clone() throws CloneNotSupportedException {
        return this.d();
    }

    public void close() {
    }

    public a d() {
        e e2;
        a a2 = new a();
        if (this.b == 0L) {
            return a2;
        }
        a2.a = e2 = this.a.a();
        e2.g = e2;
        e2.f = e2;
        e e3 = this.a;
        while ((e3 = e3.f) != this.a) {
            a2.a.g.a(e3.a());
        }
        a2.b = this.b;
        return a2;
    }

    public final d d(int n2) {
        if (n2 == 0) {
            return d.c;
        }
        return new g(this, n2);
    }

    public final d e() {
        long l2 = this.b;
        if (l2 <= Integer.MAX_VALUE) {
            return this.d((int)l2);
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("size > Integer.MAX_VALUE: ");
        stringBuilder.append(this.b);
        throw new IllegalArgumentException(stringBuilder.toString());
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof a)) {
            return false;
        }
        a a2 = (a)object;
        long l2 = this.b;
        if (l2 != a2.b) {
            return false;
        }
        long l3 = 0L;
        if (l2 == l3) {
            return true;
        }
        e e2 = this.a;
        e e3 = a2.a;
        int n2 = e2.b;
        int n3 = e3.b;
        while (l3 < this.b) {
            long l4 = Math.min((int)(e2.c - n2), (int)(e3.c - n3));
            int n4 = 0;
            while ((long)n4 < l4) {
                byte[] arrby = e2.a;
                int n5 = n2 + 1;
                byte by = arrby[n2];
                byte[] arrby2 = e3.a;
                int n6 = n3 + 1;
                if (by != arrby2[n3]) {
                    return false;
                }
                ++n4;
                n2 = n5;
                n3 = n6;
            }
            if (n2 == e2.c) {
                e2 = e2.f;
                n2 = e2.b;
            }
            if (n3 == e3.c) {
                e3 = e3.f;
                n3 = e3.b;
            }
            l3 += l4;
        }
        return true;
    }

    public void flush() {
    }

    public int hashCode() {
        e e2 = this.a;
        if (e2 == null) {
            return 0;
        }
        int n2 = 1;
        do {
            int n3 = e2.c;
            for (int i2 = e2.b; i2 < n3; ++i2) {
                n2 = n2 * 31 + e2.a[i2];
            }
        } while ((e2 = e2.f) != this.a);
        return n2;
    }

    public boolean isOpen() {
        return true;
    }

    public int read(ByteBuffer byteBuffer) throws IOException {
        e e2 = this.a;
        if (e2 == null) {
            return -1;
        }
        int n2 = Math.min((int)byteBuffer.remaining(), (int)(e2.c - e2.b));
        byteBuffer.put(e2.a, e2.b, n2);
        e2.b = n2 + e2.b;
        this.b -= (long)n2;
        if (e2.b == e2.c) {
            this.a = e2.b();
            f.a(e2);
        }
        return n2;
    }

    public String toString() {
        return this.e().toString();
    }

    public int write(ByteBuffer byteBuffer) throws IOException {
        IllegalArgumentException illegalArgumentException;
        if (byteBuffer != null) {
            int n2;
            int n3;
            for (int i2 = n3 = byteBuffer.remaining(); i2 > 0; i2 -= n2) {
                e e2 = this.c(1);
                n2 = Math.min((int)i2, (int)(8192 - e2.c));
                byteBuffer.get(e2.a, e2.c, n2);
                e2.c = n2 + e2.c;
            }
            this.b += (long)n3;
            return n3;
        }
        illegalArgumentException = new IllegalArgumentException("source == null");
        throw illegalArgumentException;
    }
}

