/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  com.bytedance.sdk.component.e.a.b.b
 *  com.bytedance.sdk.component.e.a.b.c
 *  com.bytedance.sdk.component.e.a.b.c.a
 *  com.bytedance.sdk.component.e.a.b.c.b
 *  com.bytedance.sdk.component.e.a.d.a
 *  com.bytedance.sdk.component.g.h
 *  com.bytedance.sdk.openadsdk.b.a.a
 *  com.bytedance.sdk.openadsdk.b.a.b
 *  com.bytedance.sdk.openadsdk.core.o
 *  com.bytedance.sdk.openadsdk.core.p
 *  com.bytedance.sdk.openadsdk.utils.aa
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.System
 *  java.lang.Throwable
 *  java.util.ArrayList
 *  java.util.HashMap
 *  java.util.Iterator
 *  java.util.List
 *  java.util.Map
 *  java.util.Map$Entry
 *  java.util.Set
 *  org.json.JSONArray
 *  org.json.JSONObject
 */
package com.bytedance.sdk.openadsdk.b.a;

import android.text.TextUtils;
import com.bytedance.sdk.component.g.h;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.openadsdk.b.a;
import com.bytedance.sdk.openadsdk.b.a.b;
import com.bytedance.sdk.openadsdk.b.a.c;
import com.bytedance.sdk.openadsdk.b.e;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.core.p;
import com.bytedance.sdk.openadsdk.core.settings.k;
import com.bytedance.sdk.openadsdk.j.c.b;
import com.bytedance.sdk.openadsdk.utils.aa;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

