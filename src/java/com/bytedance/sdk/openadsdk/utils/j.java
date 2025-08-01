/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.graphics.Bitmap
 *  android.graphics.BitmapFactory
 *  android.graphics.drawable.BitmapDrawable
 *  android.graphics.drawable.ColorDrawable
 *  android.graphics.drawable.Drawable
 *  android.widget.ImageView
 *  android.widget.ImageView$ScaleType
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 */
package com.bytedance.sdk.openadsdk.utils;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.k.a.a;
import com.bytedance.sdk.openadsdk.k.a.b;
import com.bytedance.sdk.openadsdk.k.a.c;

public class j {
    public static Drawable a(byte[] arrby, int n2) {
        if (arrby != null && arrby.length > 0) {
            try {
                BitmapDrawable bitmapDrawable = new BitmapDrawable(BitmapFactory.decodeByteArray((byte[])arrby, (int)0, (int)arrby.length));
                return bitmapDrawable;
            }
            catch (Throwable throwable) {
                return new ColorDrawable(0);
            }
        }
        return new ColorDrawable(0);
    }

    public static void a(com.bytedance.sdk.openadsdk.k.a a2, int n2, int n3, a a3, String string) {
        j.a(a2, n2, n3, a3, string, 0);
    }

    public static void a(com.bytedance.sdk.openadsdk.k.a a2, int n2, int n3, final a a3, String string, int n4) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(" getImageBytes url ");
        stringBuilder.append((Object)a2);
        l.e("splashLoadAd", stringBuilder.toString());
        com.bytedance.sdk.openadsdk.k.c.a().c().a(a2, new a.a(){

            @Override
            public void a() {
                a a2 = a3;
                if (a2 != null) {
                    a2.b();
                }
            }

            @Override
            public void a(int n2, String string, Throwable throwable) {
                a a2 = a3;
                if (a2 != null) {
                    a2.a();
                }
            }

            @Override
            public void a(String string, b b2) {
                a a2;
                if (b2.d() && (a2 = a3) != null) {
                    a2.a(b2);
                    return;
                }
                a a32 = a3;
                if (a32 != null) {
                    a32.a();
                }
            }
        }, n2, n3, ImageView.ScaleType.CENTER_INSIDE, string, n4, null);
    }

    public static interface a {
        public void a();

        public void a(b var1);

        public void b();
    }

}

