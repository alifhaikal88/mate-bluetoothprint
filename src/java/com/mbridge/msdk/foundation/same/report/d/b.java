/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.foundation.same.net.f
 *  com.mbridge.msdk.foundation.same.net.f.a
 *  com.mbridge.msdk.foundation.same.net.k
 *  java.lang.Object
 *  java.lang.String
 */
package com.mbridge.msdk.foundation.same.report.d;

import com.mbridge.msdk.foundation.same.net.a.a;
import com.mbridge.msdk.foundation.same.net.f;
import com.mbridge.msdk.foundation.same.net.k;

public abstract class b
extends f<String> {
    private static final String TAG = "b";

    public void onError(a a2) {
        this.onFailed(com.mbridge.msdk.foundation.same.net.f.a.a((a)a2));
    }

    public abstract void onFailed(String var1);

    public void onSuccess(k<String> k2) {
        if (k2 != null) {
            this.onSuccess((String)k2.a);
        }
    }

    public abstract void onSuccess(String var1);
}

