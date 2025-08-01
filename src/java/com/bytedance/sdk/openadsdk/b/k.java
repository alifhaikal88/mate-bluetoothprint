/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.bytedance.sdk.component.utils.h
 *  com.bytedance.sdk.openadsdk.utils.m
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.Throwable
 *  org.json.JSONObject
 */
package com.bytedance.sdk.openadsdk.b;

import com.bytedance.sdk.component.utils.h;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.utils.m;
import org.json.JSONObject;

public class k {
    public static void a(final q q2, final String string) {
        if (q2 != null) {
            h.a().post(new Runnable(){

                public void run() {
                    try {
                        m.a((String)q2.ao().toString(), (String)string);
                    }
                    catch (Throwable throwable) {}
                }
            });
        }
    }

}

