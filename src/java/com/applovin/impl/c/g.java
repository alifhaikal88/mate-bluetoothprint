/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.net.Uri
 *  android.webkit.URLUtil
 *  android.widget.ImageView
 *  android.widget.ImageView$ScaleType
 *  com.applovin.impl.sdk.o
 *  java.lang.Double
 *  java.lang.IllegalArgumentException
 *  java.lang.Integer
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.HashSet
 *  java.util.Map
 *  java.util.Set
 */
package com.applovin.impl.c;

import android.content.Context;
import android.net.Uri;
import android.webkit.URLUtil;
import android.widget.ImageView;
import com.applovin.impl.c.k;
import com.applovin.impl.sdk.c.b;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.aa;
import com.applovin.impl.sdk.utils.l;
import com.applovin.impl.sdk.y;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class g {
    public final Set<k> a = new HashSet();
    public final Set<k> b = new HashSet();
    private Uri c;
    private Uri d;
    private int e;
    private int f;

    public static ImageView a(Uri uri, Context context, o o2) {
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        imageView.setClickable(true);
        imageView.setVisibility(8);
        l.a(imageView, uri.toString(), o2);
        return imageView;
    }

    public static g a(aa aa2, o o2) {
        if (aa2 != null) {
            if (o2 != null) {
                aa aa3 = aa2.b("StaticResource");
                if (aa3 != null && URLUtil.isValidUrl((String)aa3.c())) {
                    String string2;
                    g g2 = new g();
                    g2.c = Uri.parse((String)aa3.c());
                    aa aa4 = aa2.c("IconClickThrough");
                    if (aa4 != null && URLUtil.isValidUrl((String)aa4.c())) {
                        g2.d = Uri.parse((String)aa4.c());
                    }
                    int n2 = (string2 = (String)aa2.b().get((Object)"width")) != null && Integer.parseInt((String)string2) > 0 ? Integer.parseInt((String)string2) : 0;
                    String string3 = (String)aa2.b().get((Object)"height");
                    int n3 = 0;
                    if (string3 != null) {
                        int n4 = Integer.parseInt((String)string3);
                        n3 = 0;
                        if (n4 > 0) {
                            n3 = Integer.parseInt((String)string3);
                        }
                    }
                    int n5 = (Integer)o2.a(b.fn);
                    if (n2 > 0 && n3 > 0) {
                        double d2 = (float)n2 / (float)n3;
                        int n6 = Math.min((int)Math.max((int)n2, (int)n3), (int)n5);
                        if (n2 >= n3) {
                            g2.e = n6;
                            double d3 = n6;
                            Double.isNaN((double)d3);
                            Double.isNaN((double)d2);
                            g2.f = (int)(d3 / d2);
                            return g2;
                        }
                        g2.f = n6;
                        double d4 = n6;
                        Double.isNaN((double)d4);
                        Double.isNaN((double)d2);
                        g2.e = (int)(d4 * d2);
                        return g2;
                    }
                    g2.f = n5;
                    g2.e = n5;
                    return g2;
                }
                o2.F();
                if (y.a()) {
                    o2.F().e("VastIndustryIcon", "Unable to create industry icon.  No valid image URL found.");
                }
                return null;
            }
            throw new IllegalArgumentException("No sdk specified.");
        }
        throw new IllegalArgumentException("No node specified.");
    }

    public Uri a() {
        return this.c;
    }

    public Uri b() {
        return this.d;
    }

    public int c() {
        return this.e;
    }

    public int d() {
        return this.f;
    }

    public Set<k> e() {
        return this.a;
    }

    public Set<k> f() {
        return this.b;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("VastIndustryIcon{imageUri='");
        stringBuilder.append((Object)this.a());
        stringBuilder.append("', clickUri='");
        stringBuilder.append((Object)this.b());
        stringBuilder.append("', width=");
        stringBuilder.append(this.c());
        stringBuilder.append(", height=");
        stringBuilder.append(this.d());
        stringBuilder.append("}");
        return stringBuilder.toString();
    }
}

