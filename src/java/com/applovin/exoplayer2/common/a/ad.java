/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.exoplayer2.common.a.ae
 *  com.applovin.exoplayer2.common.a.ai
 *  com.applovin.exoplayer2.common.a.aj
 *  com.applovin.exoplayer2.common.a.z
 *  com.applovin.exoplayer2.common.base.Preconditions
 *  com.applovin.exoplayer2.common.base.Supplier
 *  java.io.Serializable
 *  java.lang.Comparable
 *  java.lang.Object
 *  java.util.ArrayList
 *  java.util.Collection
 *  java.util.Comparator
 *  java.util.List
 *  java.util.Map
 *  java.util.TreeMap
 */
package com.applovin.exoplayer2.common.a;

import com.applovin.exoplayer2.common.a.ae;
import com.applovin.exoplayer2.common.a.ai;
import com.applovin.exoplayer2.common.a.aj;
import com.applovin.exoplayer2.common.a.j;
import com.applovin.exoplayer2.common.a.z;
import com.applovin.exoplayer2.common.base.Preconditions;
import com.applovin.exoplayer2.common.base.Supplier;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public abstract class ad<K0, V0> {
    private ad() {
    }

    public static c<Comparable> a() {
        return ad.a(ai.b());
    }

    public static <K0> c<K0> a(Comparator<K0> comparator) {
        Preconditions.checkNotNull(comparator);
        return new c<K0>(){

            @Override
            <K extends K0, V> Map<K, Collection<V>> a() {
                return new TreeMap(Comparator.this);
            }
        };
    }

    private static final class a<V>
    implements Supplier<List<V>>,
    Serializable {
        private final int a;

        a(int n2) {
            this.a = j.a(n2, "expectedValuesPerKey");
        }

        public List<V> a() {
            return new ArrayList(this.a);
        }

        public /* synthetic */ Object get() {
            return this.a();
        }
    }

    public static abstract class b<K0, V0>
    extends ad<K0, V0> {
        b() {
            super();
        }

        public abstract <K extends K0, V extends V0> z<K, V> b();
    }

    public static abstract class c<K0> {
        c() {
        }

        public b<K0, Object> a(final int n2) {
            j.a(n2, "expectedValuesPerKey");
            return new b<K0, Object>(){

                @Override
                public <K extends K0, V> z<K, V> b() {
                    return ae.a(c.this.a(), new a(n2));
                }
            };
        }

        abstract <K extends K0, V> Map<K, Collection<V>> a();

        public b<K0, Object> b() {
            return this.a(2);
        }

    }

}

