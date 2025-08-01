/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  com.iab.omid.library.ironsrc.adsession.a
 *  com.iab.omid.library.ironsrc.internal.c
 *  com.iab.omid.library.ironsrc.publisher.AdSessionStatePublisher
 *  com.iab.omid.library.ironsrc.utils.c
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Collection
 *  java.util.HashSet
 *  org.json.JSONObject
 */
package com.iab.omid.library.ironsrc.walking.async;

import android.text.TextUtils;
import com.iab.omid.library.ironsrc.publisher.AdSessionStatePublisher;
import com.iab.omid.library.ironsrc.utils.c;
import com.iab.omid.library.ironsrc.walking.async.a;
import com.iab.omid.library.ironsrc.walking.async.b;
import java.util.Collection;
import java.util.HashSet;
import org.json.JSONObject;

public class f
extends a {
    public f(b.b b2, HashSet<String> hashSet, JSONObject jSONObject, long l2) {
        super(b2, hashSet, jSONObject, l2);
    }

    private void b(String string2) {
        com.iab.omid.library.ironsrc.internal.c c2 = com.iab.omid.library.ironsrc.internal.c.c();
        if (c2 != null) {
            for (com.iab.omid.library.ironsrc.adsession.a a2 : c2.b()) {
                if (!this.c.contains((Object)a2.getAdSessionId())) continue;
                a2.getAdSessionStatePublisher().b(string2, this.e);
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
    protected void a(String string2) {
        if (!TextUtils.isEmpty((CharSequence)string2)) {
            this.b(string2);
        }
        b.super.a(string2);
    }

    protected /* synthetic */ Object doInBackground(Object[] arrobject) {
        return this.a(arrobject);
    }

    @Override
    protected /* synthetic */ void onPostExecute(Object object) {
        this.a((String)object);
    }
}

