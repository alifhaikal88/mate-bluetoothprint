/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.iab.omid.library.bytedance2.walking.async.b
 *  com.iab.omid.library.bytedance2.walking.async.b$b
 *  com.iab.omid.library.bytedance2.walking.async.c
 *  com.iab.omid.library.bytedance2.walking.async.d
 *  com.iab.omid.library.bytedance2.walking.async.e
 *  com.iab.omid.library.bytedance2.walking.async.f
 *  java.lang.Object
 *  java.lang.String
 *  java.util.HashSet
 *  org.json.JSONObject
 */
package com.iab.omid.library.bytedance2.walking;

import com.iab.omid.library.bytedance2.walking.async.b;
import com.iab.omid.library.bytedance2.walking.async.c;
import com.iab.omid.library.bytedance2.walking.async.d;
import com.iab.omid.library.bytedance2.walking.async.e;
import com.iab.omid.library.bytedance2.walking.async.f;
import java.util.HashSet;
import org.json.JSONObject;

public class b
implements b.b {
    private JSONObject a;
    private final c b;

    public b(c c2) {
        this.b = c2;
    }

    public JSONObject a() {
        return this.a;
    }

    public void a(JSONObject jSONObject) {
        this.a = jSONObject;
    }

    public void a(JSONObject jSONObject, HashSet<String> hashSet, long l2) {
        c c2 = this.b;
        e e2 = new e((b.b)this, hashSet, jSONObject, l2);
        c2.b((com.iab.omid.library.bytedance2.walking.async.b)e2);
    }

    public void b() {
        this.b.b((com.iab.omid.library.bytedance2.walking.async.b)new d((b.b)this));
    }

    public void b(JSONObject jSONObject, HashSet<String> hashSet, long l2) {
        c c2 = this.b;
        f f2 = new f((b.b)this, hashSet, jSONObject, l2);
        c2.b((com.iab.omid.library.bytedance2.walking.async.b)f2);
    }
}

