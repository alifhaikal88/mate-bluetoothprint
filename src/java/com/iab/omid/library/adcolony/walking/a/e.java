/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.iab.omid.library.adcolony.publisher.AdSessionStatePublisher
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Collection
 *  java.util.HashSet
 *  org.json.JSONObject
 */
package com.iab.omid.library.adcolony.walking.a;

import com.iab.omid.library.adcolony.publisher.AdSessionStatePublisher;
import com.iab.omid.library.adcolony.walking.a.a;
import com.iab.omid.library.adcolony.walking.a.b;
import java.util.Collection;
import java.util.HashSet;
import org.json.JSONObject;

public class e
extends a {
    public e(b.b b2, HashSet<String> hashSet, JSONObject jSONObject, long l) {
        super(b2, hashSet, jSONObject, l);
    }

    private void b(String string) {
        com.iab.omid.library.adcolony.b.a a2 = com.iab.omid.library.adcolony.b.a.a();
        if (a2 != null) {
            for (com.iab.omid.library.adcolony.adsession.a a3 : a2.b()) {
                if (!this.a.contains((Object)a3.getAdSessionId())) continue;
                a3.getAdSessionStatePublisher().b(string, this.c);
            }
        }
    }

    protected /* varargs */ String a(Object ... arrobject) {
        return this.b.toString();
    }

    @Override
    protected void a(String string) {
        this.b(string);
        b.super.a(string);
    }

    protected /* synthetic */ Object doInBackground(Object[] arrobject) {
        return this.a(arrobject);
    }

    @Override
    protected /* synthetic */ void onPostExecute(Object object) {
        this.a((String)object);
    }
}

