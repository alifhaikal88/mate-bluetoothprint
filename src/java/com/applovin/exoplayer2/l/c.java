/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Bundle
 *  android.util.SparseArray
 *  com.applovin.exoplayer2.g
 *  com.applovin.exoplayer2.g$a
 *  com.applovin.exoplayer2.l.ai
 *  java.lang.ClassLoader
 *  java.lang.Object
 *  java.util.List
 */
package com.applovin.exoplayer2.l;

import android.os.Bundle;
import android.util.SparseArray;
import com.applovin.exoplayer2.common.a.s;
import com.applovin.exoplayer2.g;
import com.applovin.exoplayer2.l.a;
import com.applovin.exoplayer2.l.ai;
import java.util.List;

public final class c {
    private c() {
    }

    public static <T extends g> SparseArray<T> a(g.a<T> a2, SparseArray<Bundle> sparseArray, SparseArray<T> sparseArray2) {
        if (sparseArray == null) {
            return sparseArray2;
        }
        SparseArray sparseArray3 = new SparseArray(sparseArray.size());
        for (int i2 = 0; i2 < sparseArray.size(); ++i2) {
            sparseArray3.put(sparseArray.keyAt(i2), (Object)a2.fromBundle((Bundle)sparseArray.valueAt(i2)));
        }
        return sparseArray3;
    }

    public static <T extends g> s<T> a(g.a<T> a2, List<Bundle> list) {
        s.a<g> a3 = s.i();
        for (int i2 = 0; i2 < list.size(); ++i2) {
            a3.b(a2.fromBundle(a.b((Bundle)list.get(i2))));
        }
        return a3.a();
    }

    public static <T extends g> T a(g.a<T> a2, Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        return (T)a2.fromBundle(bundle);
    }

    public static <T extends g> List<T> a(g.a<T> a2, List<Bundle> list, List<T> list2) {
        if (list == null) {
            return list2;
        }
        return c.a(a2, list);
    }

    public static void a(Bundle bundle) {
        if (bundle != null) {
            bundle.setClassLoader((ClassLoader)ai.a((Object)c.class.getClassLoader()));
        }
    }
}

