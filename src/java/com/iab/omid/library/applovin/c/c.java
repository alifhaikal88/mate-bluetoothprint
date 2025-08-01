/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.view.View
 *  java.lang.Object
 *  java.util.ArrayList
 *  java.util.Collection
 *  java.util.IdentityHashMap
 *  java.util.Iterator
 *  org.json.JSONObject
 */
package com.iab.omid.library.applovin.c;

import android.view.View;
import com.iab.omid.library.applovin.c.a;
import com.iab.omid.library.applovin.d.b;
import com.iab.omid.library.applovin.d.f;
import java.util.ArrayList;
import java.util.Collection;
import java.util.IdentityHashMap;
import java.util.Iterator;
import org.json.JSONObject;

public class c
implements a {
    private final a a;

    public c(a a2) {
        this.a = a2;
    }

    ArrayList<View> a() {
        ArrayList arrayList = new ArrayList();
        com.iab.omid.library.applovin.b.a a2 = com.iab.omid.library.applovin.b.a.a();
        if (a2 != null) {
            Collection<com.iab.omid.library.applovin.adsession.a> collection = a2.c();
            IdentityHashMap identityHashMap = new IdentityHashMap(3 + 2 * collection.size());
            Iterator iterator = collection.iterator();
            while (iterator.hasNext()) {
                View view;
                int n;
                View view2 = ((com.iab.omid.library.applovin.adsession.a)iterator.next()).e();
                if (view2 == null || !f.c(view2) || (view = view2.getRootView()) == null || identityHashMap.containsKey((Object)view)) continue;
                identityHashMap.put((Object)view, (Object)view);
                float f2 = f.a(view);
                for (n = arrayList.size(); n > 0 && f.a((View)arrayList.get(n - 1)) > f2; --n) {
                }
                arrayList.add(n, (Object)view);
            }
        }
        return arrayList;
    }

    @Override
    public JSONObject a(View view) {
        return b.a(0, 0, 0, 0);
    }

    @Override
    public void a(View view, JSONObject jSONObject, a.a a2, boolean bl, boolean bl2) {
        Iterator iterator = this.a().iterator();
        while (iterator.hasNext()) {
            a2.a((View)iterator.next(), this.a, jSONObject, bl2);
        }
    }
}

