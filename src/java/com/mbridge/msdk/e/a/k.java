/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Collections
 *  java.util.Comparator
 *  java.util.List
 *  java.util.Map
 *  java.util.TreeMap
 */
package com.mbridge.msdk.e.a;

import com.mbridge.msdk.e.a.g;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class k {
    public final int a;
    public final byte[] b;
    public final Map<String, String> c;
    public final List<g> d;
    public final boolean e;
    public final long f;

    private k(int n2, byte[] arrby, Map<String, String> map, List<g> list, boolean bl, long l2) {
        this.a = n2;
        this.b = arrby;
        this.c = map;
        this.d = list == null ? null : Collections.unmodifiableList(list);
        this.e = bl;
        this.f = l2;
    }

    public k(int n2, byte[] arrby, boolean bl, long l2, List<g> list) {
        this(n2, arrby, k.a(list), list, bl, l2);
    }

    private static Map<String, String> a(List<g> list) {
        if (list == null) {
            return null;
        }
        if (list.isEmpty()) {
            return Collections.emptyMap();
        }
        TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
        for (g g2 : list) {
            treeMap.put((Object)g2.a(), (Object)g2.b());
        }
        return treeMap;
    }
}

