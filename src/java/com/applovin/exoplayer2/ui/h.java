/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.Html
 *  android.text.Spanned
 *  android.text.style.AbsoluteSizeSpan
 *  android.text.style.BackgroundColorSpan
 *  android.text.style.ForegroundColorSpan
 *  android.text.style.RelativeSizeSpan
 *  android.text.style.StrikethroughSpan
 *  android.text.style.StyleSpan
 *  android.text.style.TypefaceSpan
 *  android.text.style.UnderlineSpan
 *  android.util.SparseArray
 *  com.applovin.exoplayer2.common.a.u
 *  com.applovin.exoplayer2.i.d.a
 *  com.applovin.exoplayer2.i.d.c
 *  com.applovin.exoplayer2.i.d.e
 *  com.applovin.exoplayer2.l.a
 *  com.applovin.exoplayer2.l.ai
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.Float
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.ArrayList
 *  java.util.Collections
 *  java.util.Comparator
 *  java.util.HashMap
 *  java.util.HashSet
 *  java.util.Iterator
 *  java.util.List
 *  java.util.Map
 *  java.util.regex.Matcher
 *  java.util.regex.Pattern
 */
package com.applovin.exoplayer2.ui;

import android.text.Html;
import android.text.Spanned;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import android.util.SparseArray;
import com.applovin.exoplayer2.common.a.u;
import com.applovin.exoplayer2.l.ai;
import com.applovin.exoplayer2.ui.e;
import com.applovin.exoplayer2.ui.h$b$$ExternalSyntheticLambda0;
import com.applovin.exoplayer2.ui.h$b$$ExternalSyntheticLambda1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

final class h {
    private static final Pattern a = Pattern.compile((String)"(&#13;)?&#10;");

    private static SparseArray<c> a(Spanned spanned, float f2) {
        SparseArray sparseArray = new SparseArray();
        int n2 = spanned.length();
        for (Object object : spanned.getSpans(0, n2, Object.class)) {
            String string2 = h.a(object, f2);
            String string3 = h.a(object);
            int n3 = spanned.getSpanStart(object);
            int n4 = spanned.getSpanEnd(object);
            if (string2 == null) continue;
            com.applovin.exoplayer2.l.a.b((Object)string3);
            b b2 = new b(n3, n4, string2, string3);
            h.a((SparseArray<c>)sparseArray, n3).a.add((Object)b2);
            h.a((SparseArray<c>)sparseArray, n4).b.add((Object)b2);
        }
        return sparseArray;
    }

    public static a a(CharSequence charSequence, float f2) {
        if (charSequence == null) {
            return new a("", (Map)u.a());
        }
        if (!(charSequence instanceof Spanned)) {
            return new a(h.a(charSequence), (Map)u.a());
        }
        Spanned spanned = (Spanned)charSequence;
        HashSet hashSet = new HashSet();
        int n2 = spanned.length();
        int n3 = 0;
        BackgroundColorSpan[] arrbackgroundColorSpan = (BackgroundColorSpan[])spanned.getSpans(0, n2, BackgroundColorSpan.class);
        int n4 = arrbackgroundColorSpan.length;
        for (int i2 = 0; i2 < n4; ++i2) {
            hashSet.add((Object)arrbackgroundColorSpan[i2].getBackgroundColor());
        }
        HashMap hashMap = new HashMap();
        Iterator iterator = hashSet.iterator();
        while (iterator.hasNext()) {
            int n5 = (Integer)iterator.next();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("bg_");
            stringBuilder.append(n5);
            String string2 = e.a(stringBuilder.toString());
            Object[] arrobject = new Object[]{e.a(n5)};
            hashMap.put((Object)string2, (Object)ai.a((String)"background-color:%s;", (Object[])arrobject));
        }
        SparseArray<c> sparseArray = h.a(spanned, f2);
        StringBuilder stringBuilder = new StringBuilder(spanned.length());
        int n6 = 0;
        while (n3 < sparseArray.size()) {
            int n7 = sparseArray.keyAt(n3);
            stringBuilder.append(h.a(spanned.subSequence(n6, n7)));
            c c2 = (c)sparseArray.get(n7);
            Collections.sort((List)c2.b, (Comparator)b.f);
            Iterator iterator2 = c2.b.iterator();
            while (iterator2.hasNext()) {
                stringBuilder.append(((b)iterator2.next()).d);
            }
            Collections.sort((List)c2.a, (Comparator)b.e);
            Iterator iterator3 = c2.a.iterator();
            while (iterator3.hasNext()) {
                stringBuilder.append(((b)iterator3.next()).c);
            }
            ++n3;
            n6 = n7;
        }
        stringBuilder.append(h.a(spanned.subSequence(n6, spanned.length())));
        return new a(stringBuilder.toString(), (Map)hashMap);
    }

