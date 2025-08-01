/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.String
 *  java.util.Collection
 *  java.util.HashSet
 *  org.json.JSONObject
 */
package com.iab.omid.library.mmadbridge.walking.async;

import com.iab.omid.library.mmadbridge.walking.async.b;
import java.util.Collection;
import java.util.HashSet;
import org.json.JSONObject;

public abstract class a
extends b {
    protected final HashSet<String> c;
    protected final JSONObject d;
    protected final long e;

    public a(b.b b2, HashSet<String> hashSet, JSONObject jSONObject, long l2) {
        super(b2);
        this.c = new HashSet(hashSet);
        this.d = jSONObject;
        this.e = l2;
    }
}

