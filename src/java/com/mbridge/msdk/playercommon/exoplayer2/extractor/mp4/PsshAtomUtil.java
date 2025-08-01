/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.util.Log
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.mp4.Atom
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.nio.ByteBuffer
 *  java.util.UUID
 */
package com.mbridge.msdk.playercommon.exoplayer2.extractor.mp4;

import android.util.Log;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.mp4.Atom;
import com.mbridge.msdk.playercommon.exoplayer2.util.ParsableByteArray;
import java.nio.ByteBuffer;
import java.util.UUID;

public final class PsshAtomUtil {
    private static final String TAG = "PsshAtomUtil";

    private PsshAtomUtil() {
    }

    public static byte[] buildPsshAtom(UUID uUID, byte[] arrby) {
        return PsshAtomUtil.buildPsshAtom(uUID, null, arrby);
    }

    public static byte[] buildPsshAtom(UUID uUID, UUID[] arruUID, byte[] arrby) {
        int n2 = 0;
        boolean bl = arruUID != null;
        int n3 = arrby != null ? arrby.length : 0;
        int n4 = n3 + 32;
        if (bl) {
            n4 += 4 + 16 * arruUID.length;
        }
        ByteBuffer byteBuffer = ByteBuffer.allocate((int)n4);
        byteBuffer.putInt(n4);
        byteBuffer.putInt(Atom.TYPE_pssh);
        int n5 = bl ? 16777216 : 0;
        byteBuffer.putInt(n5);
        byteBuffer.putLong(uUID.getMostSignificantBits());
        byteBuffer.putLong(uUID.getLeastSignificantBits());
        if (bl) {
            byteBuffer.putInt(arruUID.length);
            int n6 = arruUID.length;
            while (n2 < n6) {
                UUID uUID2 = arruUID[n2];
                byteBuffer.putLong(uUID2.getMostSignificantBits());
                byteBuffer.putLong(uUID2.getLeastSignificantBits());
                ++n2;
            }
        }
        if (n3 != 0) {
            byteBuffer.putInt(arrby.length);
            byteBuffer.put(arrby);
        }
        return byteBuffer.array();
    }

    private static PsshAtom parsePsshAtom(byte[] arrby) {
        int n2;
        ParsableByteArray parsableByteArray = new ParsableByteArray(arrby);
        if (parsableByteArray.limit() < 32) {
            return null;
        }
        parsableByteArray.setPosition(0);
        if (parsableByteArray.readInt() != 4 + parsableByteArray.bytesLeft()) {
            return null;
        }
        if (parsableByteArray.readInt() != Atom.TYPE_pssh) {
            return null;
        }
        int n3 = Atom.parseFullAtomVersion((int)parsableByteArray.readInt());
        if (n3 > 1) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Unsupported pssh version: ");
            stringBuilder.append(n3);
            Log.w((String)TAG, (String)stringBuilder.toString());
            return null;
        }
        UUID uUID = new UUID(parsableByteArray.readLong(), parsableByteArray.readLong());
        if (n3 == 1) {
            parsableByteArray.skipBytes(16 * parsableByteArray.readUnsignedIntToInt());
        }
        if ((n2 = parsableByteArray.readUnsignedIntToInt()) != parsableByteArray.bytesLeft()) {
            return null;
        }
        byte[] arrby2 = new byte[n2];
        parsableByteArray.readBytes(arrby2, 0, n2);
        return new PsshAtom(uUID, n3, arrby2);
    }

    public static byte[] parseSchemeSpecificData(byte[] arrby, UUID uUID) {
        PsshAtom psshAtom = PsshAtomUtil.parsePsshAtom(arrby);
        if (psshAtom == null) {
            return null;
        }
        if (uUID != null && !uUID.equals((Object)psshAtom.uuid)) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("UUID mismatch. Expected: ");
            stringBuilder.append((Object)uUID);
            stringBuilder.append(", got: ");
            stringBuilder.append((Object)psshAtom.uuid);
            stringBuilder.append(".");
            Log.w((String)TAG, (String)stringBuilder.toString());
            return null;
        }
        return psshAtom.schemeData;
    }

    public static UUID parseUuid(byte[] arrby) {
        PsshAtom psshAtom = PsshAtomUtil.parsePsshAtom(arrby);
        if (psshAtom == null) {
            return null;
        }
        return psshAtom.uuid;
    }

    public static int parseVersion(byte[] arrby) {
        PsshAtom psshAtom = PsshAtomUtil.parsePsshAtom(arrby);
        if (psshAtom == null) {
            return -1;
        }
        return psshAtom.version;
    }

    private static class PsshAtom {
        private final byte[] schemeData;
        private final UUID uuid;
        private final int version;

        public PsshAtom(UUID uUID, int n2, byte[] arrby) {
            this.uuid = uUID;
            this.version = n2;
            this.schemeData = arrby;
        }
    }

}

