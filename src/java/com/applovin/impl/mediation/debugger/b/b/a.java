/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.List
 *  java.util.Map
 */
package com.applovin.impl.mediation.debugger.b.b;

import com.applovin.impl.mediation.debugger.b.b.b;
import java.util.List;
import java.util.Map;

public class a {
    private final Map<String, List<b>> a;
    private final List<b> b;

    public a(Map<String, List<b>> map, List<b> list) {
        this.a = map;
        this.b = list;
    }

    public Map<String, List<b>> a() {
        return this.a;
    }

    protected boolean a(Object object) {
        return object instanceof a;
    }

    public List<b> b() {
        return this.b;
    }

    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof a)) {
            return false;
        }
        a a2 = (a)object;
        if (!a2.a(this)) {
            return false;
        }
        Map<String, List<b>> map = this.a();
        Map<String, List<b>> map2 = a2.a();
        if (map == null ? map2 != null : !map.equals(map2)) {
            return false;
        }
        List<b> list = this.b();
        List<b> list2 = a2.b();
        return !(list == null ? list2 != null : !list.equals(list2));
    }

    public int hashCode() {
        Map<String, List<b>> map = this.a();
        int n2 = 43;
        int n3 = map == null ? 43 : map.hashCode();
        int n4 = n3 + 59;
        List<b> list = this.b();
        int n5 = n4 * 59;
        if (list != null) {
            n2 = list.hashCode();
        }
        return n5 + n2;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("AppAdsTxt(domainEntries=");
        stringBuilder.append(this.a());
        stringBuilder.append(", invalidEntries=");
        stringBuilder.append(this.b());
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

