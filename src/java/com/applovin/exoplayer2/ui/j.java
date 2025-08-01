/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.Spannable
 *  android.text.SpannableString
 *  android.text.Spanned
 *  android.text.style.AbsoluteSizeSpan
 *  android.text.style.RelativeSizeSpan
 *  com.applovin.exoplayer2.common.base.Predicate
 *  com.applovin.exoplayer2.i.d.b
 *  com.applovin.exoplayer2.l.a
 *  com.applovin.exoplayer2.ui.j$
 *  com.applovin.exoplayer2.ui.j$$ExternalSyntheticLambda0
 *  com.applovin.exoplayer2.ui.j$$ExternalSyntheticLambda1
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.Object
 */
package com.applovin.exoplayer2.ui;

import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.RelativeSizeSpan;
import com.applovin.exoplayer2.common.base.Predicate;
import com.applovin.exoplayer2.i.a;
import com.applovin.exoplayer2.i.d.b;
import com.applovin.exoplayer2.l.a;
import com.applovin.exoplayer2.ui.j$;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
final class j {
    public static /* synthetic */ boolean $r8$lambda$1b2CMSxr8UwQ6Up1bomUbpVqLwA(Object object) {
        return j.a(object);
    }

    public static /* synthetic */ boolean $r8$lambda$JYvYb2Bzp0OoHK-FBZV4RMtvSbA(Object object) {
        return j.b(object);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static float a(int n2, float f2, int n3, int n4) {
        float f3;
        if (f2 == -3.4028235E38f) {
            return -3.4028235E38f;
        }
        if (n2 != 0) {
            if (n2 != 1) {
                if (n2 == 2) return f2;
                return -3.4028235E38f;
            }
            f3 = n3;
            do {
                return f2 * f3;
                break;
            } while (true);
        }
        f3 = n4;
        return f2 * f3;
    }

    private static void a(Spannable spannable, Predicate<Object> predicate) {
        int n2 = spannable.length();
        for (Object object : spannable.getSpans(0, n2, Object.class)) {
            if (!predicate.apply(object)) continue;
            spannable.removeSpan(object);
        }
    }

    public static void a(a.a a2) {
        a2.d();
        if (a2.a() instanceof Spanned) {
            if (!(a2.a() instanceof Spannable)) {
                a2.a((CharSequence)SpannableString.valueOf((CharSequence)a2.a()));
            }
            j.a((Spannable)a.b((Object)a2.a()), (Predicate<Object>)$ExternalSyntheticLambda1.INSTANCE);
        }
        j.b(a2);
    }

    private static /* synthetic */ boolean a(Object object) {
        return object instanceof AbsoluteSizeSpan || object instanceof RelativeSizeSpan;
        {
        }
    }

    public static void b(a.a a2) {
        a2.b(-3.4028235E38f, Integer.MIN_VALUE);
        if (a2.a() instanceof Spanned) {
            if (!(a2.a() instanceof Spannable)) {
                a2.a((CharSequence)SpannableString.valueOf((CharSequence)a2.a()));
            }
            j.a((Spannable)a.b((Object)a2.a()), (Predicate<Object>)$ExternalSyntheticLambda0.INSTANCE);
        }
    }

    private static /* synthetic */ boolean b(Object object) {
        return true ^ object instanceof b;
    }
}

