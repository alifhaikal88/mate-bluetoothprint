/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.graphics.Bitmap
 *  android.widget.ImageView
 *  com.bytedance.sdk.component.d.k
 *  com.bytedance.sdk.component.d.o
 *  com.bytedance.sdk.openadsdk.core.l
 *  com.bytedance.sdk.openadsdk.core.model.q
 *  com.bytedance.sdk.openadsdk.utils.aa
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.Throwable
 *  java.lang.ref.WeakReference
 */
package com.bytedance.sdk.openadsdk.f;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.bytedance.sdk.component.d.k;
import com.bytedance.sdk.component.d.o;
import com.bytedance.sdk.openadsdk.core.l;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.f.b;
import com.bytedance.sdk.openadsdk.utils.aa;
import java.lang.ref.WeakReference;

public class c
implements o<Bitmap> {
    private final WeakReference<ImageView> a;
    private final String b = "ImageLoaderToViewWrapper";

    private c(ImageView imageView) {
        this.a = new WeakReference((Object)imageView);
    }

    public static o a(q q2, String string2, ImageView imageView) {
        return new b<Bitmap>(q2, string2, new c(imageView));
    }

    public void a(int n2, String string2, Throwable throwable) {
    }

    public void a(k<Bitmap> k2) {
        final ImageView imageView = (ImageView)this.a.get();
        if (imageView != null && k2.b() instanceof Bitmap) {
            final Bitmap bitmap = (Bitmap)k2.b();
            if (aa.e()) {
                imageView.setImageBitmap(bitmap);
                return;
            }
            l.c().post(new Runnable(){

                public void run() {
                    imageView.setImageBitmap(bitmap);
                }
            });
        }
    }

}

