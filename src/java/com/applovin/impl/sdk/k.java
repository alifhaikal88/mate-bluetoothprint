/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.graphics.Bitmap
 *  android.graphics.Bitmap$Config
 *  android.graphics.Color
 *  android.graphics.Rect
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.os.Handler
 *  android.os.HandlerThread
 *  android.os.Looper
 *  android.view.PixelCopy
 *  android.view.PixelCopy$OnPixelCopyFinishedListener
 *  android.view.View
 *  android.view.Window
 *  com.applovin.impl.sdk.c.b
 *  com.applovin.impl.sdk.o
 *  com.applovin.sdk.AppLovinSdkUtils
 *  java.lang.Boolean
 *  java.lang.Integer
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.lang.ref.WeakReference
 */
package com.applovin.impl.sdk;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.view.PixelCopy;
import android.view.View;
import android.view.Window;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.y;
import com.applovin.sdk.AppLovinSdkUtils;
import java.lang.ref.WeakReference;

public class k {
    private final o a;
    private final y b;
    private final long c;
    private final long d;
    private final int e;
    private final int f;
    private WeakReference<View> g = new WeakReference(null);
    private int h = 0;
    private Integer i = null;
    private Handler j;
    private final HandlerThread k = new HandlerThread("BlackViewDetector");
    private final Runnable l = new Runnable(){

        public void run() {
            k.this.b();
        }
    };
    private a m;

    public k(o o2) {
        this.a = o2;
        this.b = o2.F();
        this.c = (Long)o2.a(com.applovin.impl.sdk.c.b.gx);
        this.d = (Long)o2.a(com.applovin.impl.sdk.c.b.gw);
        this.e = (Integer)o2.a(com.applovin.impl.sdk.c.b.gy);
        this.f = (Integer)o2.a(com.applovin.impl.sdk.c.b.gz);
    }

    private void a(View view, final b b2) {
        if (Build.VERSION.SDK_INT >= 26) {
            Activity activity = this.a.E().b();
            if (activity == null) {
                if (y.a()) {
                    this.b.e("BlackViewDetector", "Failed to capture screenshot due to no active activity");
                }
                b2.a(false);
                return;
            }
            int n2 = view.getMeasuredWidth();
            int n3 = view.getMeasuredHeight();
            int[] arrn = new int[2];
            view.getLocationInWindow(arrn);
            Rect rect = new Rect(arrn[0], arrn[1], n2 + arrn[0], n3 + arrn[1]);
            try {
                final Bitmap bitmap = Bitmap.createBitmap((int)n2, (int)n3, (Bitmap.Config)Bitmap.Config.ARGB_8888);
                PixelCopy.request((Window)activity.getWindow(), (Rect)rect, (Bitmap)bitmap, (PixelCopy.OnPixelCopyFinishedListener)new PixelCopy.OnPixelCopyFinishedListener(){

                    public void onPixelCopyFinished(int n2) {
                        if (n2 == 0) {
                            b2.a(bitmap);
                            return;
                        }
                        k.this.b;
                        if (y.a()) {
                            y y2 = k.this.b;
                            StringBuilder stringBuilder = new StringBuilder();
                            stringBuilder.append("Failed to capture screenshot with error code: ");
                            stringBuilder.append(n2);
                            y2.e("BlackViewDetector", stringBuilder.toString());
                        }
                        b2.a(true);
                    }
                }, (Handler)new Handler());
                return;
            }
            catch (Throwable throwable) {
                if (y.a()) {
                    y y2 = this.b;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Failed to capture screenshot due to exception: ");
                    stringBuilder.append((Object)throwable);
                    y2.e("BlackViewDetector", stringBuilder.toString());
                }
                b2.a(true);
                return;
            }
        }
        if (y.a()) {
            this.b.d("BlackViewDetector", "Unable to capture screenshots on views below API 26");
        }
        b2.a(true);
    }

    private boolean a(int n2) {
        int n3 = Color.red((int)n2);
        int n4 = this.f;
        boolean bl = true;
        boolean bl2 = n3 <= n4 && Color.blue((int)n2) <= this.f && Color.green((int)n2) <= this.f;
        Integer n5 = this.i;
        boolean bl3 = n5 != null && n2 != n5;
        if (bl2) {
            if (bl3) {
                return bl;
            }
            bl = false;
        }
        return bl;
    }

