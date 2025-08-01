/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.graphics.Point
 *  android.view.Display
 *  android.view.WindowManager
 *  java.lang.Enum
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.String
 *  java.util.HashSet
 *  java.util.Set
 */
package com.bytedance.sdk.openadsdk.core.g.c;

import android.content.Context;
import android.graphics.Point;
import android.view.Display;
import android.view.WindowManager;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.utils.ad;
import java.util.HashSet;
import java.util.Set;

public class a {
    public static final Set<String> a = new HashSet<String>(){
        {
            this.add((Object)"image/jpeg");
            this.add((Object)"image/png");
            this.add((Object)"image/bmp");
            this.add((Object)"image/gif");
            this.add((Object)"image/jpg");
        }
    };
    public static Set<String> b = new HashSet<String>(){
        {
            this.add((Object)"application/x-javascript");
        }
    };

    public static Point a(Context context, int n2, int n3, b b2) {
        if (context == null) {
            context = o.a();
        }
        Point point = new Point(n2, n3);
        Display display = ((WindowManager)context.getSystemService("window")).getDefaultDisplay();
        int n4 = display.getWidth();
        int n5 = display.getHeight();
        int n6 = ad.b(context, (float)n2);
        int n7 = ad.b(context, (float)n3);
        if (n6 <= n4 && n7 <= n5) {
            return point;
        }
        Point point2 = new Point();
        if (b.a == b2) {
            point2.x = Math.min((int)n4, (int)n6);
            point2.y = Math.min((int)n5, (int)n7);
        } else {
            float f2 = n6;
            float f3 = f2 / (float)n4;
            float f4 = n7;
            float f5 = f4 / (float)n5;
            if (f3 >= f5) {
                point2.x = n4;
                point2.y = (int)(f4 / f3);
            } else {
                point2.x = (int)(f2 / f5);
                point2.y = n5;
            }
        }
        if (point2.x >= 0) {
            if (point2.y < 0) {
                return point;
            }
            point2.x = ad.c(context, point2.x);
            point2.y = ad.c(context, point2.y);
            return point2;
        }
        return point;
    }

    public static final class a
    extends Enum<a> {
        public static final /* enum */ a a;
        public static final /* enum */ a b;
        public static final /* enum */ a c;
        private static final /* synthetic */ a[] d;

        static {
            a a2;
            a a3;
            a a4;
            a = a4 = new a();
            b = a2 = new a();
            c = a3 = new a();
            d = new a[]{a4, a2, a3};
        }

        public static a valueOf(String string) {
            return (a)Enum.valueOf(a.class, (String)string);
        }

        public static a[] values() {
            return (a[])d.clone();
        }
    }

    public static final class b
    extends Enum<b> {
        public static final /* enum */ b a;
        public static final /* enum */ b b;
        public static final /* enum */ b c;
        private static final /* synthetic */ b[] d;

        static {
            b b2;
            b b3;
            b b4;
            a = b4 = new b();
            b = b2 = new b();
            c = b3 = new b();
            d = new b[]{b4, b2, b3};
        }

        public static b valueOf(String string) {
            return (b)Enum.valueOf(b.class, (String)string);
        }

        public static b[] values() {
            return (b[])d.clone();
        }
    }

}

