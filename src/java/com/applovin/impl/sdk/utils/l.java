/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.content.res.Resources
 *  android.graphics.Bitmap
 *  android.graphics.BitmapFactory
 *  android.graphics.BitmapFactory$Options
 *  android.graphics.Point
 *  android.graphics.drawable.BitmapDrawable
 *  android.graphics.drawable.Drawable
 *  android.net.Uri
 *  android.text.TextUtils
 *  android.widget.ImageView
 *  com.applovin.impl.sdk.e.r
 *  com.applovin.impl.sdk.o
 *  com.applovin.sdk.AppLovinSdkUtils
 *  java.io.Closeable
 *  java.io.InputStream
 *  java.lang.CharSequence
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.net.URL
 *  java.util.concurrent.ExecutorService
 */
package com.applovin.impl.sdk.utils;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Point;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import android.widget.ImageView;
import com.applovin.impl.sdk.e.r;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.h;
import com.applovin.impl.sdk.utils.w;
import com.applovin.impl.sdk.y;
import com.applovin.sdk.AppLovinSdkUtils;
import java.io.Closeable;
import java.io.InputStream;
import java.net.URL;
import java.util.concurrent.ExecutorService;

public class l {
    public static void a(ImageView imageView, final Uri uri, final o o2) {
        if (uri != null) {
            if (imageView == null) {
                return;
            }
            if (imageView.getHeight() > 0 && imageView.getWidth() > 0) {
                l.b(imageView, uri, o2);
                return;
            }
            imageView.post(new Runnable(){

                public void run() {
                    l.b(ImageView.this, uri, o2);
                }
            });
        }
    }

    public static void a(final ImageView imageView, String string, final o o2) {
        if (!TextUtils.isEmpty((CharSequence)string)) {
            if (imageView == null) {
                return;
            }
            o2.F();
            if (y.a()) {
                y y2 = o2.F();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Fetching image: ");
                stringBuilder.append(string);
                stringBuilder.append("...");
                y2.b("ImageViewUtils", stringBuilder.toString());
            }
            o2.G().c().execute(new Runnable(){

                /*
                 * Enabled force condition propagation
                 * Lifted jumps to return sites
                 */
                public void run() {
                    InputStream inputStream = null;
                    try {
                        inputStream = new URL(String.this).openStream();
                        AppLovinSdkUtils.runOnUiThread((Runnable)new Runnable(BitmapFactory.decodeStream((InputStream)inputStream)){
                            final /* synthetic */ Bitmap a;
                            {
                                this.a = bitmap;
                            }

                            public void run() {
                                o2.F();
                                if (y.a()) {
                                    o2.F().b("ImageViewUtils", "Image fetched");
                                }
                                BitmapDrawable bitmapDrawable = new BitmapDrawable(o.au().getResources(), this.a);
                                imageView.setImageDrawable((Drawable)bitmapDrawable);
                            }
                        });
                        return;
                    }
                    catch (Throwable throwable) {
                        o2.F();
                        if (!y.a()) return;
                        y y2 = o2.F();
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("Failed to fetch image: ");
                        stringBuilder.append(String.this);
                        y2.b("ImageViewUtils", stringBuilder.toString(), throwable);
                    }
                    return;
                    {
                        finally {
                            w.a((Closeable)inputStream, o2);
                        }
                    }
                }

            });
        }
    }

    public static void b(final ImageView imageView, Uri uri, final o o2) {
        if (uri != null) {
            if (imageView == null) {
                return;
            }
            o2.G().c().execute(new Runnable(){

                /*
                 * Enabled aggressive block sorting
                 */
                public void run() {
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    int n2 = 1;
                    options.inJustDecodeBounds = n2;
                    BitmapFactory.decodeFile((String)Uri.this.getPath(), (BitmapFactory.Options)options);
                    int n3 = imageView.getHeight();
                    int n4 = imageView.getWidth();
                    if (n3 <= 0 || n4 <= 0) {
                        Point point = h.a(imageView.getContext());
                        n4 = n3 = Math.min((int)point.x, (int)point.y);
                    }
                    int n5 = options.outHeight;
                    int n6 = options.outWidth;
                    if (n5 > n3 || n6 > n4) {
                        int n7;
                        while (n5 / (n7 = n2 * 2) >= n3 || n6 / n7 >= n4) {
                            n2 = n7;
                        }
                    }
                    options.inSampleSize = n2;
                    options.inJustDecodeBounds = false;
                    o2.F();
                    if (y.a()) {
                        y y2 = o2.F();
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("Loading image: ");
                        stringBuilder.append(Uri.this.getLastPathSegment());
                        stringBuilder.append("...");
                        y2.b("ImageViewUtils", stringBuilder.toString());
                    }
                    AppLovinSdkUtils.runOnUiThread((Runnable)new Runnable(BitmapFactory.decodeFile((String)Uri.this.getPath(), (BitmapFactory.Options)options)){
                        final /* synthetic */ Bitmap a;
                        {
                            this.a = bitmap;
                        }

                        public void run() {
                            imageView.setImageBitmap(this.a);
                        }
                    });
                }

            });
        }
    }

}

