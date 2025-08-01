/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  com.mbridge.msdk.c.c
 *  com.mbridge.msdk.c.d
 *  com.mbridge.msdk.c.f
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.lang.Throwable
 *  java.util.ArrayList
 *  java.util.Arrays
 *  java.util.Collection
 *  java.util.List
 *  java.util.Map
 *  java.util.Map$Entry
 *  java.util.Set
 *  java.util.concurrent.ConcurrentHashMap
 *  org.json.JSONObject
 */
package com.mbridge.msdk.foundation.same.net.f;

import android.text.TextUtils;
import com.mbridge.msdk.c.f;
import com.mbridge.msdk.foundation.same.net.g.d;
import com.mbridge.msdk.foundation.same.net.k;
import com.mbridge.msdk.foundation.tools.aa;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

public final class c {
    private final String a = "IDErrorUtil";
    private int b;
    private ArrayList<Integer> c = new ArrayList();
    private ConcurrentHashMap<String, a> d = new ConcurrentHashMap();

    private c() {
        com.mbridge.msdk.c.c c2 = com.mbridge.msdk.c.d.a().b(com.mbridge.msdk.foundation.controller.b.d().h());
        if (c2 == null) {
            c2 = com.mbridge.msdk.c.d.a().b();
        }
        this.b = 1000 * c2.aC();
        if (c2.aD() != null && c2.aD().size() > 0) {
            this.c.addAll((Collection)c2.aD());
            return;
        }
        ArrayList<Integer> arrayList = this.c;
        Object[] arrobject = new Integer[]{-1, -10, -1201, -1202, -1203, -1205, -1206, -1208, -1301, -1302, -1305, -1306, -1307, -1915, 10602, 10603, 10604, 10609, 10610, 10616};
        arrayList.addAll((Collection)Arrays.asList((Object[])arrobject));
    }

    private a a(String string2) {
        c c2 = this;
        synchronized (c2) {
            block7 : {
                a a2;
                block9 : {
                    block8 : {
                        if (!this.d.containsKey((Object)string2) || (a2 = (a)this.d.get((Object)string2)) == null) break block7;
                        int n2 = a2.b;
                        if (n2 != -1) break block8;
                        return a2;
                    }
                    try {
                        long l2 = a2.a + (long)this.b;
                        if (System.currentTimeMillis() <= l2) break block9;
                        this.d.remove((Object)string2);
                        if (this.d.size() > 0) {
                            for (Map.Entry entry : this.d.entrySet()) {
                                a a3 = (a)entry.getValue();
                                if (System.currentTimeMillis() - a3.a <= (long)this.b) continue;
                                this.d.remove(entry.getKey());
                            }
                        }
                        return null;
                    }
                    catch (Throwable throwable) {}
                    {
                        throw throwable;
                    }
                }
                return a2;
            }
            return null;
        }
    }

    public static c a() {
        return b.a;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final k a(d d2) {
        int n2;
        String string2 = (String)d2.c().get((Object)"app_id");
        String string3 = (String)d2.c().get((Object)"placement_id");
        String string4 = (String)d2.c().get((Object)"unit_id");
        String string5 = (String)d2.c().get((Object)"ad_type");
        String string6 = (String)d2.c().get((Object)"token");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append("_");
        stringBuilder.append(string3);
        stringBuilder.append("_");
        stringBuilder.append(string4);
        stringBuilder.append("_");
        stringBuilder.append(string5);
        String string7 = stringBuilder.toString();
        a a2 = this.a(string7);
        ArrayList arrayList = new ArrayList();
        arrayList.add((Object)new com.mbridge.msdk.foundation.same.net.c.b("data_res_type", "1"));
        if (a2 == null || TextUtils.isEmpty((CharSequence)a2.c)) return null;
        if (a2.b != -1) {
            return k.a(new JSONObject(a2.c), new com.mbridge.msdk.foundation.same.net.e.c(200, a2.c.getBytes(), (List<com.mbridge.msdk.foundation.same.net.c.b>)arrayList));
        }
        if (!TextUtils.isEmpty((CharSequence)string6)) {
            return null;
        }
        if (string5 == null) return null;
        if (TextUtils.isEmpty((CharSequence)string5) || (n2 = Integer.parseInt((String)string5)) == 287 || n2 == 94) return null;
        try {
            long l2 = (long)(1000 * com.mbridge.msdk.c.d.a().d(string2, string4).w()) + a2.a;
            if (System.currentTimeMillis() < l2) {
                return k.a(new JSONObject(a2.c), new com.mbridge.msdk.foundation.same.net.e.c(200, a2.c.getBytes(), (List<com.mbridge.msdk.foundation.same.net.c.b>)arrayList));
            }
            this.d.remove((Object)string7);
            return null;
        }
        catch (Exception exception) {
            aa.d("IDErrorUtil", exception.getMessage());
        }
        return null;
    }

    public final void a(String string2, int n2, String string3, long l2) {
        c c2 = this;
        synchronized (c2) {
            block7 : {
                block6 : {
                    boolean bl = this.d.containsKey((Object)string2);
                    if (!bl) break block6;
                    return;
                }
                boolean bl = TextUtils.isEmpty((CharSequence)string3);
                if (!bl) break block7;
                return;
            }
            if (this.c.contains((Object)n2)) {
                a a2 = new a(l2, n2, string3);
                this.d.put((Object)string2, (Object)a2);
            }
            return;
        }
    }

    private static final class a {
        public long a;
        public int b;
        public String c;

        public a(long l2, int n2, String string2) {
            this.a = l2;
            this.b = n2;
            this.c = string2;
        }
    }

    private static final class b {
        private static final c a = new c();
    }

}

