/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.io.Serializable
 *  java.lang.CharSequence
 *  java.lang.Character
 *  java.lang.Comparable
 *  java.lang.IllegalArgumentException
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.nio.charset.Charset
 *  java.util.Arrays
 */
package com.bytedance.sdk.component.b.a.b;

import com.bytedance.sdk.component.b.a.b.i;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Arrays;

public class d
implements Serializable,
Comparable<d> {
    static final char[] a = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    public static final Charset b = Charset.forName((String)"UTF-8");
    public static final d c = d.a(new byte[0]);
    final byte[] d;
    transient int e;
    transient String f;

    d(byte[] arrby) {
        this.d = arrby;
    }

    static int a(String string, int n2) {
        int n3;
        int n4 = string.length();
        int n5 = 0;
        for (int i2 = 0; i2 < n4; i2 += Character.charCount((int)n3)) {
            if (n5 == n2) {
                return i2;
            }
            n3 = string.codePointAt(i2);
            if (Character.isISOControl((int)n3) && n3 != 10 && n3 != 13 || n3 == 65533) {
                return -1;
            }
            ++n5;
        }
        return string.length();
    }

    public static /* varargs */ d a(byte ... arrby) {
        if (arrby != null) {
            return new d((byte[])arrby.clone());
        }
        throw new IllegalArgumentException("data == null");
    }

    public byte a(int n2) {
        return this.d[n2];
    }

    public int a(d d2) {
        int n2 = this.c();
        int n3 = d2.c();
        int n4 = Math.min((int)n2, (int)n3);
        for (int i2 = 0; i2 < n4; ++i2) {
            int n5;
            int n6 = 255 & this.a(i2);
            if (n6 == (n5 = 255 & d2.a(i2))) {
                continue;
            }
            if (n6 < n5) {
                return -1;
            }
            return 1;
        }
        if (n2 == n3) {
            return 0;
        }
        if (n2 < n3) {
            return -1;
        }
        return 1;
    }

    public d a(int n2, int n3) {
        if (n2 >= 0) {
            byte[] arrby = this.d;
            if (n3 <= arrby.length) {
                int n4 = n3 - n2;
                if (n4 >= 0) {
                    if (n2 == 0 && n3 == arrby.length) {
                        return this;
                    }
                    byte[] arrby2 = new byte[n4];
                    System.arraycopy((Object)arrby, (int)n2, (Object)arrby2, (int)0, (int)n4);
                    return new d(arrby2);
                }
                throw new IllegalArgumentException("endIndex < beginIndex");
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("endIndex > length(");
            stringBuilder.append(this.d.length);
            stringBuilder.append(")");
            throw new IllegalArgumentException(stringBuilder.toString());
        }
        throw new IllegalArgumentException("beginIndex < 0");
    }

    public String a() {
        String string;
        String string2 = this.f;
        if (string2 != null) {
            return string2;
        }
        this.f = string = new String(this.d, b);
        return string;
    }

    public boolean a(int n2, d d2, int n3, int n4) {
        return d2.a(n3, this.d, n2, n4);
    }

    public boolean a(int n2, byte[] arrby, int n3, int n4) {
        byte[] arrby2;
        return n2 >= 0 && n2 <= (arrby2 = this.d).length - n4 && n3 >= 0 && n3 <= arrby.length - n4 && i.a(arrby2, n2, arrby, n3, n4);
    }

    public String b() {
        byte[] arrby = this.d;
        char[] arrc = new char[2 * arrby.length];
        int n2 = arrby.length;
        int n3 = 0;
        for (int i2 = 0; i2 < n2; ++i2) {
            byte by = arrby[i2];
            int n4 = n3 + 1;
            char[] arrc2 = a;
            arrc[n3] = arrc2[15 & by >> 4];
            n3 = n4 + 1;
            arrc[n4] = arrc2[by & 15];
        }
        return new String(arrc);
    }

    public int c() {
        return this.d.length;
    }

    public /* synthetic */ int compareTo(Object object) {
        return this.a((d)object);
    }

    public byte[] d() {
        return (byte[])this.d.clone();
    }

    public boolean equals(Object object) {
        byte[] arrby;
        d d2;
        int n2;
        if (object == this) {
            return true;
        }
        return object instanceof d && (n2 = (d2 = (d)object).c()) == (arrby = this.d).length && d2.a(0, arrby, 0, arrby.length);
    }

    public int hashCode() {
        int n2;
        int n3 = this.e;
        if (n3 != 0) {
            return n3;
        }
        this.e = n2 = Arrays.hashCode((byte[])this.d);
        return n2;
    }

    public String toString() {
        StringBuilder stringBuilder;
        if (this.d.length == 0) {
            return "[size=0]";
        }
        String string = this.a();
        int n2 = d.a(string, 64);
        if (n2 == -1) {
            if (this.d.length <= 64) {
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("[hex=");
                stringBuilder2.append(this.b());
                stringBuilder2.append("]");
                return stringBuilder2.toString();
            }
            StringBuilder stringBuilder3 = new StringBuilder();
            stringBuilder3.append("[size=");
            stringBuilder3.append(this.d.length);
            stringBuilder3.append(" hex=");
            stringBuilder3.append(this.a(0, 64).b());
            stringBuilder3.append("\u2026]");
            return stringBuilder3.toString();
        }
        String string2 = string.substring(0, n2).replace((CharSequence)"\\", (CharSequence)"\\\\").replace((CharSequence)"\n", (CharSequence)"\\n").replace((CharSequence)"\r", (CharSequence)"\\r");
        if (n2 < string.length()) {
            stringBuilder = new StringBuilder();
            stringBuilder.append("[size=");
            stringBuilder.append(this.d.length);
            stringBuilder.append(" text=");
            stringBuilder.append(string2);
            stringBuilder.append("\u2026]");
        } else {
            stringBuilder = new StringBuilder();
            stringBuilder.append("[text=");
            stringBuilder.append(string2);
            stringBuilder.append("]");
        }
        return stringBuilder.toString();
    }
}

