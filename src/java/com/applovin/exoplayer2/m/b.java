/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Bundle
 *  com.applovin.exoplayer2.m.b$
 *  com.applovin.exoplayer2.m.b$$ExternalSyntheticLambda0
 *  java.lang.Class
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.Arrays
 */
package com.applovin.exoplayer2.m;

import android.os.Bundle;
import com.applovin.exoplayer2.g;
import com.applovin.exoplayer2.m.b$;
import java.util.Arrays;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class b
implements g {
    public static final g.a<b> e = $ExternalSyntheticLambda0.INSTANCE;
    public final int a;
    public final int b;
    public final int c;
    public final byte[] d;
    private int f;

    public static /* synthetic */ b $r8$lambda$PMqGiPM-CWKxtSShwKrbh9RXP8Q(Bundle bundle) {
        return b.a(bundle);
    }

    public b(int n2, int n3, int n4, byte[] arrby) {
        this.a = n2;
        this.b = n3;
        this.c = n4;
        this.d = arrby;
    }

    public static int a(int n2) {
        if (n2 != 1) {
            if (n2 != 9) {
                if (n2 != 4 && n2 != 5 && n2 != 6 && n2 != 7) {
                    return -1;
                }
                return 2;
            }
            return 6;
        }
        return 1;
    }

    private static /* synthetic */ b a(Bundle bundle) {
        return new b(bundle.getInt(b.c(0), -1), bundle.getInt(b.c(1), -1), bundle.getInt(b.c(2), -1), bundle.getByteArray(b.c(3)));
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static int b(int n2) {
        if (n2 == 1) return 3;
        if (n2 == 16) return 6;
        if (n2 == 18) return 7;
        if (n2 == 6 || n2 == 7) return 3;
        return -1;
    }

    private static String c(int n2) {
        return Integer.toString((int)n2, (int)36);
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object != null) {
            if (this.getClass() != object.getClass()) {
                return false;
            }
            b b2 = (b)object;
            return this.a == b2.a && this.b == b2.b && this.c == b2.c && Arrays.equals((byte[])this.d, (byte[])b2.d);
        }
        return false;
    }

    public int hashCode() {
        if (this.f == 0) {
            this.f = 31 * (31 * (31 * (527 + this.a) + this.b) + this.c) + Arrays.hashCode((byte[])this.d);
        }
        return this.f;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ColorInfo(");
        stringBuilder.append(this.a);
        stringBuilder.append(", ");
        stringBuilder.append(this.b);
        stringBuilder.append(", ");
        stringBuilder.append(this.c);
        stringBuilder.append(", ");
        boolean bl = this.d != null;
        stringBuilder.append(bl);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

