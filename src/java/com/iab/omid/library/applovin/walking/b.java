/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 *  java.util.HashSet
 *  org.json.JSONObject
 */
package com.iab.omid.library.applovin.walking;

import com.iab.omid.library.applovin.walking.async.b;
import com.iab.omid.library.applovin.walking.async.c;
import com.iab.omid.library.applovin.walking.async.d;
import com.iab.omid.library.applovin.walking.async.e;
import com.iab.omid.library.applovin.walking.async.f;
import java.util.HashSet;
import org.json.JSONObject;

public class b
implements b.b {
    private JSONObject a;
    private final c b;

    public b(c c2) {
        this.b = c2;
    }

    @Override
    public JSONObject a() {
        return this.a;
    }

    @Override
    public void a(JSONObject jSONObject) {
        this.a = jSONObject;
    }

    public void a(JSONObject jSONObject, HashSet<String> hashSet, long l2) {
        c c2 = this.b;
        e e2 = new e(this, hashSet, jSONObject, l2);
        c2.b(e2);
    }

    public void b() {
        this.b.b(new d(this));
    }

    public void b(JSONObject jSONObject, HashSet<String> hashSet, long l2) {
        c c2 = this.b;
        f f2 = new f(this, hashSet, jSONObject, l2);
        c2.b(f2);
    }
}

