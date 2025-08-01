/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.graphics.Bitmap
 *  android.os.Build
 *  android.os.Build$VERSION
 *  com.bytedance.sdk.component.d.c.a.c
 *  com.bytedance.sdk.component.d.q
 *  java.lang.Object
 *  java.lang.String
 */
package com.bytedance.sdk.component.d.c.a.b;

import android.graphics.Bitmap;
import android.os.Build;
import com.bytedance.sdk.component.d.c.a.c;
import com.bytedance.sdk.component.d.q;

public class b
implements q {
    private int a;
    private int b;
    private int c;
    private c<String, Bitmap> d;

    public b(int n2, int n3) {
        this.c = n2;
        this.a = n3;
        this.d = new c<String, Bitmap>(n2){

            protected int a(String string, Bitmap bitmap) {
                if (bitmap == null) {
                    return 0;
                }
                return b.a(bitmap);
            }

            protected /* synthetic */ int b(Object object, Object object2) {
                return this.a((String)object, (Bitmap)object2);
            }
        };
    }

    public static int a(Bitmap bitmap) {
        if (bitmap == null) {
            return 0;
        }
        if (Build.VERSION.SDK_INT >= 19) {
            return bitmap.getAllocationByteCount();
        }
        if (Build.VERSION.SDK_INT >= 12) {
            return bitmap.getByteCount();
        }
        return bitmap.getRowBytes() * bitmap.getHeight();
    }

    public Bitmap a(String string) {
        return (Bitmap)this.d.a((Object)string);
    }

    public boolean a(String string, Bitmap bitmap) {
        if (string != null && bitmap != null) {
            this.d.a((Object)string, (Object)bitmap);
            return true;
        }
        return false;
    }

    public boolean b(String string) {
        return this.d.a((Object)string) != null;
    }

}

