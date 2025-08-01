/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.exoplayer2.common.a.l
 *  java.lang.Class
 *  java.lang.Object
 *  java.lang.reflect.Array
 *  java.util.Arrays
 *  java.util.Map
 */
package com.applovin.exoplayer2.common.a;

import com.applovin.exoplayer2.common.a.l;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Map;

final class aj {
    static <K, V> Map<K, V> a() {
        return l.a();
    }

    static <K, V> Map<K, V> a(int n2) {
        return l.a((int)n2);
    }

    static <T> T[] a(T[] arrT, int n2) {
        return (Object[])Array.newInstance((Class)arrT.getClass().getComponentType(), (int)n2);
    }

    static <T> T[] a(Object[] arrobject, int n2, int n3, T[] arrT) {
        return Arrays.copyOfRange((Object[])arrobject, (int)n2, (int)n3, (Class)arrT.getClass());
    }
}