    private void b() {
        View view = (View)this.g.get();
        if (view == null) {
            if (y.a()) {
                this.b.d("BlackViewDetector", "Monitored view no longer exists.");
            }
            this.a();
            return;
        }
        if (y.a()) {
            y y2 = this.b;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Checking for black view: ");
            stringBuilder.append((Object)view);
            y2.b("BlackViewDetector", stringBuilder.toString());
        }
        final int n2 = view.getMeasuredWidth();
        final int n3 = view.getMeasuredHeight();
        if (n2 != 0 && n3 != 0) {
            this.a(view, new b(){

                @Override
                public void a(Bitmap bitmap) {
                    int n22 = n2 / k.this.e;
                    int n32 = n3 / k.this.e;
                    int n4 = n22 / 2;
                    for (int i2 = n32 / 2; i2 < n3; i2 += n32) {
                        for (int i3 = n4; i3 < n2; i3 += n22) {
                            int n5 = bitmap.getPixel(i3, i2);
                            if (k.this.a(n5)) {
                                k.this.h = 0;
                                bitmap.recycle();
                                k.this.c();
                                return;
                            }
                            if (k.this.i != null) continue;
                            k.this.i = (Integer)n5;
                        }
                    }
                    k.e(k.this);
                    bitmap.recycle();
                    k.this.c();
                }

                @Override
                public void a(boolean bl) {
                    if (bl) {
                        k.this.a();
                    }
                }
            });
            return;
        }
        if (y.a()) {
            y y3 = this.b;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Monitored view is not visible due to dimensions (width = ");
            stringBuilder.append(n2);
            stringBuilder.append(", height = ");
            stringBuilder.append(n3);
            stringBuilder.append(")");
            y3.d("BlackViewDetector", stringBuilder.toString());
        }
        this.h = 0;
        this.c();
    }

    private void c() {
        long l2 = this.c;
        if (l2 > 0L) {
            if (this.h > 1) {
                this.d();
                this.a();
                return;
            }
            Handler handler = this.j;
            if (handler != null) {
                handler.postDelayed(this.l, l2);
                return;
            }
            if (y.a()) {
                this.b.d("BlackViewDetector", "Monitoring handler was unexpectedly null");
            }
            this.a();
            return;
        }
        if (this.h == 1) {
            this.d();
        }
        this.a();
    }

    private void d() {
        final View view = (View)this.g.get();
        if (y.a()) {
            y y2 = this.b;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Detected black view: ");
            stringBuilder.append((Object)view);
            y2.d("BlackViewDetector", stringBuilder.toString());
        }
        AppLovinSdkUtils.runOnUiThread((Runnable)new Runnable(){

            public void run() {
                a a2 = k.this.m;
                if (a2 != null) {
                    a2.a(view);
                }
            }
        });
    }

    static /* synthetic */ int e(k k2) {
        int n2 = k2.h;
        k2.h = n2 + 1;
        return n2;
    }

    public void a() {
        Handler handler;
        if (this.g.get() == null) {
            return;
        }
        if (y.a()) {
            y y2 = this.b;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Stopped monitoring view: ");
            stringBuilder.append(this.g.get());
            y2.b("BlackViewDetector", stringBuilder.toString());
        }
        if ((handler = this.j) != null) {
            handler.removeCallbacks(this.l);
            this.j = null;
            this.k.quit();
        }
        this.g.clear();
        AppLovinSdkUtils.runOnUiThread((Runnable)new Runnable(){

            public void run() {
                k.this.m = null;
            }
        });
    }

    public void a(View view, a a2) {
        Handler handler;
        if (!((Boolean)this.a.a(com.applovin.impl.sdk.c.b.gv)).booleanValue()) {
            return;
        }
        View view2 = (View)this.g.get();
        if (view2 != null) {
            if (y.a()) {
                y y2 = this.b;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Monitoring is already in progress for a view: ");
                stringBuilder.append((Object)view2);
                y2.d("BlackViewDetector", stringBuilder.toString());
            }
            return;
        }
        this.m = a2;
        this.g = new WeakReference((Object)view);
        this.h = 0;
        this.i = null;
        if (y.a()) {
            y y3 = this.b;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Started monitoring view: ");
            stringBuilder.append((Object)view);
            y3.b("BlackViewDetector", stringBuilder.toString());
        }
        this.k.start();
        this.j = handler = new Handler(this.k.getLooper());
        handler.postDelayed(this.l, this.d);
    }

    public static interface a {
        public void a(View var1);
    }

    private static interface b {
        public void a(Bitmap var1);

        public void a(boolean var1);
    }

}

