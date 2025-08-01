/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Handler
 *  android.os.Looper
 *  android.view.View
 *  com.iab.omid.library.adcolony.adsession.a
 *  com.iab.omid.library.adcolony.b.a
 *  com.iab.omid.library.adcolony.c.a
 *  com.iab.omid.library.adcolony.c.a$a
 *  com.iab.omid.library.adcolony.c.b
 *  com.iab.omid.library.adcolony.d.b
 *  com.iab.omid.library.adcolony.d.d
 *  com.iab.omid.library.adcolony.d.f
 *  com.iab.omid.library.adcolony.walking.a
 *  com.iab.omid.library.adcolony.walking.a$a
 *  com.iab.omid.library.adcolony.walking.a.c
 *  com.iab.omid.library.adcolony.walking.b
 *  com.iab.omid.library.adcolony.walking.c
 *  java.lang.Boolean
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.util.ArrayList
 *  java.util.Collection
 *  java.util.HashSet
 *  java.util.Iterator
 *  java.util.List
 *  java.util.concurrent.TimeUnit
 *  org.json.JSONObject
 */
package com.iab.omid.library.adcolony.walking;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import com.iab.omid.library.adcolony.c.a;
import com.iab.omid.library.adcolony.d.d;
import com.iab.omid.library.adcolony.d.f;
import com.iab.omid.library.adcolony.walking.a;
import com.iab.omid.library.adcolony.walking.a.c;
import com.iab.omid.library.adcolony.walking.b;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

