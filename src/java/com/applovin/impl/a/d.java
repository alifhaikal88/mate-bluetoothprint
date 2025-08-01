/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.net.Uri
 *  com.applovin.impl.sdk.utils.r
 *  com.applovin.impl.sdk.w
 *  java.lang.IllegalArgumentException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.HashMap
 *  java.util.HashSet
 *  java.util.List
 *  java.util.Map
 *  java.util.Set
 */
package com.applovin.impl.a;

import android.net.Uri;
import com.applovin.impl.a.e;
import com.applovin.impl.a.h;
import com.applovin.impl.a.j;
import com.applovin.impl.a.l;
import com.applovin.impl.sdk.n;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.sdk.utils.r;
import com.applovin.impl.sdk.w;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class d {
    private int a;
    private int b;
    private Uri c;
    private h d;
    private Set<j> e = new HashSet();
    private Map<String, Set<j>> f = new HashMap();

    private d() {
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    public static d a(r var0, d var1_1, e var2_2, n var3_3) {
        if (var0 == null) throw new IllegalArgumentException("No node specified.");
        if (var3_3 == null) throw new IllegalArgumentException("No sdk specified.");
        if (var1_1 != null) ** GOTO lbl6
        try {
            var1_1 = new d();
lbl6: // 2 sources:
            if (var1_1.a == 0 && var1_1.b == 0) {
                var7_4 = StringUtils.parseInt((String)var0.b().get((Object)"width"));
                var8_5 = StringUtils.parseInt((String)var0.b().get((Object)"height"));
                if (var7_4 > 0 && var8_5 > 0) {
                    var1_1.a = var7_4;
                    var1_1.b = var8_5;
                }
            }
            var1_1.d = h.a(var0, var1_1.d, var3_3);
            if (var1_1.c == null && (var5_6 = var0.b("CompanionClickThrough")) != null && StringUtils.isValidString(var6_7 = var5_6.c())) {
                var1_1.c = Uri.parse((String)var6_7);
            }
            l.a((List<r>)var0.a("CompanionClickTracking"), var1_1.e, var2_2, var3_3);
            l.a(var0, var1_1.f, var2_2, var3_3);
            return var1_1;
        }
        catch (Throwable var4_8) {
            if (w.a() == false) return null;
            var3_3.A().b("VastCompanionAd", "Error occurred while initializing", var4_8);
            return null;
        }
    }

    public Uri a() {
        return this.c;
    }

    public h b() {
        return this.d;
    }

    public Set<j> c() {
        return this.e;
    }

    public Map<String, Set<j>> d() {
        return this.f;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof d)) {
            return false;
        }
        d d2 = (d)object;
        if (this.a != d2.a) {
            return false;
        }
        if (this.b != d2.b) {
            return false;
        }
        Uri uri = this.c;
        if (uri != null ? !uri.equals((Object)d2.c) : d2.c != null) {
            return false;
        }
        h h2 = this.d;
        if (h2 != null ? !h2.equals(d2.d) : d2.d != null) {
            return false;
        }
        Set<j> set = this.e;
        if (set != null ? !set.equals(d2.e) : d2.e != null) {
            return false;
        }
        Map<String, Set<j>> map = this.f;
        Map<String, Set<j>> map2 = d2.f;
        if (map != null) {
            return map.equals(map2);
        }
        return map2 == null;
    }

    public int hashCode() {
        int n2 = 31 * (31 * this.a + this.b);
        Uri uri = this.c;
        int n3 = uri != null ? uri.hashCode() : 0;
        int n4 = 31 * (n2 + n3);
        h h2 = this.d;
        int n5 = h2 != null ? h2.hashCode() : 0;
        int n6 = 31 * (n4 + n5);
        Set<j> set = this.e;
        int n7 = set != null ? set.hashCode() : 0;
        int n8 = 31 * (n6 + n7);
        Map<String, Set<j>> map = this.f;
        int n9 = 0;
        if (map != null) {
            n9 = map.hashCode();
        }
        return n8 + n9;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("VastCompanionAd{width=");
        stringBuilder.append(this.a);
        stringBuilder.append(", height=");
        stringBuilder.append(this.b);
        stringBuilder.append(", destinationUri=");
        stringBuilder.append((Object)this.c);
        stringBuilder.append(", nonVideoResource=");
        stringBuilder.append((Object)this.d);
        stringBuilder.append(", clickTrackers=");
        stringBuilder.append(this.e);
        stringBuilder.append(", eventTrackers=");
        stringBuilder.append(this.f);
        stringBuilder.append('}');
        return stringBuilder.toString();
    }
}

