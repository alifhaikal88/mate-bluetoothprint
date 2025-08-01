/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.view.View
 *  com.iab.omid.library.vungle.adsession.OutputDeviceStatus
 *  com.iab.omid.library.vungle.adsession.a
 *  com.iab.omid.library.vungle.utils.c
 *  com.iab.omid.library.vungle.utils.e
 *  com.iab.omid.library.vungle.utils.h
 *  java.lang.Object
 *  java.util.ArrayList
 *  java.util.Collection
 *  java.util.IdentityHashMap
 *  java.util.Iterator
 *  org.json.JSONObject
 */
package com.iab.omid.library.vungle.processor;

import android.view.View;
import com.iab.omid.library.vungle.adsession.OutputDeviceStatus;
import com.iab.omid.library.vungle.processor.a;
import com.iab.omid.library.vungle.utils.e;
import com.iab.omid.library.vungle.utils.h;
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
        com.iab.omid.library.vungle.internal.c c2 = com.iab.omid.library.vungle.internal.c.c();
        if (c2 != null) {
            Collection<com.iab.omid.library.vungle.adsession.a> collection = c2.a();
            IdentityHashMap identityHashMap = new IdentityHashMap(3 + 2 * collection.size());
            Iterator iterator = collection.iterator();
            while (iterator.hasNext()) {
                int n2;
                View view;
                View view2 = ((com.iab.omid.library.vungle.adsession.a)iterator.next()).c();
                if (view2 == null || !h.e((View)view2) || (view = view2.getRootView()) == null || identityHashMap.containsKey((Object)view)) continue;
                identityHashMap.put((Object)view, (Object)view);
                float f2 = h.c((View)view);
                for (n2 = arrayList.size(); n2 > 0 && h.c((View)((View)arrayList.get(n2 - 1))) > f2; --n2) {
                }
                arrayList.add(n2, (Object)view);
            }
        }
        return arrayList;
    }

    @Override
    public JSONObject a(View view) {
        JSONObject jSONObject = com.iab.omid.library.vungle.utils.c.a((int)0, (int)0, (int)0, (int)0);
        com.iab.omid.library.vungle.utils.c.a((JSONObject)jSONObject, (OutputDeviceStatus)e.a());
        return jSONObject;
    }

    @Override
    public void a(View view, JSONObject jSONObject, a.a a2, boolean bl, boolean bl2) {
        Iterator iterator = this.a().iterator();
        while (iterator.hasNext()) {
            a2.a((View)iterator.next(), this.a, jSONObject, bl2);
        }
    }
}

