/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  com.iab.omid.library.applovin.adsession.a
 *  com.iab.omid.library.applovin.internal.c
 *  com.iab.omid.library.applovin.utils.c
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Collection
 *  java.util.HashSet
 *  org.json.JSONObject
 */
package com.iab.omid.library.applovin.walking.async;

import android.text.TextUtils;
import com.iab.omid.library.applovin.publisher.AdSessionStatePublisher;
import com.iab.omid.library.applovin.utils.c;
import com.iab.omid.library.applovin.walking.async.a;
import com.iab.omid.library.applovin.walking.async.b;
import java.util.Collection;
import java.util.HashSet;
import org.json.JSONObject;

public class f
extends a {
    public f(b.b b2, HashSet<String> hashSet, JSONObject jSONObject, long l2) {
        super(b2, hashSet, jSONObject, l2);
    }

    private void b(String string) {
        com.iab.omid.library.applovin.internal.c c2 = com.iab.omid.library.applovin.internal.c.c();
        if (c2 != null) {
            for (com.iab.omid.library.applovin.adsession.a a2 : c2.b()) {
                if (!this.c.contains((Object)a2.getAdSessionId())) continue;
                a2.getAdSessionStatePublisher().b(string, this.e);
            }
        }
    }

    protected /* varargs */ String a(Object ... arrobject) {
        if (c.h((JSONObject)this.d, (JSONObject)this.b.a())) {
            return null;
        }
        this.b.a(this.d);
        return this.d.toString();
    }

    @Override
    protected void a(String string) {
        if (!TextUtils.isEmpty((CharSequence)string)) {
            this.b(string);
        }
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

