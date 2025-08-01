/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.iab.omid.library.inmobi.adsession.a
 *  com.iab.omid.library.inmobi.publisher.AdSessionStatePublisher
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Collection
 *  java.util.HashSet
 *  org.json.JSONObject
 */
package com.iab.omid.library.inmobi.walking.a;

import com.iab.omid.library.inmobi.publisher.AdSessionStatePublisher;
import com.iab.omid.library.inmobi.walking.a.a;
import com.iab.omid.library.inmobi.walking.a.b;
import java.util.Collection;
import java.util.HashSet;
import org.json.JSONObject;

public class e
extends a {
    public e(b.b b2, HashSet<String> hashSet, JSONObject jSONObject, long l2) {
        super(b2, hashSet, jSONObject, l2);
    }

    private void b(String string2) {
        com.iab.omid.library.inmobi.b.a a2 = com.iab.omid.library.inmobi.b.a.a();
        if (a2 != null) {
            for (com.iab.omid.library.inmobi.adsession.a a3 : a2.b()) {
                if (!this.a.contains((Object)a3.getAdSessionId())) continue;
                a3.getAdSessionStatePublisher().b(string2, this.c);
            }
        }
    }

    protected /* varargs */ String a(Object ... arrobject) {
        return this.b.toString();
    }

    @Override
    protected void a(String string2) {
        this.b(string2);
        super.a(string2);
    }

    protected /* synthetic */ Object doInBackground(Object[] arrobject) {
        return this.a(arrobject);
    }

    @Override
    protected /* synthetic */ void onPostExecute(Object object) {
        this.a((String)object);
    }
}

