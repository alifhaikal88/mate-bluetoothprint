/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Handler
 *  android.os.Looper
 *  android.view.View
 *  com.iab.omid.library.bytedance2.internal.c
 *  com.iab.omid.library.bytedance2.processor.b
 *  com.iab.omid.library.bytedance2.utils.f
 *  com.iab.omid.library.bytedance2.utils.h
 *  com.iab.omid.library.bytedance2.walking.async.c
 *  com.iab.omid.library.bytedance2.weakreference.a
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
package com.iab.omid.library.bytedance2.walking;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import com.iab.omid.library.bytedance2.processor.a;
import com.iab.omid.library.bytedance2.utils.f;
import com.iab.omid.library.bytedance2.utils.h;
import com.iab.omid.library.bytedance2.walking.a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

public class TreeWalker
implements a.a {
    private static TreeWalker i = new TreeWalker();
    private static Handler j = new Handler(Looper.getMainLooper());
    private static Handler k = null;
    private static final Runnable l = new Runnable(){

        public void run() {
            TreeWalker.getInstance().l();
        }
    };
    private static final Runnable m = new Runnable(){

        public void run() {
            if (k != null) {
                k.post(l);
                k.postDelayed(m, 200L);
            }
        }
    };
    private List<TreeWalkerTimeLogger> a = new ArrayList();
    private int b;
    private boolean c = false;
    private final List<com.iab.omid.library.bytedance2.weakreference.a> d = new ArrayList();
    private com.iab.omid.library.bytedance2.processor.b e = new com.iab.omid.library.bytedance2.processor.b();
    private com.iab.omid.library.bytedance2.walking.a f = new com.iab.omid.library.bytedance2.walking.a();
    private com.iab.omid.library.bytedance2.walking.b g = new com.iab.omid.library.bytedance2.walking.b(new com.iab.omid.library.bytedance2.walking.async.c());
    private long h;

    TreeWalker() {
    }

    private void a(long l2) {
        if (this.a.size() > 0) {
            for (TreeWalkerTimeLogger treeWalkerTimeLogger : this.a) {
                treeWalkerTimeLogger.onTreeProcessed(this.b, TimeUnit.NANOSECONDS.toMillis(l2));
                if (!(treeWalkerTimeLogger instanceof TreeWalkerNanoTimeLogger)) continue;
                ((TreeWalkerNanoTimeLogger)treeWalkerTimeLogger).onTreeProcessedNano(this.b, l2);
            }
        }
    }

    private void a(View view, com.iab.omid.library.bytedance2.processor.a a2, JSONObject jSONObject, com.iab.omid.library.bytedance2.walking.c c2, boolean bl) {
        boolean bl2 = c2 == com.iab.omid.library.bytedance2.walking.c.a;
        a2.a(view, jSONObject, this, bl2, bl);
    }

    private void a(String string, View view, JSONObject jSONObject) {
        com.iab.omid.library.bytedance2.processor.a a2 = this.e.b();
        String string2 = this.f.b(string);
        if (string2 != null) {
            JSONObject jSONObject2 = a2.a(view);
            com.iab.omid.library.bytedance2.utils.c.a(jSONObject2, string);
            com.iab.omid.library.bytedance2.utils.c.b(jSONObject2, string2);
            com.iab.omid.library.bytedance2.utils.c.a(jSONObject, jSONObject2);
        }
    }

    private boolean a(View view, JSONObject jSONObject) {
        a.a a2 = this.f.c(view);
        if (a2 != null) {
            com.iab.omid.library.bytedance2.utils.c.a(jSONObject, a2);
            return true;
        }
        return false;
    }

    private boolean b(View view, JSONObject jSONObject) {
        String string = this.f.d(view);
        if (string != null) {
            com.iab.omid.library.bytedance2.utils.c.a(jSONObject, string);
            com.iab.omid.library.bytedance2.utils.c.a(jSONObject, this.f.f(view));
            this.f.d();
            return true;
        }
        return false;
    }

    private void d() {
        this.a(f.b() - this.h);
    }

    private void e() {
        this.b = 0;
        this.d.clear();
        this.c = false;
        Iterator iterator = com.iab.omid.library.bytedance2.internal.c.c().a().iterator();
        while (iterator.hasNext()) {
            if (!((com.iab.omid.library.bytedance2.adsession.a)iterator.next()).e()) continue;
            this.c = true;
            break;
        }
        this.h = f.b();
    }

    public static TreeWalker getInstance() {
        return i;
    }

    private void i() {
        if (k == null) {
            Handler handler;
            k = handler = new Handler(Looper.getMainLooper());
            handler.post(l);
            k.postDelayed(m, 200L);
        }
    }

    private void k() {
        Handler handler = k;
        if (handler != null) {
            handler.removeCallbacks(m);
            k = null;
        }
    }

    private void l() {
        this.e();
        this.f();
        this.d();
    }

    @Override
    public void a(View view, com.iab.omid.library.bytedance2.processor.a a2, JSONObject jSONObject, boolean bl) {
        if (!h.d((View)view)) {
            return;
        }
        com.iab.omid.library.bytedance2.walking.c c2 = this.f.e(view);
        if (c2 == com.iab.omid.library.bytedance2.walking.c.c) {
            return;
        }
        JSONObject jSONObject2 = a2.a(view);
        com.iab.omid.library.bytedance2.utils.c.a(jSONObject, jSONObject2);
        if (!this.b(view, jSONObject2)) {
            boolean bl2 = this.a(view, jSONObject2);
            boolean bl3 = bl || bl2;
            if (this.c && c2 == com.iab.omid.library.bytedance2.walking.c.b && !bl3) {
                this.d.add((Object)new com.iab.omid.library.bytedance2.weakreference.a(view));
            }
            this.a(view, a2, jSONObject2, c2, bl3);
        }
        this.b = 1 + this.b;
    }

    public void addTimeLogger(TreeWalkerTimeLogger treeWalkerTimeLogger) {
        if (!this.a.contains((Object)treeWalkerTimeLogger)) {
            this.a.add((Object)treeWalkerTimeLogger);
        }
    }

    void f() {
        this.f.e();
        long l2 = f.b();
        com.iab.omid.library.bytedance2.processor.a a2 = this.e.a();
        if (this.f.b().size() > 0) {
            for (String string : this.f.b()) {
                JSONObject jSONObject = a2.a(null);
                this.a(string, this.f.a(string), jSONObject);
                com.iab.omid.library.bytedance2.utils.c.b(jSONObject);
                HashSet hashSet = new HashSet();
                hashSet.add((Object)string);
                this.g.a(jSONObject, (HashSet<String>)hashSet, l2);
            }
        }
        if (this.f.c().size() > 0) {
            JSONObject jSONObject = a2.a(null);
            this.a(null, a2, jSONObject, com.iab.omid.library.bytedance2.walking.c.a, false);
            com.iab.omid.library.bytedance2.utils.c.b(jSONObject);
            this.g.b(jSONObject, this.f.c(), l2);
            if (this.c) {
                Iterator iterator = com.iab.omid.library.bytedance2.internal.c.c().a().iterator();
                while (iterator.hasNext()) {
                    ((com.iab.omid.library.bytedance2.adsession.a)iterator.next()).a(this.d);
                }
            }
        } else {
            this.g.b();
        }
        this.f.a();
    }

    public void g() {
        this.k();
    }

    public void h() {
        this.i();
    }

    public void j() {
        this.g();
        this.a.clear();
        j.post(new Runnable(){

            public void run() {
                TreeWalker.this.g.b();
            }
        });
    }

    public void removeTimeLogger(TreeWalkerTimeLogger treeWalkerTimeLogger) {
        if (this.a.contains((Object)treeWalkerTimeLogger)) {
            this.a.remove((Object)treeWalkerTimeLogger);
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