    private static c a(SparseArray<c> sparseArray, int n2) {
        c c2 = (c)sparseArray.get(n2);
        if (c2 == null) {
            c2 = new c();
            sparseArray.put(n2, (Object)c2);
        }
        return c2;
    }

    private static String a(int n2) {
        if (n2 != 2) {
            return "over right";
        }
        return "under left";
    }

    private static String a(int n2, int n3) {
        StringBuilder stringBuilder = new StringBuilder();
        if (n3 != 1) {
            if (n3 == 2) {
                stringBuilder.append("open ");
            }
        } else {
            stringBuilder.append("filled ");
        }
        if (n2 != 0) {
            if (n2 != 1) {
                if (n2 != 2) {
                    if (n2 != 3) {
                        stringBuilder.append("unset");
                    } else {
                        stringBuilder.append("sesame");
                    }
                } else {
                    stringBuilder.append("dot");
                }
            } else {
                stringBuilder.append("circle");
            }
        } else {
            stringBuilder.append("none");
        }
        return stringBuilder.toString();
    }

    private static String a(CharSequence charSequence) {
        String string2 = Html.escapeHtml((CharSequence)charSequence);
        return a.matcher((CharSequence)string2).replaceAll("<br>");
    }

    private static String a(Object object) {
        if (!(object instanceof StrikethroughSpan || object instanceof ForegroundColorSpan || object instanceof BackgroundColorSpan || object instanceof com.applovin.exoplayer2.i.d.a || object instanceof AbsoluteSizeSpan || object instanceof RelativeSizeSpan)) {
            if (object instanceof com.applovin.exoplayer2.i.d.e) {
                return "</span>";
            }
            if (object instanceof TypefaceSpan) {
                if (((TypefaceSpan)object).getFamily() != null) {
                    return "</span>";
                }
                return null;
            }
            if (object instanceof StyleSpan) {
                int n2 = ((StyleSpan)object).getStyle();
                if (n2 != 1) {
                    if (n2 != 2) {
                        if (n2 != 3) {
                            return null;
                        }
                        return "</i></b>";
                    }
                    return "</i>";
                }
                return "</b>";
            }
            if (object instanceof com.applovin.exoplayer2.i.d.c) {
                com.applovin.exoplayer2.i.d.c c2 = (com.applovin.exoplayer2.i.d.c)object;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("<rt>");
                stringBuilder.append(h.a(c2.a));
                stringBuilder.append("</rt></ruby>");
                return stringBuilder.toString();
            }
            if (object instanceof UnderlineSpan) {
                return "</u>";
            }
            return null;
        }
        return "</span>";
    }

