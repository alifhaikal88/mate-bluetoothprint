/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.mediation.MaxAd
 *  java.lang.Integer
 *  java.lang.Object
 *  java.util.Collection
 *  java.util.HashMap
 *  java.util.Map
 *  java.util.NavigableSet
 *  java.util.Set
 *  java.util.SortedSet
 *  java.util.TreeSet
 */
package com.applovin.impl.mediation.nativeAds.a;

import com.applovin.impl.sdk.utils.q;
import com.applovin.impl.sdk.y;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.nativeAds.adPlacer.MaxAdPlacerSettings;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.NavigableSet;
import java.util.Set;
import java.util.SortedSet;
import java.util.TreeSet;

public class a {
    private final q<Integer> a = new q();
    private final TreeSet<Integer> b = new TreeSet();
    private final Map<Integer, MaxAd> c = new HashMap();
    private int d;
    private int e;

    public a(MaxAdPlacerSettings maxAdPlacerSettings) {
        this.a(maxAdPlacerSettings);
    }

    private int a(int n2, boolean bl) {
        int n3 = this.a.d(n2);
        if (!bl) {
            for (int i2 = n2 + n3; n3 < this.a.size() && i2 >= this.a.a(n3); ++i2, ++n3) {
            }
        }
        return n3;
    }

    private void a(MaxAdPlacerSettings maxAdPlacerSettings) {
        if (!maxAdPlacerSettings.hasValidPositioning()) {
            y.j("MaxAdPlacerData", "No positioning info was provided with ad placer settings. You must set at least (1) one or more fixed positions or (2) a repeating interval greater than or equal to 2 for the ad placer to determine where to position ads.");
            return;
        }
        this.a.addAll((Collection<Integer>)maxAdPlacerSettings.getFixedPositions());
        if (maxAdPlacerSettings.isRepeatingEnabled()) {
            int n2 = maxAdPlacerSettings.getRepeatingInterval();
            if (this.a.isEmpty()) {
                this.a.a((Integer)(n2 - 1));
            }
            int n3 = this.a.a();
            do {
                n3 += n2;
                if (this.a.size() >= maxAdPlacerSettings.getMaxAdCount()) break;
                this.a.a((Integer)n3);
            } while (true);
        }
    }

    private void c(int n2, int n3) {
        if (this.c.containsKey((Object)n2)) {
            this.c.put((Object)n3, (Object)((MaxAd)this.c.get((Object)n2)));
            this.b.add((Object)n3);
            this.c.remove((Object)n2);
            this.b.remove((Object)n2);
        }
    }

    public int a() {
        int n2 = this.d;
        if (n2 != -1) {
            if (this.e == -1) {
                return -1;
            }
            while (n2 <= this.e) {
                if (this.a(n2) && !this.b(n2)) {
                    return n2;
                }
                ++n2;
            }
        }
        return -1;
    }

    public void a(int n2, int n3) {
        this.d = n2;
        this.e = n3;
    }

    public void a(MaxAd maxAd, int n2) {
        this.c.put((Object)n2, (Object)maxAd);
        this.b.add((Object)n2);
    }

    public void a(Collection<Integer> collection) {
        for (Integer n2 : collection) {
            this.c.remove((Object)n2);
            this.b.remove((Object)n2);
        }
    }

    public boolean a(int n2) {
        return this.a.contains(n2);
    }

    public Collection<Integer> b() {
        return new TreeSet(this.b);
    }

    public void b(int n2, int n3) {
        this.i(n2);
        this.h(n3);
    }

    public boolean b(int n2) {
        return this.b.contains((Object)n2);
    }

    public MaxAd c(int n2) {
        return (MaxAd)this.c.get((Object)n2);
    }

    public void c() {
        this.c.clear();
        this.b.clear();
    }

    public Collection<Integer> d(int n2) {
        return new TreeSet((SortedSet)this.b.tailSet((Object)n2, false));
    }

    public int e(int n2) {
        if (n2 == 0) {
            return 0;
        }
        return n2 + this.a(n2 - 1, false);
    }

    public int f(int n2) {
        return n2 + this.a(n2, false);
    }

    public int g(int n2) {
        if (this.a(n2)) {
            return -1;
        }
        return n2 - this.a(n2, true);
    }

    public void h(int n2) {
        int n3 = this.a.c(n2);
        for (int i2 = -1 + this.a.size(); i2 >= n3; --i2) {
            Integer n4 = this.a.a(i2);
            int n5 = 1 + n4;
            this.c(n4, n5);
            this.a.a(i2, n5);
        }
    }

    public void i(int n2) {
        int n3 = this.a.c(n2);
        if (this.a(n2)) {
            this.c.remove((Object)n2);
            this.b.remove((Object)n2);
            this.a.b(n3);
        }
        while (n3 < this.a.size()) {
            Integer n4 = this.a.a(n3);
            int n5 = -1 + n4;
            this.c(n4, n5);
            this.a.a(n3, n5);
            ++n3;
        }
    }
}

