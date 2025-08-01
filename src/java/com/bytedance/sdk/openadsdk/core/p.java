/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 *  java.util.List
 *  org.json.JSONObject
 */
package com.bytedance.sdk.openadsdk.core;

import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.b.e;
import com.bytedance.sdk.openadsdk.core.model.s;
import com.bytedance.sdk.openadsdk.core.q;
import java.util.List;
import org.json.JSONObject;

public interface p<T> {
    public com.bytedance.sdk.component.adexpress.a.c.a a();

    public e a(JSONObject var1);

    public e a(JSONObject var1, String var2, boolean var3);

    public void a(AdSlot var1, s var2, int var3, a var4);

    public void a(String var1);

    public void a(String var1, List<FilterWord> var2, String var3, String var4);

    public void a(JSONObject var1, b var2);

    public void a(JSONObject var1, String var2);

    public static interface a {
        public void a(int var1, String var2);

        public void a(com.bytedance.sdk.openadsdk.core.model.a var1, com.bytedance.sdk.openadsdk.core.model.b var2);
    }

    public static interface b {
        public void a(int var1, String var2);

        public void a(q.b var1);
    }

}

