/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.out.Campaign
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.String
 *  java.util.HashMap
 *  java.util.List
 *  java.util.Map
 */
package com.mbridge.msdk.mbnative.a;

import com.mbridge.msdk.mbnative.a.a;
import com.mbridge.msdk.mbnative.a.b;
import com.mbridge.msdk.out.Campaign;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class c {
    public static Map<Integer, b<String, List<Campaign>>> a = new HashMap();

    public static b<String, List<Campaign>> a(int n2) {
        if (a.containsKey((Object)n2)) {
            return (b)a.get((Object)n2);
        }
        a a2 = new a(n2);
        a.put((Object)n2, (Object)a2);
        return a2;
    }
}

