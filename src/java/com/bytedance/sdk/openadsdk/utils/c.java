/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.Context
 *  android.content.res.Resources
 *  android.graphics.Bitmap
 *  android.graphics.BitmapFactory
 *  android.graphics.Shader
 *  android.graphics.Shader$TileMode
 *  android.graphics.drawable.BitmapDrawable
 *  android.graphics.drawable.Drawable
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.text.TextUtils
 *  android.util.Base64
 *  android.util.DisplayMetrics
 *  android.view.View
 *  android.view.View$OnLayoutChangeListener
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.view.ViewGroupOverlay
 *  android.view.ViewOverlay
 *  android.view.Window
 *  com.bytedance.sdk.openadsdk.utils.i
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 */
package com.bytedance.sdk.openadsdk.utils;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.util.Base64;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewGroupOverlay;
import android.view.ViewOverlay;
import android.view.Window;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.utils.i;

public class c {
    private static Drawable a(Resources resources, q q2) {
        try {
            String string = q2.bq();
            if (TextUtils.isEmpty((CharSequence)string)) {
            }
            byte[] arrby = Base64.decode((String)string, (int)0);
            BitmapDrawable bitmapDrawable = new BitmapDrawable(resources, BitmapFactory.decodeByteArray((byte[])arrby, (int)0, (int)arrby.length));
            bitmapDrawable.setTileModeXY(Shader.TileMode.REPEAT, Shader.TileMode.REPEAT);
            bitmapDrawable.setTargetDensity(resources.getDisplayMetrics());
            return bitmapDrawable;
        }
        finally {
            return null;
        }
    }

    public static void a(Activity activity, q q2) {
        if (activity != null && q2 != null) {
            Drawable drawable2;
            block8 : {
                if (TextUtils.isEmpty((CharSequence)q2.bq())) {
                    return;
                }
                if (activity.getWindow().getDecorView().getTag(i.bu) != null) {
                    return;
                }
                activity.getWindow().getDecorView().setTag(i.bu, (Object)i.bu);
                drawable2 = c.a(activity.getResources(), q2);
                if (drawable2 != null) break block8;
                return;
            }
            try {
                if (Build.VERSION.SDK_INT >= 23) {
                    activity.getWindow().getDecorView().setForeground(drawable2);
                    return;
                }
                if (Build.VERSION.SDK_INT >= 18) {
                    activity.getWindow().getDecorView().getOverlay().add(drawable2);
                    activity.getWindow().getDecorView().addOnLayoutChangeListener((View.OnLayoutChangeListener)new a(drawable2));
                    return;
                }
                View view = new View((Context)activity);
                view.setBackground(drawable2);
                view.setClickable(false);
                view.setFocusable(false);
                activity.getWindow().addContentView(view, new ViewGroup.LayoutParams(-1, -1));
                return;
            }
            catch (Throwable throwable) {
                l.e("add overlay fail", throwable.getMessage());
            }
        }
    }

    public static void a(ViewGroup viewGroup, q q2) {
        if (viewGroup != null && q2 != null) {
            Drawable drawable2;
            block8 : {
                if (TextUtils.isEmpty((CharSequence)q2.bq())) {
                    return;
                }
                if (viewGroup.getTag(i.bu) != null) {
                    return;
                }
                viewGroup.setTag(i.bu, (Object)i.bu);
                drawable2 = c.a(viewGroup.getResources(), q2);
                if (drawable2 != null) break block8;
                return;
            }
            try {
                if (Build.VERSION.SDK_INT >= 23) {
                    viewGroup.setForeground(drawable2);
                    return;
                }
                if (Build.VERSION.SDK_INT >= 18) {
                    viewGroup.getOverlay().add(drawable2);
                    viewGroup.addOnLayoutChangeListener((View.OnLayoutChangeListener)new a(drawable2));
                    return;
                }
                View view = new View(viewGroup.getContext());
                view.setBackground(drawable2);
                view.setClickable(false);
                view.setFocusable(false);
                viewGroup.addView(view);
                return;
            }
            catch (Throwable throwable) {
                l.e("add overlay fail", throwable.getMessage());
            }
        }
    }

    private static class a
    implements View.OnLayoutChangeListener {
        private final Drawable a;
        private int b;
        private int c;

        public a(Drawable drawable2) {
            this.a = drawable2;
        }

        public void onLayoutChange(View view, int n2, int n3, int n4, int n5, int n6, int n7, int n8, int n9) {
            int n10 = n4 - n2;
            int n11 = n5 - n3;
            if (n10 == this.b && n11 == this.c) {
                return;
            }
            this.b = n10;
            this.c = n11;
            this.a.setBounds(0, 0, n10, n11);
        }
    }

}

