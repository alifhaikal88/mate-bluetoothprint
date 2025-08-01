/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Handler
 *  android.os.Looper
 *  android.view.View
 *  com.iab.omid.library.inmobi.walking.a
 *  com.iab.omid.library.inmobi.walking.b
 *  com.iab.omid.library.inmobi.walking.c
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.util.ArrayList
 *  java.util.HashSet
 *  java.util.List
 *  java.util.concurrent.TimeUnit
 *  org.json.JSONObject
 */
package com.iab.omid.library.inmobi.walking;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import com.iab.omid.library.inmobi.c.a;
import com.iab.omid.library.inmobi.d.d;
import com.iab.omid.library.inmobi.d.f;
import com.iab.omid.library.inmobi.walking.a;
import com.iab.omid.library.inmobi.walking.b;
import com.iab.omid.library.inmobi.walking.c;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

public class TreeWalker
implements a.a {
    private static TreeWalker a = new TreeWalker();
    private static Handler b = new Handler(Looper.getMainLooper());
    private static Handler c = null;
    private static final Runnable j = new Runnable(){

        public void run() {
            TreeWalker.getInstance().h();
        }
    };
    private static final Runnable k = new Runnable(){

        public void run() {
            if (c != null) {
                c.post(j);
                c.postDelayed(k, 200L);
            }
        }
    };
    private List<TreeWalkerTimeLogger> d = new ArrayList();
    private int e;
    private com.iab.omid.library.inmobi.c.b f = new com.iab.omid.library.inmobi.c.b();
    private a g = new a();
    private b h = new b(new com.iab.omid.library.inmobi.walking.a.c());
    private long i;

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

    private void a(View view, com.iab.omid.library.inmobi.c.a a2, JSONObject jSONObject, c c2) {
        boolean bl = c2 == c.a;
        a2.a(view, jSONObject, this, bl);
    }

    private void a(String string2, View view, JSONObject jSONObject) {
        com.iab.omid.library.inmobi.c.a a2 = this.f.b();
        String string3 = this.g.a(string2);
        if (string3 != null) {
            JSONObject jSONObject2 = a2.a(view);
            com.iab.omid.library.inmobi.d.b.a(jSONObject2, string2);
            com.iab.omid.library.inmobi.d.b.b(jSONObject2, string3);
            com.iab.omid.library.inmobi.d.b.a(jSONObject, jSONObject2);
        }
    }

    private boolean a(View view, JSONObject jSONObject) {
        String string2 = this.g.a(view);
        if (string2 != null) {
            com.iab.omid.library.inmobi.d.b.a(jSONObject, string2);
            this.g.e();
            return true;
        }
        return false;
    }

    private void b(View view, JSONObject jSONObject) {
        a.a a2 = this.g.b(view);
        if (a2 != null) {
            com.iab.omid.library.inmobi.d.b.a(jSONObject, a2);
        }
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
        this.i = d.a();
    }

    private void j() {
        this.a(d.a() - this.i);
    }

    private void k() {
        if (c == null) {
            Handler handler;
            c = handler = new Handler(Looper.getMainLooper());
            handler.post(j);
            c.postDelayed(k, 200L);
        }
    }

    private void l() {
        Handler handler = c;
        if (handler != null) {
            handler.removeCallbacks(k);
            c = null;
        }
    }

    public void a() {
        this.k();
    }

    @Override
    public void a(View view, com.iab.omid.library.inmobi.c.a a2, JSONObject jSONObject) {
        if (!f.d(view)) {
            return;
        }
        c c2 = this.g.c(view);
        if (c2 == c.c) {
            return;
        }
        JSONObject jSONObject2 = a2.a(view);
        com.iab.omid.library.inmobi.d.b.a(jSONObject, jSONObject2);
        if (!this.a(view, jSONObject2)) {
            this.b(view, jSONObject2);
            this.a(view, a2, jSONObject2, c2);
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
                TreeWalker.this.h.a();
            }
        });
    }

    public void c() {
        this.l();
    }

    void d() {
        this.g.c();
        long l2 = d.a();
        com.iab.omid.library.inmobi.c.a a2 = this.f.a();
        if (this.g.b().size() > 0) {
            for (String string2 : this.g.b()) {
                JSONObject jSONObject = a2.a(null);
                this.a(string2, this.g.b(string2), jSONObject);
                com.iab.omid.library.inmobi.d.b.a(jSONObject);
                HashSet hashSet = new HashSet();
                hashSet.add((Object)string2);
                this.h.b(jSONObject, hashSet, l2);
            }
        }
        if (this.g.a().size() > 0) {
            JSONObject jSONObject = a2.a(null);
            this.a(null, a2, jSONObject, c.a);
            com.iab.omid.library.inmobi.d.b.a(jSONObject);
            this.h.a(jSONObject, this.g.a(), l2);
        } else {
            this.h.a();
        }
        this.g.d();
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

