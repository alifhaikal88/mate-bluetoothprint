/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.graphics.Bitmap
 *  com.bytedance.sdk.component.d.c.a.b
 *  com.bytedance.sdk.component.d.q
 *  java.lang.Object
 *  java.lang.String
 */
package com.bytedance.sdk.component.d.c.a.b;

import android.graphics.Bitmap;
import com.bytedance.sdk.component.d.c.a.b;
import com.bytedance.sdk.component.d.q;

public class d
implements q {
    private final q a;
    private final b b;

    public d(q q2) {
        this(q2, null);
    }

    public d(q q2, b b2) {
        this.a = q2;
        this.b = b2;
    }

    public Bitmap a(String string) {
        Bitmap bitmap = (Bitmap)this.a.a((Object)string);
        b b2 = this.b;
        if (b2 != null) {
            b2.b((Object)string, (Object)bitmap);
        }
        return bitmap;
    }

    public boolean a(String string, Bitmap bitmap) {
        boolean bl = this.a.a((Object)string, (Object)bitmap);
        b b2 = this.b;
        if (b2 != null) {
            b2.a((Object)string, (Object)bl);
        }
        return bl;
    }

    public boolean b(String string) {
        return this.a.b((Object)string);
    }
}

