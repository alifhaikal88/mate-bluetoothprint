/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.NullPointerException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 */
package com.applovin.exoplayer2.common.a;

import com.applovin.exoplayer2.common.a.aj;

public final class ah {
    static Object a(Object object, int n2) {
        if (object != null) {
            return object;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("at index ");
        stringBuilder.append(n2);
        throw new NullPointerException(stringBuilder.toString());
    }

    static /* varargs */ Object[] a(Object ... arrobject) {
        return ah.b(arrobject, arrobject.length);
    }

    public static <T> T[] a(T[] arrT, int n2) {
        return aj.a(arrT, n2);
    }

    static Object[] b(Object[] arrobject, int n2) {
        for (int i2 = 0; i2 < n2; ++i2) {
            ah.a(arrobject[i2], i2);
        }
        return arrobject;
    }
}

