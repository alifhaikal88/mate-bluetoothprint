/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.view.View
 *  android.view.ViewParent
 *  java.lang.Boolean
 *  java.lang.Object
 *  java.lang.String
 *  java.util.ArrayList
 *  java.util.Collection
 *  java.util.HashMap
 *  java.util.HashSet
 *  java.util.Iterator
 *  java.util.List
 *  java.util.Map
 *  java.util.WeakHashMap
 */
package com.iab.omid.library.adcolony.walking;

import android.os.Build;
import android.view.View;
import android.view.ViewParent;
import com.iab.omid.library.adcolony.d.f;
import com.iab.omid.library.adcolony.walking.c;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;

public class a {
    private final HashMap<View, String> a = new HashMap();
    private final HashMap<View, a> b = new HashMap();
    private final HashMap<String, View> c = new HashMap();
    private final HashSet<View> d = new HashSet();
    private final HashSet<String> e = new HashSet();
    private final HashSet<String> f = new HashSet();
    private final HashMap<String, String> g = new HashMap();
    private final Map<View, Boolean> h = new WeakHashMap();
    private boolean i;

    private void a(com.iab.omid.library.adcolony.adsession.a a2) {
        Iterator iterator = a2.a().iterator();
        while (iterator.hasNext()) {
            this.a((com.iab.omid.library.adcolony.b.c)iterator.next(), a2);
        }
    }

    private void a(com.iab.omid.library.adcolony.b.c c2, com.iab.omid.library.adcolony.adsession.a a2) {
        View view = (View)c2.a().get();
        if (view == null) {
            return;
        }
        a a3 = (a)this.b.get((Object)view);
        if (a3 != null) {
            a3.a(a2.getAdSessionId());
            return;
        }
        this.b.put((Object)view, (Object)new a(c2, a2.getAdSessionId()));
    }

    private String e(View view) {
        if (Build.VERSION.SDK_INT >= 19 && !view.isAttachedToWindow()) {
            return "notAttached";
        }
        if (this.f(view).booleanValue()) {
            return "noWindowFocus";
        }
        HashSet hashSet = new HashSet();
        while (view != null) {
            String string2 = f.e(view);
            if (string2 != null) {
                return string2;
            }
            hashSet.add((Object)view);
            ViewParent viewParent = view.getParent();
            if (viewParent instanceof View) {
                view = (View)viewParent;
                continue;
            }
            view = null;
        }
        this.d.addAll((Collection)hashSet);
        return null;
    }

    private Boolean f(View view) {
        if (view.hasWindowFocus()) {
            this.h.remove((Object)view);
            return Boolean.FALSE;
        }
        if (this.h.containsKey((Object)view)) {
            return (Boolean)this.h.get((Object)view);
        }
        Map<View, Boolean> map = this.h;
        Boolean bl = Boolean.FALSE;
        map.put((Object)view, (Object)bl);
        return bl;
    }

    public String a(View view) {
        if (this.a.size() == 0) {
            return null;
        }
        String string2 = (String)this.a.get((Object)view);
        if (string2 != null) {
            this.a.remove((Object)view);
        }
        return string2;
    }

    public String a(String string2) {
        return (String)this.g.get((Object)string2);
    }

    public HashSet<String> a() {
        return this.e;
    }

    public View b(String string2) {
        return (View)this.c.get((Object)string2);
    }

    public a b(View view) {
        a a2 = (a)this.b.get((Object)view);
        if (a2 != null) {
            this.b.remove((Object)view);
        }
        return a2;
    }

    public HashSet<String> b() {
        return this.f;
    }

    public c c(View view) {
        if (this.d.contains((Object)view)) {
            return c.a;
        }
        if (this.i) {
            return c.b;
        }
        return c.c;
    }

    public void c() {
        com.iab.omid.library.adcolony.b.a a2 = com.iab.omid.library.adcolony.b.a.a();
        if (a2 != null) {
            for (com.iab.omid.library.adcolony.adsession.a a3 : a2.c()) {
                View view = a3.e();
                if (!a3.f()) continue;
                String string2 = a3.getAdSessionId();
                if (view != null) {
                    String string3 = this.e(view);
                    if (string3 == null) {
                        this.e.add((Object)string2);
                        this.a.put((Object)view, (Object)string2);
                        this.a(a3);
                        continue;
                    }
                    if (string3 == "noWindowFocus") continue;
                    this.f.add((Object)string2);
                    this.c.put((Object)string2, (Object)view);
                    this.g.put((Object)string2, (Object)string3);
                    continue;
                }
                this.f.add((Object)string2);
                this.g.put((Object)string2, (Object)"noAdView");
            }
        }
    }

    public void d() {
        this.a.clear();
        this.b.clear();
        this.c.clear();
        this.d.clear();
        this.e.clear();
        this.f.clear();
        this.g.clear();
        this.i = false;
    }

    public boolean d(View view) {
        if (this.h.containsKey((Object)view)) {
            this.h.put((Object)view, (Object)Boolean.TRUE);
            return false;
        }
        return true;
    }

    public void e() {
        this.i = true;
    }

    public static class a {
        private final com.iab.omid.library.adcolony.b.c a;
        private final ArrayList<String> b = new ArrayList();

        public a(com.iab.omid.library.adcolony.b.c c2, String string2) {
            this.a = c2;
            this.a(string2);
        }

        public com.iab.omid.library.adcolony.b.c a() {
            return this.a;
        }

        public void a(String string2) {
            this.b.add((Object)string2);
        }

        public ArrayList<String> b() {
            return this.b;
        }
    }

}

