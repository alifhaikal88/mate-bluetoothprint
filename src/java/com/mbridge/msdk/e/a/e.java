/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.util.Log
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 */
package com.mbridge.msdk.e.a;

import android.util.Log;
import com.mbridge.msdk.e.a.r;
import com.mbridge.msdk.e.a.u;

public final class e
implements r {
    private int a;
    private int b;
    private final int c;
    private final float d;

    public e() {
        this(2500, 1, 1.0f);
    }

    public e(int n2, int n3, float f2) {
        this.a = n2;
        this.c = n3;
        this.d = f2;
    }

    @Override
    public final int a() {
        return this.a;
    }

    @Override
    public final void a(u u2) throws u {
        int n2;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("============= retry: ");
        stringBuilder.append((Object)u2);
        Log.d((String)"DefaultRetryPolicy", (String)stringBuilder.toString());
        int n3 = this.b;
        int n4 = 1;
        this.b = n2 = n3 + n4;
        int n5 = this.a;
        this.a = n5 + (int)((float)n5 * this.d);
        if (n2 > this.c) {
            n4 = 0;
        }
        if (n4 != 0) {
            return;
        }
        throw u2;
    }

    @Override
    public final int b() {
        return this.b;
    }
}

