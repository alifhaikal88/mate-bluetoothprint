/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.foundation.same.net.c.b
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Collections
 *  java.util.Comparator
 *  java.util.List
 *  java.util.Map
 *  java.util.TreeMap
 */
package com.mbridge.msdk.foundation.same.net.e;

import com.mbridge.msdk.foundation.same.net.c.b;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class c {
    public final int a;
    public final byte[] b;
    public final Map<String, String> c;
    public final List<b> d;

    public c(int n2, byte[] arrby, List<b> list) {
        this(n2, arrby, c.a(list), list);
    }

    private c(int n2, byte[] arrby, Map<String, String> map, List<b> list) {
        this.a = n2;
        this.b = arrby;
        this.c = map;
        if (list == null) {
            this.d = null;
            return;
        }
        this.d = Collections.unmodifiableList(list);
    }

    private static Map<String, String> a(List<b> list) {
        if (list == null) {
            return null;
        }
        if (list.isEmpty()) {
            return Collections.emptyMap();
        }
        TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
        for (b b2 : list) {
            treeMap.put((Object)b2.a(), (Object)b2.b());
        }
        return treeMap;
    }
}

