/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.util.Pair
 *  com.applovin.exoplayer2.l.ai
 *  java.lang.Character
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.util.Collections
 *  java.util.List
 */
package com.applovin.exoplayer2.l;

import android.util.Pair;
import com.applovin.exoplayer2.l.ai;
import com.applovin.exoplayer2.l.y;
import com.applovin.exoplayer2.l.z;
import java.util.Collections;
import java.util.List;

public final class e {
    private static final byte[] a = new byte[]{0, 0, 0, 1};
    private static final String[] b = new String[]{"", "A", "B", "C"};

    public static Pair<Integer, Integer> a(byte[] arrby) {
        y y2 = new y(arrby);
        y2.d(9);
        int n2 = y2.h();
        y2.d(20);
        return Pair.create((Object)y2.w(), (Object)n2);
    }

    public static String a(int n2, int n3, int n4) {
        Object[] arrobject = new Object[]{n2, n3, n4};
        return String.format((String)"avc1.%02X%02X%02X", (Object[])arrobject);
    }

    public static String a(z z2) {
        z2.a(24);
        int n2 = z2.c(2);
        boolean bl = z2.b();
        int n3 = z2.c(5);
        int n4 = 0;
        for (int i2 = 0; i2 < 32; ++i2) {
            if (!z2.b()) continue;
            n4 |= 1 << i2;
        }
        int n5 = 6;
        int[] arrn = new int[n5];
        for (int i3 = 0; i3 < n5; ++i3) {
            arrn[i3] = z2.c(8);
        }
        int n6 = z2.c(8);
        Object[] arrobject = new Object[5];
        arrobject[0] = b[n2];
        arrobject[1] = n3;
        arrobject[2] = n4;
        char c2 = bl ? (char)'H' : 'L';
        arrobject[3] = Character.valueOf((char)c2);
        arrobject[4] = n6;
        StringBuilder stringBuilder = new StringBuilder(ai.a((String)"hvc1.%s%d.%X.%c%d", (Object[])arrobject));
        while (n5 > 0 && arrn[n5 - 1] == 0) {
            --n5;
        }
        for (int i4 = 0; i4 < n5; ++i4) {
            Object[] arrobject2 = new Object[]{arrn[i4]};
            stringBuilder.append(String.format((String)".%02X", (Object[])arrobject2));
        }
        return stringBuilder.toString();
    }

    public static List<byte[]> a(boolean bl) {
        byte[] arrby = bl ? new byte[]{1} : new byte[]{0};
        return Collections.singletonList((Object)arrby);
    }

    public static boolean a(List<byte[]> list) {
        int n2 = list.size();
        boolean bl = false;
        if (n2 == 1) {
            int n3 = ((byte[])list.get(0)).length;
            bl = false;
            if (n3 == 1) {
                byte by = ((byte[])list.get(0))[0];
                bl = false;
                if (by == 1) {
                    bl = true;
                }
            }
        }
        return bl;
    }

    public static byte[] a(byte[] arrby, int n2, int n3) {
        byte[] arrby2 = a;
        byte[] arrby3 = new byte[n3 + arrby2.length];
        System.arraycopy((Object)arrby2, (int)0, (Object)arrby3, (int)0, (int)arrby2.length);
        System.arraycopy((Object)arrby, (int)n2, (Object)arrby3, (int)arrby2.length, (int)n3);
        return arrby3;
    }
}

