/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.impl.sdk.o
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
package com.applovin.impl.c;

import com.applovin.impl.c.e;
import com.applovin.impl.c.h;
import com.applovin.impl.c.k;
import com.applovin.impl.c.m;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.s;
import com.applovin.impl.sdk.utils.aa;
import com.applovin.impl.sdk.y;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class b {
    private final String a;
    private final List<h> b;
    private final String c;
    private final Set<k> d;

    private b(String string2, List<h> list, String string3, Set<k> set) {
        this.a = string2;
        this.b = list;
        this.c = string3;
        this.d = set;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static b a(aa aa2, e e2, o o2) {
        try {
            String string2 = (String)aa2.b().get((Object)"vendor");
            aa aa3 = aa2.c("VerificationParameters");
            String string3 = aa3 != null ? aa3.c() : null;
            List<aa> list = aa2.a("JavaScriptResource");
            ArrayList arrayList = new ArrayList(list.size());
            Iterator iterator = list.iterator();
            do {
                if (!iterator.hasNext()) {
                    HashMap hashMap = new HashMap();
                    m.a(aa2, (Map<String, Set<k>>)hashMap, e2, o2);
                    return new b(string2, (List<h>)arrayList, string3, (Set<k>)((Set)hashMap.get((Object)"verificationNotExecuted")));
                }
                h h2 = h.a((aa)iterator.next(), o2);
                if (h2 == null) continue;
                arrayList.add((Object)h2);
            } while (true);
        }
        catch (Throwable throwable) {
            o2.F();
            if (y.a()) {
                o2.F().b("VastAdVerification", "Error occurred while initializing", throwable);
            }
            o2.ag().a("VastAdVerification", throwable);
            return null;
        }
    }

    public String a() {
        return this.a;
    }

    public List<h> b() {
        return this.b;
    }

    public String c() {
        return this.c;
    }

    public Set<k> d() {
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
            String string2 = this.a;
            if (string2 != null ? !string2.equals((Object)b2.a) : b2.a != null) {
                return false;
            }
            List<h> list = this.b;
            if (list != null ? !list.equals(b2.b) : b2.b != null) {
                return false;
            }
            String string3 = this.c;
            if (string3 != null ? !string3.equals((Object)b2.c) : b2.c != null) {
                return false;
            }
            Set<k> set = this.d;
            Set<k> set2 = b2.d;
            if (set != null) {
                return set.equals(set2);
            }
            return set2 == null;
        }
        return false;
    }

    public int hashCode() {
        String string2 = this.a;
        int n2 = string2 != null ? string2.hashCode() : 0;
        int n3 = n2 * 31;
        List<h> list = this.b;
        int n4 = list != null ? list.hashCode() : 0;
        int n5 = 31 * (n3 + n4);
        String string3 = this.c;
        int n6 = string3 != null ? string3.hashCode() : 0;
        int n7 = 31 * (n5 + n6);
        Set<k> set = this.d;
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

