/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  io.opencensus.internal.Utils
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.Arrays
 */
package io.opencensus.trace;

import io.opencensus.internal.Utils;
import java.util.Arrays;

final class BigendianEncoding {
    private static final String ALPHABET = "0123456789abcdef";
    private static final int ASCII_CHARACTERS = 128;
    static final int BYTE_BASE16 = 2;
    private static final byte[] DECODING;
    private static final char[] ENCODING;
    static final int LONG_BASE16 = 16;
    static final int LONG_BYTES = 8;

    static {
        ENCODING = BigendianEncoding.buildEncodingArray();
        DECODING = BigendianEncoding.buildDecodingArray();
    }

    private BigendianEncoding() {
    }

    private static byte[] buildDecodingArray() {
        byte[] arrby = new byte[128];
        Arrays.fill((byte[])arrby, (byte)-1);
        for (int i = 0; i < 16; ++i) {
            arrby["0123456789abcdef".charAt((int)i)] = (byte)i;
        }
        return arrby;
    }

    private static char[] buildEncodingArray() {
        char[] arrc = new char[512];
        for (int i = 0; i < 256; ++i) {
            arrc[i] = ALPHABET.charAt(i >>> 4);
            arrc[i | 256] = ALPHABET.charAt(i & 15);
        }
        return arrc;
    }

    static byte byteFromBase16String(CharSequence charSequence, int n2) {
        boolean bl = charSequence.length() >= n2 + 2;
        Utils.checkArgument((boolean)bl, (Object)"chars too small");
        return BigendianEncoding.decodeByte(charSequence.charAt(n2), charSequence.charAt(n2 + 1));
    }

    private static void byteToBase16(byte by, char[] arrc, int n2) {
        int n3 = by & 255;
        char[] arrc2 = ENCODING;
        arrc[n2] = arrc2[n3];
        arrc[n2 + 1] = arrc2[n3 | 256];
    }

    static void byteToBase16String(byte by, char[] arrc, int n2) {
        BigendianEncoding.byteToBase16(by, arrc, n2);
    }

    private static byte decodeByte(char c, char c2) {
        boolean bl = true;
        boolean bl2 = c2 < '' && DECODING[c2] != -1;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("invalid character ");
        stringBuilder.append(c2);
        Utils.checkArgument((boolean)bl2, (Object)stringBuilder.toString());
        if (c >= '' || DECODING[c] == -1) {
            bl = false;
        }
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("invalid character ");
        stringBuilder2.append(c);
        Utils.checkArgument((boolean)bl, (Object)stringBuilder2.toString());
        byte[] arrby = DECODING;
        return (byte)(arrby[c] << 4 | arrby[c2]);
    }

    static long longFromBase16String(CharSequence charSequence, int n2) {
        boolean bl = charSequence.length() >= n2 + 16;
        Utils.checkArgument((boolean)bl, (Object)"chars too small");
        return (255L & (long)BigendianEncoding.decodeByte(charSequence.charAt(n2), charSequence.charAt(n2 + 1))) << 56 | (255L & (long)BigendianEncoding.decodeByte(charSequence.charAt(n2 + 2), charSequence.charAt(n2 + 3))) << 48 | (255L & (long)BigendianEncoding.decodeByte(charSequence.charAt(n2 + 4), charSequence.charAt(n2 + 5))) << 40 | (255L & (long)BigendianEncoding.decodeByte(charSequence.charAt(n2 + 6), charSequence.charAt(n2 + 7))) << 32 | (255L & (long)BigendianEncoding.decodeByte(charSequence.charAt(n2 + 8), charSequence.charAt(n2 + 9))) << 24 | (255L & (long)BigendianEncoding.decodeByte(charSequence.charAt(n2 + 10), charSequence.charAt(n2 + 11))) << 16 | (255L & (long)BigendianEncoding.decodeByte(charSequence.charAt(n2 + 12), charSequence.charAt(n2 + 13))) << 8 | 255L & (long)BigendianEncoding.decodeByte(charSequence.charAt(n2 + 14), charSequence.charAt(n2 + 15));
    }

    static long longFromByteArray(byte[] arrby, int n2) {
        boolean bl = arrby.length >= n2 + 8;
        Utils.checkArgument((boolean)bl, (Object)"array too small");
        return (255L & (long)arrby[n2]) << 56 | (255L & (long)arrby[n2 + 1]) << 48 | (255L & (long)arrby[n2 + 2]) << 40 | (255L & (long)arrby[n2 + 3]) << 32 | (255L & (long)arrby[n2 + 4]) << 24 | (255L & (long)arrby[n2 + 5]) << 16 | (255L & (long)arrby[n2 + 6]) << 8 | 255L & (long)arrby[n2 + 7];
    }

    static void longToBase16String(long l2, char[] arrc, int n2) {
        BigendianEncoding.byteToBase16((byte)(255L & l2 >> 56), arrc, n2);
        BigendianEncoding.byteToBase16((byte)(255L & l2 >> 48), arrc, n2 + 2);
        BigendianEncoding.byteToBase16((byte)(255L & l2 >> 40), arrc, n2 + 4);
        BigendianEncoding.byteToBase16((byte)(255L & l2 >> 32), arrc, n2 + 6);
        BigendianEncoding.byteToBase16((byte)(255L & l2 >> 24), arrc, n2 + 8);
        BigendianEncoding.byteToBase16((byte)(255L & l2 >> 16), arrc, n2 + 10);
        BigendianEncoding.byteToBase16((byte)(255L & l2 >> 8), arrc, n2 + 12);
        BigendianEncoding.byteToBase16((byte)(l2 & 255L), arrc, n2 + 14);
    }

    static void longToByteArray(long l2, byte[] arrby, int n2) {
        boolean bl = arrby.length >= n2 + 8;
        Utils.checkArgument((boolean)bl, (Object)"array too small");
        arrby[n2 + 7] = (byte)(l2 & 255L);
        arrby[n2 + 6] = (byte)(255L & l2 >> 8);
        arrby[n2 + 5] = (byte)(255L & l2 >> 16);
        arrby[n2 + 4] = (byte)(255L & l2 >> 24);
        arrby[n2 + 3] = (byte)(255L & l2 >> 32);
        arrby[n2 + 2] = (byte)(255L & l2 >> 40);
        arrby[n2 + 1] = (byte)(255L & l2 >> 48);
        arrby[n2] = (byte)(255L & l2 >> 56);
    }
}