public class TreeWalker
implements a.a {
    private static TreeWalker a = new TreeWalker();
    private static Handler b = new Handler(Looper.getMainLooper());
    private static Handler c = null;
    private static final Runnable l = new Runnable(){

        public void run() {
            TreeWalker.getInstance().h();
        }
    };
    private static final Runnable m = new Runnable(){

        public void run() {
            if (c != null) {
                c.post(l);
                c.postDelayed(m, 200L);
            }
        }
    };
    private List<TreeWalkerTimeLogger> d = new ArrayList();
    private int e;
    private boolean f = false;
    private final List<com.iab.omid.library.adcolony.e.a> g = new ArrayList();
    private com.iab.omid.library.adcolony.c.b h = new com.iab.omid.library.adcolony.c.b();
    private a i = new a();
    private b j = new b(new c());
    private long k;

    TreeWalker() {
    }

    private void a(long l2) {
        if (this.d.size() > 0) {
            for (TreeWalkerTimeLogger treeWalkerTimeLogger : this.d) {
                treeWalkerTimeLogger.onTreeProcessed(this.e, TimeUnit.NANOSECONDS.toMillis(l2));
                if (!(treeWalkerTimeLogger instanceof TreeWalkerNanoTimeLogger)) continue;
                ((TreeWalkerNanoTimeLogger)treeWalkerTimeLogger).onTreeProcessedNano(this.e, l2);
            }
        }
    }

    private void a(View view, com.iab.omid.library.adcolony.c.a a2, JSONObject jSONObject, com.iab.omid.library.adcolony.walking.c c2, boolean bl) {
        boolean bl2 = c2 == com.iab.omid.library.adcolony.walking.c.a;
        a2.a(view, jSONObject, (a.a)this, bl2, bl);
    }

    private void a(String string, View view, JSONObject jSONObject) {
        com.iab.omid.library.adcolony.c.a a2 = this.h.b();
        String string2 = this.i.a(string);
        if (string2 != null) {
            JSONObject jSONObject2 = a2.a(view);
            com.iab.omid.library.adcolony.d.b.a((JSONObject)jSONObject2, (String)string);
            com.iab.omid.library.adcolony.d.b.b((JSONObject)jSONObject2, (String)string2);
            com.iab.omid.library.adcolony.d.b.a((JSONObject)jSONObject, (JSONObject)jSONObject2);
        }
    }

    private boolean a(View view, JSONObject jSONObject) {
        String string = this.i.a(view);
        if (string != null) {
            com.iab.omid.library.adcolony.d.b.a((JSONObject)jSONObject, (String)string);
            com.iab.omid.library.adcolony.d.b.a((JSONObject)jSONObject, (Boolean)this.i.d(view));
            this.i.e();
            return true;
        }
        return false;
    }

    private boolean b(View view, JSONObject jSONObject) {
        a.a a2 = this.i.b(view);
        if (a2 != null) {
            com.iab.omid.library.adcolony.d.b.a((JSONObject)jSONObject, (a.a)a2);
            return true;
        }
        return false;
    }

    public static TreeWalker getInstance() {
        return a;
    }

    private void h() {
        this.i();
        this.d();
        this.j();
    }

    private void i() {
        this.e = 0;
        this.g.clear();
        this.f = false;
        Iterator iterator = com.iab.omid.library.adcolony.b.a.a().c().iterator();
        while (iterator.hasNext()) {
            if (!((com.iab.omid.library.adcolony.adsession.a)iterator.next()).b()) continue;
            this.f = true;
            break;
        }
        this.k = d.a();
    }

    private void j() {
        this.a(d.a() - this.k);
    }

    private void k() {
        if (c == null) {
            Handler handler;
            c = handler = new Handler(Looper.getMainLooper());
            handler.post(l);
            c.postDelayed(m, 200L);
        }
    }

    private void l() {
        Handler handler = c;
        if (handler != null) {
            handler.removeCallbacks(m);
            c = null;
        }
    }

    public void a() {
        this.k();
    }

    public void a(View view, com.iab.omid.library.adcolony.c.a a2, JSONObject jSONObject, boolean bl) {
        if (!f.d((View)view)) {
            return;
        }
        com.iab.omid.library.adcolony.walking.c c2 = this.i.c(view);
        if (c2 == com.iab.omid.library.adcolony.walking.c.c) {
            return;
        }
        JSONObject jSONObject2 = a2.a(view);
        com.iab.omid.library.adcolony.d.b.a((JSONObject)jSONObject, (JSONObject)jSONObject2);
        if (!this.a(view, jSONObject2)) {
            boolean bl2 = this.b(view, jSONObject2);
            boolean bl3 = bl || bl2;
            if (this.f && c2 == com.iab.omid.library.adcolony.walking.c.b && !bl3) {
                this.g.add((Object)new com.iab.omid.library.adcolony.e.a(view));
            }
            this.a(view, a2, jSONObject2, c2, bl3);
        }
        this.e = 1 + this.e;
    }

    public void addTimeLogger(TreeWalkerTimeLogger treeWalkerTimeLogger) {
        if (!this.d.contains((Object)treeWalkerTimeLogger)) {
            this.d.add((Object)treeWalkerTimeLogger);
        }
    }

    public void b() {
        this.c();
        this.d.clear();
        b.post(new Runnable(){

            public void run() {
                TreeWalker.this.j.a();
            }
        });
    }

    public void c() {
        this.l();
    }

    void d() {
        this.i.c();
        long l2 = d.a();
        com.iab.omid.library.adcolony.c.a a2 = this.h.a();
        if (this.i.b().size() > 0) {
            for (String string : this.i.b()) {
                JSONObject jSONObject = a2.a(null);
                this.a(string, this.i.b(string), jSONObject);
                com.iab.omid.library.adcolony.d.b.a((JSONObject)jSONObject);
                HashSet hashSet = new HashSet();
                hashSet.add((Object)string);
                this.j.b(jSONObject, hashSet, l2);
            }
        }
        if (this.i.a().size() > 0) {
            JSONObject jSONObject = a2.a(null);
            this.a(null, a2, jSONObject, com.iab.omid.library.adcolony.walking.c.a, false);
            com.iab.omid.library.adcolony.d.b.a((JSONObject)jSONObject);
            this.j.a(jSONObject, this.i.a(), l2);
            if (this.f) {
                Iterator iterator = com.iab.omid.library.adcolony.b.a.a().c().iterator();
                while (iterator.hasNext()) {
                    ((com.iab.omid.library.adcolony.adsession.a)iterator.next()).a(this.g);
                }
            }
        } else {
            this.j.a();
        }
        this.i.d();
    }

    public void removeTimeLogger(TreeWalkerTimeLogger treeWalkerTimeLogger) {
        if (this.d.contains((Object)treeWalkerTimeLogger)) {
            this.d.remove((Object)treeWalkerTimeLogger);
        }
    }

    public static interface TreeWalkerNanoTimeLogger
    extends TreeWalkerTimeLogger {
        public void onTreeProcessedNano(int var1, long var2);
    }

    public static interface TreeWalkerTimeLogger {
        public void onTreeProcessed(int var1, long var2);
    }

}

