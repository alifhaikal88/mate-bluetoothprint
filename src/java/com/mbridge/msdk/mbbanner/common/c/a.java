/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.os.Handler
 *  com.mbridge.msdk.c.d
 *  com.mbridge.msdk.c.f
 *  com.mbridge.msdk.foundation.entity.CampaignEx
 *  com.mbridge.msdk.foundation.entity.e
 *  com.mbridge.msdk.mbbanner.common.a.b
 *  com.mbridge.msdk.mbbanner.common.a.c
 *  com.mbridge.msdk.mbbanner.common.b.b
 *  com.mbridge.msdk.mbbanner.common.b.d
 *  com.mbridge.msdk.mbbanner.common.c.b
 *  com.mbridge.msdk.mbbanner.common.util.a
 *  java.lang.Boolean
 *  java.lang.Class
 *  java.lang.Exception
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.util.Map
 *  java.util.Map$Entry
 *  java.util.Set
 *  java.util.concurrent.ConcurrentHashMap
 */
package com.mbridge.msdk.mbbanner.common.c;

import android.content.Context;
import android.os.Handler;
import com.mbridge.msdk.c.f;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.e;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.foundation.tools.af;
import com.mbridge.msdk.mbbanner.common.a.c;
import com.mbridge.msdk.mbbanner.common.b.d;
import com.mbridge.msdk.mbbanner.common.c.b;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

public class a {
    private static final String a = "a";
    private static volatile a h;
    private Context b = com.mbridge.msdk.foundation.controller.b.d().g();
    private com.mbridge.msdk.mbbanner.common.util.a c = new com.mbridge.msdk.mbbanner.common.util.a();
    private Map<String, c> d = new ConcurrentHashMap();
    private Map<String, Boolean> e = new ConcurrentHashMap();
    private Map<String, Handler> f = new ConcurrentHashMap();
    private Map<String, Integer> g = new ConcurrentHashMap();

