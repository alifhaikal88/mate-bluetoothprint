/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.animation.Animator
 *  android.animation.Animator$AnimatorListener
 *  android.animation.AnimatorListenerAdapter
 *  android.animation.ObjectAnimator
 *  android.app.Activity
 *  android.content.Context
 *  android.content.pm.PackageManager
 *  android.content.res.Configuration
 *  android.content.res.Resources
 *  android.graphics.Bitmap
 *  android.graphics.Bitmap$Config
 *  android.graphics.Canvas
 *  android.graphics.Color
 *  android.graphics.Outline
 *  android.graphics.Paint
 *  android.graphics.Picture
 *  android.graphics.Point
 *  android.graphics.Rect
 *  android.graphics.drawable.Drawable
 *  android.graphics.drawable.GradientDrawable
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.text.TextUtils
 *  android.util.DisplayMetrics
 *  android.util.Pair
 *  android.view.Display
 *  android.view.DisplayCutout
 *  android.view.TouchDelegate
 *  android.view.View
 *  android.view.View$OnClickListener
 *  android.view.View$OnTouchListener
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.view.ViewGroup$MarginLayoutParams
 *  android.view.ViewOutlineProvider
 *  android.view.ViewParent
 *  android.view.Window
 *  android.view.WindowInsets
 *  android.view.WindowManager
 *  android.webkit.WebView
 *  android.widget.TextView
 *  com.bytedance.sdk.component.g.h
 *  com.bytedance.sdk.component.widget.SSWebView
 *  com.bytedance.sdk.openadsdk.core.o
 *  com.bytedance.sdk.openadsdk.core.widget.TTRatingBar2
 *  com.bytedance.sdk.openadsdk.utils.aa
 *  java.lang.Boolean
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.ClassLoader
 *  java.lang.ClassNotFoundException
 *  java.lang.Exception
 *  java.lang.Float
 *  java.lang.IllegalAccessException
 *  java.lang.IllegalArgumentException
 *  java.lang.Integer
 *  java.lang.NoSuchMethodException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.lang.ref.WeakReference
 *  java.lang.reflect.InvocationTargetException
 *  java.lang.reflect.Method
 *  java.util.ArrayList
 *  java.util.HashMap
 *  java.util.Iterator
 *  java.util.Locale
 *  java.util.Map
 *  java.util.Map$Entry
 *  java.util.Set
 */
package com.bytedance.sdk.openadsdk.utils;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Picture;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Pair;
import android.view.Display;
import android.view.DisplayCutout;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.webkit.WebView;
import android.widget.TextView;
import com.bytedance.sdk.component.g.h;
import com.bytedance.sdk.component.utils.d;
import com.bytedance.sdk.component.utils.g;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.component.utils.s;
import com.bytedance.sdk.component.widget.SSWebView;
import com.bytedance.sdk.openadsdk.core.model.c;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.core.widget.TTRatingBar2;
import com.bytedance.sdk.openadsdk.utils.aa;
import com.bytedance.sdk.openadsdk.utils.t;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

public class ad {
    private static float a = -1.0f;
    private static int b = -1;
    private static float c = -1.0f;
    private static int d = -1;
    private static int e = -1;
    private static WindowManager f;
    private static float g = -1.0f;
    private static Boolean h;
    private static final Object i;

    static {
        i = new Object();
    }

    public static float a() {
        float f2 = g;
        if (f2 > 0.0f) {
            return f2;
        }
        Resources resources = o.a().getResources();
        int n2 = resources.getIdentifier("status_bar_height", "dimen", "android");
        float f3 = 0.0f;
        if (n2 > 0) {
            g = f3 = (float)resources.getDimensionPixelSize(n2);
        }
        return f3;
    }

    public static float a(Context context, float f2, boolean bl) {
        ad.a(context);
        float f3 = f2 * ad.e(context);
        float f4 = bl ? 0.5f : 0.0f;
        return f3 + f4;
    }

