/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.HashMap
 *  java.util.Map
 */
package com.ironsource.mediationsdk.adunit.b;

import com.ironsource.mediationsdk.adunit.b.b;
import com.ironsource.mediationsdk.adunit.b.d;
import com.ironsource.mediationsdk.adunit.b.f;
import java.util.HashMap;
import java.util.Map;

public final class g
extends f {
    public g(d d2) {
        super(d2);
    }

    public final void a(long l2) {
        HashMap hashMap = new HashMap();
        hashMap.put((Object)"duration", (Object)l2);
        this.a(b.d, (Map<String, Object>)hashMap);
    }

    public final void a(String string2, String string3) {
        HashMap hashMap = new HashMap();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append("|");
        stringBuilder.append(string3);
        hashMap.put((Object)"ext1", (Object)stringBuilder.toString());
        this.a(b.a, (Map<String, Object>)hashMap);
    }
}

