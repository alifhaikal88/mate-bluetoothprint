/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.bytedance.sdk.openadsdk.j.a
 *  com.bytedance.sdk.openadsdk.j.b
 *  java.lang.Exception
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.String
 *  java.util.ArrayList
 *  java.util.Collection
 *  org.json.JSONArray
 *  org.json.JSONObject
 */
package com.bytedance.sdk.openadsdk.core.model;

import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.j.a;
import java.util.ArrayList;
import java.util.Collection;
import org.json.JSONArray;
import org.json.JSONObject;

public class b {
    public String a;
    public int b;
    public int c = 1;
    public ArrayList<Integer> d;
    public AdSlot e;

    public static void a(final b b2) {
        if (b2 != null) {
            if (b2.d() == null) {
                return;
            }
            int n2 = b2.b();
            if (n2 < 0) {
                if (n2 == -8) {
                    return;
                }
                com.bytedance.sdk.openadsdk.j.b.a();
                com.bytedance.sdk.openadsdk.j.b.a((String)"rd_client_custom_error", (boolean)false, (a)new a(){

                    public com.bytedance.sdk.openadsdk.j.a.a getLogStats() throws Exception {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("from", b2.c());
                        jSONObject.put("err_code", b2.b());
                        jSONObject.put("server_res_str", (Object)b2.a());
                        if (b2.e() != null && b2.e().size() > 0) {
                            jSONObject.put("mate_unavailable_code_list", (Object)new JSONArray(b2.e()).toString());
                        }
                        l.b("AdLogInfoModel", new Object[]{"rd_client_custom_error = ", jSONObject});
                        return ((com.bytedance.sdk.openadsdk.j.a.b)com.bytedance.sdk.openadsdk.j.a.b.b().a("rd_client_custom_error").a(b2.d().getDurationSlotType())).b(jSONObject.toString());
                    }
                });
            }
        }
    }

    public String a() {
        return this.a;
    }

    public void a(int n2) {
        this.b = n2;
    }

    public void a(AdSlot adSlot) {
        this.e = adSlot;
    }

    public void a(String string) {
        this.a = string;
    }

    public void a(ArrayList<Integer> arrayList) {
        this.d = arrayList;
    }

    public int b() {
        return this.b;
    }

    public void b(int n2) {
        this.c = n2;
    }

    public int c() {
        return this.c;
    }

    public AdSlot d() {
        return this.e;
    }

    public ArrayList<Integer> e() {
        return this.d;
    }

}

