/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.impl.sdk.utils.r
 *  com.applovin.impl.sdk.w
 *  java.lang.Class
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.ArrayList
 *  java.util.HashMap
 *  java.util.Iterator
 *  java.util.List
 *  java.util.Map
 *  java.util.Set
 */
package com.applovin.impl.a;

import com.applovin.impl.a.e;
import com.applovin.impl.a.g;
import com.applovin.impl.a.j;
import com.applovin.impl.a.l;
import com.applovin.impl.sdk.n;
import com.applovin.impl.sdk.utils.r;
import com.applovin.impl.sdk.w;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class b {
    private final String a;
    private final List<g> b;
    private final String c;
    private final Set<j> d;

    private b(String string, List<g> list, String string2, Set<j> set) {
        this.a = string;
        this.b = list;
        this.c = string2;
        this.d = set;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static b a(r r2, e e2, n n2) {
        try {
            String string = (String)r2.b().get((Object)"vendor");
            r r3 = r2.c("VerificationParameters");
            String string2 = r3 != null ? r3.c() : null;
            List list = r2.a("JavaScriptResource");
            ArrayList arrayList = new ArrayList(list.size());
            Iterator iterator = list.iterator();
            do {
                if (!iterator.hasNext()) {
                    HashMap hashMap = new HashMap();
                    l.a(r2, (Map<String, Set<j>>)hashMap, e2, n2);
                    return new b(string, (List<g>)arrayList, string2, (Set<j>)((Set)hashMap.get((Object)"verificationNotExecuted")));
                }
                g g2 = g.a((r)iterator.next(), n2);
                if (g2 == null) continue;
                arrayList.add((Object)g2);
            } while (true);
        }
        catch (Throwable throwable) {
            if (!w.a()) return null;
            n2.A().b("VastAdVerification", "Error occurred while initializing", throwable);
            return null;
        }
    }

    public String a() {
        return this.a;
    }

    public List<g> b() {
        return this.b;
    }

    public String c() {
        return this.c;
    }

    public Set<j> d() {
        return this.d;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object != null) {
            if (this.getClass() != object.getClass()) {
                return false;
            }
            b b2 = (b)object;
            String string = this.a;
            if (string != null ? !string.equals((Object)b2.a) : b2.a != null) {
                return false;
            }
            List<g> list = this.b;
            if (list != null ? !list.equals(b2.b) : b2.b != null) {
                return false;
            }
            String string2 = this.c;
            if (string2 != null ? !string2.equals((Object)b2.c) : b2.c != null) {
                return false;
            }
            Set<j> set = this.d;
            Set<j> set2 = b2.d;
            if (set != null) {
                return set.equals(set2);
            }
            return set2 == null;
        }
        return false;
    }

    public int hashCode() {
        String string = this.a;
        int n2 = string != null ? string.hashCode() : 0;
        int n3 = n2 * 31;
        List<g> list = this.b;
        int n4 = list != null ? list.hashCode() : 0;
        int n5 = 31 * (n3 + n4);
        String string2 = this.c;
        int n6 = string2 != null ? string2.hashCode() : 0;
        int n7 = 31 * (n5 + n6);
        Set<j> set = this.d;
        int n8 = 0;
        if (set != null) {
            n8 = set.hashCode();
        }
        return n7 + n8;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("VastAdVerification{vendorId='");
        stringBuilder.append(this.a);
        stringBuilder.append('\'');
        stringBuilder.append("javascriptResources='");
        stringBuilder.append(this.b);
        stringBuilder.append('\'');
        stringBuilder.append("verificationParameters='");
        stringBuilder.append(this.c);
        stringBuilder.append('\'');
        stringBuilder.append("errorEventTrackers='");
        stringBuilder.append(this.d);
        stringBuilder.append('\'');
        stringBuilder.append('}');
        return stringBuilder.toString();
    }
}

