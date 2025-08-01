/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.graphics.Bitmap
 *  com.bytedance.sdk.component.d.b
 *  com.bytedance.sdk.component.d.c.b.a
 *  com.bytedance.sdk.component.d.c.f
 *  com.bytedance.sdk.component.d.d.k
 *  com.bytedance.sdk.component.d.f
 *  com.bytedance.sdk.component.d.q
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 */
package com.bytedance.sdk.component.d.d;

import android.graphics.Bitmap;
import com.bytedance.sdk.component.d.b;
import com.bytedance.sdk.component.d.c.c;
import com.bytedance.sdk.component.d.d.a;
import com.bytedance.sdk.component.d.d.h;
import com.bytedance.sdk.component.d.d.i;
import com.bytedance.sdk.component.d.d.k;
import com.bytedance.sdk.component.d.d.m;
import com.bytedance.sdk.component.d.f;
import com.bytedance.sdk.component.d.q;

public class e
extends a {
    private byte[] a;
    private f b;

    public e(byte[] arrby, f f2) {
        this.a = arrby;
        this.b = f2;
    }

    private void a(int n2, String string, Throwable throwable, c c2) {
        if (this.b == null) {
            c2.a((i)new k());
            return;
        }
        c2.a(new h(n2, string, throwable));
    }

    @Override
    public String a() {
        return "decode";
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void a(c c2) {
        com.bytedance.sdk.component.d.c.f f2 = c2.r();
        com.bytedance.sdk.component.d.c.b.a a2 = f2.a(c2);
        try {
            Bitmap bitmap = a2.a(this.a);
            if (bitmap != null) {
                c2.a(new m<Bitmap>(bitmap, this.b, false));
                String string = c2.e();
                f2.a(c2.s()).a((Object)string, (Object)bitmap);
                return;
            }
            this.a(1002, "decode failed bitmap null", null, c2);
            return;
        }
        catch (Throwable throwable) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("decode failed:");
            stringBuilder.append(throwable.getMessage());
            this.a(1002, stringBuilder.toString(), throwable, c2);
            return;
        }
    }
}

