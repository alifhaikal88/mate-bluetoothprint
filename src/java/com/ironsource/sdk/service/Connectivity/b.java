/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.os.Build
 *  android.os.Build$VERSION
 *  com.ironsource.environment.c
 *  com.ironsource.sdk.utils.Logger
 *  java.lang.Class
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  org.json.JSONObject
 */
package com.ironsource.sdk.service.Connectivity;

import android.content.Context;
import android.os.Build;
import com.ironsource.sdk.service.Connectivity.a;
import com.ironsource.sdk.service.Connectivity.c;
import com.ironsource.sdk.service.Connectivity.d;
import com.ironsource.sdk.service.Connectivity.e;
import com.ironsource.sdk.utils.Logger;
import org.json.JSONObject;

public abstract class b
implements d {
    public c a;

    protected b(JSONObject jSONObject, Context context) {
        c c2;
        if (jSONObject.optInt("connectivityStrategy") == 1) {
            c2 = new a(this);
        } else {
            boolean bl = com.ironsource.environment.c.b((Context)context, (String)"android.permission.ACCESS_NETWORK_STATE");
            c2 = Build.VERSION.SDK_INT >= 23 && bl ? new e(this) : new a(this);
        }
        this.a = c2;
        StringBuilder stringBuilder = new StringBuilder("created ConnectivityAdapter with strategy ");
        stringBuilder.append(this.a.getClass().getSimpleName());
        Logger.i((String)"b", (String)stringBuilder.toString());
    }

    @Override
    public void a() {
    }

    @Override
    public void a(String string) {
    }

    @Override
    public void a(String string, JSONObject jSONObject) {
    }
}

