/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.System
 *  java.lang.Throwable
 *  java.util.ArrayList
 *  java.util.Collection
 *  java.util.Collections
 *  java.util.Iterator
 *  java.util.List
 *  java.util.concurrent.atomic.AtomicBoolean
 *  org.json.JSONArray
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.bytedance.sdk.openadsdk.core.g;

import android.text.TextUtils;
import com.bytedance.sdk.component.utils.h;
import com.bytedance.sdk.openadsdk.core.g.a.a;
import com.bytedance.sdk.openadsdk.core.g.b.a;
import com.bytedance.sdk.openadsdk.core.g.b.b;
import com.bytedance.sdk.openadsdk.core.g.b.c;
import com.bytedance.sdk.openadsdk.core.g.f;
import com.bytedance.sdk.openadsdk.core.model.q;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class d {
    public List<c> a = new ArrayList();
    public List<c> b = new ArrayList();
    public List<c> c = new ArrayList();
    public List<c> d = new ArrayList();
    public List<c> e = new ArrayList();
    public List<c> f = new ArrayList();
    public List<c> g = new ArrayList();
    public List<c> h = new ArrayList();
    public List<c> i = new ArrayList();
    public List<c> j = new ArrayList();
    public List<b> k = new ArrayList();
    public List<com.bytedance.sdk.openadsdk.core.g.b.a> l = new ArrayList();
    private final com.bytedance.sdk.openadsdk.core.g.a m;
    private final AtomicBoolean n = new AtomicBoolean(false);
    private final AtomicBoolean o = new AtomicBoolean(false);
    private long p;
    private q q;
    private boolean r;
    private boolean s;
    private boolean t;
    private String u;

    public d(com.bytedance.sdk.openadsdk.core.g.a a2) {
        this.m = a2;
    }

    private void a(long l2, List<c> list, a a2) {
        this.a(l2, list, a2, null);
    }

    private void a(long l2, List<c> list, a a2, c.b b2) {
        com.bytedance.sdk.openadsdk.core.g.a a3 = this.m;
        String string2 = a3 != null ? a3.g() : null;
        c.a(list, a2, l2, string2, b2);
    }

    private void a(final f f2, final int n2) {
        h.b().post(new Runnable(){

            public void run() {
                f f22 = f2;
                if (f22 != null) {
                    f22.a(n2);
                }
            }
        });
    }

    private JSONArray b() throws JSONException {
        JSONArray jSONArray = new JSONArray();
        Iterator iterator = this.k.iterator();
        while (iterator.hasNext()) {
            jSONArray.put((Object)((b)iterator.next()).b());
        }
        return jSONArray;
    }

    private void b(String string2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("event", (Object)string2);
            com.bytedance.sdk.openadsdk.b.c.b(this.q, this.u, "vast_play_track", jSONObject);
        }
        catch (Throwable throwable) {}
    }

    private JSONArray c() throws JSONException {
        JSONArray jSONArray = new JSONArray();
        Iterator iterator = this.l.iterator();
        while (iterator.hasNext()) {
            jSONArray.put((Object)((com.bytedance.sdk.openadsdk.core.g.b.a)iterator.next()).a());
        }
        return jSONArray;
    }

    public List<c> a(long l2, float f2) {
        ArrayList arrayList = new ArrayList();
        int n2 = 0;
        do {
            int n3 = this.k.size();
            if (n2 >= n3) break;
            b b2 = (b)this.k.get(n2);
            if (b2.a(f2)) {
                arrayList.add((Object)b2);
            }
            ++n2;
        } while (true);
        for (int i2 = 0; i2 < this.l.size(); ++i2) {
            com.bytedance.sdk.openadsdk.core.g.b.a a2 = (com.bytedance.sdk.openadsdk.core.g.b.a)this.l.get(i2);
            if (!a2.a(l2)) continue;
            arrayList.add((Object)a2);
        }
        return arrayList;
    }

    public JSONObject a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("errorTrackers", (Object)c.a(this.a));
        jSONObject.put("impressionTrackers", (Object)c.a(this.b));
        jSONObject.put("pauseTrackers", (Object)c.a(this.c));
        jSONObject.put("resumeTrackers", (Object)c.a(this.d));
        jSONObject.put("completeTrackers", (Object)c.a(this.e));
        jSONObject.put("closeTrackers", (Object)c.a(this.f));
        jSONObject.put("skipTrackers", (Object)c.a(this.g));
        jSONObject.put("clickTrackers", (Object)c.a(this.h));
        jSONObject.put("muteTrackers", (Object)c.a(this.i));
        jSONObject.put("unMuteTrackers", (Object)c.a(this.j));
        jSONObject.put("fractionalTrackers", (Object)this.b());
        jSONObject.put("absoluteTrackers", (Object)this.c());
        return jSONObject;
    }

    public void a(long l2) {
        if (this.n.compareAndSet(false, true)) {
            this.a(l2, this.b, null, new c.b("show_impression", this.q));
        }
    }

    public void a(long l2, long l3, f f2) {
        if (System.currentTimeMillis() - this.p < 1000L) {
            return;
        }
        if (l2 >= 0L && l3 > 0L) {
            this.p = System.currentTimeMillis();
            float f3 = (float)l2 / (float)l3;
            List<c> list = this.a(l2, f3);
            if (f3 >= 0.25f && !this.r) {
                this.b("firstQuartile");
                this.r = true;
                if (f2 != null) {
                    this.a(f2, 6);
                }
                f3 = 0.25f;
            } else if (f3 >= 0.5f && !this.s) {
                this.b("midpoint");
                this.s = true;
                if (f2 != null) {
                    this.a(f2, 7);
                }
                f3 = 0.5f;
            } else if (f3 >= 0.75f && !this.t) {
                this.b("thirdQuartile");
                this.t = true;
                if (f2 != null) {
                    this.a(f2, 8);
                }
                f3 = 0.75f;
            }
            if (f3 < 0.03f) {
                f3 = 0.0f;
            }
            this.a(l2, list, null, new c.b("video_progress", this.q, f3));
        }
    }

    public void a(a a2) {
        this.a(-1L, this.a, a2);
    }

    public void a(d d2) {
        this.j(d2.a);
        this.a(d2.b);
        this.b(d2.c);
        this.c(d2.d);
        this.d(d2.e);
        this.e(d2.f);
        this.f(d2.g);
        this.g(d2.h);
        this.k(d2.i);
        this.l(d2.j);
        this.h(d2.k);
        this.i(d2.l);
    }

    public void a(q q2) {
        this.q = q2;
    }

    public void a(String string2) {
        this.u = string2;
    }

    public void a(String string2, float f2) {
        if (!TextUtils.isEmpty((CharSequence)string2)) {
            if (f2 < 0.0f) {
                return;
            }
            this.h((List<b>)Collections.singletonList((Object)new b.a(string2, f2).a()));
        }
    }

    public void a(String string2, long l2) {
        if (!TextUtils.isEmpty((CharSequence)string2)) {
            if (l2 < 0L) {
                return;
            }
            this.i((List<com.bytedance.sdk.openadsdk.core.g.b.a>)Collections.singletonList((Object)new a.a(string2, l2).a()));
        }
    }

    public void a(List<c> list) {
        this.b.addAll(list);
    }

    public void a(JSONObject jSONObject) {
        this.j(c.a(jSONObject.optJSONArray("errorTrackers")));
        this.a(c.a(jSONObject.optJSONArray("impressionTrackers")));
        this.b(c.a(jSONObject.optJSONArray("pauseTrackers"), true));
        this.c(c.a(jSONObject.optJSONArray("resumeTrackers"), true));
        this.d(c.a(jSONObject.optJSONArray("completeTrackers")));
        this.e(c.a(jSONObject.optJSONArray("closeTrackers")));
        this.f(c.a(jSONObject.optJSONArray("skipTrackers")));
        this.g(c.a(jSONObject.optJSONArray("clickTrackers")));
        this.k(c.a(jSONObject.optJSONArray("muteTrackers"), true));
        this.l(c.a(jSONObject.optJSONArray("unMuteTrackers"), true));
        this.h(c.b(jSONObject.optJSONArray("fractionalTrackers")));
        this.i(c.c(jSONObject.optJSONArray("absoluteTrackers")));
    }

    public void b(long l2) {
        this.a(l2, this.c, null);
    }

    public void b(List<c> list) {
        this.c.addAll(list);
    }

    public void c(long l2) {
        this.a(l2, this.d, null);
    }

    public void c(List<c> list) {
        this.d.addAll(list);
    }

    public void d(long l2) {
        this.a(l2, this.e, null, new c.b("video_progress", this.q, 1.0f));
    }

    public void d(List<c> list) {
        this.e.addAll(list);
    }

    public void e(long l2) {
        if (this.o.compareAndSet(false, true)) {
            this.a(l2, this.f, null);
        }
    }

    public void e(List<c> list) {
        this.f.addAll(list);
    }

    public void f(long l2) {
        this.a(l2, this.g, null);
    }

    public void f(List<c> list) {
        this.g.addAll(list);
    }

    public void g(long l2) {
        this.a(l2, this.h, null, new c.b("click", this.q));
    }

    public void g(List<c> list) {
        this.h.addAll(list);
    }

    public void h(long l2) {
        this.a(l2, this.i, null);
    }

    public void h(List<b> list) {
        this.k.addAll(list);
        Collections.sort(this.k);
    }

    public void i(long l2) {
        this.a(l2, this.j, null);
    }

    public void i(List<com.bytedance.sdk.openadsdk.core.g.b.a> list) {
        this.l.addAll(list);
        Collections.sort(this.l);
    }

    public void j(List<c> list) {
        this.a.addAll(list);
    }

    public void k(List<c> list) {
        this.i.addAll(list);
    }

    public void l(List<c> list) {
        this.j.addAll(list);
    }

}

