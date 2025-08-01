/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.Spannable
 *  java.lang.Class
 *  java.lang.Object
 */
package com.applovin.exoplayer2.i.d;

import android.text.Spannable;

public final class d {
    public static void a(Spannable spannable, Object object, int n2, int n3, int n4) {
        for (Object object2 : spannable.getSpans(n2, n3, object.getClass())) {
            if (spannable.getSpanStart(object2) != n2 || spannable.getSpanEnd(object2) != n3 || spannable.getSpanFlags(object2) != n4) continue;
            spannable.removeSpan(object2);
        }
        spannable.setSpan(object, n2, n3, n4);
    }
}

