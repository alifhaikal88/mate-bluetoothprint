/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.String
 *  java.util.Collection
 *  java.util.HashSet
 *  org.json.JSONObject
 */
package com.iab.omid.library.adcolony.walking.a;

import com.iab.omid.library.adcolony.walking.a.b;
import java.util.Collection;
import java.util.HashSet;
import org.json.JSONObject;

public abstract class a
extends b {
    protected final HashSet<String> a;
    protected final JSONObject b;
    protected final long c;

    public a(b.b b2, HashSet<String> hashSet, JSONObject jSONObject, long l) {
        super(b2);
        this.a = new HashSet(hashSet);
        this.b = jSONObject;
        this.c = l;
    }
}

