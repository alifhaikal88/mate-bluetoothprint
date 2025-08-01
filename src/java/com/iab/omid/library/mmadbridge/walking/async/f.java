/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  com.iab.omid.library.mmadbridge.internal.c
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Collection
 *  java.util.HashSet
 *  org.json.JSONObject
 */
package com.iab.omid.library.mmadbridge.walking.async;

import android.text.TextUtils;
import com.iab.omid.library.mmadbridge.internal.c;
import com.iab.omid.library.mmadbridge.publisher.AdSessionStatePublisher;
import com.iab.omid.library.mmadbridge.walking.async.a;
import com.iab.omid.library.mmadbridge.walking.async.b;
import java.util.Collection;
import java.util.HashSet;
import org.json.JSONObject;

public class f
extends a {
    public f(b.b b2, HashSet<String> hashSet, JSONObject jSONObject, long l2) {
        super(b2, hashSet, jSONObject, l2);
    }

    private void b(String string) {
        c c2 = c.c();
        if (c2 != null) {
            for (com.iab.omid.library.mmadbridge.adsession.a a2 : c2.b()) {
                if (!this.c.contains((Object)a2.getAdSessionId())) continue;
                a2.getAdSessionStatePublisher().b(string, this.e);
            }
        }
    }

    protected /* varargs */ String a(Object ... arrobject) {
        if (com.iab.omid.library.mmadbridge.utils.c.h(this.d, this.b.a())) {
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
}

