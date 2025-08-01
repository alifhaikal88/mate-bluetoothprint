/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.graphics.Bitmap
 *  java.lang.Object
 *  java.lang.OutOfMemoryError
 *  java.lang.String
 *  java.util.List
 *  java.util.Map
 */
package com.bytedance.sdk.openadsdk.k.a;

import android.graphics.Bitmap;
import com.bytedance.sdk.component.utils.d;
import com.bytedance.sdk.component.utils.l;
import java.util.List;
import java.util.Map;

public class b {
    int a;
    private byte[] b = null;
    private Bitmap c = null;
    private Bitmap d = null;
    private List<Object> e = null;
    private Map<String, String> f = null;

    public b(Bitmap bitmap, Bitmap bitmap2, int n2) {
        this.d = bitmap2;
        this.c = bitmap;
        this.a = n2;
    }

    public b(byte[] arrby, int n2) {
        this.b = arrby;
        this.a = n2;
    }

    public Bitmap a() {
        return this.c;
    }

    public Bitmap b() {
        return this.d;
    }

    public byte[] c() {
        try {
            if (this.b == null) {
                this.b = d.a(this.c);
            }
        }
        catch (OutOfMemoryError outOfMemoryError) {
            l.e("GifRequestResult", outOfMemoryError.getMessage());
        }
        return this.b;
    }

    public boolean d() {
        if (this.c != null) {
            return true;
        }
        byte[] arrby = this.b;
        return arrby != null && arrby.length > 0;
    }
}

