/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.exoplayer2.ai
 *  java.io.EOFException
 *  java.io.IOException
 *  java.lang.Object
 *  java.lang.String
 */
package com.applovin.exoplayer2.e;

import com.applovin.exoplayer2.ai;
import com.applovin.exoplayer2.e.i;
import java.io.EOFException;
import java.io.IOException;

public final class k {
    public static int a(i i2, byte[] arrby, int n2, int n3) throws IOException {
        int n4;
        int n5;
        for (n5 = 0; n5 < n3; n5 += n4) {
            n4 = i2.c(arrby, n2 + n5, n3 - n5);
            if (n4 != -1) continue;
            return n5;
        }
        return n5;
    }

    public static void a(boolean bl, String string) throws ai {
        if (bl) {
            return;
        }
        throw ai.b((String)string, null);
    }

    public static boolean a(i i2, int n2) throws IOException {
        try {
            i2.b(n2);
            return true;
        }
        catch (EOFException eOFException) {
            return false;
        }
    }

    public static boolean a(i i2, byte[] arrby, int n2, int n3, boolean bl) throws IOException {
        try {
            boolean bl2 = i2.b(arrby, n2, n3, bl);
            return bl2;
        }
        catch (EOFException eOFException) {
            if (bl) {
                return false;
            }
            throw eOFException;
        }
    }

    public static boolean b(i i2, byte[] arrby, int n2, int n3) throws IOException {
        try {
            i2.b(arrby, n2, n3);
            return true;
        }
        catch (EOFException eOFException) {
            return false;
        }
    }
}

