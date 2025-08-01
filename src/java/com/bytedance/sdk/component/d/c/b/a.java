/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.graphics.Bitmap
 *  android.graphics.Bitmap$Config
 *  android.graphics.BitmapFactory
 *  android.graphics.BitmapFactory$Options
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.widget.ImageView
 *  android.widget.ImageView$ScaleType
 *  java.lang.Double
 *  java.lang.Math
 *  java.lang.Object
 */
package com.bytedance.sdk.component.d.c.b;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.widget.ImageView;

public class a {
    public static final ImageView.ScaleType a = ImageView.ScaleType.CENTER_INSIDE;
    public static final Bitmap.Config b = Bitmap.Config.ARGB_4444;
    private final Bitmap.Config c;
    private int d;
    private int e;
    private final int f;
    private final int g;
    private final ImageView.ScaleType h;
    private final int i = 3840;
    private final int j = 104857600;

    public a(int n2, int n3, ImageView.ScaleType scaleType, Bitmap.Config config, int n4, int n5) {
        this.c = config;
        this.d = n2;
        this.e = n3;
        this.h = scaleType;
        this.f = n4;
        this.g = n5;
        this.a(n2, n3);
    }

    static int a(int n2, int n3, int n4, int n5, int n6, int n7) {
        float f2;
        double d2 = n2;
        double d3 = n4;
        Double.isNaN((double)d2);
        Double.isNaN((double)d3);
        double d4 = d2 / d3;
        double d5 = n3;
        double d6 = n5;
        Double.isNaN((double)d5);
        Double.isNaN((double)d6);
        double d7 = Math.min((double)d4, (double)(d5 / d6));
        if (n6 > 0 && n7 > 0) {
            double d8 = Math.max((int)n2, (int)n3);
            double d9 = Math.max((int)n6, (int)n7);
            Double.isNaN((double)d8);
            Double.isNaN((double)d9);
            double d10 = d8 / d9;
            double d11 = Math.min((int)n2, (int)n3);
            double d12 = Math.min((int)n6, (int)n7);
            Double.isNaN((double)d11);
            Double.isNaN((double)d12);
            d7 = Math.max((double)d7, (double)Math.min((double)d10, (double)(d11 / d12)));
        }
        float f3 = 1.0f;
        while ((double)(f2 = 2.0f * f3) <= d7) {
            f3 = f2;
        }
        return (int)f3;
    }

    private static int a(int n2, int n3, int n4, int n5, ImageView.ScaleType scaleType) {
        if (n2 == 0 && n3 == 0) {
            return n4;
        }
        if (scaleType == ImageView.ScaleType.FIT_XY) {
            if (n2 == 0) {
                return n4;
            }
            return n2;
        }
        if (n2 == 0) {
            double d2 = n3;
            double d3 = n5;
            Double.isNaN((double)d2);
            Double.isNaN((double)d3);
            double d4 = d2 / d3;
            double d5 = n4;
            Double.isNaN((double)d5);
            return (int)(d5 * d4);
        }
        if (n3 == 0) {
            return n2;
        }
        double d6 = n5;
        double d7 = n4;
        Double.isNaN((double)d6);
        Double.isNaN((double)d7);
        double d8 = d6 / d7;
        if (scaleType == ImageView.ScaleType.CENTER_CROP) {
            double d9 = n2;
            Double.isNaN((double)d9);
            double d10 = d9 * d8;
            double d11 = n3;
            if (d10 < d11) {
                Double.isNaN((double)d11);
                n2 = (int)(d11 / d8);
            }
            return n2;
        }
        double d12 = n2;
        Double.isNaN((double)d12);
        double d13 = d12 * d8;
        double d14 = n3;
        if (d13 > d14) {
            Double.isNaN((double)d14);
            n2 = (int)(d14 / d8);
        }
        return n2;
    }

    private void a(int n2, int n3) {
        if (n2 > 3840 && n3 > 3840) {
            if (n2 > n3) {
                this.d = 3840;
                this.e = n3 * 3840 / n2;
                return;
            }
            this.d = n2 * 3840 / n3;
            this.e = 3840;
            return;
        }
        if (n2 > 3840) {
            this.d = 3840;
            this.e = n3 * 3840 / n2;
            return;
        }
        if (n3 > 3840) {
            this.d = n2 * 3840 / n3;
            this.e = 3840;
        }
    }

    public Bitmap a(byte[] arrby) {
        Bitmap bitmap;
        BitmapFactory.Options options = new BitmapFactory.Options();
        if (this.d == 0 && this.e == 0) {
            options.inPreferredConfig = this.c;
            bitmap = BitmapFactory.decodeByteArray((byte[])arrby, (int)0, (int)arrby.length, (BitmapFactory.Options)options);
        } else {
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeByteArray((byte[])arrby, (int)0, (int)arrby.length, (BitmapFactory.Options)options);
            int n2 = options.outWidth;
            int n3 = options.outHeight;
            int n4 = a.a(this.d, this.e, n2, n3, this.h);
            int n5 = a.a(this.e, this.d, n3, n2, this.h);
            options.inJustDecodeBounds = false;
            options.inSampleSize = a.a(n2, n3, n4, n5, this.f, this.g);
            bitmap = BitmapFactory.decodeByteArray((byte[])arrby, (int)0, (int)arrby.length, (BitmapFactory.Options)options);
            if (bitmap != null && (bitmap.getWidth() > n4 || bitmap.getHeight() > n5)) {
                Bitmap bitmap2 = Bitmap.createScaledBitmap((Bitmap)bitmap, (int)n4, (int)n5, (boolean)true);
                if (bitmap2 != bitmap) {
                    bitmap.recycle();
                }
                bitmap = bitmap2;
            }
        }
        if (Build.VERSION.SDK_INT >= 12 && bitmap != null && bitmap.getByteCount() > 104857600) {
            int n6 = bitmap.getWidth() / 2;
            int n7 = bitmap.getHeight() / 2;
            if (n6 > 0 && n7 > 0) {
                Bitmap bitmap3 = Bitmap.createScaledBitmap((Bitmap)bitmap, (int)n6, (int)n7, (boolean)true);
                if (bitmap3 != bitmap) {
                    bitmap.recycle();
                }
                return bitmap3;
            }
        }
        return bitmap;
    }
}

