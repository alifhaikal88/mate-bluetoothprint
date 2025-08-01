/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.view.View
 *  android.view.ViewGroup
 *  java.lang.Float
 *  java.lang.Object
 *  java.util.ArrayList
 *  java.util.Collection
 *  java.util.Collections
 *  java.util.HashMap
 *  java.util.Iterator
 *  java.util.List
 *  java.util.Set
 *  org.json.JSONObject
 */
package com.iab.omid.library.bytedance2.processor;

import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import com.iab.omid.library.bytedance2.processor.a;
import com.iab.omid.library.bytedance2.utils.c;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.json.JSONObject;

public class d
implements a {
    private final int[] a = new int[2];

    private void a(ViewGroup viewGroup, JSONObject jSONObject, a.a a2, boolean bl) {
        for (int i2 = 0; i2 < viewGroup.getChildCount(); ++i2) {
            a2.a(viewGroup.getChildAt(i2), this, jSONObject, bl);
        }
    }

    private void b(ViewGroup viewGroup, JSONObject jSONObject, a.a a2, boolean bl) {
        HashMap hashMap = new HashMap();
        for (int i2 = 0; i2 < viewGroup.getChildCount(); ++i2) {
            View view = viewGroup.getChildAt(i2);
            ArrayList arrayList = (ArrayList)hashMap.get((Object)Float.valueOf((float)view.getZ()));
            if (arrayList == null) {
                arrayList = new ArrayList();
                hashMap.put((Object)Float.valueOf((float)view.getZ()), (Object)arrayList);
            }
            arrayList.add((Object)view);
        }
        ArrayList arrayList = new ArrayList((Collection)hashMap.keySet());
        Collections.sort((List)arrayList);
        Iterator iterator = arrayList.iterator();
        while (iterator.hasNext()) {
            Iterator iterator2 = ((ArrayList)hashMap.get((Object)((Float)iterator.next()))).iterator();
            while (iterator2.hasNext()) {
                a2.a((View)iterator2.next(), this, jSONObject, bl);
            }
        }
    }

    @Override
    public JSONObject a(View view) {
        if (view == null) {
            return c.a(0, 0, 0, 0);
        }
        int n = view.getWidth();
        int n2 = view.getHeight();
        view.getLocationOnScreen(this.a);
        int[] arrn = this.a;
        return c.a(arrn[0], arrn[1], n, n2);
    }

    @Override
    public void a(View view, JSONObject jSONObject, a.a a2, boolean bl, boolean bl2) {
        if (!(view instanceof ViewGroup)) {
            return;
        }
        ViewGroup viewGroup = (ViewGroup)view;
        if (bl && Build.VERSION.SDK_INT >= 21) {
            this.b(viewGroup, jSONObject, a2, bl2);
            return;
        }
        this.a(viewGroup, jSONObject, a2, bl2);
    }
}

