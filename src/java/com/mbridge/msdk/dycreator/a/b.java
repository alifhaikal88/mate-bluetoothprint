/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.content.res.AssetManager
 *  android.content.res.Resources
 *  android.graphics.Color
 *  android.graphics.drawable.GradientDrawable
 *  android.graphics.drawable.GradientDrawable$Orientation
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.text.TextUtils
 *  android.util.DisplayMetrics
 *  android.util.TypedValue
 *  android.util.Xml
 *  android.view.View
 *  android.view.ViewGroup
 *  android.widget.ImageView
 *  com.mbridge.msdk.dycreator.baseview.GradientOrientationUtils
 *  java.io.File
 *  java.io.IOException
 *  java.io.InputStream
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.Exception
 *  java.lang.Integer
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.ref.SoftReference
 *  java.lang.reflect.Field
 *  java.util.HashMap
 *  org.xmlpull.v1.XmlPullParser
 */
package com.mbridge.msdk.dycreator.a;

import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.util.Xml;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.mbridge.msdk.dycreator.a.a;
import com.mbridge.msdk.dycreator.a.c;
import com.mbridge.msdk.dycreator.baseview.GradientOrientationUtils;
import com.mbridge.msdk.dycreator.e.e;
import com.mbridge.msdk.dycreator.e.g;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.t;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.SoftReference;
import java.lang.reflect.Field;
import java.util.HashMap;
import org.xmlpull.v1.XmlPullParser;

public class b {
    private static volatile b g;
    private SoftReference<HashMap<String, c>> a;
    private SoftReference<HashMap<String, String>> b;
    private SoftReference<HashMap<String, c>> c;
    private String d;
    private String e;
    private Context f;

