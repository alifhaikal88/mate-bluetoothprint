/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.exoplayer2.common.base.Preconditions
 *  java.lang.IllegalArgumentException
 *  java.lang.NullPointerException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 */
package com.applovin.exoplayer2.common.a;

import com.applovin.exoplayer2.common.base.Preconditions;

final class j {
    static int a(int n2, String string2) {
        if (n2 >= 0) {
            return n2;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(" cannot be negative but was: ");
        stringBuilder.append(n2);
        throw new IllegalArgumentException(stringBuilder.toString());
    }

    static void a(Object object, Object object2) {
        if (object != null) {
            if (object2 != null) {
                return;
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("null value in entry: ");
            stringBuilder.append(object);
            stringBuilder.append("=null");
            throw new NullPointerException(stringBuilder.toString());
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("null key in entry: null=");
        stringBuilder.append(object2);
        throw new NullPointerException(stringBuilder.toString());
    }

    static void a(boolean bl) {
        Preconditions.checkState((boolean)bl, (Object)"no calls to next() since the last call to remove()");
    }
}

