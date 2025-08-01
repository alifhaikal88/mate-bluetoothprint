/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.graphics.Bitmap
 *  android.graphics.Bitmap$Config
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.text.TextUtils
 *  android.widget.ImageView
 *  android.widget.ImageView$ScaleType
 *  com.bytedance.sdk.component.adexpress.c.a
 *  com.bytedance.sdk.component.d.h
 *  com.bytedance.sdk.component.d.i
 *  com.bytedance.sdk.component.d.j
 *  com.bytedance.sdk.component.d.k
 *  com.bytedance.sdk.component.d.o
 *  com.bytedance.sdk.openadsdk.core.o
 *  java.lang.CharSequence
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 *  java.util.Map
 */
package com.bytedance.sdk.openadsdk.k.a;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import android.text.TextUtils;
import android.widget.ImageView;
import com.bytedance.sdk.component.d.h;
import com.bytedance.sdk.component.d.i;
import com.bytedance.sdk.component.d.j;
import com.bytedance.sdk.component.d.k;
import com.bytedance.sdk.component.d.o;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.f.d;
import com.bytedance.sdk.openadsdk.k.a.b;
import com.bytedance.sdk.openadsdk.utils.ad;
import java.util.Map;

public class a {
    private int a(k k2) {
        Object object;
        Map map = k2.d();
        if (map != null && (object = map.get((Object)"image_size")) != null && object instanceof Integer) {
            return (Integer)object;
        }
        return 0;
    }

    protected void a() {
    }

    protected void a(int n2, String string, Throwable throwable, a a2) {
        if (a2 != null) {
            a2.a(n2, string, throwable);
        }
    }

    protected void a(k k2, a a2) {
        if (a2 != null) {
            Object object = k2.b();
            int n2 = this.a(k2);
            if (object instanceof byte[]) {
                a2.a(k2.a(), new b((byte[])object, n2));
            } else if (object instanceof Bitmap) {
                boolean bl = k2.c() instanceof Bitmap;
                Bitmap bitmap = null;
                if (bl) {
                    bitmap = (Bitmap)k2.c();
                }
                a2.a(k2.a(), new b((Bitmap)object, bitmap, n2));
            } else {
                a2.a(0, "not bitmap or gif result!", null);
            }
        }
        if (a2 != null) {
            a2.a();
        }
    }

    public void a(com.bytedance.sdk.openadsdk.k.a a2, final a a3, int n2, int n3, ImageView.ScaleType scaleType, String string, final int n4, q q2) {
        d.a(a2.a).a(a2.b).a(n2).b(n3).d(ad.d(com.bytedance.sdk.openadsdk.core.o.a())).c(ad.c(com.bytedance.sdk.openadsdk.core.o.a())).b(string).a(Bitmap.Config.RGB_565).a(scaleType).a(true ^ TextUtils.isEmpty((CharSequence)string)).a(new h(){

            public Bitmap a(Bitmap bitmap) {
                if (n4 <= 0) {
                    return bitmap;
                }
                if (Build.VERSION.SDK_INT >= 17) {
                    return com.bytedance.sdk.component.adexpress.c.a.a((Context)com.bytedance.sdk.openadsdk.core.o.a(), (Bitmap)bitmap, (int)n4);
                }
                return null;
            }
        }).a(new com.bytedance.sdk.openadsdk.f.b(q2, a2.a, new o(){

            public void a(int n2, String string, Throwable throwable) {
                a.this.a(n2, string, throwable, a3);
            }

            public void a(k k2) {
                a.this.a(k2, a3);
            }
        }));
        this.a();
    }

    public static interface a {
        public void a();

        public void a(int var1, String var2, Throwable var3);

        public void a(String var1, b var2);
    }

}

