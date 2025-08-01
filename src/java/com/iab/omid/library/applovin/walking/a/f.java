/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Collection
 *  java.util.HashSet
 *  org.json.JSONObject
 */
package com.iab.omid.library.applovin.walking.a;

import android.text.TextUtils;
import com.iab.omid.library.applovin.publisher.AdSessionStatePublisher;
import com.iab.omid.library.applovin.walking.a.a;
import com.iab.omid.library.applovin.walking.a.b;
import java.util.Collection;
import java.util.HashSet;
import org.json.JSONObject;

public class f
extends a {
    public f(b.b b2, HashSet<String> hashSet, JSONObject jSONObject, long l) {
        super(b2, hashSet, jSONObject, l);
    }

    private void b(String string2) {
        com.iab.omid.library.applovin.b.a a2 = com.iab.omid.library.applovin.b.a.a();
        if (a2 != null) {
            for (com.iab.omid.library.applovin.adsession.a a3 : a2.b()) {
                if (!this.a.contains((Object)a3.getAdSessionId())) continue;
                a3.getAdSessionStatePublisher().a(string2, this.c);
            }
        }
    }

    protected /* varargs */ String a(Object ... arrobject) {
        if (com.iab.omid.library.applovin.d.b.b(this.b, this.d.b())) {
            return null;
        }
        this.d.a(this.b);
        return this.b.toString();
    }

    @Override
    protected void a(String string2) {
        if (!TextUtils.isEmpty((CharSequence)string2)) {
            this.b(string2);
        }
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

