/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.ThreadLocal
 *  java.security.SecureRandom
 *  java.util.UUID
 */
package com.bytedance.sdk.openadsdk.utils;

import java.security.SecureRandom;
import java.util.UUID;

public class r {
    private static final ThreadLocal<SecureRandom> a = new ThreadLocal();

    public static String a() {
        long l2;
        byte[] arrby = new byte[16];
        ThreadLocal<SecureRandom> threadLocal = a;
        SecureRandom secureRandom = (SecureRandom)threadLocal.get();
        if (secureRandom == null) {
            secureRandom = new SecureRandom();
            threadLocal.set((Object)secureRandom);
        }
        secureRandom.nextBytes(arrby);
        arrby[6] = (byte)(15 & arrby[6]);
        arrby[6] = (byte)(64 | arrby[6]);
        arrby[8] = (byte)(63 & arrby[8]);
        arrby[8] = (byte)(128 | arrby[8]);
        long l3 = l2 = 0L;
        for (int i2 = 0; i2 < 8; ++i2) {
            l3 = l3 << 8 | (long)(255 & arrby[i2]);
        }
        for (int i3 = 8; i3 < 16; ++i3) {
            l2 = l2 << 8 | (long)(255 & arrby[i3]);
        }
        return new UUID(l3, l2).toString();
    }
}