public class j
implements com.bytedance.sdk.component.e.a.b.c {
    public p<a> a;
    private final c b = new c();

    private boolean a(List<a> list, e e2) {
        if (this.c(list)) {
            return false;
        }
        int n2 = e2.b;
        boolean bl = false;
        if (n2 >= 400) {
            int n3 = e2.b;
            bl = false;
            if (n3 < 500) {
                bl = true;
            }
        }
        return bl;
    }

    private boolean c(List<a> list) {
        if (list != null) {
            if (list.size() == 0) {
                return true;
            }
            JSONObject jSONObject = ((a)list.get(0)).c();
            if (jSONObject != null) {
                return TextUtils.isEmpty((CharSequence)jSONObject.optString("app_log_url"));
            }
        }
        return true;
    }

    private HashMap<String, List<com.bytedance.sdk.component.e.a.d.a>> d(List<com.bytedance.sdk.component.e.a.d.a> list) {
        HashMap hashMap = new HashMap();
        new ArrayList();
        for (int i2 = 0; i2 < list.size(); ++i2) {
            com.bytedance.sdk.component.e.a.d.a a2 = (com.bytedance.sdk.component.e.a.d.a)list.get(i2);
            JSONObject jSONObject = a2.g();
            if (jSONObject == null) continue;
            String string = jSONObject.optString("app_log_url");
            List list2 = (List)hashMap.get((Object)string);
            if (list2 == null) {
                list2 = new ArrayList();
                hashMap.put((Object)string, (Object)list2);
            }
            list2.add((Object)a2);
        }
        return hashMap;
    }

    public e a(List<a> list) {
        if (this.a == null) {
            this.a = o.c();
        }
        if (this.a == null) {
            return null;
        }
        int n2 = com.bytedance.sdk.openadsdk.core.settings.o.ai().af();
        if (3 == n2) {
            List<a> list2 = this.b.a(list, false);
            long l2 = System.currentTimeMillis();
            JSONObject jSONObject = this.b.a();
            JSONObject jSONObject2 = this.b.a(list2, l2, jSONObject, true);
            return this.a.a(jSONObject2, this.b.a(list), true);
        }
        if (2 == n2) {
            long l3 = System.currentTimeMillis();
            JSONObject jSONObject = this.b.a();
            List<a> list3 = this.b.a(list, true);
            JSONObject jSONObject3 = this.b.a(list3, l3, jSONObject, true);
            this.a.a(jSONObject3, this.b.a(list), true);
            List<a> list4 = this.b.b(list);
            JSONObject jSONObject4 = this.b.a(list4, l3, jSONObject, false);
            return this.a.a(jSONObject4, this.b.a(list), false);
        }
        long l4 = System.currentTimeMillis();
        JSONObject jSONObject = this.b.a();
        JSONObject jSONObject5 = this.b.a(list, l4, jSONObject, false);
        return this.a.a(jSONObject5, this.b.a(list), false);
    }

    public void a(final List<com.bytedance.sdk.component.e.a.d.a> list, final com.bytedance.sdk.component.e.a.b.b b2) {
        if (list != null) {
            if (list.isEmpty()) {
                return;
            }
            com.bytedance.sdk.component.e.a.d.a a2 = (com.bytedance.sdk.component.e.a.d.a)list.get(0);
            if (a2 == null) {
                return;
            }
            byte by = a2.d();
            ArrayList arrayList = new ArrayList();
            if (by == 0) {
                h h2 = new h("upload_ad_event", (List)arrayList){
                    final /* synthetic */ List c;
                    {
                        this.c = list2;
                        super(string);
                    }

                    public void run() {
                        Iterator iterator;
                        try {
                            iterator = j.this.d((List<com.bytedance.sdk.component.e.a.d.a>)list).entrySet().iterator();
                        }
                        catch (Throwable throwable) {
                            l.e("OverSeaEventUploadImp", throwable.getMessage());
                            iterator = null;
                        }
                        if (iterator == null) {
                            com.bytedance.sdk.component.e.a.b.b b22 = b2;
                            if (b22 != null) {
                                b22.a(this.c);
                            }
                            return;
                        }
                        while (iterator.hasNext()) {
                            boolean bl;
                            List list2;
                            e e2;
                            block13 : {
                                com.bytedance.sdk.openadsdk.b.a.a.a((b)com.bytedance.sdk.openadsdk.b.a.a.d);
                                list2 = (List)((Map.Entry)iterator.next()).getValue();
                                ArrayList arrayList = new ArrayList();
                                for (com.bytedance.sdk.component.e.a.d.a a2 : list2) {
                                    JSONObject jSONObject = a2.g();
                                    arrayList.add((Object)new a(a2.c(), jSONObject));
                                }
                                e2 = j.this.a((List<a>)arrayList);
                                if (b2 == null || e2 == null) continue;
                                bl = e2.d;
                                if (!j.this.a((List<a>)((List)arrayList), e2)) break block13;
                                bl = true;
                            }
                            com.bytedance.sdk.component.e.a.b.c.b b3 = new com.bytedance.sdk.component.e.a.b.c.b(e2.a, e2.b, e2.c, bl, "");
                            this.c.add((Object)new com.bytedance.sdk.component.e.a.b.c.a(b3, list2));
                            if (e2.b == 200) {
                                com.bytedance.sdk.openadsdk.b.a.a.a((b)com.bytedance.sdk.openadsdk.b.a.a.d, (boolean)true);
                                continue;
                            }
                            if (!bl) continue;
                            try {
                                com.bytedance.sdk.openadsdk.b.a.a.a((b)com.bytedance.sdk.openadsdk.b.a.a.d, (boolean)false);
                            }
                            catch (Throwable throwable) {
                                l.e("OverSeaEventUploadImp", throwable.getMessage());
                            }
                        }
                        com.bytedance.sdk.component.e.a.b.b b4 = b2;
                        if (b4 != null) {
                            b4.a(this.c);
                        }
                    }
                };
                aa.b((h)h2, (int)10);
                return;
            }
            if (by == 1) {
                ArrayList arrayList2 = new ArrayList();
                for (com.bytedance.sdk.component.e.a.d.a a3 : list) {
                    JSONObject jSONObject = a3.g();
                    arrayList2.add((Object)new b.a(a3.c(), jSONObject));
                }
                com.bytedance.sdk.openadsdk.b.a.a.a((b)com.bytedance.sdk.openadsdk.b.a.a.e);
                if (arrayList2.size() > 0) {
                    h h3 = new h("upload_stats_event", (List)arrayList2, b2, (List)arrayList, list){
                        final /* synthetic */ List a;
                        final /* synthetic */ com.bytedance.sdk.component.e.a.b.b b;
                        final /* synthetic */ List c;
                        final /* synthetic */ List d;
                        {
                            this.a = list;
                            this.b = b2;
                            this.c = list2;
                            this.d = list3;
                            super(string);
                        }

                        public void run() {
                            e e2 = j.this.b((List<b.a>)this.a);
                            if (this.b != null && e2 != null) {
                                com.bytedance.sdk.component.e.a.b.c.b b2 = new com.bytedance.sdk.component.e.a.b.c.b(e2.a, e2.b, e2.c, e2.d, "");
                                this.c.add((Object)new com.bytedance.sdk.component.e.a.b.c.a(b2, this.d));
                                this.b.a(this.c);
                                if (e2.b == 200) {
                                    com.bytedance.sdk.openadsdk.b.a.a.a((b)com.bytedance.sdk.openadsdk.b.a.a.e, (boolean)true);
                                    return;
                                }
                                if (e2.d) {
                                    com.bytedance.sdk.openadsdk.b.a.a.a((b)com.bytedance.sdk.openadsdk.b.a.a.e, (boolean)false);
                                }
                            }
                        }
                    };
                    aa.b((h)h3, (int)5);
                }
            }
        }
    }

    public e b(List<b.a> list) {
        if (this.a == null) {
            this.a = o.c();
        }
        if (list != null && list.size() != 0 && k.a()) {
            JSONObject jSONObject;
            jSONObject = new JSONObject();
            try {
                JSONArray jSONArray = new JSONArray();
                Iterator iterator = list.iterator();
                while (iterator.hasNext()) {
                    jSONArray.put((Object)((b.a)iterator.next()).b);
                }
                jSONObject.put("stats_list", (Object)jSONArray);
                long l2 = System.currentTimeMillis() / 1000L;
                jSONObject.put("ts", l2);
                jSONObject.put("req_sign", (Object)com.bytedance.sdk.component.utils.e.a(String.valueOf((long)l2).concat("stats_list")));
            }
            catch (Exception exception) {}
            return this.a.a(jSONObject);
        }
        return null;
    }

}

