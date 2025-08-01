/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.content.res.Resources
 *  android.graphics.Bitmap
 *  android.text.Layout
 *  android.text.Layout$Alignment
 *  android.util.AttributeSet
 *  android.util.Base64
 *  android.util.DisplayMetrics
 *  android.view.MotionEvent
 *  android.view.View
 *  android.webkit.WebView
 *  android.widget.FrameLayout
 *  com.applovin.exoplayer2.common.base.Charsets
 *  com.applovin.exoplayer2.l.a
 *  com.applovin.exoplayer2.l.ai
 *  com.applovin.exoplayer2.ui.SubtitleView
 *  com.applovin.exoplayer2.ui.SubtitleView$a
 *  com.safedk.android.analytics.brandsafety.DetectTouchUtils
 *  com.safedk.android.internal.partials.AppLovinNetworkBridge
 *  java.lang.CharSequence
 *  java.lang.Float
 *  java.lang.NoSuchFieldError
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.nio.charset.Charset
 *  java.util.ArrayList
 *  java.util.Collections
 *  java.util.HashMap
 *  java.util.Iterator
 *  java.util.List
 *  java.util.Set
 */
package com.applovin.exoplayer2.ui;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.text.Layout;
import android.util.AttributeSet;
import android.util.Base64;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.WebView;
import android.widget.FrameLayout;
import com.applovin.exoplayer2.common.base.Charsets;
import com.applovin.exoplayer2.l.a;
import com.applovin.exoplayer2.l.ai;
import com.applovin.exoplayer2.ui.SubtitleView;
import com.applovin.exoplayer2.ui.b;
import com.applovin.exoplayer2.ui.c;
import com.applovin.exoplayer2.ui.e;
import com.applovin.exoplayer2.ui.h;
import com.applovin.exoplayer2.ui.j;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.internal.partials.AppLovinNetworkBridge;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

