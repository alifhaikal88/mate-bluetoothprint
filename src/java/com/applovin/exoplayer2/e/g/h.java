/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.exoplayer2.l.q
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.nio.ByteBuffer
 *  java.util.UUID
 */
package com.applovin.exoplayer2.e.g;

import com.applovin.exoplayer2.l.q;
import com.applovin.exoplayer2.l.y;
import java.nio.ByteBuffer;
import java.util.UUID;

public final class h {
    public static boolean a(byte[] arrby) {
        return h.d(arrby) != null;
    }

    public static byte[] a(UUID uUID, byte[] arrby) {
        return h.a(uUID, null, arrby);
    }

    public static byte[] a(UUID uUID, UUID[] arruUID, byte[] arrby) {
        int n2 = 0;
        int n3 = arrby != null ? arrby.length : 0;
        int n4 = n3 + 32;
        if (arruUID != null) {
            n4 += 4 + 16 * arruUID.length;
        }
        ByteBuffer byteBuffer = ByteBuffer.allocate((int)n4);
        byteBuffer.putInt(n4);
        byteBuffer.putInt(1886614376);
        int n5 = arruUID != null ? 16777216 : 0;
        byteBuffer.putInt(n5);
        byteBuffer.putLong(uUID.getMostSignificantBits());
        byteBuffer.putLong(uUID.getLeastSignificantBits());
        if (arruUID != null) {
            byteBuffer.putInt(arruUID.length);
            int n6 = arruUID.length;
            while (n2 < n6) {
                UUID uUID2 = arruUID[n2];
                byteBuffer.putLong(uUID2.getMostSignificantBits());
                byteBuffer.putLong(uUID2.getLeastSignificantBits());
                ++n2;
            }
        }
        if (arrby != null && arrby.length != 0) {
            byteBuffer.putInt(arrby.length);
            byteBuffer.put(arrby);
        }
        return byteBuffer.array();
    }

    public static byte[] a(byte[] arrby, UUID uUID) {
        a a2 = h.d(arrby);
        if (a2 == null) {
            return null;
        }
        if (!uUID.equals((Object)a2.a)) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("UUID mismatch. Expected: ");
            stringBuilder.append((Object)uUID);
            stringBuilder.append(", got: ");
            stringBuilder.append((Object)a2.a);
            stringBuilder.append(".");
            q.c((String)"PsshAtomUtil", (String)stringBuilder.toString());
            return null;
        }
        return a2.c;
    }

    public static UUID b(byte[] arrby) {
        a a2 = h.d(arrby);
        if (a2 == null) {
            return null;
        }
        return a2.a;
    }

    public static int c(byte[] arrby) {
        a a2 = h.d(arrby);
        if (a2 == null) {
            return -1;
        }
        return a2.b;
    }

    private static a d(byte[] arrby) {
        int n2;
        y y2 = new y(arrby);
        if (y2.b() < 32) {
            return null;
        }
        y2.d(0);
        if (y2.q() != 4 + y2.a()) {
            return null;
        }
        if (y2.q() != 1886614376) {
            return null;
        }
        int n3 = com.applovin.exoplayer2.e.g.a.a(y2.q());
        if (n3 > 1) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Unsupported pssh version: ");
            stringBuilder.append(n3);
            q.c((String)"PsshAtomUtil", (String)stringBuilder.toString());
            return null;
        }
        UUID uUID = new UUID(y2.s(), y2.s());
        if (n3 == 1) {
            y2.e(16 * y2.w());
        }
        if ((n2 = y2.w()) != y2.a()) {
            return null;
        }
        byte[] arrby2 = new byte[n2];
        y2.a(arrby2, 0, n2);
        return new a(uUID, n3, arrby2);
    }

    private static class a {
        private final UUID a;
        private final int b;
        private final byte[] c;

        public a(UUID uUID, int n2, byte[] arrby) {
            this.a = uUID;
            this.b = n2;
            this.c = arrby;
        }
    }

}