    private a() {
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static a a() {
        if (h != null) return h;
        Class<a> class_ = a.class;
        synchronized (a.class) {
            if (h != null) return h;
            h = new a();
            // ** MonitorExit[var1] (shouldn't be in output)
            return h;
        }
    }

    public final void a(int n2, String string, String string2, com.mbridge.msdk.mbbanner.common.a.b b2, com.mbridge.msdk.mbbanner.common.b.b b3) {
        int n3 = this.g.containsKey((Object)string2) ? (Integer)this.g.get((Object)string2) : 0;
        if (n2 != 1) {
            if (n2 != 2) {
                if (n2 != 3) {
                    if (n2 != 4) {
                        return;
                    }
                    if (n3 == 0) {
                        this.g.put((Object)string2, (Object)0);
                        return;
                    }
                    if (this.f.containsKey((Object)string2)) {
                        ((Handler)this.f.get((Object)string2)).removeCallbacksAndMessages(null);
                    }
                    this.g.put((Object)string2, (Object)n2);
                    return;
                }
                if (n3 == 2 || n3 == 4) {
                    this.g.put((Object)string2, (Object)1);
                    this.b(string, string2, b2, b3);
                    return;
                }
            } else if (n3 == 1) {
                if (this.f.containsKey((Object)string2)) {
                    ((Handler)this.f.get((Object)string2)).removeCallbacksAndMessages(null);
                }
                this.g.put((Object)string2, (Object)n2);
                return;
            }
        } else {
            if (this.f.containsKey((Object)string2)) {
                ((Handler)this.f.get((Object)string2)).removeCallbacksAndMessages(null);
            }
            this.g.put((Object)string2, (Object)n2);
        }
    }

    public final void a(String string) {
        if (this.f.containsKey((Object)string)) {
            ((Handler)this.f.get((Object)string)).removeCallbacksAndMessages(null);
            this.f.remove((Object)string);
        }
    }

    public final void a(String string, String string2, final com.mbridge.msdk.mbbanner.common.a.b b2, com.mbridge.msdk.mbbanner.common.b.b b3) {
        if (this.b == null) {
            e e2 = new e(0, "Banner Context == null!");
            this.c.a(b3, e2, string2, null);
            return;
        }
        if (b2 != null && b3 != null) {
            c c2;
            Map<String, Boolean> map = this.e;
            if (map != null && map.containsKey((Object)string2) && ((Boolean)this.e.get((Object)string2)).booleanValue()) {
                e e3 = new e(16, "Current unit is loading!");
                this.c.a(b3, e3, string2, null);
                return;
            }
            this.e.put((Object)string2, (Object)true);
            if (this.d.containsKey((Object)string2)) {
                c2 = (c)this.d.get((Object)string2);
            } else {
                String string3 = com.mbridge.msdk.foundation.controller.b.d().h();
                f f2 = com.mbridge.msdk.c.d.a().e(string3, string2);
                if (f2 == null) {
                    f2 = f.d((String)string2);
                }
                c c3 = new c(string2, "", 0, 1 * f2.v());
                this.d.put((Object)string2, (Object)c3);
                c2 = c3;
            }
            new b(this.b, c2, b3, this.c).a(string, string2, b2, new d(){

                /*
                 * Enabled aggressive block sorting
                 * Enabled unnecessary exception pruning
                 * Enabled aggressive exception aggregation
                 */
                public final void a(String string) {
                    a a2;
                    a a3 = a2 = a.a();
                    synchronized (a3) {
                        b2.a("");
                        a.this.e.put((Object)string, (Object)false);
                        return;
                    }
                }
            });
            return;
        }
        e e4 = new e(0, "Banner request parameters or callback empty!");
        this.c.a(b3, e4, string2, null);
    }

    public final void b() {
        Map<String, Boolean> map;
        Map<String, Integer> map2;
        Map<String, Handler> map3;
        Map<String, c> map4 = this.d;
        if (map4 != null) {
            map4.clear();
        }
        if ((map = this.e) != null) {
            map.clear();
        }
        if ((map3 = this.f) != null) {
            for (Map.Entry entry : map3.entrySet()) {
                if (entry.getValue() == null) continue;
                ((Handler)entry.getValue()).removeCallbacksAndMessages(null);
            }
            this.f.clear();
        }
        if ((map2 = this.g) != null) {
            map2.clear();
        }
    }

    public final void b(final String string, final String string2, final com.mbridge.msdk.mbbanner.common.a.b b2, final com.mbridge.msdk.mbbanner.common.b.b b3) {
        if (b2 != null) {
            Handler handler;
            if (b2.b() <= 0) {
                return;
            }
            if (this.f.containsKey((Object)string2)) {
                handler = (Handler)this.f.get((Object)string2);
            } else {
                handler = new Handler();
                this.f.put((Object)string2, (Object)handler);
            }
            Runnable runnable = new Runnable(){

                public final void run() {
                    int n2;
                    if (a.this.e != null && a.this.e.containsKey((Object)string2) && ((Boolean)a.this.e.get((Object)string2)).booleanValue()) {
                        return;
                    }
                    if (a.this.g.containsKey((Object)string2) && ((n2 = ((Integer)a.this.g.get((Object)string2)).intValue()) == 2 || n2 == 4)) {
                        if (a.this.c != null) {
                            e e2 = new e(1, "banner load failed because env is exception");
                            a.this.c.a(b3, e2, string2, null);
                        }
                        return;
                    }
                    String string3 = SameMD5.getMD5(af.c());
                    try {
                        b2.a(true);
                        b2.c(string3);
                        com.mbridge.msdk.mbbanner.common.d.a.a("2000123", string2, string3, "auto_load", 296);
                    }
                    catch (Exception exception) {}
                    a.this.a(string, string2, b2, b3);
                }
            };
            handler.removeCallbacksAndMessages(null);
            handler.postDelayed(runnable, (long)b2.b());
        }
    }

}

