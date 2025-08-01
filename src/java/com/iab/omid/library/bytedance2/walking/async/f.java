/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  com.iab.omid.library.bytedance2.internal.c
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Collection
 *  java.util.HashSet
 *  org.json.JSONObject
 */
package com.iab.omid.library.bytedance2.walking.async;

import android.text.TextUtils;
import com.iab.omid.library.bytedance2.publisher.AdSessionStatePublisher;
import com.iab.omid.library.bytedance2.utils.c;
import com.iab.omid.library.bytedance2.walking.async.a;
import com.iab.omid.library.bytedance2.walking.async.b;
import java.util.Collection;
import java.util.HashSet;
import org.json.JSONObject;

public class f
extends a {
    public f(b.b b2, HashSet<String> hashSet, JSONObject jSONObject, long l) {
        super(b2, hashSet, jSONObject, l);
    }

    private void b(String string) {
        com.iab.omid.library.bytedance2.internal.c c2 = com.iab.omid.library.bytedance2.internal.c.c();
        if (c2 != null) {
            for (com.iab.omid.library.bytedance2.adsession.a a2 : c2.b()) {
                if (!this.c.contains((Object)a2.getAdSessionId())) continue;
                a2.getAdSessionStatePublisher().b(string, this.e);
            }
        }
    }

    protected /* varargs */ String a(Object ... arrobject) {
        if (c.h(this.d, this.b.a())) {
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