final class l
extends FrameLayout
implements SubtitleView.a {
    private final b a;
    private final WebView b;
    private List<com.applovin.exoplayer2.i.a> c = Collections.emptyList();
    private c d = c.a;
    private float e = 0.0533f;
    private int f = 0;
    private float g = 0.08f;

    public l(Context context) {
        this(context, null);
    }

    public l(Context context, AttributeSet attributeSet) {
        WebView webView;
        b b2;
        super(context, attributeSet);
        this.a = b2 = new b(context, attributeSet);
        this.b = webView = new WebView(context, attributeSet){

            public boolean dispatchTouchEvent(MotionEvent motionEvent) {
                DetectTouchUtils.webViewOnTouch((String)"com.applovin", (WebView)this, (MotionEvent)motionEvent);
                return super.dispatchTouchEvent(motionEvent);
            }

            protected void onMeasure(int n2, int n3) {
                if (!true) {
                    this.setMeasuredDimension(0, 0);
                    return;
                }
                super.onMeasure(n2, n3);
            }

            public boolean onTouchEvent(MotionEvent motionEvent) {
                super.onTouchEvent(motionEvent);
                return false;
            }

            public boolean performClick() {
                super.performClick();
                return false;
            }
        };
        webView.setBackgroundColor(0);
        this.addView((View)b2);
        this.addView((View)webView);
    }

    private static String a(int n2) {
        if (n2 != 1) {
            if (n2 != 2) {
                return "horizontal-tb";
            }
            return "vertical-lr";
        }
        return "vertical-rl";
    }

    private String a(int n2, float f2) {
        float f3 = j.a(n2, f2, this.getHeight(), this.getHeight() - this.getPaddingTop() - this.getPaddingBottom());
        if (f3 == -3.4028235E38f) {
            return "unset";
        }
        float f4 = f3 / this.getContext().getResources().getDisplayMetrics().density;
        Object[] arrobject = new Object[]{Float.valueOf((float)f4)};
        return ai.a((String)"%.2fpx", (Object[])arrobject);
    }

    private static String a(Layout.Alignment alignment) {
        if (alignment == null) {
            return "center";
        }
        int n2 = 2.a[alignment.ordinal()];
        if (n2 != 1) {
            if (n2 != 2) {
                return "center";
            }
            return "end";
        }
        return "start";
    }

    private static String a(com.applovin.exoplayer2.i.a a2) {
        if (a2.r != 0.0f) {
            String string2 = a2.q != 2 && a2.q != 1 ? "skewX" : "skewY";
            Object[] arrobject = new Object[]{string2, Float.valueOf((float)a2.r)};
            return ai.a((String)"%s(%.2fdeg)", (Object[])arrobject);
        }
        return "";
    }

    private static String a(c c2) {
        int n2 = c2.e;
        if (n2 != 1) {
            if (n2 != 2) {
                if (n2 != 3) {
                    if (n2 != 4) {
                        return "unset";
                    }
                    Object[] arrobject = new Object[]{e.a(c2.f)};
                    return ai.a((String)"-0.05em -0.05em 0.15em %s", (Object[])arrobject);
                }
                Object[] arrobject = new Object[]{e.a(c2.f)};
                return ai.a((String)"0.06em 0.08em 0.15em %s", (Object[])arrobject);
            }
            Object[] arrobject = new Object[]{e.a(c2.f)};
            return ai.a((String)"0.1em 0.12em 0.15em %s", (Object[])arrobject);
        }
        Object[] arrobject = new Object[]{e.a(c2.f)};
        return ai.a((String)"1px 1px 0 %1$s, 1px -1px 0 %1$s, -1px 1px 0 %1$s, -1px -1px 0 %1$s", (Object[])arrobject);
    }

    private static int b(int n2) {
        if (n2 != 1) {
            if (n2 != 2) {
                return 0;
            }
            return -100;
        }
        return -50;
    }

    private void b() {
        l l2 = this;
        StringBuilder stringBuilder = new StringBuilder();
        Object[] arrobject = new Object[4];
        arrobject[0] = e.a(l2.d.b);
        String string2 = l2.a(l2.f, l2.e);
        int n2 = 1;
        arrobject[n2] = string2;
        float f2 = 1.2f;
        arrobject[2] = Float.valueOf((float)f2);
        arrobject[3] = l.a(l2.d);
        stringBuilder.append(ai.a((String)"<body><div style='-webkit-user-select:none;position:fixed;top:0;bottom:0;left:0;right:0;color:%s;font-size:%s;line-height:%.2f;text-shadow:%s;'>", (Object[])arrobject));
        HashMap hashMap = new HashMap();
        String string3 = e.a("default_bg");
        Object[] arrobject2 = new Object[n2];
        arrobject2[0] = e.a(l2.d.c);
        hashMap.put((Object)string3, (Object)ai.a((String)"background-color:%s;", (Object[])arrobject2));
        for (int i2 = 0; i2 < l2.c.size(); ++i2) {
            String string4;
            String string5;
            String string6;
            String string7;
            com.applovin.exoplayer2.i.a a2;
            String string8;
            int n3;
            String string9;
            float f3;
            String string10;
            int n4;
            String string11;
            int n5;
            String string12;
            block21 : {
                String string13;
                block23 : {
                    block22 : {
                        boolean bl;
                        block19 : {
                            block20 : {
                                int n6;
                                block18 : {
                                    block16 : {
                                        block14 : {
                                            block17 : {
                                                block15 : {
                                                    a2 = (com.applovin.exoplayer2.i.a)l2.c.get(i2);
                                                    f3 = a2.i != -3.4028235E38f ? 100.0f * a2.i : 50.0f;
                                                    n3 = l.b(a2.j);
                                                    if (a2.f == -3.4028235E38f) break block14;
                                                    if (a2.g == n2) break block15;
                                                    Object[] arrobject3 = new Object[n2];
                                                    arrobject3[0] = Float.valueOf((float)(100.0f * a2.f));
                                                    string6 = ai.a((String)"%.2f%%", (Object[])arrobject3);
                                                    n6 = a2.q == n2 ? -l.b(a2.h) : l.b(a2.h);
                                                    break block16;
                                                }
                                                if (!(a2.f >= 0.0f)) break block17;
                                                Object[] arrobject4 = new Object[n2];
                                                arrobject4[0] = Float.valueOf((float)(f2 * a2.f));
                                                string6 = ai.a((String)"%.2fem", (Object[])arrobject4);
                                                n6 = 0;
                                                break block16;
                                            }
                                            Object[] arrobject5 = new Object[n2];
                                            arrobject5[0] = Float.valueOf((float)(f2 * (-a2.f - 1.0f)));
                                            string6 = ai.a((String)"%.2fem", (Object[])arrobject5);
                                            bl = true;
                                            n6 = 0;
                                            break block18;
                                        }
                                        Object[] arrobject6 = new Object[n2];
                                        arrobject6[0] = Float.valueOf((float)(100.0f * (1.0f - l2.g)));
                                        string6 = ai.a((String)"%.2f%%", (Object[])arrobject6);
                                        n6 = -100;
                                    }
                                    bl = false;
                                }
                                if (a2.k != -3.4028235E38f) {
                                    Object[] arrobject7 = new Object[n2];
                                    arrobject7[0] = Float.valueOf((float)(100.0f * a2.k));
                                    string9 = ai.a((String)"%.2f%%", (Object[])arrobject7);
                                } else {
                                    string9 = "fit-content";
                                }
                                string12 = l.a(a2.c);
                                string11 = l.a(a2.q);
                                string4 = l2.a(a2.o, a2.p);
                                int n7 = a2.m ? a2.n : l2.d.d;
                                string8 = e.a(n7);
                                n5 = n6;
                                int n8 = a2.q;
                                string13 = "right";
                                string5 = "left";
                                string10 = "top";
                                if (n8 == 1) break block19;
                                if (n8 == 2) break block20;
                                if (bl) {
                                    string10 = "bottom";
                                }
                                break block21;
                            }
                            if (!bl) break block22;
                            break block23;
                        }
                        if (!bl) break block23;
                    }
                    string13 = string5;
                }
                string5 = string10;
                string10 = string13;
            }
            if (a2.q != 2 && a2.q != 1) {
                string7 = "width";
                n4 = n3;
            } else {
                string7 = "height";
                n4 = n5;
                n5 = n3;
            }
            h.a a3 = h.a(a2.b, this.getContext().getResources().getDisplayMetrics().density);
            Iterator iterator = hashMap.keySet().iterator();
            while (iterator.hasNext()) {
                Object object = iterator.next();
                Iterator iterator2 = iterator;
                String string14 = (String)object;
                Object object2 = hashMap.get((Object)string14);
                h.a a4 = a3;
                String string15 = (String)hashMap.put((Object)string14, (Object)((String)object2));
                boolean bl = string15 == null || string15.equals(hashMap.get((Object)string14));
                a.b((boolean)bl);
                iterator = iterator2;
                a3 = a4;
            }
            h.a a5 = a3;
            Object[] arrobject8 = new Object[]{i2, string5, Float.valueOf((float)f3), string10, string6, string7, string9, string12, string11, string4, string8, n4, n5, l.a(a2)};
            stringBuilder.append(ai.a((String)"<div style='position:absolute;z-index:%s;%s:%.2f%%;%s:%s;%s:%s;text-align:%s;writing-mode:%s;font-size:%s;background-color:%s;transform:translate(%s%%,%s%%)%s;'>", (Object[])arrobject8));
            stringBuilder.append(ai.a((String)"<span class='%s'>", (Object[])new Object[]{"default_bg"}));
            if (a2.d != null) {
                Object[] arrobject9 = new Object[]{l.a(a2.d)};
                stringBuilder.append(ai.a((String)"<span style='display:inline-block; text-align:%s;'>", (Object[])arrobject9));
                stringBuilder.append(a5.a);
                stringBuilder.append("</span>");
            } else {
                stringBuilder.append(a5.a);
            }
            stringBuilder.append("</span>");
            stringBuilder.append("</div>");
            f2 = 1.2f;
            l2 = this;
            n2 = 1;
        }
        stringBuilder.append("</div></body></html>");
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("<html><head><style>");
        for (String string16 : hashMap.keySet()) {
            stringBuilder2.append(string16);
            stringBuilder2.append("{");
            stringBuilder2.append((String)hashMap.get((Object)string16));
            stringBuilder2.append("}");
        }
        stringBuilder2.append("</style></head>");
        stringBuilder.insert(0, stringBuilder2.toString());
        AppLovinNetworkBridge.webviewLoadData((WebView)this.b, (String)Base64.encodeToString((byte[])stringBuilder.toString().getBytes(Charsets.UTF_8), (int)1), (String)"text/html", (String)"base64");
    }

    public void a() {
        this.b.destroy();
    }

    public void a(List<com.applovin.exoplayer2.i.a> list, c c2, float f2, int n2, float f3) {
        this.d = c2;
        this.e = f2;
        this.f = n2;
        this.g = f3;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i2 = 0; i2 < list.size(); ++i2) {
            com.applovin.exoplayer2.i.a a2 = (com.applovin.exoplayer2.i.a)list.get(i2);
            if (a2.e != null) {
                arrayList.add((Object)a2);
                continue;
            }
            arrayList2.add((Object)a2);
        }
        if (!this.c.isEmpty() || !arrayList2.isEmpty()) {
            this.c = arrayList2;
            this.b();
        }
        this.a.a((List<com.applovin.exoplayer2.i.a>)arrayList, c2, f2, n2, f3);
        this.invalidate();
    }

    protected void onLayout(boolean bl, int n2, int n3, int n4, int n5) {
        super.onLayout(bl, n2, n3, n4, n5);
        if (bl && !this.c.isEmpty()) {
            this.b();
        }
    }

    protected void onMeasure(int n2, int n3) {
        if (!true) {
            this.setMeasuredDimension(0, 0);
            return;
        }
        super.onMeasure(n2, n3);
    }

}