    public static int a(Context context, float f2) {
        ad.a(context);
        float f3 = ad.f(context);
        if (f3 <= 0.0f) {
            f3 = 1.0f;
        }
        return (int)(0.5f + f2 / f3);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static int a(Bitmap bitmap) {
        int n2;
        block7 : {
            try {
                ArrayList<Integer> arrayList = ad.b(bitmap);
                if (arrayList == null) {
                    return -1;
                }
                HashMap hashMap = new HashMap();
                for (Integer n3 : arrayList) {
                    if (hashMap.containsKey((Object)n3)) {
                        Integer n4 = 1 + (Integer)hashMap.get((Object)n3);
                        hashMap.remove((Object)n3);
                        hashMap.put((Object)n3, (Object)n4);
                        continue;
                    }
                    hashMap.put((Object)n3, (Object)1);
                }
                Iterator iterator = hashMap.entrySet().iterator();
                int n5 = 0;
                n2 = 0;
                while (iterator.hasNext()) {
                    Map.Entry entry = (Map.Entry)iterator.next();
                    int n6 = (Integer)entry.getValue();
                    if (n2 >= n6) continue;
                    n5 = (Integer)entry.getKey();
                    n2 = n6;
                }
                if (n5 != 0) break block7;
                return -1;
            }
            catch (Throwable throwable) {
                return -1;
            }
        }
        float f2 = n2;
        int n7 = bitmap.getWidth();
        int n8 = bitmap.getHeight();
        return (int)(100.0f * (f2 / (1.0f * (float)(n7 * n8))));
    }

    public static int a(String string, Activity activity) {
        if (t.e()) {
            try {
                Class class_ = activity.getClassLoader().loadClass("android.os.SystemProperties");
                Class[] arrclass = new Class[]{String.class, Integer.TYPE};
                Method method = class_.getMethod("getInt", arrclass);
                Object[] arrobject = new Object[]{new String(string), new Integer(0)};
                int n2 = (Integer)method.invoke((Object)class_, arrobject);
                return n2;
            }
            catch (InvocationTargetException invocationTargetException) {
                l.e("UIUtils", invocationTargetException.getMessage());
                return 0;
            }
            catch (IllegalArgumentException illegalArgumentException) {
                l.e("UIUtils", illegalArgumentException.getMessage());
                return 0;
            }
            catch (IllegalAccessException illegalAccessException) {
                l.e("UIUtils", illegalAccessException.getMessage());
                return 0;
            }
            catch (NoSuchMethodException noSuchMethodException) {
                l.e("UIUtils", noSuchMethodException.getMessage());
                return 0;
            }
            catch (ClassNotFoundException classNotFoundException) {
                l.e("UIUtils", classNotFoundException.getMessage());
            }
        }
        return 0;
    }

    private static Bitmap a(WebView webView) {
        Bitmap bitmap = null;
        try {
            Picture picture = webView.capturePicture();
            bitmap = Bitmap.createBitmap((int)picture.getWidth(), (int)picture.getHeight(), (Bitmap.Config)Bitmap.Config.ARGB_8888);
            picture.draw(new Canvas(bitmap));
            return bitmap;
        }
        catch (Throwable throwable) {
            l.e("UIUtils", throwable.getMessage());
            return bitmap;
        }
    }

    public static Bitmap a(SSWebView sSWebView) {
        if (Build.VERSION.SDK_INT < 24) {
            return null;
        }
        WebView webView = sSWebView.getWebView();
        int n2 = webView.getLayerType();
        webView.setLayerType(1, null);
        Bitmap bitmap = ad.b(sSWebView);
        if (bitmap == null) {
            bitmap = ad.a(webView);
        }
        webView.setLayerType(n2, null);
        if (bitmap == null) {
            return null;
        }
        return d.a(bitmap, bitmap.getWidth() / 6, bitmap.getHeight() / 6);
    }

    public static void a(Activity activity) {
        if (activity != null) {
            if (activity.isFinishing()) {
                return;
            }
            try {
                if (Build.VERSION.SDK_INT > 11 && Build.VERSION.SDK_INT < 19) {
                    activity.getWindow().getDecorView().setSystemUiVisibility(8);
                    return;
                }
                if (Build.VERSION.SDK_INT >= 19) {
                    activity.getWindow().getDecorView().setSystemUiVisibility(3846);
                    activity.getWindow().addFlags(1792);
                    return;
                }
            }
            catch (Exception exception) {
                l.e("UIUtils", exception.getMessage());
            }
        }
    }

    public static void a(Context context) {
        ad.a(context, false);
    }

    public static void a(Context context, boolean bl) {
        Context context2 = context == null ? o.a() : context;
        if (context2 == null) {
            return;
        }
        f = (WindowManager)context2.getSystemService("window");
        if (ad.b() || bl) {
            DisplayMetrics displayMetrics = context2.getResources().getDisplayMetrics();
            a = displayMetrics.density;
            b = displayMetrics.densityDpi;
            c = displayMetrics.scaledDensity;
            d = displayMetrics.widthPixels;
            e = displayMetrics.heightPixels;
        }
        if (context != null && context.getResources() != null && context.getResources().getConfiguration() != null) {
            if (context.getResources().getConfiguration().orientation == 1) {
                int n2 = d;
                int n3 = e;
                if (n2 > n3) {
                    d = n3;
                    e = n2;
                    return;
                }
            } else {
                int n4 = d;
                int n5 = e;
                if (n4 < n5) {
                    d = n5;
                    e = n4;
                }
            }
        }
    }

    public static void a(View view, float f2) {
        if (view == null) {
            return;
        }
        view.setAlpha(f2);
    }

    public static void a(View view, int n2) {
        if (view != null && view.getVisibility() != n2) {
            if (!ad.a(n2)) {
                return;
            }
            view.setVisibility(n2);
        }
    }

    public static void a(View view, int n2, int n3, int n4, int n5) {
        Rect rect = new Rect();
        view.getHitRect(rect);
        rect.top -= n2;
        rect.bottom = n3 + rect.bottom;
        rect.left -= n4;
        rect.right = n5 + rect.right;
        g g2 = new g(rect, view);
        ((View)view.getParent()).setTouchDelegate((TouchDelegate)g2);
    }

    public static void a(View view, View.OnClickListener onClickListener, String string) {
        if (view == null) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string);
            stringBuilder.append(" is null , can not set OnClickListener !!!");
            l.e("OnclickListener ", stringBuilder.toString());
            return;
        }
        view.setOnClickListener(onClickListener);
    }

    public static void a(View view, View.OnTouchListener onTouchListener, String string) {
        if (view == null) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string);
            stringBuilder.append(" is null , can not set OnTouchListener !!!");
            l.e("OnTouchListener ", stringBuilder.toString());
            return;
        }
        view.setOnTouchListener(onTouchListener);
    }

    private static void a(View view, ViewGroup.MarginLayoutParams marginLayoutParams, int n2, int n3, int n4, int n5) {
        if (view != null && marginLayoutParams != null) {
            if (marginLayoutParams.leftMargin == n2 && marginLayoutParams.topMargin == n3 && marginLayoutParams.rightMargin == n4 && marginLayoutParams.bottomMargin == n5) {
                return;
            }
            if (n2 != -3) {
                marginLayoutParams.leftMargin = n2;
            }
            if (n3 != -3) {
                marginLayoutParams.topMargin = n3;
            }
            if (n4 != -3) {
                marginLayoutParams.rightMargin = n4;
            }
            if (n5 != -3) {
                marginLayoutParams.bottomMargin = n5;
            }
            view.setLayoutParams((ViewGroup.LayoutParams)marginLayoutParams);
        }
    }

    public static void a(TextView textView, int n2, Context context, String string) {
        String string2;
        String string3 = s.a(context, string);
        if (n2 > 10000) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(n2 / 1000);
            stringBuilder.append("k");
            string2 = stringBuilder.toString();
        } else {
            string2 = String.valueOf((int)n2);
        }
        textView.setText((CharSequence)String.format((String)string3, (Object[])new Object[]{string2}));
        if (n2 == -1) {
            textView.setVisibility(8);
        }
    }

    public static void a(TextView textView, q q2, Context context, String string) {
        int n2 = q2.aa() != null ? q2.aa().e() : -1;
        ad.a(textView, n2, context, string);
    }

    public static void a(TextView textView, TTRatingBar2 tTRatingBar2, double d2) {
        if (d2 == -1.0) {
            if (textView != null) {
                textView.setVisibility(8);
            }
            tTRatingBar2.setVisibility(8);
            return;
        }
        if (textView != null) {
            Locale locale = Locale.getDefault();
            Object[] arrobject = new Object[]{d2};
            textView.setText((CharSequence)String.format((Locale)locale, (String)"%.1f", (Object[])arrobject));
        }
        ad.a(tTRatingBar2, d2, 0, 14);
    }

    public static void a(TextView textView, TTRatingBar2 tTRatingBar2, q q2) {
        double d2 = q2 != null && q2.aa() != null ? q2.aa().d() : -1.0;
        ad.a(textView, tTRatingBar2, d2);
    }

    public static void a(TextView textView, CharSequence charSequence) {
        if (textView != null) {
            if (TextUtils.isEmpty((CharSequence)charSequence)) {
                return;
            }
            textView.setText(charSequence);
        }
    }

    public static void a(final q q2, final String string, final String string2, final Bitmap bitmap, final String string3, final long l2) {
        h h2 = new h("startCheckPlayableStatusPercentage"){

            public void run() {
                ad.c(q2, string, string2, bitmap, string3, l2);
            }
        };
        aa.b((h)h2, (int)10);
    }

    public static void a(TTRatingBar2 tTRatingBar2, double d2, int n2, int n3) {
        if (d2 < 0.0) {
            tTRatingBar2.setVisibility(8);
            return;
        }
        tTRatingBar2.setVisibility(0);
        tTRatingBar2.a(d2, n2, n3);
    }

    private static boolean a(int n2) {
        return n2 == 0 || n2 == 8 || n2 == 4;
        {
        }
    }

    public static int[] a(View view) {
        if (view != null && view.getVisibility() == 0) {
            int[] arrn = new int[2];
            view.getLocationOnScreen(arrn);
            return arrn;
        }
        return null;
    }

    public static int b(Context context, float f2) {
        return Float.valueOf((float)ad.a(context, f2, true)).intValue();
    }

    private static Bitmap b(SSWebView sSWebView) {
        if (sSWebView == null) {
            return null;
        }
        try {
            Bitmap bitmap = Bitmap.createBitmap((int)sSWebView.getWidth(), (int)sSWebView.getHeight(), (Bitmap.Config)Bitmap.Config.RGB_565);
            sSWebView.draw(new Canvas(bitmap));
            return bitmap;
        }
        catch (Throwable throwable) {
            return null;
        }
    }

    private static ArrayList<Integer> b(Bitmap bitmap) {
        int[] arrn;
        ArrayList arrayList;
        if (bitmap == null) {
            return null;
        }
        int n2 = bitmap.getWidth();
        int n3 = bitmap.getHeight();
        int n4 = n2 * n3;
        try {
            arrn = new int[n4];
            bitmap.getPixels(arrn, 0, n2, 0, 0, n2, n3);
            arrayList = new ArrayList();
        }
        catch (Throwable throwable) {
            return null;
        }
        for (int i2 = 0; i2 < n4; ++i2) {
            int n5 = arrn[i2];
            arrayList.add((Object)Color.rgb((int)((16711680 & n5) >> 16), (int)((65280 & n5) >> 8), (int)(n5 & 255)));
        }
        return arrayList;
    }

    public static void b(Activity activity) {
        if (activity == null) {
            return;
        }
        try {
            activity.getWindow().getDecorView().setSystemUiVisibility(1792);
            activity.getWindow().clearFlags(1792);
        }
        catch (Exception exception) {}
    }

    public static void b(View view, final float f2) {
        if (view == null) {
            return;
        }
        if (f2 <= 0.0f) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 21) {
            view.setOutlineProvider(new ViewOutlineProvider(){

                public void getOutline(View view, Outline outline) {
                    if (outline == null) {
                        return;
                    }
                    outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), f2);
                }
            });
            view.setClipToOutline(true);
            return;
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(-16777216);
        gradientDrawable.setCornerRadius(f2);
        view.setBackground((Drawable)gradientDrawable);
    }

    public static void b(View view, int n2, int n3, int n4, int n5) {
        if (view == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            return;
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ad.a(view, (ViewGroup.MarginLayoutParams)layoutParams, n2, n3, n4, n5);
        }
    }

    private static boolean b() {
        return a < 0.0f || b < 0 || c < 0.0f || d < 0 || e < 0;
        {
        }
    }

    /*
     * Exception decompiling
     */
    public static int[] b(Context var0) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Underrun type stack
        // org.benf.cfr.reader.b.a.c.e.a(StackSim.java:35)
        // org.benf.cfr.reader.b.b.af.a(OperationFactoryPop.java:20)
        // org.benf.cfr.reader.b.b.e.a(JVMInstr.java:315)
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:195)
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:1489)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:308)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:182)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:127)
        // org.benf.cfr.reader.entities.attributes.f.c(AttributeCode.java:96)
        // org.benf.cfr.reader.entities.g.p(Method.java:396)
        // org.benf.cfr.reader.entities.d.e(ClassFile.java:890)
        // org.benf.cfr.reader.entities.d.b(ClassFile.java:792)
        // org.benf.cfr.reader.b.a(Driver.java:128)
        // org.benf.cfr.reader.a.a(CfrDriverImpl.java:63)
        // com.njlabs.showjava.decompilers.JavaExtractionWorker.decompileWithCFR(JavaExtractionWorker.kt:61)
        // com.njlabs.showjava.decompilers.JavaExtractionWorker.doWork(JavaExtractionWorker.kt:130)
        // com.njlabs.showjava.decompilers.BaseDecompiler.withAttempt(BaseDecompiler.kt:108)
        // com.njlabs.showjava.workers.DecompilerWorker$b.run(DecompilerWorker.kt:118)
        // java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1167)
        // java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:641)
        // java.lang.Thread.run(Thread.java:929)
        throw new IllegalStateException("Decompilation failed");
    }

    public static int[] b(View view) {
        if (view != null) {
            int[] arrn = new int[2];
            view.getLocationOnScreen(arrn);
            return arrn;
        }
        return null;
    }

    public static int c(Context context) {
        ad.a(context);
        return d;
    }

    public static int c(Context context, float f2) {
        ad.a(context, true);
        float f3 = ad.e(context);
        if (f3 <= 0.0f) {
            f3 = 1.0f;
        }
        return (int)(0.5f + f2 / f3);
    }

    /*
     * Exception decompiling
     */
    private static void c(q var0, String var1, String var2, Bitmap var3, String var4, long var5) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl100 : FAKE_TRY : trying to set 1 previously set to 0
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:203)
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:1489)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:308)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:182)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:127)
        // org.benf.cfr.reader.entities.attributes.f.c(AttributeCode.java:96)
        // org.benf.cfr.reader.entities.g.p(Method.java:396)
        // org.benf.cfr.reader.entities.d.e(ClassFile.java:890)
        // org.benf.cfr.reader.entities.d.b(ClassFile.java:792)
        // org.benf.cfr.reader.b.a(Driver.java:128)
        // org.benf.cfr.reader.a.a(CfrDriverImpl.java:63)
        // com.njlabs.showjava.decompilers.JavaExtractionWorker.decompileWithCFR(JavaExtractionWorker.kt:61)
        // com.njlabs.showjava.decompilers.JavaExtractionWorker.doWork(JavaExtractionWorker.kt:130)
        // com.njlabs.showjava.decompilers.BaseDecompiler.withAttempt(BaseDecompiler.kt:108)
        // com.njlabs.showjava.workers.DecompilerWorker$b.run(DecompilerWorker.kt:118)
        // java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1167)
        // java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:641)
        // java.lang.Thread.run(Thread.java:929)
        throw new IllegalStateException("Decompilation failed");
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean c(Activity activity) {
        if (h == null) {
            Object object;
            Object object2 = object = i;
            synchronized (object2) {
                if (h == null) {
                    boolean bl = ad.d(activity);
                    int n2 = 1;
                    if (!(bl || ad.a("ro.miui.notch", activity) == n2 || ad.k((Context)activity) || ad.o((Context)activity) || ad.l((Context)activity) || ad.m((Context)activity) || ad.n((Context)activity))) {
                        n2 = 0;
                    }
                    h = (boolean)n2;
                }
            }
        }
        return h;
    }

    public static int[] c(View view) {
        if (view != null) {
            int[] arrn = new int[]{view.getWidth(), view.getHeight()};
            return arrn;
        }
        return null;
    }

    public static int d(Context context) {
        ad.a(context);
        return e;
    }

    public static boolean d(Activity activity) {
        if (Build.VERSION.SDK_INT >= 28) {
            DisplayCutout displayCutout;
            block5 : {
                WindowInsets windowInsets = activity.getWindow().getDecorView().getRootWindowInsets();
                displayCutout = null;
                if (windowInsets == null) break block5;
                try {
                    displayCutout = windowInsets.getDisplayCutout();
                }
                catch (Exception exception) {
                    l.e("UIUtils", exception.getMessage());
                }
            }
            if (displayCutout != null) {
                return true;
            }
        }
        return false;
    }

    public static boolean d(View view) {
        return view != null && view.getVisibility() == 0;
    }

    public static float e(Context context) {
        ad.a(context, true);
        return a;
    }

    public static void e(View view) {
        if (view == null) {
            return;
        }
        final WeakReference weakReference = new WeakReference((Object)view);
        ObjectAnimator objectAnimator = ObjectAnimator.ofFloat((Object)view, (String)"alpha", (float[])new float[]{1.0f, 0.0f});
        objectAnimator.addListener((Animator.AnimatorListener)new AnimatorListenerAdapter(){

            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                View view = (View)weakReference.get();
                if (view != null) {
                    ad.a(view, 8);
                    view.setAlpha(1.0f);
                }
            }
        });
        objectAnimator.setDuration(800L);
        objectAnimator.start();
    }

    public static float f(Context context) {
        ad.a(context);
        return c;
    }

    public static void f(View view) {
        if (view == null) {
            return;
        }
        ad.a(view, 0);
        ObjectAnimator objectAnimator = ObjectAnimator.ofFloat((Object)view, (String)"alpha", (float[])new float[]{0.0f, 1.0f});
        objectAnimator.addListener((Animator.AnimatorListener)new AnimatorListenerAdapter(){

            public void onAnimationStart(Animator animator) {
                super.onAnimationEnd(animator);
            }
        });
        objectAnimator.setDuration(300L);
        objectAnimator.start();
    }

    public static int g(Context context) {
        ad.a(context);
        return b;
    }

    public static Pair<Integer, Integer> h(Context context) {
        if (context == null) {
            context = o.a();
        }
        Display display = ((WindowManager)context.getSystemService("window")).getDefaultDisplay();
        Point point = new Point();
        if (Build.VERSION.SDK_INT >= 17) {
            display.getRealSize(point);
        } else {
            display.getSize(point);
        }
        return new Pair((Object)point.x, (Object)point.y);
    }

    public static int i(Context context) {
        return (Integer)ad.h((Context)context).second;
    }

    public static int j(Context context) {
        return (Integer)ad.h((Context)context).first;
    }

    public static boolean k(Context context) {
        boolean bl;
        bl = false;
        try {
            Class class_ = context.getClassLoader().loadClass("com.huawei.android.util.HwNotchSizeUtil");
            bl = (Boolean)class_.getMethod("hasNotchInScreen", new Class[0]).invoke((Object)class_, new Object[0]);
        }
        catch (ClassNotFoundException | Exception | NoSuchMethodException throwable) {}
        return bl;
    }

    public static boolean l(Context context) {
        boolean bl;
        bl = false;
        try {
            Class class_ = context.getClassLoader().loadClass("android.util.FtFeature");
            Class[] arrclass = new Class[]{Integer.TYPE};
            Method method = class_.getMethod("isFeatureSupport", arrclass);
            Object[] arrobject = new Object[]{32};
            bl = (Boolean)method.invoke((Object)class_, arrobject);
        }
        catch (ClassNotFoundException | Exception | NoSuchMethodException throwable) {}
        return bl;
    }

    public static boolean m(Context context) {
        return Build.MODEL.equals((Object)"IN2010") || Build.MODEL.equals((Object)"IN2020") || Build.MODEL.equals((Object)"KB2000") || Build.MODEL.startsWith("ONEPLUS");
        {
        }
    }

    /*
     * Exception decompiling
     */
    public static boolean n(Context var0) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Underrun type stack
        // org.benf.cfr.reader.b.a.c.e.a(StackSim.java:35)
        // org.benf.cfr.reader.b.b.af.a(OperationFactoryPop.java:20)
        // org.benf.cfr.reader.b.b.e.a(JVMInstr.java:315)
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:195)
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:1489)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:308)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:182)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:127)
        // org.benf.cfr.reader.entities.attributes.f.c(AttributeCode.java:96)
        // org.benf.cfr.reader.entities.g.p(Method.java:396)
        // org.benf.cfr.reader.entities.d.e(ClassFile.java:890)
        // org.benf.cfr.reader.entities.d.b(ClassFile.java:792)
        // org.benf.cfr.reader.b.a(Driver.java:128)
        // org.benf.cfr.reader.a.a(CfrDriverImpl.java:63)
        // com.njlabs.showjava.decompilers.JavaExtractionWorker.decompileWithCFR(JavaExtractionWorker.kt:61)
        // com.njlabs.showjava.decompilers.JavaExtractionWorker.doWork(JavaExtractionWorker.kt:130)
        // com.njlabs.showjava.decompilers.BaseDecompiler.withAttempt(BaseDecompiler.kt:108)
        // com.njlabs.showjava.workers.DecompilerWorker$b.run(DecompilerWorker.kt:118)
        // java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1167)
        // java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:641)
        // java.lang.Thread.run(Thread.java:929)
        throw new IllegalStateException("Decompilation failed");
    }

    public static boolean o(Context context) {
        return context.getPackageManager().hasSystemFeature("com.oppo.feature.screen.heteromorphism");
    }

}

