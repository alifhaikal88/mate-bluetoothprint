/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.impl.sdk.o
 *  java.lang.Class
 *  java.lang.IllegalArgumentException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.Map
 */
package com.applovin.impl.c;

import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.s;
import com.applovin.impl.sdk.utils.aa;
import com.applovin.impl.sdk.y;
import java.util.Map;

public class h {
    private final String a;
    private final String b;

    private h(String string2, String string3) {
        this.a = string2;
        this.b = string3;
    }

    public static h a(aa aa2, o o2) {
        if (aa2 != null) {
            if (o2 != null) {
                try {
                    h h2 = new h((String)aa2.b().get((Object)"apiFramework"), aa2.c());
                    return h2;
                }
                catch (Throwable throwable) {
                    o2.F();
                    if (y.a()) {
                        o2.F().b("VastJavaScriptResource", "Error occurred while initializing", throwable);
                    }
                    o2.ag().a("VastJavaScriptResource", throwable);
                    return null;
                }
            }
            throw new IllegalArgumentException("No sdk specified.");
        }
        throw new IllegalArgumentException("No node specified.");
    }

    public String a() {
        return this.a;
    }

    public String b() {
        return this.b;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object != null) {
            if (this.getClass() != object.getClass()) {
                return false;
            }
            h h2 = (h)object;
            String string2 = this.a;
            if (string2 != null ? !string2.equals((Object)h2.a) : h2.a != null) {
                return false;
            }
            String string3 = this.b;
            String string4 = h2.b;
            if (string3 != null) {
                return string3.equals((Object)string4);
            }
            return string4 == null;
        }
        return false;
    }

    public int hashCode() {
        String string2 = this.a;
        int n2 = string2 != null ? string2.hashCode() : 0;
        int n3 = n2 * 31;
        String string3 = this.b;
        int n4 = 0;
        if (string3 != null) {
            n4 = string3.hashCode();
        }
        return n3 + n4;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("VastJavaScriptResource{apiFramework='");
        stringBuilder.append(this.a);
        stringBuilder.append('\'');
        stringBuilder.append(", javascriptResourceUrl='");
        stringBuilder.append(this.b);
        stringBuilder.append('\'');
        stringBuilder.append('}');
        return stringBuilder.toString();
    }
}

