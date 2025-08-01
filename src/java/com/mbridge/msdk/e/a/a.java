/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.e.a.g
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Collections
 *  java.util.List
 *  java.util.Map
 */
package com.mbridge.msdk.e.a;

import com.mbridge.msdk.e.a.g;
import java.util.Collections;
import java.util.List;
import java.util.Map;

public interface a {
    public a a(String var1);

    public void a();

    public void a(String var1, a var2);

    public void a(String var1, boolean var2);

    public static final class a {
        public byte[] a;
        public String b;
        public long c;
        public long d;
        public long e;
        public long f;
        public Map<String, String> g = Collections.emptyMap();
        public List<g> h;

        final boolean a(long l2) {
            return this.e < l2;
        }
    }

}

