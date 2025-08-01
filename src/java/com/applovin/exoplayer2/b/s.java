/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.nio.ByteBuffer
 *  java.nio.ByteOrder
 *  java.util.ArrayList
 *  java.util.List
 */
package com.applovin.exoplayer2.b;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.List;

public class s {
    public static int a(byte[] arrby) {
        return 255 & arrby[9];
    }

    private static byte[] a(long l2) {
        return ByteBuffer.allocate((int)8).order(ByteOrder.nativeOrder()).putLong(l2).array();
    }

    private static long b(long l2) {
        return l2 * 1000000000L / 48000L;
    }

    public static List<byte[]> b(byte[] arrby) {
        long l2 = s.b(s.c(arrby));
        long l3 = s.b(3840L);
        ArrayList arrayList = new ArrayList(3);
        arrayList.add((Object)arrby);
        arrayList.add((Object)s.a(l2));
        arrayList.add((Object)s.a(l3));
        return arrayList;
    }

    private static int c(byte[] arrby) {
        return (255 & arrby[11]) << 8 | 255 & arrby[10];
    }
}