    private static String a(Object object, float f2) {
        if (object instanceof StrikethroughSpan) {
            return "<span style='text-decoration:line-through;'>";
        }
        if (object instanceof ForegroundColorSpan) {
            ForegroundColorSpan foregroundColorSpan = (ForegroundColorSpan)object;
            Object[] arrobject = new Object[]{e.a(foregroundColorSpan.getForegroundColor())};
            return ai.a((String)"<span style='color:%s;'>", (Object[])arrobject);
        }
        if (object instanceof BackgroundColorSpan) {
            BackgroundColorSpan backgroundColorSpan = (BackgroundColorSpan)object;
            Object[] arrobject = new Object[]{backgroundColorSpan.getBackgroundColor()};
            return ai.a((String)"<span class='bg_%s'>", (Object[])arrobject);
        }
        if (object instanceof com.applovin.exoplayer2.i.d.a) {
            return "<span style='text-combine-upright:all;'>";
        }
        if (object instanceof AbsoluteSizeSpan) {
            AbsoluteSizeSpan absoluteSizeSpan = (AbsoluteSizeSpan)object;
            float f3 = absoluteSizeSpan.getDip() ? (float)absoluteSizeSpan.getSize() : (float)absoluteSizeSpan.getSize() / f2;
            Object[] arrobject = new Object[]{Float.valueOf((float)f3)};
            return ai.a((String)"<span style='font-size:%.2fpx;'>", (Object[])arrobject);
        }
        if (object instanceof RelativeSizeSpan) {
            Object[] arrobject = new Object[]{Float.valueOf((float)(100.0f * ((RelativeSizeSpan)object).getSizeChange()))};
            return ai.a((String)"<span style='font-size:%.2f%%;'>", (Object[])arrobject);
        }
        if (object instanceof TypefaceSpan) {
            String string2 = ((TypefaceSpan)object).getFamily();
            String string3 = null;
            if (string2 != null) {
                string3 = ai.a((String)"<span style='font-family:\"%s\";'>", (Object[])new Object[]{string2});
            }
            return string3;
        }
        if (object instanceof StyleSpan) {
            int n2 = ((StyleSpan)object).getStyle();
            if (n2 != 1) {
                if (n2 != 2) {
                    if (n2 != 3) {
                        return null;
                    }
                    return "<b><i>";
                }
                return "<i>";
            }
            return "<b>";
        }
        if (object instanceof com.applovin.exoplayer2.i.d.c) {
            int n3 = ((com.applovin.exoplayer2.i.d.c)object).b;
            if (n3 != -1) {
                if (n3 != 1) {
                    if (n3 != 2) {
                        return null;
                    }
                    return "<ruby style='ruby-position:under;'>";
                }
                return "<ruby style='ruby-position:over;'>";
            }
            return "<ruby style='ruby-position:unset;'>";
        }
        if (object instanceof UnderlineSpan) {
            return "<u>";
        }
        if (object instanceof com.applovin.exoplayer2.i.d.e) {
            com.applovin.exoplayer2.i.d.e e2 = (com.applovin.exoplayer2.i.d.e)object;
            return ai.a((String)"<span style='-webkit-text-emphasis-style:%1$s;text-emphasis-style:%1$s;-webkit-text-emphasis-position:%2$s;text-emphasis-position:%2$s;display:inline-block;'>", (Object[])new Object[]{h.a(e2.a, e2.b), h.a(e2.c)});
        }
        return null;
    }

    public static class a {
        public final String a;
        public final Map<String, String> b;

        private a(String string2, Map<String, String> map) {
            this.a = string2;
            this.b = map;
        }
    }

    private static final class b {
        private static final Comparator<b> e = h$b$$ExternalSyntheticLambda1.INSTANCE;
        private static final Comparator<b> f = h$b$$ExternalSyntheticLambda0.INSTANCE;
        public final int a;
        public final int b;
        public final String c;
        public final String d;

        public static /* synthetic */ int $r8$lambda$_srQPNNsZGlQfM7I__XOFGp2Yz0(b b2, b b3) {
            return b.a(b2, b3);
        }

        public static /* synthetic */ int $r8$lambda$eOoxhV2apeftPFkoS3OtGI7188A(b b2, b b3) {
            return b.b(b2, b3);
        }

        private b(int n2, int n3, String string2, String string3) {
            this.a = n2;
            this.b = n3;
            this.c = string2;
            this.d = string3;
        }

        private static /* synthetic */ int a(b b2, b b3) {
            int n2 = Integer.compare((int)b3.a, (int)b2.a);
            if (n2 != 0) {
                return n2;
            }
            int n3 = b3.c.compareTo(b2.c);
            if (n3 != 0) {
                return n3;
            }
            return b3.d.compareTo(b2.d);
        }

        private static /* synthetic */ int b(b b2, b b3) {
            int n2 = Integer.compare((int)b3.b, (int)b2.b);
            if (n2 != 0) {
                return n2;
            }
            int n3 = b2.c.compareTo(b3.c);
            if (n3 != 0) {
                return n3;
            }
            return b2.d.compareTo(b3.d);
        }
    }

    private static final class c {
        private final List<b> a = new ArrayList();
        private final List<b> b = new ArrayList();
    }

}

