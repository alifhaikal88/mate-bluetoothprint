/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.api.client.util.Preconditions
 *  java.lang.Object
 *  java.lang.System
 *  java.math.BigInteger
 *  java.util.Arrays
 */
package com.google.api.client.json.webtoken;

import com.google.api.client.util.Preconditions;
import java.math.BigInteger;
import java.util.Arrays;

public class DerEncoder {
    private static byte DER_TAG_ASN1_INTEGER = 2;
    private static byte DER_TAG_SIGNATURE_OBJECT = 48;

    static byte[] encode(byte[] arrby) {
        boolean bl = arrby.length == 64;
        Preconditions.checkState((boolean)bl);
        byte[] arrby2 = new BigInteger(1, Arrays.copyOfRange((byte[])arrby, (int)0, (int)32)).toByteArray();
        byte[] arrby3 = new BigInteger(1, Arrays.copyOfRange((byte[])arrby, (int)32, (int)64)).toByteArray();
        int n2 = 6 + arrby2.length + arrby3.length;
        byte[] arrby4 = new byte[n2];
        arrby4[0] = DER_TAG_SIGNATURE_OBJECT;
        arrby4[1] = (byte)(n2 - 2);
        arrby4[2] = DER_TAG_ASN1_INTEGER;
        arrby4[3] = (byte)arrby2.length;
        System.arraycopy((Object)arrby2, (int)0, (Object)arrby4, (int)4, (int)arrby2.length);
        int n3 = 4 + arrby2.length;
        arrby4[n3] = DER_TAG_ASN1_INTEGER;
        arrby4[n3 + 1] = (byte)arrby3.length;
        System.arraycopy((Object)arrby3, (int)0, (Object)arrby4, (int)(n3 + 2), (int)arrby3.length);
        return arrby4;
    }
}

