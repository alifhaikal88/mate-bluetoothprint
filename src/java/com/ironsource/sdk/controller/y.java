/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  com.ironsource.environment.StringUtils
 *  com.ironsource.sdk.service.c
 *  com.ironsource.sdk.service.d
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Iterator
 *  org.json.JSONObject
 */
package com.ironsource.sdk.controller;

import android.content.Context;
import com.ironsource.environment.StringUtils;
import com.ironsource.environment.e.b;
import com.ironsource.sdk.service.c;
import com.ironsource.sdk.service.d;
import java.util.Iterator;
import org.json.JSONObject;

public class y {
    static final String a = "y";
    d b;
    c c;
    Context d;
    private final String e = "oneToken";
    private b f;

    public y(Context context, d d2) {
        this.b = d2;
        this.d = context;
        this.c = new c();
        this.f = new b();
    }

    JSONObject a() {
        JSONObject jSONObject = this.f.a();
        Iterator iterator = jSONObject.keys();
        while (iterator.hasNext()) {
            String string = (String)iterator.next();
            Object object = jSONObject.get(string);
            if (!(object instanceof String)) continue;
            jSONObject.put(string, (Object)StringUtils.encodeURI((String)((String)object)));
        }
        return jSONObject;
    }

    static final class a {
        String a;
        JSONObject b;
        String c;
        String d;

        private a() {
        }

        /* synthetic */ a(byte by) {
            this();
        }
    }

}

