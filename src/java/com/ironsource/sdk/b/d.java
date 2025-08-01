/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Boolean
 *  java.lang.Object
 *  java.lang.String
 *  java.util.HashMap
 *  java.util.Map
 *  org.json.JSONObject
 */
package com.ironsource.sdk.b;

import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

public final class d {
    HashMap<String, Boolean> a = new HashMap<String, Boolean>(this){
        private /* synthetic */ d a;
        {
            this.a = d2;
            int n2 = this.a.b;
            boolean bl = true;
            boolean bl2 = n2 == 0;
            this.put((Object)"isVisible", (Object)bl2);
            if (this.a.c != 0) {
                bl = false;
            }
            this.put((Object)"isWindowVisible", (Object)bl);
            this.put((Object)"isShown", (Object)Boolean.FALSE);
            this.put((Object)"isViewVisible", (Object)Boolean.FALSE);
        }
    };
    int b = 4;
    int c = 4;

    d() {
    }

    public final JSONObject a() {
        return new JSONObject(this.a);
    }

}

