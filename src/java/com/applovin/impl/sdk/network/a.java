/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.impl.sdk.e.d
 *  com.applovin.impl.sdk.e.r
 *  com.applovin.impl.sdk.e.x
 *  com.applovin.impl.sdk.network.c
 *  com.applovin.impl.sdk.o
 *  java.lang.Object
 *  java.lang.String
 *  org.json.JSONObject
 */
package com.applovin.impl.sdk.network;

import com.applovin.impl.sdk.e.d;
import com.applovin.impl.sdk.e.r;
import com.applovin.impl.sdk.e.x;
import com.applovin.impl.sdk.l;
import com.applovin.impl.sdk.network.c;
import com.applovin.impl.sdk.o;
import org.json.JSONObject;

public class a
extends d {
    private final String a;
    private final c<JSONObject> b;

    public a(String string, c<JSONObject> c2, o o2) {
        super("CommunicatorRequestTask", o2, string);
        this.a = string;
        this.b = c2;
    }

    public void run() {
        this.f.G().a((d)new x<JSONObject>(this.b, this.f, this.g()){

            public void a(int n2, String string, JSONObject jSONObject) {
                this.f.X().a(a.this.a, a.this.b.a(), n2, (Object)jSONObject, string, false);
            }

            public void a(JSONObject jSONObject, int n2) {
                this.f.X().a(a.this.a, a.this.b.a(), n2, (Object)jSONObject, null, true);
            }
        });
    }

}

