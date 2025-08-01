/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.content.pm.PackageManager
 *  android.graphics.Point
 *  android.graphics.Rect
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.os.StrictMode
 *  android.os.StrictMode$ThreadPolicy
 *  android.os.StrictMode$ThreadPolicy$Builder
 *  android.os.StrictMode$VmPolicy
 *  android.util.DisplayMetrics
 *  android.view.Display
 *  android.view.RoundedCorner
 *  android.view.WindowManager
 *  android.view.WindowMetrics
 *  com.applovin.impl.sdk.o
 *  com.applovin.sdk.AppLovinSdkUtils
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.HashMap
 *  java.util.Map
 */
package com.applovin.impl.sdk.utils;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.os.StrictMode;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.RoundedCorner;
import android.view.WindowManager;
import android.view.WindowMetrics;
import com.applovin.impl.sdk.o;
import com.applovin.sdk.AppLovinSdkUtils;
import java.util.HashMap;
import java.util.Map;

public class h {
    private static final Map<Integer, Point> a = new HashMap(2);

    private static int a(int n2, Display display) {
        RoundedCorner roundedCorner = display.getRoundedCorner(n2);
        if (roundedCorner != null) {
            return roundedCorner.getRadius();
        }
        return -1;
    }

    public static Point a(Context context) {
        Map<Integer, Point> map = a;
        int n2 = AppLovinSdkUtils.getOrientation((Context)context);
        if (map.containsKey((Object)n2)) {
            return (Point)map.get((Object)n2);
        }
        Point point = new Point();
        point.x = 480;
        point.y = 320;
        StrictMode.VmPolicy vmPolicy = StrictMode.getVmPolicy();
        StrictMode.setVmPolicy((StrictMode.VmPolicy)StrictMode.VmPolicy.LAX);
        WindowManager windowManager = (WindowManager)context.getSystemService("window");
        if (windowManager != null) {
            Display display = windowManager.getDefaultDisplay();
            if (h.j()) {
                Rect rect = windowManager.getMaximumWindowMetrics().getBounds();
                point = new Point(rect.width(), rect.height());
            } else if (h.b()) {
                display.getRealSize(point);
            } else {
                display.getSize(point);
            }
        }
        StrictMode.setVmPolicy((StrictMode.VmPolicy)vmPolicy);
        map.put((Object)n2, (Object)point);
        return point;
    }

    /*
     * Exception decompiling
     */
    public static a a(Context var0, o var1) {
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

    public static void a() {
        try {
            StrictMode.setThreadPolicy((StrictMode.ThreadPolicy)new StrictMode.ThreadPolicy.Builder().permitAll().build());
        }
        catch (Throwable throwable) {}
    }

    public static boolean a(String string, Context context) {
        return context.getPackageManager().checkPermission(string, context.getPackageName()) == 0;
    }

    public static Point b(Context context) {
        Point point;
        StrictMode.VmPolicy vmPolicy = StrictMode.getVmPolicy();
        StrictMode.setVmPolicy((StrictMode.VmPolicy)StrictMode.VmPolicy.LAX);
        WindowManager windowManager = (WindowManager)context.getSystemService("window");
        if (h.j()) {
            Rect rect = windowManager.getCurrentWindowMetrics().getBounds();
            point = new Point(rect.width(), rect.height());
        } else {
            Display display = windowManager.getDefaultDisplay();
            DisplayMetrics displayMetrics = new DisplayMetrics();
            display.getMetrics(displayMetrics);
            point = new Point(displayMetrics.widthPixels, displayMetrics.heightPixels);
        }
        StrictMode.setVmPolicy((StrictMode.VmPolicy)vmPolicy);
        return point;
    }

    public static boolean b() {
        return Build.VERSION.SDK_INT >= 17;
    }

    public static boolean c() {
        return Build.VERSION.SDK_INT >= 19;
    }

    public static boolean d() {
        return Build.VERSION.SDK_INT >= 21;
    }

    public static boolean e() {
        return Build.VERSION.SDK_INT >= 23;
    }

    public static boolean f() {
        return Build.VERSION.SDK_INT >= 24;
    }

    public static boolean g() {
        return Build.VERSION.SDK_INT >= 26;
    }

    public static boolean h() {
        return Build.VERSION.SDK_INT >= 28;
    }

    public static boolean i() {
        return Build.VERSION.SDK_INT >= 29;
    }

    public static boolean j() {
        return Build.VERSION.SDK_INT >= 30;
    }

    public static boolean k() {
        return Build.VERSION.SDK_INT >= 31;
    }

    public static boolean l() {
        return Build.VERSION.SDK_INT >= 33;
    }

    public static boolean m() {
        return Build.VERSION.SDK_INT >= 34;
    }

    public static class com.applovin.impl.sdk.utils.h$a {
        int a;
        int b;
        int c;
        int d;

        com.applovin.impl.sdk.utils.h$a(int n2, int n3, int n4, int n5) {
            this.a = n2;
            this.b = n3;
            this.c = n4;
            this.d = n5;
        }

        public int a() {
            return this.a;
        }

        protected boolean a(Object object) {
            return object instanceof com.applovin.impl.sdk.utils.h$a;
        }

        public int b() {
            return this.b;
        }

        public int c() {
            return this.c;
        }

        public int d() {
            return this.d;
        }

        public boolean equals(Object object) {
            if (object == this) {
                return true;
            }
            if (!(object instanceof com.applovin.impl.sdk.utils.h$a)) {
                return false;
            }
            com.applovin.impl.sdk.utils.h$a a2 = (com.applovin.impl.sdk.utils.h$a)object;
            if (!a2.a(this)) {
                return false;
            }
            if (this.a() != a2.a()) {
                return false;
            }
            if (this.b() != a2.b()) {
                return false;
            }
            if (this.c() != a2.c()) {
                return false;
            }
            return this.d() == a2.d();
        }

        public int hashCode() {
            return 59 * (59 * (59 * (59 + this.a()) + this.b()) + this.c()) + this.d();
        }

        public String toString() {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("CompatibilityUtils.ScreenCornerRadii(topLeft=");
            stringBuilder.append(this.a());
            stringBuilder.append(", topRight=");
            stringBuilder.append(this.b());
            stringBuilder.append(", bottomLeft=");
            stringBuilder.append(this.c());
            stringBuilder.append(", bottomRight=");
            stringBuilder.append(this.d());
            stringBuilder.append(")");
            return stringBuilder.toString();
        }

        public static class a {
            private int a;
            private int b;
            private int c;
            private int d;

            a() {
            }

            public a a(int n2) {
                this.a = n2;
                return this;
            }

            public com.applovin.impl.sdk.utils.h$a a() {
                return new com.applovin.impl.sdk.utils.h$a(this.a, this.b, this.c, this.d);
            }

            public a b(int n2) {
                this.b = n2;
                return this;
            }

            public a c(int n2) {
                this.c = n2;
                return this;
            }

            public a d(int n2) {
                this.d = n2;
                return this;
            }

            public String toString() {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("CompatibilityUtils.ScreenCornerRadii.ScreenCornerRadiiBuilder(topLeft=");
                stringBuilder.append(this.a);
                stringBuilder.append(", topRight=");
                stringBuilder.append(this.b);
                stringBuilder.append(", bottomLeft=");
                stringBuilder.append(this.c);
                stringBuilder.append(", bottomRight=");
                stringBuilder.append(this.d);
                stringBuilder.append(")");
                return stringBuilder.toString();
            }
        }

    }

}

