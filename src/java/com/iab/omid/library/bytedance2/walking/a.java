/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.view.View
 *  android.view.ViewParent
 *  com.iab.omid.library.bytedance2.internal.c
 *  com.iab.omid.library.bytedance2.internal.e
 *  com.iab.omid.library.bytedance2.utils.h
 *  com.iab.omid.library.bytedance2.weakreference.a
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
package com.iab.omid.library.bytedance2.walking;

import android.os.Build;
import android.view.View;
import android.view.ViewParent;
import com.iab.omid.library.bytedance2.internal.e;
import com.iab.omid.library.bytedance2.utils.h;
import com.iab.omid.library.bytedance2.walking.c;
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

    private String a(View view) {
        if (Build.VERSION.SDK_INT >= 19 && !view.isAttachedToWindow()) {
            return "notAttached";
        }
        if (this.b(view).booleanValue()) {
            return "noWindowFocus";
        }
        HashSet hashSet = new HashSet();
        while (view != null) {
            String string = h.a((View)view);
            if (string != null) {
                return string;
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

    private void a(com.iab.omid.library.bytedance2.adsession.a a2) {
        Iterator iterator = a2.d().iterator();
        while (iterator.hasNext()) {
            this.a((e)iterator.next(), a2);
        }
    }

    private void a(e e2, com.iab.omid.library.bytedance2.adsession.a a2) {
        View view = (View)e2.c().get();
        if (view == null) {
            return;
        }
        a a3 = (a)this.b.get((Object)view);
        if (a3 != null) {
            a3.a(a2.getAdSessionId());
            return;
        }
        this.b.put((Object)view, (Object)new a(e2, a2.getAdSessionId()));
    }

    private Boolean b(View view) {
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

    public View a(String string) {
        return (View)this.c.get((Object)string);
    }

    public void a() {
        this.a.clear();
        this.b.clear();
        this.c.clear();
        this.d.clear();
        this.e.clear();
        this.f.clear();
        this.g.clear();
        this.i = false;
    }

    public String b(String string) {
        return (String)this.g.get((Object)string);
    }

    public HashSet<String> b() {
        return this.f;
    }

    public a c(View view) {
        a a2 = (a)this.b.get((Object)view);
        if (a2 != null) {
            this.b.remove((Object)view);
        }
        return a2;
    }

    public HashSet<String> c() {
        return this.e;
    }

    public String d(View view) {
        if (this.a.size() == 0) {
            return null;
        }
        String string = (String)this.a.get((Object)view);
        if (string != null) {
            this.a.remove((Object)view);
        }
        return string;
    }

    public void d() {
        this.i = true;
    }

    public c e(View view) {
        if (this.d.contains((Object)view)) {
            return c.a;
        }
        if (this.i) {
            return c.b;
        }
        return c.c;
    }

    public void e() {
        com.iab.omid.library.bytedance2.internal.c c2 = com.iab.omid.library.bytedance2.internal.c.c();
        if (c2 != null) {
            for (com.iab.omid.library.bytedance2.adsession.a a2 : c2.a()) {
                View view = a2.c();
                if (!a2.f()) continue;
                String string = a2.getAdSessionId();
                if (view != null) {
                    String string2 = this.a(view);
                    if (string2 == null) {
                        this.e.add((Object)string);
                        this.a.put((Object)view, (Object)string);
                        this.a(a2);
                        continue;
                    }
                    if (string2 == "noWindowFocus") continue;
                    this.f.add((Object)string);
                    this.c.put((Object)string, (Object)view);
                    this.g.put((Object)string, (Object)string2);
                    continue;
                }
                this.f.add((Object)string);
                this.g.put((Object)string, (Object)"noAdView");
            }
        }
    }

    public boolean f(View view) {
        if (this.h.containsKey((Object)view)) {
            this.h.put((Object)view, (Object)Boolean.TRUE);
            return false;
        }
        return true;
    }

    public static class a {
        private final e a;
        private final ArrayList<String> b = new ArrayList();

        public a(e e2, String string) {
            this.a = e2;
            this.a(string);
        }

        public e a() {
            return this.a;
        }

        public void a(String string) {
            this.b.add((Object)string);
        }

        public ArrayList<String> b() {
            return this.b;
        }
    }

}

