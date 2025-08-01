/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Build
 *  android.os.Build$VERSION
 *  java.lang.IllegalArgumentException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.System
 *  java.nio.charset.Charset
 *  java.nio.charset.StandardCharsets
 */
package com.mbridge.msdk.foundation.tools;

import android.os.Build;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

public final class m {
    public byte[] a;
    public int b;
    private char[] c = null;

    public m(int n2) {
        this(new byte[n2], 0);
    }

    public m(byte[] arrby) {
        this(arrby, 0);
    }

    public m(byte[] arrby, int n2) {
        this.a = arrby;
        this.b = n2;
    }

    /*
     * Enabled aggressive block sorting
     */
    public static int b(String string) {
        int n2 = string.length();
        int n3 = 0;
        int n4 = 0;
        while (n3 < n2) {
            int n5 = n3 + 1;
            char c2 = string.charAt(n3);
            n4 = c2 < '' ? ++n4 : (c2 < '\u0800' ? (n4 += 2) : (c2 >= '\ud800' && c2 <= '\udfff' ? (n4 += 4) : (n4 += 3)));
            n3 = ++n5;
        }
        return n4;
    }

    private long c(int n2) {
        byte[] arrby = this.a;
        int n3 = n2 + 1;
        long l2 = 255L & (long)arrby[n2];
        int n4 = n3 + 1;
        long l3 = l2 | (255L & (long)arrby[n3]) << 8;
        int n5 = n4 + 1;
        long l4 = l3 | (255L & (long)arrby[n4]) << 16;
        int n6 = n5 + 1;
        long l5 = l4 | (255L & (long)arrby[n5]) << 24;
        int n7 = n6 + 1;
        long l6 = l5 | (255L & (long)arrby[n6]) << 32;
        int n8 = n7 + 1;
        long l7 = l6 | (255L & (long)arrby[n7]) << 40;
        int n9 = n8 + 1;
        return l7 | (255L & (long)arrby[n8]) << 48 | (long)arrby[n9] << 56;
    }

    public final byte a() {
        byte[] arrby = this.a;
        int n2 = this.b;
        this.b = n2 + 1;
        return arrby[n2];
    }

    public final void a(byte by) {
        byte[] arrby = this.a;
        int n2 = this.b;
        this.b = n2 + 1;
        arrby[n2] = by;
    }

    public final void a(int n2) {
        int n3;
        int n4;
        int n5;
        byte[] arrby = this.a;
        int n6 = this.b;
        this.b = n4 = n6 + 1;
        arrby[n6] = (byte)n2;
        this.b = n3 = n4 + 1;
        arrby[n4] = (byte)(n2 >> 8);
        this.b = n5 = n3 + 1;
        arrby[n3] = (byte)(n2 >> 16);
        this.b = n5 + 1;
        arrby[n5] = (byte)(n2 >> 24);
    }

    public final void a(int n2, int n3) {
        byte[] arrby = this.a;
        int n4 = n2 + 1;
        arrby[n2] = (byte)n3;
        int n5 = n4 + 1;
        arrby[n4] = (byte)(n3 >> 8);
        int n6 = n5 + 1;
        arrby[n5] = (byte)(n3 >> 16);
        arrby[n6] = (byte)(n3 >> 24);
    }

    public final void a(int n2, long l2) {
        byte[] arrby = this.a;
        int n3 = n2 + 1;
        arrby[n2] = (byte)l2;
        int n4 = n3 + 1;
        arrby[n3] = (byte)(l2 >> 8);
        int n5 = n4 + 1;
        arrby[n4] = (byte)(l2 >> 16);
        int n6 = n5 + 1;
        arrby[n5] = (byte)(l2 >> 24);
        int n7 = n6 + 1;
        arrby[n6] = (byte)(l2 >> 32);
        int n8 = n7 + 1;
        arrby[n7] = (byte)(l2 >> 40);
        int n9 = n8 + 1;
        arrby[n8] = (byte)(l2 >> 48);
        arrby[n9] = (byte)(l2 >> 56);
    }

    public final void a(long l2) {
        this.a(this.b, l2);
        this.b = 8 + this.b;
    }

    public final void a(String string) {
        if (string != null && !string.isEmpty()) {
            byte[] arrby = this.a;
            int n2 = this.b;
            int n3 = 0;
            int n4 = string.length();
            while (n3 < n4) {
                int n5 = n3 + 1;
                char c2 = string.charAt(n3);
                if (c2 < '') {
                    int n6 = n2 + 1;
                    arrby[n2] = (byte)c2;
                    n3 = n5;
                    n2 = n6;
                    continue;
                }
                if (c2 < '\u0800') {
                    int n7 = n2 + 1;
                    arrby[n2] = (byte)(192 | c2 >>> 6);
                    n2 = n7 + 1;
                    arrby[n7] = (byte)(128 | c2 & 63);
                    n3 = n5;
                    continue;
                }
                if (c2 >= '\ud800' && c2 <= '\udfff') {
                    int n8 = n5 + 1;
                    int n9 = -56613888 + (string.charAt(n5) + (c2 << 10));
                    int n10 = n2 + 1;
                    arrby[n2] = (byte)(240 | n9 >>> 18);
                    int n11 = n10 + 1;
                    arrby[n10] = (byte)(128 | 63 & n9 >>> 12);
                    int n12 = n11 + 1;
                    arrby[n11] = (byte)(128 | 63 & n9 >>> 6);
                    n2 = n12 + 1;
                    arrby[n12] = (byte)(128 | n9 & 63);
                    n3 = n8;
                    continue;
                }
                int n13 = n2 + 1;
                arrby[n2] = (byte)(224 | c2 >>> 12);
                int n14 = n13 + 1;
                arrby[n13] = (byte)(128 | 63 & c2 >>> 6);
                int n15 = n14 + 1;
                arrby[n14] = (byte)(128 | c2 & 63);
                n3 = n5;
                n2 = n15;
            }
            this.b = n2;
        }
    }