    private b() {
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static b a() {
        if (g != null) return g;
        Class<b> class_ = b.class;
        synchronized (b.class) {
            if (g != null) return g;
            g = new b();
            // ** MonitorExit[var1] (shouldn't be in output)
            return g;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private HashMap<String, String> d() {
        InputStream inputStream;
        try {
            inputStream = this.f.getAssets().open("rv_binddatas.xml");
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
            inputStream = null;
        }
        XmlPullParser xmlPullParser = Xml.newPullParser();
        try {
            xmlPullParser.setInput(inputStream, "utf-8");
            HashMap hashMap = new HashMap();
            int n2 = xmlPullParser.getEventType();
            do {
                if (n2 == 1) {
                    return hashMap;
                }
                if (n2 == 2 && "string".equals((Object)xmlPullParser.getName())) {
                    hashMap.put((Object)xmlPullParser.getAttributeValue(0), (Object)xmlPullParser.nextText());
                }
                n2 = xmlPullParser.next();
            } while (true);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    public final int a(String string2) {
        if (!TextUtils.isEmpty((CharSequence)string2)) {
            if (string2.startsWith("#")) {
                int n2 = string2.length();
                if (n2 == 7) {
                    return (int)Long.decode((String)string2.replace((CharSequence)"#", (CharSequence)"#FF")).longValue();
                }
                if (n2 == 9) {
                    return (int)Long.decode((String)string2).longValue();
                }
                g.a("\u8fd4\u56de\u767d\u8272\u80cc\u666f");
                return -1;
            }
            if (string2.startsWith("@color/")) {
                String string3 = string2.substring(7);
                if (Build.VERSION.SDK_INT >= 23) {
                    return com.mbridge.msdk.foundation.controller.b.d().g().getColor(t.a(com.mbridge.msdk.foundation.controller.b.d().g(), string3, "color"));
                }
            }
        }
        return -16777216;
    }

    public final GradientDrawable a(String[] arrstring) {
        try {
            GradientDrawable.Orientation orientation = GradientOrientationUtils.getOrientation((String)arrstring[2]);
            int[] arrn = new int[]{Color.parseColor((String)arrstring[0]), Color.parseColor((String)arrstring[1])};
            GradientDrawable gradientDrawable = new GradientDrawable(orientation, arrn);
            gradientDrawable.setGradientType(0);
            return gradientDrawable;
        }
        catch (Exception exception) {
            aa.d("MBResource", exception.getMessage());
            return null;
        }
    }

    public final void a(Context context) {
        try {
            this.e = e.a((Context)context).heightPixels > 320 && !g.a ? "/drawable-hdpi/" : "/drawable-mdpi/";
            this.f = context;
            com.mbridge.msdk.dycreator.e.b.a = b.a().d();
            return;
        }
        catch (Exception exception) {
            aa.d("MBResource", exception.getMessage());
            return;
        }
    }

    public final void a(Context context, String string2) {
        try {
            this.d = g.a ? context.getFilesDir().toString() : string2;
            this.e = e.a((Context)context).heightPixels > 320 && !g.a ? "/drawable-hdpi/" : "/drawable-mdpi/";
            this.f = context;
            com.mbridge.msdk.dycreator.e.b.a = b.a().d();
            return;
        }
        catch (Exception exception) {
            aa.d("MBResource", exception.getMessage());
            return;
        }
    }

    public final void a(String string2, ImageView imageView) {
        Context context;
        if (string2 != null && string2.startsWith("@drawable/") && (context = this.f) != null) {
            try {
                imageView.setImageResource(context.getResources().getIdentifier(string2, "drawable", this.f.getPackageName()));
                return;
            }
            catch (Exception exception) {
                aa.d("MBResource", exception.getMessage());
            }
        }
    }

    public final int b(String string2) {
        try {
            int n2 = Integer.parseInt((String)string2);
            return n2;
        }
        catch (Exception exception) {
            int n3 = string2.indexOf("d");
            int n4 = string2.indexOf("s");
            if (n3 == -1) {
                n3 = n4;
            }
            int n5 = Integer.parseInt((String)string2.substring(0, n3));
            if (string2.contains((CharSequence)"d")) {
                Context context = this.f;
                return (int)TypedValue.applyDimension((int)1, (float)n5, (DisplayMetrics)context.getResources().getDisplayMetrics());
            }
            string2.contains((CharSequence)"s");
            return n5;
        }
    }

    public final HashMap b() {
        SoftReference<HashMap<String, c>> softReference = this.a;
        if (softReference == null || softReference.get() == null) {
            HashMap hashMap = new HashMap(45);
            hashMap.put((Object)"layout_width", (Object)c.b);
            hashMap.put((Object)"layout_height", (Object)c.c);
            hashMap.put((Object)"orientation", (Object)c.d);
            hashMap.put((Object)"layout_centerHorizontal", (Object)c.e);
            hashMap.put((Object)"layout_centerVertical", (Object)c.f);
            hashMap.put((Object)"layout_marginLeft", (Object)c.l);
            hashMap.put((Object)"layout_marginRight", (Object)c.m);
            hashMap.put((Object)"layout_margin", (Object)c.q);
            hashMap.put((Object)"layout_gravity", (Object)c.r);
            hashMap.put((Object)"layout_alignParentRight", (Object)c.s);
            hashMap.put((Object)"layout_weight", (Object)c.x);
            hashMap.put((Object)"contentDescription", (Object)c.W);
            hashMap.put((Object)"gravity", (Object)c.U);
            hashMap.put((Object)"id", (Object)c.a);
            hashMap.put((Object)"layout_below", (Object)c.g);
            hashMap.put((Object)"layout_above", (Object)c.h);
            hashMap.put((Object)"layout_toLeftOf", (Object)c.j);
            hashMap.put((Object)"layout_toRightOf", (Object)c.i);
            hashMap.put((Object)"layout_toEndOf", (Object)c.k);
            hashMap.put((Object)"background", (Object)c.Q);
            hashMap.put((Object)"layout_marginTop", (Object)c.n);
            hashMap.put((Object)"layout_marginBottom", (Object)c.o);
            hashMap.put((Object)"layout_marginLeft", (Object)c.l);
            hashMap.put((Object)"layout_marginRight", (Object)c.m);
            hashMap.put((Object)"layout_alignParentBottom", (Object)c.u);
            hashMap.put((Object)"layout_alignParentTop", (Object)c.v);
            hashMap.put((Object)"layout_alignParentLeft", (Object)c.t);
            hashMap.put((Object)"layout_alignWithParentIfMissing", (Object)c.w);
            hashMap.put((Object)"layout_alignTop", (Object)c.ad);
            hashMap.put((Object)"layout_alignBottom", (Object)c.ac);
            hashMap.put((Object)"layout_alignLeft", (Object)c.af);
            hashMap.put((Object)"layout_alignRight", (Object)c.ag);
            hashMap.put((Object)"layout_centerInParent", (Object)c.ae);
            hashMap.put((Object)"layout_alignParentEnd", (Object)c.y);
            this.a = new SoftReference((Object)hashMap);
        }
        return (HashMap)this.a.get();
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final int c(String string2) {
        int n2;
        Class class_;
        String[] arrstring = string2.toUpperCase().split("\\|");
        int n3 = 48;
        try {
            class_ = Class.forName((String)"android.view.Gravity");
            n2 = 0;
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        do {
            if (n2 >= arrstring.length) return n3;
            n3 = class_.getField(arrstring[n2]).getInt(null);
            ++n2;
        } while (true);
        return n3;
    }

    public final HashMap<String, c> c() {
        SoftReference<HashMap<String, c>> softReference = this.c;
        if (softReference == null || softReference.get() == null) {
            HashMap hashMap = new HashMap(55);
            hashMap.put((Object)"id", (Object)c.a);
            hashMap.put((Object)"text", (Object)c.G);
            hashMap.put((Object)"ellipsize", (Object)c.H);
            hashMap.put((Object)"singleLine", (Object)c.I);
            hashMap.put((Object)"lines", (Object)c.K);
            hashMap.put((Object)"maxLength", (Object)c.J);
            hashMap.put((Object)"drawableLeft", (Object)c.aa);
            hashMap.put((Object)"drawablePadding", (Object)c.ab);
            hashMap.put((Object)"fadingEdge", (Object)c.L);
            hashMap.put((Object)"scrollHorizontally", (Object)c.M);
            hashMap.put((Object)"textColor", (Object)c.N);
            hashMap.put((Object)"textSize", (Object)c.O);
            hashMap.put((Object)"visibility", (Object)c.P);
            hashMap.put((Object)"background", (Object)c.Q);
            hashMap.put((Object)"textStyle", (Object)c.R);
            hashMap.put((Object)"style", (Object)c.S);
            hashMap.put((Object)"layout_width", (Object)c.b);
            hashMap.put((Object)"layout_height", (Object)c.c);
            hashMap.put((Object)"layout_below", (Object)c.g);
            hashMap.put((Object)"layout_centerInParent", (Object)c.ae);
            hashMap.put((Object)"contentDescription", (Object)c.W);
            hashMap.put((Object)"src", (Object)c.T);
            hashMap.put((Object)"gravity", (Object)c.U);
            hashMap.put((Object)"orientation", (Object)c.d);
            hashMap.put((Object)"numColumns", (Object)c.V);
            hashMap.put((Object)"verticalSpacing", (Object)c.E);
            hashMap.put((Object)"horizontalSpacing", (Object)c.F);
            hashMap.put((Object)"background", (Object)c.Q);
            hashMap.put((Object)"layout_marginBottom", (Object)c.o);
            hashMap.put((Object)"scaleType", (Object)c.X);
            hashMap.put((Object)"tag", (Object)c.Y);
            hashMap.put((Object)"layout_gravity", (Object)c.r);
            hashMap.put((Object)"parent_view", (Object)c.Z);
            hashMap.put((Object)"padding", (Object)c.ah);
            hashMap.put((Object)"paddingTop", (Object)c.ai);
            hashMap.put((Object)"paddingBottom", (Object)c.aj);
            hashMap.put((Object)"paddingLeft", (Object)c.ak);
            hashMap.put((Object)"paddingRight", (Object)c.al);
            hashMap.put((Object)"divider", (Object)c.z);
            hashMap.put((Object)"scrollbars", (Object)c.A);
            hashMap.put((Object)"listSelector", (Object)c.B);
            this.c = new SoftReference((Object)hashMap);
        }
        return (HashMap)this.c.get();
    }

    public final int d(String string2) {
        Context context = this.f;
        if (context != null) {
            String string3 = context.getPackageName();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string3);
            stringBuilder.append(".R$");
            String[] arrstring = string2.split("\\.");
            stringBuilder.append(arrstring[1]);
            try {
                Class class_ = Class.forName((String)stringBuilder.toString());
                Object object = class_.newInstance();
                Field field = class_.getDeclaredField(arrstring[2]);
                field.setAccessible(true);
                int n2 = (Integer)field.get(object);
                return n2;
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
        }
        return 0;
    }

    public final String e(String string2) {
        if (!TextUtils.isEmpty((CharSequence)string2)) {
            if (!string2.startsWith("@")) {
                return string2;
            }
            SoftReference<HashMap<String, String>> softReference = this.b;
            if (softReference == null || softReference.get() == null) {
                this.b = new SoftReference(this.d());
            }
            String string3 = string2.substring(8);
            if (this.b.get() != null && ((HashMap)this.b.get()).size() > 0) {
                String string4 = (String)((HashMap)this.b.get()).get((Object)string3);
                if (!TextUtils.isEmpty((CharSequence)string4)) {
                    return string4;
                }
                try {
                    String string5 = com.mbridge.msdk.foundation.controller.b.d().g().getString(t.a(com.mbridge.msdk.foundation.controller.b.d().g(), string3, "string"));
                    return string5;
                }
                catch (Exception exception) {
                    aa.d("MBResource", exception.getMessage());
                }
            }
        }
        return null;
    }

    public final View f(String string2) {
        if (this.f != null) {
            try {
                a a2 = new a(this.f);
                new String();
                g.a(string2.toString());
                View view = a2.a(string2.toString(), (ViewGroup)null);
                return view;
            }
            catch (Exception exception) {
                aa.d("MBResource", exception.getMessage());
            }
        }
        return null;
    }
}

