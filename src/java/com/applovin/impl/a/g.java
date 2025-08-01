/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.impl.sdk.utils.r
 *  com.applovin.impl.sdk.w
 *  java.lang.Class
 *  java.lang.IllegalArgumentException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.Map
 */
package com.applovin.impl.a;

import com.applovin.impl.sdk.n;
import com.applovin.impl.sdk.utils.r;
import com.applovin.impl.sdk.w;
import java.util.Map;

public class g {
    private final String a;
    private final String b;

    private g(String string, String string2) {
        this.a = string;
        this.b = string2;
    }

    public static g a(r r2, n n2) {
        if (r2 != null) {
            if (n2 != null) {
                try {
                    g g2 = new g((String)r2.b().get((Object)"apiFramework"), r2.c());
                    return g2;
                }
                catch (Throwable throwable) {
                    if (w.a()) {
                        n2.A().b("VastJavaScriptResource", "Error occurred while initializing", throwable);
                    }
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
            g g2 = (g)object;
            String string = this.a;
            if (string != null ? !string.equals((Object)g2.a) : g2.a != null) {
                return false;
            }
            String string2 = this.b;
            String string3 = g2.b;
            if (string2 != null) {
                return string2.equals((Object)string3);
            }
            return string3 == null;
        }
        return false;
    }

    public int hashCode() {
        String string = this.a;
        int n2 = string != null ? string.hashCode() : 0;
        int n3 = n2 * 31;
        String string2 = this.b;
        int n4 = 0;
        if (string2 != null) {
            n4 = string2.hashCode();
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