    public final void a(short s2) {
        int n2;
        byte[] arrby = this.a;
        int n3 = this.b;
        this.b = n2 = n3 + 1;
        arrby[n3] = (byte)s2;
        this.b = n2 + 1;
        arrby[n2] = (byte)(s2 >> 8);
    }

    public final void a(byte[] arrby) {
        int n2 = arrby.length;
        if (n2 > 0) {
            System.arraycopy((Object)arrby, (int)0, (Object)this.a, (int)this.b, (int)n2);
            this.b = n2 + this.b;
        }
    }

    final long b(int n2, int n3) {
        long l2 = 0L;
        if (n3 <= 0) {
            return l2;
        }
        int n4 = n3 >> 3;
        int n5 = n3 & 7;
        int n6 = 0;
        int n7 = n2;
        for (int i2 = 0; i2 < n4; ++i2) {
            l2 ^= this.c(n7);
            n7 += 8;
        }
        int n8 = n5 << 3;
        while (n6 < n8) {
            byte[] arrby = this.a;
            int n9 = n7 + 1;
            l2 ^= (255L & (long)arrby[n7]) << n6;
            n6 += 8;
            n7 = n9;
        }
        int n10 = (n2 & 7) << 3;
        return l2 << n10 | l2 >>> 64 - n10;
    }

    public final String b(int n2) {
        IllegalArgumentException illegalArgumentException;
        block14 : {
            String string;
            block13 : {
                block12 : {
                    if (n2 < 0) {
                        return null;
                    }
                    if (n2 == 0) {
                        return "";
                    }
                    if (n2 <= 2048) break block12;
                    string = Build.VERSION.SDK_INT >= 19 ? new String(this.a, this.b, n2, StandardCharsets.UTF_8) : new String(this.a, this.b, n2);
                    break block13;
                }
                char[] arrc = this.c;
                if (arrc == null) {
                    this.c = n2 <= 256 ? new char[256] : new char[2048];
                } else if (arrc.length < n2) {
                    this.c = new char[2048];
                }
                char[] arrc2 = this.c;
                byte[] arrby = this.a;
                int n3 = this.b;
                int n4 = n3 + n2;
                int n5 = 0;
                while (n3 < n4) {
                    int n6 = n3 + 1;
                    byte by = arrby[n3];
                    if (by > 0) {
                        int n7 = n5 + 1;
                        arrc2[n5] = (char)by;
                        n3 = n6;
                        n5 = n7;
                        continue;
                    }
                    if (by < -32) {
                        int n8 = n6 + 1;
                        byte by2 = arrby[n6];
                        int n9 = n5 + 1;
                        arrc2[n5] = (char)((by & 31) << 6 | by2 & 63);
                        n3 = n8;
                        n5 = n9;
                        continue;
                    }
                    if (by < -16) {
                        int n10 = n6 + 1;
                        byte by3 = arrby[n6];
                        int n11 = n10 + 1;
                        byte by4 = arrby[n10];
                        int n12 = n5 + 1;
                        arrc2[n5] = (char)((by & 15) << 12 | (by3 & 63) << 6 | by4 & 63);
                        n3 = n11;
                        n5 = n12;
                        continue;
                    }
                    int n13 = n6 + 1;
                    byte by5 = arrby[n6];
                    int n14 = n13 + 1;
                    byte by6 = arrby[n13];
                    int n15 = n14 + 1;
                    byte by7 = arrby[n14];
                    int n16 = (by & 7) << 18 | (by5 & 63) << 12 | (by6 & 63) << 6 | by7 & 63;
                    int n17 = n5 + 1;
                    arrc2[n5] = (char)(55232 + (n16 >>> 10));
                    n5 = n17 + 1;
                    arrc2[n17] = (char)(56320 + (n16 & 1023));
                    n3 = n15;
                }
                if (n3 > n4) break block14;
                string = new String(arrc2, 0, n5);
            }
            this.b = n2 + this.b;
            return string;
        }
        illegalArgumentException = new IllegalArgumentException("Invalid String");
        throw illegalArgumentException;
    }

    public final short b() {
        int n2;
        byte[] arrby = this.a;
        int n3 = this.b;
        this.b = n2 = n3 + 1;
        int n4 = 255 & arrby[n3];
        this.b = n2 + 1;
        return (short)(n4 | arrby[n2] << 8);
    }

    public final int c() {
        int n2;
        int n3;
        int n4;
        byte[] arrby = this.a;
        int n5 = this.b;
        this.b = n4 = n5 + 1;
        int n6 = 255 & arrby[n5];
        this.b = n2 = n4 + 1;
        int n7 = n6 | (255 & arrby[n4]) << 8;
        this.b = n3 = n2 + 1;
        int n8 = n7 | (255 & arrby[n2]) << 16;
        this.b = n3 + 1;
        return n8 | arrby[n3] << 24;
    }

    public final long d() {
        long l2 = this.c(this.b);
        this.b = 8 + this.b;
        return l2;
    }
}

